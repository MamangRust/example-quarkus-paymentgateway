POST http://localhost:8080/auth/login
Content-Type: application/json

{
  "usernameOrEmail": "user@mail.com",
  "password": "password"
}

HTTP 200
[Asserts]
header "Content-Type" contains "application/json"
jsonpath "$.status" == "success"
jsonpath "$.data.access_token" exists

[Captures]
admin_token: jsonpath "$.data.access_token"
admin_refresh_token: jsonpath "$.data.refresh_token"


GET http://localhost:8080/users
Authorization: Bearer {{admin_token}}
HTTP 200
[Asserts]
header "Content-Type" contains "application/json"
jsonpath "$.status" == "success"