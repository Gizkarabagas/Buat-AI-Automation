# Playwright Java Automation

Automation test framework untuk aplikasi **buat.ai** yang ditulis menggunakan Java dengan Playwright, Cucumber BDD, dan TestNG.

## Table of Contents

- [Tech Stack](#tech-stack)
- [Prerequisites](#prerequisites)
- [Installation](#installation)
- [Running Tests](#running-tests)
- [Directory Structure](#directory-structure)

## Tech Stack

| Library | Version |
|---|---|
| Java | 11 |
| Apache Maven | 3.6.3+ |
| Playwright | 1.39.0 |
| TestNG | 7.8.0 |
| Cucumber | 7.11.1 |
| Cluecumber (Report) | 3.2.2 |
| Lombok | 1.18.30 |
| Jackson Databind | 2.16.1 |
| Gson | 2.8.9 |

## Prerequisites

Pastikan hal berikut sudah terinstall sebelum menjalankan test:

- [Java Development Kit (JDK) 11+](https://www.oracle.com/java/technologies/javase-downloads.html)
- [Apache Maven 3.6.3+](https://maven.apache.org/download.cgi)
- IDE: [IntelliJ IDEA](https://www.jetbrains.com/idea/) (recommended)

## Installation

1. **Clone the repository:**

   ```bash
   git clone https://github.com/Gizkarabagas/Buat-AI-Automation
   cd Buat-AI-Automation
   ```

2. **Install dependencies:**

   ```bash
   mvn clean install -DskipTests
   ```

## Running Tests

Test dijalankan menggunakan Maven Surefire dengan file TestNG XML sebagai suite runner.

### Available Test Suites

| TestNG File | Runner | Tag | Deskripsi |
|---|---|---|---|
| `testng.xml` | `EssentialTestRunner` | `@essentialTest` | Default / smoke test |
| `testng-essential.xml` | `EssentialTestRunner` | `@essentialTest` | Essential test suite |
| `testng-buatai2.xml` | `BuatAiTestRunner2` | `@Gizkara` | BuatAi squad test 2 |
| `testng-buatai3.xml` | `BuatAiTestRunner3` | `@gizkara` | BuatAi squad test 3 |

### Run Commands

**Run essential test:**
```bash
mvn clean verify -Dtestng="testng-essential.xml"
```

**Run BuatAi test suite 2:**
```bash
mvn clean verify -Dtestng="testng-buatai2.xml"
```

**Run BuatAi test suite 3:**
```bash
mvn clean verify -Dtestng="testng-buatai3.xml"
```

**Run dengan environment tertentu (default: stag):**
```bash
mvn clean verify -Dtestng="testng-essential.xml" -DEnv=stag
```

### Test Report

Setelah test selesai, laporan HTML tersedia di:
```
target/result/<suite-name>/cucumber-report.html
```

Contoh:
- `target/result/essential-test/cucumber-report.html`
- `target/result/BuatAi2/cucumber-report.html`
- `target/result/BuatAi3/cucumber-report.html`

## Directory Structure

```
TestBagasGizkara/
├── pom.xml
├── testng.xml
├── testng-essential.xml
├── testng-buatai2.xml
├── testng-buatai3.xml
└── src/
    ├── main/
    │   ├── java/
    │   │   ├── codegen/                    # Playwright codegen helper
    │   │   ├── config/
    │   │   │   ├── global/                 # Global config & flow control
    │   │   │   └── playwright/
    │   │   │       ├── browser/            # Browser initialization & options
    │   │   │       └── context/            # Browser context management
    │   │   ├── data/
    │   │   │   └── automation/             # Test data
    │   │   ├── pageobject/
    │   │   │   ├── acountsetting/          # Account Setting page
    │   │   │   ├── addressSetting/         # Address Setting page
    │   │   │   ├── agentai/                # Agent AI page
    │   │   │   ├── anggotaTim/             # Anggota Tim page
    │   │   │   ├── common/                 # Shared/common page elements
    │   │   │   ├── homepage/               # Homepage
    │   │   │   └── login/                  # Login page
    │   │   └── utilities/                  # Helper utilities
    │   └── resources/
    │       ├── automation.properties       # App URL & environment config
    │       └── global-config.properties
    └── test/
        ├── java/
        │   ├── runners/
        │   │   ├── BaseTestRunner.java
        │   │   ├── EssentialTestRunner.java
        │   │   ├── BuatAiTestRunner2.java
        │   │   └── BuatAiTestRunner3.java
        │   └── steps/
        │       ├── AccountSetting/
        │       ├── AddressSetting/
        │       ├── AgentAi/
        │       ├── AnggotaTim/
        │       ├── hompage/
        │       ├── login/
        │       └── Hooks.java
        └── resources/
            ├── cluecumber-style/           # Custom report template
            └── features/
                ├── Account Setting/
                ├── Address Setting/
                ├── AgentAi/
                ├── Anggota Tim/
                └── login/
```
