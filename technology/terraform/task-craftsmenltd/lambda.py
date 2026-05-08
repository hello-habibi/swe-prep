import boto3
import csv
import json
import os

s3 = boto3.client('s3')
sns = boto3.client('sns')
sqs = boto3.client('sqs')
dynamodb = boto3.client('dynamodb')

CSV_TOPIC_ARN = 'your-sns-topic-arn'
CSV_QUEUE_URL = 'your-sqs-queue-url'
DYNAMODB_TABLE_NAME = 'CSVData'


def handler(event, context):
    for record in event['Records']:
        bucket = record['s3']['bucket']['name']
        key = record['s3']['object']['key']

        # Download the CSV file
        response = s3.get_object(Bucket=bucket, Key=key)
        csv_data = response['Body'].read().decode('utf-8')

        # Process CSV data
        processed_data = process_csv(csv_data)

        # Store data in DynamoDB
        store_in_dynamodb(processed_data)

        # Notify through SNS
        sns.publish(TopicArn=CSV_TOPIC_ARN, Message="CSV processing completed")

        # Delete the processed file from S3
        s3.delete_object(Bucket=bucket, Key=key)


def process_csv(csv_data):
    # Your CSV processing logic using generator and decorator here
    # Example:
    rows = csv.reader(csv_data.splitlines())
    processed_data = [{'id': row[0], 'value': row[1]} for row in rows]
    return processed_data


def store_in_dynamodb(data):
    for item in data:
        dynamodb.put_item(TableName=DYNAMODB_TABLE_NAME, Item={'id': {'S': item['id']}, 'value': {'S': item['value']}})
