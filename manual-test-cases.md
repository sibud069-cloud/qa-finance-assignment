# Manual Test Cases – OrangeHRM Login Module

## Application
OrangeHRM Demo: https://opensource-demo.orangehrmlive.com/

| TC ID | Test Description | Steps | Expected Result | Priority |
|--------|------------------|--------|-----------------|----------|
| TC_01 | Verify login with valid username and password | 1. Open OrangeHRM login page.<br>2. Enter valid username.<br>3. Enter valid password.<br>4. Click Login. | User should be redirected to Dashboard successfully. | High |
| TC_02 | Verify dashboard is displayed after successful login | 1. Login with valid credentials.<br>2. Observe the landing page. | Dashboard heading and menu options should be visible. | High |
| TC_03 | Verify login with valid username and invalid password | 1. Open login page.<br>2. Enter valid username.<br>3. Enter invalid password.<br>4. Click Login. | Error message "Invalid credentials" should be displayed. | High |
| TC_04 | Verify login with invalid username and valid password | 1. Open login page.<br>2. Enter invalid username.<br>3. Enter valid password.<br>4. Click Login. | Error message "Invalid credentials" should be displayed. | High |
| TC_05 | Verify login with blank username | 1. Open login page.<br>2. Leave username blank.<br>3. Enter valid password.<br>4. Click Login. | Validation message "Required" should be displayed. | High |
| TC_06 | Verify login with blank password | 1. Open login page.<br>2. Enter valid username.<br>3. Leave password blank.<br>4. Click Login. | Validation message "Required" should be displayed. | High |
| TC_07 | Verify login with blank username and password | 1. Open login page.<br>2. Leave username and password blank.<br>3. Click Login. | Validation messages should appear for both fields. | Medium |
| TC_08 | Verify login using very long username and password | 1. Open login page.<br>2. Enter username with more than 100 characters.<br>3. Enter password with more than 100 characters.<br>4. Click Login. | Login should fail and an appropriate error message should be displayed. | Medium |

## Summary

### Positive Test Cases
- TC_01 – Valid Login
- TC_02 – Dashboard Verification

### Negative Test Cases
- TC_03 – Invalid Password
- TC_04 – Invalid Username
- TC_05 – Blank Username
- TC_06 – Blank Password
- TC_07 – Blank Username and Password

### Boundary Value Test Case
- TC_08 – Very Long Username and Password