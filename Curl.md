# API Testing with cURL

## Authentication
First, get a JWT token by logging in:

```bash
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "password": "password"
  }'
```

Save the token from the response, then use it in subsequent requests.

## User Endpoints

### Get All Users
```bash
curl -X GET http://localhost:8080/users \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

### Get User by ID
```bash
curl -X GET http://localhost:8080/users/1 \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

### Create User
```bash
curl -X POST http://localhost:8080/users \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -d '{
    "username": "newuser",
    "email": "newuser@example.com",
    "password": "password123"
  }'
```

### Update User
```bash
curl -X PUT http://localhost:8080/users/1 \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -d '{
    "username": "updateduser",
    "email": "updated@example.com"
  }'
```

### Delete User
```bash
curl -X DELETE http://localhost:8080/users/1 \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

## Role Endpoints

### Get All Roles
```bash
curl -X GET http://localhost:8080/roles \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

### Create Role
```bash
curl -X POST http://localhost:8080/roles \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -d '{
    "name": "USER",
    "description": "Regular user role"
  }'
```

## Health Check

### Application Health
```bash
curl -X GET http://localhost:8080/q/health
```

### OpenTelemetry Metrics
```bash
curl -X GET http://localhost:8080/q/metrics
```

## Testing with Variables
You can use environment variables to make testing easier:

```bash
# Set the token
TOKEN="your_jwt_token_here"

# Use in requests
curl -X GET http://localhost:8080/users \
  -H "Authorization: Bearer $TOKEN"
```

## Testing CORS
Test CORS with different origins:

```bash
curl -X GET http://localhost:8080/users \
  -H "Origin: http://localhost:3000" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -v
```

## Testing OpenTelemetry Headers
Check if OpenTelemetry headers are being sent:

```bash
curl -X GET http://localhost:8080/users \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -H "traceparent: 00-0af7651916cd43dd8448eb211c80319c-b7ad6b7169203331-01" \
  -v
```