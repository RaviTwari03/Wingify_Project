# Dream Portal Test Automation

Comprehensive functional test automation for the Dream Journaling website using Selenium WebDriver and TestNG.

## 🎯 Project Overview

This project automates the testing of [myDreams Portal](https://arjitnigam.github.io/myDreams/) covering:
- Home page loading animations
- Dreams Diary validation (10 entries)
- Dreams Total statistics verification
- Recurring dreams identification
- **Bonus:** AI-powered dream classification using OpenAI API

## 📋 Test Coverage

### Part 1: Core UI Functional Tests

#### ✅ index.html — Dream Portal Home
- Verify loading animation appears and disappears after ~3 seconds
- Verify main content and "My Dreams" button become visible after loading
- Verify clicking "My Dreams" opens dreams-diary.html and dreams-total.html in new tabs

#### ✅ dreams-diary.html — Dream Log Table
- Validate exactly 10 dream entries exist
- Verify dream types are only "Good" or "Bad"
- Verify each row has all three columns filled: Dream Name, Days Ago, Dream Type
- Identify recurring dreams ("Flying over mountains" and "Lost in maze")

#### ✅ dreams-total.html — Summary Page
- Verify Good Dreams: 6
- Verify Bad Dreams: 4
- Verify Total Dreams: 10
- Verify Recurring Dreams: 2

### Part 2: AI-Based Validation (Bonus) 🤖

- Leverages OpenAI API to classify dream names as "Good" or "Bad"
- Compares AI classification with actual table data
- Validates classification accuracy (expects ≥60% due to subjective nature)

## 🚀 Setup & Installation

### Prerequisites
- Java 17 or higher
- Maven 3.6+
- Chrome browser (latest version recommended)
- OpenAI API Key (optional, for AI validation)

### Installation Steps

1. **Clone or navigate to the project directory:**
   ```bash
   cd dream-automation
   ```

2. **Install dependencies:**
   ```bash
   mvn clean install
   ```

3. **(Optional) Set OpenAI API Key for AI validation:**
   
   **Windows (PowerShell):**
   ```powershell
   $env:OPENAI_API_KEY="your-api-key-here"
   ```
   
   **Windows (Command Prompt):**
   ```cmd
   set OPENAI_API_KEY=your-api-key-here
   ```
   
   **Linux/Mac:**
   ```bash
   export OPENAI_API_KEY="your-api-key-here"
   ```

## 🧪 Running Tests

### Run all tests:
```bash
mvn test
```

**Note:** All tests run in a single browser session for optimal performance. Chrome will open once, execute all tests, and close automatically when complete.

### Run specific test:
```bash
mvn test -Dtest=DreamPortalTests#testDreamsDiaryCount
```

### Run tests without AI validation:
Simply don't set the `OPENAI_API_KEY` environment variable. The AI test will be skipped automatically.

### Expected Test Duration:
- **All tests (without AI):** ~10-15 seconds
- **With AI validation:** ~20-30 seconds (depends on API response time)

## 📊 Test Reports

After running tests, view the detailed report at:
```
target/surefire-reports/index.html
```

## 🏗️ Project Structure

```
dream-automation/
├── src/
│   └── test/
│       └── java/
│           ├── pages/
│           │   ├── BasePage.java           # Base page with common methods
│           │   ├── HomePage.java           # Home page object model
│           │   ├── DreamsDiaryPage.java    # Dreams diary page object model
│           │   └── DreamsTotalPage.java    # Dreams total page object model
│           ├── tests/
│           │   └── DreamPortalTests.java   # Main test suite
│           └── utils/
│               ├── DriverFactory.java      # WebDriver management
│               └── AIValidator.java        # OpenAI API integration
├── pom.xml                                  # Maven dependencies
├── testng.xml                               # TestNG configuration
└── README.md                                # This file
```

## 🧩 Test Cases

| Priority | Test Name | Description |
|----------|-----------|-------------|
| 1 | testLoadingAnimation | Verifies loader appears and disappears |
| 2 | testMyDreamsButtonVisibility | Verifies button is visible after loading |
| 3 | testMyDreamsOpensNewTabs | Verifies new tabs/windows open |
| 4 | testDreamsDiaryCount | Verifies exactly 10 dream entries |
| 5 | testDreamTypesValidation | Verifies types are only Good/Bad |
| 6 | testAllColumnsFilledInDiary | Verifies all columns have data |
| 7 | testDreamsTotalStatistics | Verifies statistics (6 Good, 4 Bad, 10 Total, 2 Recurring) |
| 8 | testRecurringDreamsIdentification | Verifies "Flying over mountains" and "Lost in maze" are recurring |
| 9 | testAIBasedDreamClassification | AI-powered dream classification validation (Bonus) |

## 🔧 Technologies Used

- **Selenium WebDriver 4.24.0** - Browser automation
- **TestNG 7.10.2** - Testing framework
- **WebDriverManager 5.7.0** - Automatic driver management
- **OkHttp 4.12.0** - HTTP client for API calls
- **JSON 20240303** - JSON parsing
- **OpenAI API** - AI-based dream classification

## 📝 Notes

- Tests use Chrome browser by default (can be modified in `DriverFactory.java`)
- **Optimized Performance:** All tests run in a single browser session to avoid repeated browser launches
- Tests directly navigate to pages for reliability and speed
- AI validation requires OpenAI API key and will be skipped if not configured
- AI classification accuracy threshold is set to 60% due to subjective nature of dreams

## 🎯 Test Results

When you run the tests, you'll see output like this:

```
========================================
Starting Dream Portal Test Suite
========================================

✓ Home page loaded successfully
✓ Dreams Diary has exactly 10 entries
✓ All dream types are valid (Good or Bad)
✓ All rows have three columns filled
✓ Dreams Total statistics verified:
  Good Dreams: 6
  Bad Dreams: 4
  Total Dreams: 10
  Recurring Dreams: 2
✓ Recurring dreams correctly identified:
  - Flying over mountains
  - Lost in maze
⚠ Skipping AI validation: OPENAI_API_KEY not set

========================================
Test Suite Completed Successfully!
========================================

Tests run: 7, Failures: 0, Errors: 0, Skipped: 0
```

## 🎉 Bonus Features Implemented

✅ **AI-Based Dream Classification**
- Integrates OpenAI GPT-3.5-turbo for dream classification
- Compares AI predictions with actual data
- Calculates and reports accuracy metrics
- Gracefully skips if API key not configured

## 🤝 Contributing

Feel free to enhance the test suite by:
- Adding more edge case scenarios
- Implementing parallel test execution
- Adding more AI model options (local models, etc.)
- Extending page object models

## 📧 Support

For questions or issues, please check the test reports in `target/surefire-reports/`.

---

**Happy Testing! 🧪✨**
