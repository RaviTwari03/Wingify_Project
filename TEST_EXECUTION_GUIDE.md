# Dream Portal Test Automation - Test Execution Guide

## Overview
This project provides comprehensive functional test automation for the Dream Journaling website at https://arjitnigam.github.io/myDreams/

## Test Coverage

### ✅ Part 1: Core UI Functional Test Automation

#### 1. **index.html - Dream Portal Home**
- **Test 1**: Verify loading animation appears and disappears after ~3 seconds
- **Test 2**: Verify main content and "My Dreams" button become visible
- **Test 3**: Verify clicking "My Dreams" opens dreams-diary.html and dreams-total.html in new tabs/windows

#### 2. **dreams-diary.html - Dream Log Table**
- **Test 4**: Validate exactly 10 dream entries exist
- **Test 5**: Verify dream types are only "Good" or "Bad"
- **Test 6**: Verify each row has all three columns filled: Dream Name, Days Ago, Dream Type

#### 3. **dreams-total.html - Summary Page**
- **Test 7**: Verify correct statistics:
  - Good Dreams: 6
  - Bad Dreams: 4
  - Total Dreams: 10
  - Recurring Dreams: 2
- **Test 8**: Assert "Flying over mountains" and "Lost in maze" are counted as recurring dreams

### 🎁 Bonus: AI-Based Validations
- **Test 9**: AI-based dream classification validation using OpenAI API
  - Classifies each dream as "Good" or "Bad" using GPT-3.5-turbo
  - Compares AI classifications with actual dream types
  - Reports accuracy metrics

## Project Structure

```
dream-automation/
├── src/
│   └── test/
│       └── java/
│           ├── pages/
│           │   ├── BasePage.java          # Base page object with common methods
│           │   ├── HomePage.java          # Home page with loader and button
│           │   ├── DreamsDiaryPage.java   # Dreams diary table operations
│           │   └── DreamsTotalPage.java   # Dreams total statistics page
│           ├── tests/
│           │   └── DreamPortalTests.java  # Main test class with 9 tests
│           └── utils/
│               ├── DriverFactory.java     # WebDriver management
│               └── AIValidator.java       # AI-based dream classification
├── pom.xml                                 # Maven dependencies
├── testng.xml                              # TestNG suite configuration
└── TEST_SUMMARY.md                         # Test execution summary
```

## Running the Tests

### Prerequisites
- Java 17+
- Maven 3.6+
- Chrome browser installed
- (Optional) OpenAI API key for AI validation tests

### Execute Tests
```bash
mvn clean test
```

### Enable AI Validation (Optional)
Set the environment variable before running tests:

**Windows PowerShell:**
```powershell
$env:OPENAI_API_KEY="your-api-key-here"
mvn clean test
```

**Windows CMD:**
```cmd
set OPENAI_API_KEY=your-api-key-here
mvn clean test
```

**Linux/Mac:**
```bash
export OPENAI_API_KEY=your-api-key-here
mvn clean test
```

## Test Results
- Test reports are generated in `target/surefire-reports/`
- HTML report: `target/surefire-reports/index.html`
- Console output shows detailed test execution with ✓ marks for passed tests

## Key Features

### Page Object Model (POM)
- Clean separation of page elements and test logic
- Reusable page objects for maintainability
- BasePage with common WebDriver operations

### Explicit Waits
- WebDriverWait with 60-second timeout
- Conditional waits for element visibility and clickability
- Handles dynamic content loading

### Comprehensive Assertions
- Validates exact counts (10 dream entries)
- Validates data quality (only "Good" or "Bad" types)
- Validates completeness (all columns filled)
- Validates statistics accuracy
- Validates recurring dream logic

### AI Integration (Bonus)
- OpenAI GPT-3.5-turbo integration
- Automated dream classification
- Accuracy reporting
- Graceful fallback when API key not provided

## Test Data Validation

### Expected Dream Statistics
- Total Dreams: 10
- Good Dreams: 6
- Bad Dreams: 4
- Recurring Dreams: 2
  - "Flying over mountains"
  - "Lost in maze"

## Technologies Used
- **Selenium WebDriver 4.24.0** - Browser automation
- **TestNG 7.10.2** - Test framework
- **WebDriverManager 5.7.0** - Automatic driver management
- **OkHttp 4.12.0** - HTTP client for AI API calls
- **JSON 20240303** - JSON parsing
- **Maven** - Build and dependency management

## Continuous Integration Ready
- Maven Surefire plugin configured
- TestNG XML suite for CI/CD pipelines
- Console and HTML reporting
- Exit codes for build failure detection
