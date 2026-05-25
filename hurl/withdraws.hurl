# Withdraws API Tests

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

# 3. Create a new withdraw
POST http://localhost:8080/api/withdraws/create
Authorization: Bearer {{admin_token}}
Content-Type: application/json
{
  "cardNumber": "{{temp_card_number}}",
  "withdrawAmount": 100000
}
HTTP 201
[Asserts]
jsonpath "$.status" == "success"
jsonpath "$.data.id" exists
[Captures]
new_withdraw_id: jsonpath "$.data.id"

# 4. Get all withdraws
GET http://localhost:8080/api/withdraws?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 5. Get active withdraws
GET http://localhost:8080/api/withdraws/active?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 6. Get withdraw by ID
GET http://localhost:8080/api/withdraws/{{new_withdraw_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"
jsonpath "$.data.id" == {{new_withdraw_id}}

# 7. Get withdraw by card number
GET http://localhost:8080/api/withdraws/by-card/{{temp_card_number}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 8. Update withdraw
POST http://localhost:8080/api/withdraws/update
Authorization: Bearer {{admin_token}}
Content-Type: application/json
{
  "withdrawId": {{new_withdraw_id}},
  "cardNumber": "{{temp_card_number}}",
  "withdrawAmount": 150000
}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 9. Get monthly withdraw stats
GET http://localhost:8080/api/withdraws/stats/amount/monthly?year=2026
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 10. Get yearly withdraw stats
GET http://localhost:8080/api/withdraws/stats/amount/yearly?year=2026
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 11. Trash withdraw
POST http://localhost:8080/api/withdraws/trash/{{new_withdraw_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 12. Get trashed withdraws
GET http://localhost:8080/api/withdraws/trashed?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 13. Restore withdraw
POST http://localhost:8080/api/withdraws/restore/{{new_withdraw_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 14. Clean up withdraw
DELETE http://localhost:8080/api/withdraws/{{new_withdraw_id}}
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
