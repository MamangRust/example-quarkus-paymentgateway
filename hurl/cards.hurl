# Cards API Tests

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

# 2. Get all cards
GET http://localhost:8080/api/cards?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 3. Create a new card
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
jsonpath "$.data.id" exists
jsonpath "$.data.cardNumber" exists
[Captures]
new_card_id: jsonpath "$.data.id"
new_card_number: jsonpath "$.data.cardNumber"

# 4. Get active cards
GET http://localhost:8080/api/cards/active?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 5. Get card by ID
GET http://localhost:8080/api/cards/{{new_card_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"
jsonpath "$.data.id" == {{new_card_id}}

# 6. Get card by User ID
GET http://localhost:8080/api/cards/by-user/1
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 7. Get card by card number
GET http://localhost:8080/api/cards/by-number/{{new_card_number}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 8. Update card
POST http://localhost:8080/api/cards/update
Authorization: Bearer {{admin_token}}
Content-Type: application/json
{
  "cardId": {{new_card_id}},
  "userId": 1,
  "cardType": "CREDIT",
  "expireDate": "2031-12-31",
  "cvv": "321",
  "cardProvider": "MASTERCARD"
}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 9. Get monthly balance stats
GET http://localhost:8080/api/cards/stats/balance/monthly?year=2026
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 10. Get yearly balance stats
GET http://localhost:8080/api/cards/stats/balance/yearly?year=2026
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 11. Get monthly balance by card
GET http://localhost:8080/api/cards/stats/balance/monthly/by-card?year=2026&cardNumber={{new_card_number}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 12. Get dashboard
GET http://localhost:8080/api/cards/dashboard
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 13. Get dashboard by card number
GET http://localhost:8080/api/cards/dashboard/{{new_card_number}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 14. Trash card
POST http://localhost:8080/api/cards/trash/{{new_card_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 15. Get trashed cards
GET http://localhost:8080/api/cards/trashed?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 16. Restore card
POST http://localhost:8080/api/cards/trash/{{new_card_id}}
Authorization: Bearer {{admin_token}}
HTTP 200

# 17. Delete card permanently
DELETE http://localhost:8080/api/cards/{{new_card_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"
