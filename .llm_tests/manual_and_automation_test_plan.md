**Test Plan for Migrated Java Project**
=====================================

### Unit Test Inventory

| Class/Function | Description | Expected Result |
| --- | --- | --- |
| `AdminLoginServlet` | `doPost` method | Redirects to admin page for correct credentials |
| `AdminLogoutServlet` | `doGet` method | Removes "adminObj" from session and redirects to login page |
| `Appointment` | Constructor and getters/setters | Creates an `Appointment` object with correct values |

### Automated Test Plan

#### Integration/API Checks

* Verify that `AdminLoginServlet` redirects to admin page for correct credentials
* Verify that `AdminLogoutServlet` removes "adminObj" from session and redirects to login page
* Verify that `Appointment` constructor creates an object with correct values

#### Regression Suite

* Test that `AdminLoginServlet` handles incorrect credentials
* Test that `AdminLogoutServlet` handles session removal
* Test that `Appointment` constructor handles null values

### Manual Test Cases

#### Top User Flows

1. **Admin Login**
	* Steps:
		1. Navigate to admin login page
		2. Enter correct credentials
		3. Click login button
	* Expected Result: Redirects to admin page
2. **Admin Logout**
	* Steps:
		1. Navigate to admin page
		2. Click logout button
	* Expected Result: Redirects to login page and removes "adminObj" from session
3. **Appointment Creation**
	* Steps:
		1. Navigate to appointment creation page
		2. Enter correct values
		3. Click submit button
	* Expected Result: Creates an `Appointment` object with correct values

### Version-Migration Focus

* Tests likely to break due to dependency/runtime version changes:
	+ `jakarta.servlet` package changes
	+ Java 17 migration issues
	+ Changes to `User` entity class
	+ Changes to `Appointment` class

### Test Scenarios

* Test that `AdminLoginServlet` handles different types of input (e.g. empty fields, invalid email)
* Test that `AdminLogoutServlet` handles different types of input (e.g. null session, invalid session)
* Test that `Appointment` constructor handles different types of input (e.g. null values, invalid values)

### Test Data

* Test data for `AdminLoginServlet`:
	+ Correct credentials
	+ Incorrect credentials
	+ Empty fields
	+ Invalid email
* Test data for `AdminLogoutServlet`:
	+ Valid session
	+ Invalid session
	+ Null session
* Test data for `Appointment` constructor:
	+ Valid values
	+ Null values
	+ Invalid values