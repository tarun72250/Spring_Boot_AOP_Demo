# Postman API Testing Guide

## Base URL
```
http://localhost:8080/api/users
```

## API Endpoints

### 1. Create User
- **Method**: POST
- **URL**: `/api/users`
- **Headers**: 
  - Content-Type: application/json
- **Body** (raw JSON):
```json
{
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@example.com",
    "phoneNumber": "1234567890"
}
```

### 2. Get User by ID
- **Method**: GET
- **URL**: `/api/users/{id}`
- **Example**: `GET /api/users/1`

### 3. Get User by Email
- **Method**: GET
- **URL**: `/api/users/email/{email}`
- **Example**: `GET /api/users/email/john.doe@example.com`

### 4. Get All Users
- **Method**: GET
- **URL**: `/api/users`

### 5. Update User
- **Method**: PUT
- **URL**: `/api/users/{id}`
- **Headers**: 
  - Content-Type: application/json
- **Body** (raw JSON):
```json
{
    "firstName": "Jane",
    "lastName": "Smith",
    "email": "jane.smith@example.com",
    "phoneNumber": "0987654321"
}
```

### 6. Delete User
- **Method**: DELETE
- **URL**: `/api/users/{id}`
- **Example**: `DELETE /api/users/1`

### 7. Check if User Exists
- **Method**: GET
- **URL**: `/api/users/{id}/exists`
- **Example**: `GET /api/users/1/exists`

### 8. Get User Count
- **Method**: GET
- **URL**: `/api/users/count`

## Test Scenarios

### Scenario 1: Create and Manage User
1. **Create User**: Use POST `/api/users` with sample data
2. **Get User**: Use GET `/api/users/1` to retrieve the created user
3. **Update User**: Use PUT `/api/users/1` to update user details
4. **Get All Users**: Use GET `/api/users` to see all users
5. **Delete User**: Use DELETE `/api/users/1` to delete the user

### Scenario 2: Validation Testing
1. **Invalid Email**: Try creating user with invalid email format
2. **Missing Fields**: Try creating user without required fields
3. **Duplicate Email**: Try creating two users with same email

### Scenario 3: Error Handling
1. **Not Found**: Try getting user with non-existent ID
2. **Empty Update**: Try updating user with empty body

## Expected AOP Logs in Console

You should see logs like:
```
Entering UserController.createUser() with arguments: [...]
=== LOGGABLE METHOD START: Create User ===
Parameters: [...]
PERFORMANCE: UserService.createUser() executed in 150 ms
Result: [...]
=== LOGGABLE METHOD END: Create User ===
Exiting UserController.createUser() with result: [...]
```

## Database Setup

Make sure MySQL is running and:
1. Create database: `user_management_db`
2. Update credentials in `application.yml` if needed
3. The app will auto-create tables on startup
