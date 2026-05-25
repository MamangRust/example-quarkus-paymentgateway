# Merchants API Tests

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

# 2. Get all merchants
GET http://localhost:8080/api/merchants?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 3. Create a new merchant
POST http://localhost:8080/api/merchants/create
Authorization: Bearer {{admin_token}}
Content-Type: application/json
{
  "name": "Hurl Test Merchant",
  "userId": 1
}
HTTP 201
[Asserts]
jsonpath "$.status" == "success"
jsonpath "$.data.id" exists
jsonpath "$.data.apiKey" exists
[Captures]
new_merchant_id: jsonpath "$.data.id"
new_merchant_api_key: jsonpath "$.data.apiKey"

# 4. Get active merchants
GET http://localhost:8080/api/merchants/active?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 5. Get merchant by ID
GET http://localhost:8080/api/merchants/{{new_merchant_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"
jsonpath "$.data.id" == {{new_merchant_id}}

# 6. Get merchant by API key
GET http://localhost:8080/api/merchants/by-api-key?apiKey={{new_merchant_api_key}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 7. Get merchant by user ID
GET http://localhost:8080/api/merchants/by-user/1
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 8. Update merchant
POST http://localhost:8080/api/merchants/update
Authorization: Bearer {{admin_token}}
Content-Type: application/json
{
  "merchantId": {{new_merchant_id}},
  "name": "Hurl Test Merchant Updated",
  "userId": 1,
  "status": "ACTIVE"
}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 9. Get monthly stats amount
GET http://localhost:8080/api/merchants/stats/amount/monthly?year=2026
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 10. Get yearly stats amount
GET http://localhost:8080/api/merchants/stats/amount/yearly?year=2026
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 11. Trash merchant
POST http://localhost:8080/api/merchants/trash/{{new_merchant_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 12. Get trashed merchants
GET http://localhost:8080/api/merchants/trashed?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 13. Restore merchant
POST http://localhost:8080/api/merchants/restore/{{new_merchant_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 14. Delete merchant permanently
DELETE http://localhost:8080/api/merchants/{{new_merchant_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"
