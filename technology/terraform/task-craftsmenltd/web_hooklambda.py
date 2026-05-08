import json
import os

def handler(event, context):
    print("Webhook received:", json.dumps(event))
