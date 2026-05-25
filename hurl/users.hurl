# Users API Tests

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

# 2. Get all users
GET http://localhost:8080/users?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 3. Create a new user
POST http://localhost:8080/users/create
Authorization: Bearer {{admin_token}}
Content-Type: application/json
{
  "username": "hurl_test_user",
  "firstname": "Hurl",
  "lastname": "Tester",
  "email": "hurl_test_user@mail.com",
  "password": "password123",
  "confirmPassword": "password123",
  "roleNames": ["ROLE_USER"]
}
HTTP 201
[Asserts]
jsonpath "$.status" == "success"
jsonpath "$.data.id" exists
jsonpath "$.data.username" == "hurl_test_user"
[Captures]
new_user_id: jsonpath "$.data.id"

# 4. Get active users
GET http://localhost:8080/users/active?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 5. Find user by ID
GET http://localhost:8080/users/{{new_user_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"
jsonpath "$.data.id" == {{new_user_id}}

# 6. Update user
POST http://localhost:8080/users/update/{{new_user_id}}
Authorization: Bearer {{admin_token}}
Content-Type: application/json
{
  "username": "hurl_test_user_updated",
  "firstname": "HurlUpdated",
  "lastname": "TesterUpdated",
  "email": "hurl_test_user_updated@mail.com",
  "password": "password123",
  "confirmPassword": "password123",
  "roleNames": ["ROLE_USER"]
}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 7. Trash user
POST http://localhost:8080/users/trash/{{new_user_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 8. Get trashed users
GET http://localhost:8080/users/trashed?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 9. Restore user
POST http://localhost:8080/users/restore/{{new_user_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 10. Trash user again for deletion
POST http://localhost:8080/users/trash/{{new_user_id}}
Authorization: Bearer {{admin_token}}
HTTP 200

# 11. Delete user permanently
DELETE http://localhost:8080/users/permanent/{{new_user_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"
