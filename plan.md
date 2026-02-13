# Recommended Actions
- Implement authentication and role-based authorization for teachers, students, and admins
- Hash and salt passwords and prevent returning them in API responses
- Add Jakarta Bean Validation annotations and use @Valid in controllers
- Add global error handling with consistent API error responses
- Expand relationships: assignments linked to teachers and students, grades linked to assignments
- Add full CRUD endpoints with pagination and filtering
- Add Flyway migrations and stop using create-drop outside tests
- Introduce request/response DTOs for all endpoints
- Connect the frontend form to API endpoints and handle validation errors
- Add API and service tests with assertions

# Frontend Plan
- Decide frontend approach: keep static HTML/JS or add a framework
- Define user flows: student registration, teacher registration, assignment posting, grade posting, student list
- Create shared API client layer with base URL and error handling
- Implement forms with client-side validation and clear error messages
- Add list views with loading and empty states
- Implement navigation between screens and basic layout styling
- Add auth flow if backend is secured: login, logout, protected routes
- Add environment-based configuration for API endpoints
- Add basic frontend tests for form validation and API integration
