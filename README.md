Assignment 1 – Config File Parser API

Description:

Reads "config.txt" from resources.
Parses sections and key-value pairs.
Supports comma-separated list values.
Exposes REST API endpoint to fetch section data.







Assignment 2 – Key-Value Store API

Description:
Key-Value Store API

REST API endpoints:

POST /store?key=KEY&value=VALUE&ttl=SECONDS → store a key. 
GET /store?key=KEY → retrieve a key. 
DELETE /store?key=KEY → delete a key. 
DELETE /store?key=KEY → delete a key 

Returns JSON errors for missing or expired keys.
