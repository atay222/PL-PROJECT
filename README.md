# Text Similarity & Plagiarism Detector

## 1. Project Title

**Text Similarity & Plagiarism Detector**

A Java application designed to analyze two text documents, identify matching words and phrases, calculate text similarity, and detect possible plagiarism.

## 2. Overview

The Text Similarity & Plagiarism Detector is a Java-based application that compares two text files and calculates how similar they are.

The program analyzes words and three-word phrases (3-grams). It uses the Jaccard Similarity algorithm to calculate the percentage of similarity between documents.

The application also identifies matching phrases, displays common keywords, determines the risk level, and generates a report with the results.

## 3. Design and Architecture

The project follows a modular structure. Each method performs a specific task.

### Main Processing Pipeline

1. Read two text files.
2. Convert text to lowercase.
3. Remove unnecessary characters.
4. Split text into individual words.
5. Create sets of unique words.
6. Generate three-word phrases (3-grams).
7. Calculate similarity using the Jaccard Similarity algorithm.
8. Identify matching phrases and common keywords.
9. Determine the risk level.
10. Generate and save the final report.

### Project Structure

```text
Text-Similarity-Plagiarism-Detector/
│
├── PlagiarismChecker.java
├── input/
│   ├── document1.txt
│   └── document2.txt
│
└── output/
    ├── report_output_1.txt
    ├── report_output_2.txt
    ├── report_output_3.txt
    └── report_output_4.txt
```

## 4. Key Features

- Compare two text documents.
- Calculate word similarity.
- Analyze matching three-word phrases.
- Identify common keywords.
- Detect matching phrases.
- Determine plagiarism risk level.
- Generate text reports.
- Run built-in automated tests.
- Handle empty files and different text inputs.

## 5. Algorithms and Data Structures

### 5.1. Jaccard Similarity

The project uses the Jaccard Similarity algorithm to calculate the similarity between two documents.

Formula:

```text
J(A, B) = |A ∩ B| / |A ∪ B| × 100%
```

Where:
- A and B are sets of words or phrases.
- Intersection represents common elements.
- Union represents all unique elements.

### 5.2. N-Gram Algorithm

The application uses 3-grams to identify matching sequences of three consecutive words.

For example:

```text
Text: java is a programming language

3-grams:
java is a
is a programming
a programming language
```

### 5.3. Data Structures

- **ArrayList** — stores tokens and phrases.
- **LinkedHashSet** — stores unique elements while preserving insertion order.
- **HashSet** — performs set operations.
- **HashMap** — counts word frequencies.
- **StringBuilder** — builds the final report.
- **Path** — represents file paths.

### 5.4. Risk Classification

The program determines the risk level based on the similarity percentage.

| Similarity | Risk Level |
|---|---|
| Above 50% | HIGH |
| 20–50% | MODERATE |
| Below 20% | LOW |

## 6. Challenges

During development, several challenges were addressed:

- Reading text files using Java NIO.
- Cleaning and normalizing text.
- Removing duplicate words.
- Implementing the Jaccard Similarity algorithm.
- Generating 3-grams.
- Comparing text documents.
- Handling empty documents.
- Generating readable reports.

## 7. Testing

The project includes built-in automated tests.

Currently implemented test scenarios:

1. Partially similar documents.
2. Identical documents.
3. Completely different documents.
4. Empty documents.

The tests help verify the correctness of the comparison process and the program's ability to handle different inputs.

**Note:** The project currently includes four test scenarios. Six additional scenarios can be added to reach the requirement of ten tests.

## 8. Future Improvements

Possible improvements include:

- Support for multiple languages.
- More advanced text analysis.
- Improved phrase matching.
- A graphical user interface.
- Comparison of more than two documents.
- Exporting reports in PDF format.
- More automated test scenarios.

## 9. Technologies Used

- Java
- Java NIO
- Java Collections Framework
- HashSet
- HashMap
- ArrayList
- StringBuilder
- Jaccard Similarity
- N-Gram Analysis

## 10. Installation and Execution

### Step 1. Clone the Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

### Step 2. Open the Project Folder

```bash
cd Text-Similarity-Plagiarism-Detector
```

### Step 3. Compile the Program

```bash
javac PlagiarismChecker.java
```

### Step 4. Run the Application

```bash
java PlagiarismChecker
```

## 11. Presentation and Video Demonstration

This section contains the presentation slides and video demonstration of the Text Similarity & Plagiarism Detector project.

### 11.1. Presentation Slides

The presentation explains the main idea of the project, its architecture, algorithms, data structures, key features, testing results, and future improvements.

**Canva Presentation:**

[Open Text Similarity & Plagiarism Detector Presentation](https://canva.link/djkpr3x6ko9c0fp)

### 11.2. Video Demonstration

**Video Recording:**

[Watch Project Demonstration](Атай Эркинов приглашает вас на запланированную конференцию: Zoom.

Тема: Атай Эркинов: конференция Zoom
Время: 13 дек. 2026 08:30 AM Asia/Bishkek
        Раз в неделю в Вск, Пнд, Вт, Ср, Чтв, 110 событие(й)
Измененные события:
        13 дек. 2026 08:30 AM (обновлено)
Загрузите и импортируйте следующие файлы iCalendar (.ics) в вашу систему календарного планирования.
Еженедельно: https://us05web.zoom.us/meeting/tZcoduytqTgvEtFbxrBcJGXTZIib7XaAl8kD/ics?icsToken=DG9sx8LuvBsUEdu0SAAALAAAALyMNDyBhOPIboYYY5nP-PkT6V4sL_f0BqG7evr7seZJtyy3FBcAQI8CvJaTziLOeq6SzkR4yvoR4frDRzAwMDAwMg

Присоединиться к конференции Zoom
https://us05web.zoom.us/j/83515573585?pwd=ah69cDUtKHDD6TZlsmO17Ir6EteqPt.1

Ссылка на чат конференции
https://us05web.zoom.us/launch/jc/83515573585

Посмотреть аналитику конференции
https://us05web.zoom.us/launch/edl?muid=883f3d35-8dbb-48cc-b43a-ed5925d87607

Идентификатор конференции: 835 1557 3585
Код доступа: 2pdaqC


)

The video should demonstrate:

- Project introduction and purpose.
- Program architecture and main functions.
- Custom document comparison.
- Automated test execution.
- Explanation of algorithms and data structures.
- Generated reports and final results.

## 12. Limitations

- The application currently focuses on English text.
- It uses lexical similarity rather than semantic analysis.
- Similarity does not automatically prove plagiarism.
- The program compares two documents at a time.
- The current implementation uses basic text-processing techniques.

## 13. Author

**Project:** Text Similarity & Plagiarism Detector

**Programming Language:** Java

**Author:** Atai
