# AutoLoc â€“ Spring Security Notes



## 1. Overview



Spring Security protects the AutoLoc REST API using HTTP Basic Authentication and role-based authorization.



Two users are configured in memory:



| Username | Password | Role |

|---|---|---|

| student | student123 | USER |

| admin | admin123 | ADMIN |



## 2. Authentication



Authentication verifies the identity of a user.



Spring Security checks the username and password using the configured in-memory user database.



## 3. Authorization



Authorization determines which resources an authenticated user can access.



- USER can access `/api/**` endpoints except admin endpoints.

- ADMIN can access both user and admin endpoints.

- Public endpoints are accessible without authentication.



## 4. Password Encoding



Passwords are encoded using BCryptPasswordEncoder.



BCrypt stores passwords as secure one-way hashes rather than plain text. During login, Spring Security verifies the supplied password against the stored hash.



## 5. HTTP Status Codes



- **200 OK:** Request successful.

- **401 Unauthorized:** Authentication is missing or invalid.

- **403 Forbidden:** User is authenticated but does not have sufficient permissions.



## 6. Security Configuration



The SecurityFilterChain defines the access rules:



- `/api/public/**` â€“ permit all users.

- `/api/admin/**` â€“ ADMIN role required.

- `/api/**` â€“ USER or ADMIN role required.

- Other endpoints â€“ authentication required.



HTTP Basic Authentication is enabled.



## 7. Test Results



| User | Endpoint | HTTP Status |

|---|---|---|

| Anonymous | `/api/public/ping` | 200 |

| Anonymous | `/api/hello` | 401 |

| Anonymous | `/api/admin/report` | 401 |

| student | `/api/hello` | 200 |

| student | `/api/admin/report` | 403 |

| admin | `/api/hello` | 200 |

| admin | `/api/admin/report` | 200 |



All seven tests produced the expected results.



## 8. In-Memory vs Database Authentication



In-memory authentication stores users in application configuration and is suitable for demonstrations and small exercises.



Database-backed authentication stores user information in a database and is more appropriate for production applications that require user registration, account management and persistent identities.



## 9. Conclusion



Spring Security was successfully integrated into AutoLoc. Authentication, role-based authorization and BCrypt password encoding were tested successfully.


