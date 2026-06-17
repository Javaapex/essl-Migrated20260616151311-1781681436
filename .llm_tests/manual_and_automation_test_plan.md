**Test Plan for Migrated Java Project**

**Unit Test Inventory**

1. `ProjectApplication`:
	* `main` method: assert that application starts successfully
2. `AttendanceController`:
	* `buildSummary` method: assert that summary is built correctly
	* `sendAttendanceEmailHtml` method: assert that email is sent successfully
3. `AttendanceCronPM`:
	* `sendDailyEmail` method: assert that email is sent successfully

**Automated Test Plan**

1. Integration Tests:
	* Test SOAP client functionality
	* Test email service functionality
	* Test weekly attendance report service functionality
2. API Tests:
	* Test attendance API endpoints (e.g. GET /api/attendance, POST /api/attendance)
3. Regression Suite:
	* Test attendance controller functionality (e.g. attendance summary, email sending)
	* Test attendance cron functionality (e.g. daily email sending)

**Manual Test Cases**

1. User Flow 1: Attendance Summary
	* Steps:
		1. Log in to application
		2. Navigate to attendance summary page
		3. Verify attendance summary is displayed correctly
	* Expected Result: Attendance summary is displayed correctly
2. User Flow 2: Daily Email Sending
	* Steps:
		1. Log in to application
		2. Verify daily email is sent successfully
	* Expected Result: Daily email is sent successfully

**Version-Migration Focus**

1. Dependency version changes:
	* Test that application still compiles and runs with updated dependencies
	* Test that application still functions correctly with updated dependencies
2. Runtime version changes:
	* Test that application still runs correctly on updated runtime environment
	* Test that application still functions correctly on updated runtime environment

**Test Scenarios for Likely Breaks**

1. Dependency version changes:
	* Test that SOAP client functionality still works with updated dependencies
	* Test that email service functionality still works with updated dependencies
	* Test that weekly attendance report service functionality still works with updated dependencies
2. Runtime version changes:
	* Test that application still runs correctly on updated runtime environment
	* Test that application still functions correctly on updated runtime environment