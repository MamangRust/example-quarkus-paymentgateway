# POST http://localhost:8080/auth/register
# Content-Type: application/json

# {
#   "username": "john_doee_hello",
#   "email": "john.doee_hello@example.com",
#   "firstname": "John",
#   "lastname": "Doe",
#   "password": "password123",
#   "confirmPassword": "password123",
#   "roleNames": ["ROLE_ADMIN", "ROLE_MODERATOR"]
# }

# HTTP 201
# [Asserts]
# header "Content-Type" contains "application/json"
# jsonpath "$.status" == "success"




POST http://localhost:8080/auth/login
Content-Type: application/json

{
  "usernameOrEmail": "admin@mail.com",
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


# GET http://localhost:8080/auth/me
# Authorization: Bearer {{admin_token}}

# HTTP 200
# [Asserts]
# header "Content-Type" contains "application/json"
# jsonpath "$.status" == "success"


# POST http://localhost:8080/auth/refresh
# Content-Type: application/json

# {
#   "refreshToken": "{{admin_refresh_token}}"
# }

# HTTP 200
# [Asserts]
# header "Content-Type" contains "application/json"
# jsonpath "$.status" == "success"