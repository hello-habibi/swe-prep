# main.tf

provider "aws" {
  region = "ap-south-1" # Mumbai region
}

resource "aws_s3_bucket" "csv_bucket" {
  bucket = "your-s3-bucket-name"
  acl    = "private"

  event {
    name   = "s3:ObjectCreated:*"
    filter = {
      prefix = ""
      suffix = ".csv"
    }

    lambda_function {
      lambda_function_arn = aws_lambda_function.csv_processor.arn
    }
  }
}

resource "aws_sns_topic" "csv_topic" {
  name = "CSVTopic"
}

resource "aws_sqs_queue" "csv_queue" {
  name = "CSVQueue"
}

resource "aws_lambda_function" "csv_processor" {
  filename      = "lambda.zip"
  function_name = "CSVProcessor"
  role          = aws_iam_role.lambda_exec.arn
  handler       = "lambda.handler"
  runtime       = "python3.8"

  environment {
    variables = {
      DYNAMODB_TABLE = aws_dynamodb_table.csv_table.name
    }
  }

  depends_on = [aws_sqs_queue.csv_queue]
}

resource "aws_dynamodb_table" "csv_table" {
  name           = "CSVData"
  hash_key       = "id"
  read_capacity  = 5
  write_capacity = 5

  attribute {
    name = "id"
    type = "S"
  }
}

resource "aws_iam_role" "lambda_exec" {
  name = "lambda_exec_role"

  assume_role_policy = jsonencode({
    Version = "2012-10-17",
    Statement = [{
      Action = "sts:AssumeRole",
      Effect = "Allow",
      Principal = {
        Service = "lambda.amazonaws.com"
      }
    }]
  })
}

resource "aws_lambda_permission" "allow_sns" {
  action        = "lambda:InvokeFunction"
  function_name = aws_lambda_function.csv_processor.arn
  principal     = "sns.amazonaws.com"
  source_arn    = aws_sns_topic.csv_topic.arn
}

resource "aws_dynamodb_stream" "csv_stream" {
  table_name             = aws_dynamodb_table.csv_table.name
  stream_enabled         = true
  stream_view_type       = "NEW_AND_OLD_IMAGES"
  depends_on             = [aws_dynamodb_table.csv_table]
}

resource "aws_lambda_function" "webhook_handler" {
  filename      = "webhook_lambda.zip"
  function_name = "WebhookHandler"
  role          = aws_iam_role.webhook_exec.arn
  handler       = "lambda.handler"
  runtime       = "python3.8"

  environment {
    variables = {
      WEBHOOK_URL = "your-webhook-url"
    }
  }
}

resource "aws_iam_role" "webhook_exec" {
  name = "webhook_exec_role"

  assume_role_policy = jsonencode({
    Version = "2012-10-17",
    Statement = [{
      Action = "sts:AssumeRole",
      Effect = "Allow",
      Principal = {
        Service = "lambda.amazonaws.com"
      }
    }]
  })
}

resource "aws_api_gateway_rest_api" "webhook_api" {
  name        = "WebhookAPI"
  description = "API for Webhook"
}

resource "aws_api_gateway_resource" "webhook_resource" {
  rest_api_id = aws_api_gateway_rest_api.webhook_api.id
  parent_id   = aws_api_gateway_rest_api.webhook_api.root_resource_id
  path_part   = "webhook"
}

resource "aws_api_gateway_method" "webhook_method" {
  rest_api_id   = aws_api_gateway_rest_api.webhook_api.id
  resource_id   = aws_api_gateway_resource.webhook_resource.id
  http_method   = "POST"
  authorization = "NONE"
}

resource "aws_api_gateway_integration" "webhook_integration" {
  rest_api_id             = aws_api_gateway_rest_api.webhook_api.id
  resource_id             = aws_api_gateway_resource.webhook_resource.id
  http_method             = aws_api_gateway_method.webhook_method.http_method
  integration_http_method = "POST"
  type                    = "AWS_PROXY"
  uri                     = aws_lambda_function.webhook_handler.invoke_arn
}

resource "aws_api_gateway_deployment" "webhook_deployment" {
  depends_on      = [aws_api_gateway_integration.webhook_integration]
  rest_api_id     = aws_api_gateway_rest_api.webhook_api.id
  deployment_stage_name = "prod"
}
