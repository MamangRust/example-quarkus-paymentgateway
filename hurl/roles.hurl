# Roles API Tests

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

# 2. Get all roles
GET http://localhost:8080/roles?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 3. Create a new role
POST http://localhost:8080/roles/create
Authorization: Bearer {{admin_token}}
Content-Type: application/json
{
  "name": "ROLE_TEST_HURL"
}
HTTP 201
[Asserts]
jsonpath "$.status" == "success"
jsonpath "$.data.id" exists
[Captures]
new_role_id: jsonpath "$.data.id"

# 4. Get active roles
GET http://localhost:8080/roles/active?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 5. Find role by ID
GET http://localhost:8080/roles/{{new_role_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"
jsonpath "$.data.id" == {{new_role_id}}

# 6. Update role
POST http://localhost:8080/roles/update/{{new_role_id}}
Authorization: Bearer {{admin_token}}
Content-Type: application/json
{
  "name": "ROLE_TEST_HURL_UPDATED"
}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 7. Trash role
POST http://localhost:8080/roles/trash/{{new_role_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 8. Get trashed roles
GET http://localhost:8080/roles/trashed?page=1&pageSize=10
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 9. Restore role
POST http://localhost:8080/roles/restore/{{new_role_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"

# 10. Trash role again for deletion
POST http://localhost:8080/roles/trash/{{new_role_id}}
Authorization: Bearer {{admin_token}}
HTTP 200

# 11. Delete role permanently
DELETE http://localhost:8080/roles/permanent/{{new_role_id}}
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
jsonpath "$.status" == "success"
