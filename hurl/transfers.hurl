# Transfers API Tests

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

# 2. Create sender card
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
card_from_id: jsonpath "$.data.id"
card_from_number: jsonpath "$.data.cardNumber"

# 3. Create receiver card
POST http://localhost:8080/api/cards/create
Authorization: Bearer {{admin_token}}
Content-Type: application/json
{
  "userId": 1,
  "cardType": "DEBIT",
  "expireDate": "2030-12-31",
  "cvv": "456",
  "cardProvider": "VISA"
}
HTTP 201
[Asserts]
jsonpath "$.status" == "success"
[Captures]
card_to_id: jsonpath "$.data.id"
card_to_number: jsonpath "$.data.cardNumber"

# 4. Create a new transfer
POST http://localhost:8080/api/transfers/create
Authorization: Bearer {{admin_token}}
Content-Type: application/json
{
  "transferFrom": "{{card_from_number}}",
  "transferTo": "{{card_to_number}}",
  "transferAmount": 100000
}
HTTP 201
[Asserts]
jsonpath "$.status" == "success"
jsonpath "$.data.id" exists
[Captures]
new_transfer_id: jsonpath "$.data.id"

# 5. Get all transfers
GET http://localhost:8080/api/transfers?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 6. Get active transfers
GET http://localhost:8080/api/transfers/active?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 7. Get transfer by ID
GET http://localhost:8080/api/transfers/{{new_transfer_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"
jsonpath "$.data.id" == {{new_transfer_id}}

# 8. Get transfers from sender card
GET http://localhost:8080/api/transfers/from/{{card_from_number}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 9. Get transfers to receiver card
GET http://localhost:8080/api/transfers/to/{{card_to_number}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 10. Update transfer
POST http://localhost:8080/api/transfers/update
Authorization: Bearer {{admin_token}}
Content-Type: application/json
{
  "transferId": {{new_transfer_id}},
  "transferFrom": "{{card_from_number}}",
  "transferTo": "{{card_to_number}}",
  "transferAmount": 120000
}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 11. Get monthly transfer stats
GET http://localhost:8080/api/transfers/stats/amount/monthly?year=2026
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 12. Get yearly transfer stats
GET http://localhost:8080/api/transfers/stats/amount/yearly?year=2026
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 13. Trash transfer
POST http://localhost:8080/api/transfers/trash/{{new_transfer_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 14. Get trashed transfers
GET http://localhost:8080/api/transfers/trashed?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 15. Restore transfer
POST http://localhost:8080/api/transfers/restore/{{new_transfer_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 16. Clean up transfer
DELETE http://localhost:8080/api/transfers/{{new_transfer_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 17. Clean up sender card
DELETE http://localhost:8080/api/cards/{{card_from_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 18. Clean up receiver card
DELETE http://localhost:8080/api/cards/{{card_to_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"
