# Transactions API Tests

# 1. Login as admin
POST http://localhost:8080/auth/login
Content-Type: application/json
{
  "usernameOrEmail": "admin@mail.com",
  "password": "password"
}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"
jsonpath "$.data.access_token" exists
[Captures]
admin_token: jsonpath "$.data.access_token"

# 2. Create card to get a valid cardNumber
POST http://localhost:8080/api/cards/create
Authorization: Bearer {{admin_token}}
Content-Type: application/json
{
  "userId": 1,
  "cardType": "DEBIT",
  "expireDate": "2030-12-31",
  "cvv": "123",
  "cardProvider": "VISA"
}
HTTP 201
[Asserts]
jsonpath "$.status" == "success"
[Captures]
temp_card_id: jsonpath "$.data.id"
temp_card_number: jsonpath "$.data.cardNumber"

# 3. Create a merchant to get id and apiKey
POST http://localhost:8080/api/merchants/create
Authorization: Bearer {{admin_token}}
Content-Type: application/json
{
  "name": "Hurl Transaction Merchant",
  "userId": 1
}
HTTP 201
[Asserts]
jsonpath "$.status" == "success"
[Captures]
temp_merchant_id: jsonpath "$.data.id"
temp_merchant_api_key: jsonpath "$.data.apiKey"

# 4. Create a new transaction
POST http://localhost:8080/api/transactions/create
Authorization: Bearer {{admin_token}}
X-api-Key: {{temp_merchant_api_key}}
Content-Type: application/json
{
  "cardNumber": "{{temp_card_number}}",
  "amount": 100000,
  "paymentMethod": "CREDIT_CARD",
  "merchantId": {{temp_merchant_id}}
}
HTTP 201
[Asserts]
jsonpath "$.status" == "success"
jsonpath "$.data.id" exists
[Captures]
new_transaction_id: jsonpath "$.data.id"

# 5. Get all transactions
GET http://localhost:8080/api/transactions?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 6. Get active transactions
GET http://localhost:8080/api/transactions/active?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 7. Get transaction by ID
GET http://localhost:8080/api/transactions/{{new_transaction_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"
jsonpath "$.data.id" == {{new_transaction_id}}

# 8. Get transactions by merchant
GET http://localhost:8080/api/transactions/merchant/{{temp_merchant_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 9. Update transaction
POST http://localhost:8080/api/transactions/update
Authorization: Bearer {{admin_token}}
X-api-Key: {{temp_merchant_api_key}}
Content-Type: application/json
{
  "transactionId": {{new_transaction_id}},
  "cardNumber": "{{temp_card_number}}",
  "amount": 150000,
  "paymentMethod": "DEBIT_CARD",
  "merchantId": {{temp_merchant_id}}
}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 10. Get monthly stats amount
GET http://localhost:8080/api/transactions/stats/amount/monthly?year=2026
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 11. Get yearly stats amount
GET http://localhost:8080/api/transactions/stats/amount/yearly?year=2026
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 12. Trash transaction
POST http://localhost:8080/api/transactions/trash/{{new_transaction_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 13. Get trashed transactions
GET http://localhost:8080/api/transactions/trashed?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 14. Restore transaction
POST http://localhost:8080/api/transactions/restore/{{new_transaction_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 15. Clean up transaction
DELETE http://localhost:8080/api/transactions/{{new_transaction_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 16. Clean up merchant
DELETE http://localhost:8080/api/merchants/{{temp_merchant_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 17. Clean up card
DELETE http://localhost:8080/api/cards/{{temp_card_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"
