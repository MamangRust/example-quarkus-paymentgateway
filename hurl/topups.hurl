# Topups API Tests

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

# 3. Create a new topup
POST http://localhost:8080/api/topups/create
Authorization: Bearer {{admin_token}}
Content-Type: application/json
{
  "cardNumber": "{{temp_card_number}}",
  "topupAmount": 100000,
  "topupMethod": "BANK_TRANSFER"
}
HTTP 201
[Asserts]
jsonpath "$.status" == "success"
jsonpath "$.data.id" exists
[Captures]
new_topup_id: jsonpath "$.data.id"

# 4. Get all topups
GET http://localhost:8080/api/topups?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 5. Get active topups
GET http://localhost:8080/api/topups/active?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 6. Get topup by ID
GET http://localhost:8080/api/topups/{{new_topup_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"
jsonpath "$.data.id" == {{new_topup_id}}

# 7. Get topup by card number
GET http://localhost:8080/api/topups/card/{{temp_card_number}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 8. Update topup
POST http://localhost:8080/api/topups/update
Authorization: Bearer {{admin_token}}
Content-Type: application/json
{
  "topupId": {{new_topup_id}},
  "cardNumber": "{{temp_card_number}}",
  "topupAmount": 150000,
  "topupMethod": "E_WALLET"
}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 9. Get monthly topup stats
GET http://localhost:8080/api/topups/stats/amount/monthly?year=2026
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 10. Get yearly topup stats
GET http://localhost:8080/api/topups/stats/amount/yearly?year=2026
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 11. Trash topup
POST http://localhost:8080/api/topups/trash/{{new_topup_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 12. Get trashed topups
GET http://localhost:8080/api/topups/trashed?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 13. Restore topup
POST http://localhost:8080/api/topups/restore/{{new_topup_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 14. Clean up topup
DELETE http://localhost:8080/api/topups/{{new_topup_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 15. Clean up card
DELETE http://localhost:8080/api/cards/{{temp_card_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"
