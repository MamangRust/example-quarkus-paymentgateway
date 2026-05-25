# Saldos API Tests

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

# 3. Create a new saldo
POST http://localhost:8080/api/saldos/create
Authorization: Bearer {{admin_token}}
Content-Type: application/json
{
  "cardNumber": "{{temp_card_number}}",
  "totalBalance": 500000
}
HTTP 201
[Asserts]
jsonpath "$.status" == "success"
jsonpath "$.data.id" exists
[Captures]
new_saldo_id: jsonpath "$.data.id"

# 4. Get all saldos
GET http://localhost:8080/api/saldos?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 5. Get active saldos
GET http://localhost:8080/api/saldos/active?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 6. Get saldo by ID
GET http://localhost:8080/api/saldos/{{new_saldo_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"
jsonpath "$.data.id" == {{new_saldo_id}}

# 7. Get saldo by card number
GET http://localhost:8080/api/saldos/by-card/{{temp_card_number}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 8. Update saldo
POST http://localhost:8080/api/saldos/update
Authorization: Bearer {{admin_token}}
Content-Type: application/json
{
  "saldoId": {{new_saldo_id}},
  "cardNumber": "{{temp_card_number}}",
  "totalBalance": 1000000
}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 9. Get monthly balance
GET http://localhost:8080/api/saldos/balance/monthly?year=2026
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 10. Get yearly balance
GET http://localhost:8080/api/saldos/balance/yearly?year=2026
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 11. Trash saldo
POST http://localhost:8080/api/saldos/trash/{{new_saldo_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 12. Get trashed saldos
GET http://localhost:8080/api/saldos/trashed?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 13. Restore saldo
POST http://localhost:8080/api/saldos/restore/{{new_saldo_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 14. Clean up saldo
DELETE http://localhost:8080/api/saldos/{{new_saldo_id}}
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
