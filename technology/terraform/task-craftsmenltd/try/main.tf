provider "aws" {
  region = "ap-south-1"
}

resource "aws_s3_bucket" "csv" {
  bucket = "CSVBucket"
}

resource "aws_sns_topic" "csv_topic" {
  name = "SNSTopic"
}

resource "aws_sqs_queue" "csv_queue" {
  name = "CSVQueue" 
}

resource "aws_lambda_function" "csv_lambda" {
  function_name = "lambda.py"
  handler = "lambda.csv_processor"
  runtime = "python3.9"
  role = "N?A"
}


resource "aws_dynamodb_table" "csv_dynamodb" {
 name = "CSVData" 
}