import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class PlagiarismChecker{

    public static void main(String[] args) {
        Scanner consoleInput = new Scanner(System.in);
        System.out.println("=== TEXT SIMILARITY & PLAGIARISM DETECTOR ===");
        System.out.println("1. Analyze two custom text files");
        System.out.println("2. Execute all built-in test suites");
        System.out.print("Select an option (1 / 2): ");

        String userChoice = consoleInput.nextLine().trim();

        if (userChoice.equals("1")) {
            System.out.print("Path to primary document (e.g., tests/doc1.txt): ");
            String docPathA = consoleInput.nextLine().trim();
            System.out.print("Path to secondary document (e.g., tests/doc2.txt): ");
            String docPathB = consoleInput.nextLine().trim();
            System.out.print("Path to destination report (e.g., output/analysis_report.txt): ");
            String reportPath = consoleInput.nextLine().trim();

            executeComparisonPipeline(docPathA, docPathB, reportPath);
        } else if (userChoice.equals("2")) {
            executeAutomatedTests();
        } else {
            System.out.println("Invalid selection. Terminating program.");
        }
        consoleInput.close();
    }

    // 1. Основной управляющий пайплайн
    public static void executeComparisonPipeline(String sourceA, String sourceB, String destination) {
        try {
            String contentA = readSourceFile(sourceA);
            String contentB = readSourceFile(sourceB);

            String processedA = sanitizeText(contentA);
            String processedB = sanitizeText(contentB);

            List<String> tokensListA = extractTokens(processedA);
            List<String> tokensListB = extractTokens(processedB);

            Set<String> uniqueSetA = convertToUniqueSet(tokensListA);
            Set<String> uniqueSetB = convertToUniqueSet(tokensListB);

            int windowSize = 3;
            List<String> ngramsA = buildNGramSequence(tokensListA, windowSize);
            List<String> ngramsB = buildNGramSequence(tokensListB, windowSize);

            Set<String> ngramsSetA = convertToUniqueSet(ngramsA);
            Set<String> ngramsSetB = convertToUniqueSet(ngramsB);

            int wordIntersectionSize = computeIntersectionCount(uniqueSetA, uniqueSetB);
            int wordUnionSize = computeUnionCount(uniqueSetA, uniqueSetB);
            double wordJaccard = evaluateJaccardMetric(wordIntersectionSize, wordUnionSize);

            int ngramIntersectionSize = computeIntersectionCount(ngramsSetA, ngramsSetB);
            int ngramUnionSize = computeUnionCount(ngramsSetA, ngramsSetB);
            double ngramJaccard = evaluateJaccardMetric(ngramIntersectionSize, ngramUnionSize);

            String riskVerdict = computeRiskLevel(wordJaccard, ngramJaccard, tokensListA.size(), tokensListB.size(), windowSize);

            List<String> matchingPhrases = locateMatchingPhrases(ngramsA, ngramsSetB);
            List<String> dominantKeywords = findTopCommonKeywords(tokensListA, tokensListB, 5);

            String nameA = fetchFileName(sourceA);
            String nameB = fetchFileName(sourceB);

            String finalReport = generateReportContent(
                    nameA, tokensListA.size(),
                    nameB, tokensListB.size(),
                    wordJaccard, wordIntersectionSize, wordUnionSize,
                    ngramJaccard, ngramIntersectionSize, ngramUnionSize,
                    riskVerdict, matchingPhrases, dominantKeywords
            );

            System.out.println("\n" + finalReport);
            writeDestinationFile(destination, finalReport);
            System.out.println("Analysis report successfully saved at: " + destination);

        } catch (IOException ex) {
            System.err.println("I/O Exception encountered: " + ex.getMessage());
        }
    }

    // 2. Чтение файла
    public static String readSourceFile(String filePath) throws IOException {
        Path targetPath = Paths.get(filePath);
        if (!Files.exists(targetPath)) {
            throw new FileNotFoundException("Target file is missing: " + filePath);
        }
        byte[] rawBytes = Files.readAllBytes(targetPath);
        return new String(rawBytes, StandardCharsets.UTF_8);
    }

    // 3. Запись файла
    public static void writeDestinationFile(String filePath, String fileContent) throws IOException {
        Path targetPath = Paths.get(filePath);
        if (targetPath.getParent() != null) {
            Files.createDirectories(targetPath.getParent());
        }
        Files.write(targetPath, fileContent.getBytes(StandardCharsets.UTF_8));
    }

    // 4. Получение имени файла
    public static String fetchFileName(String filePath) {
        return Paths.get(filePath).getFileName().toString();
    }

    // 5. Очистка текста
    public static String sanitizeText(String rawText) {
        if (rawText == null || rawText.trim().isEmpty()) {
            return "";
        }
        String lowercaseText = rawText.toLowerCase();
        String alphaNumericOnly = lowercaseText.replaceAll("[^a-z0-9\\s]", " ");
        return alphaNumericOnly.trim().replaceAll("\\s+", " ");
    }

    // 6. Токенизация
    public static List<String> extractTokens(String sanitizedInput) {
        List<String> resultTokens = new ArrayList<>();
        if (sanitizedInput == null || sanitizedInput.isEmpty()) {
            return resultTokens;
        }
        String[] splitWords = sanitizedInput.split(" ");
        for (String word : splitWords) {
            if (!word.isEmpty()) {
                resultTokens.add(word);
            }
        }
        return resultTokens;
    }

    // 7. Генерация N-грамм (3-грамм)
    public static List<String> buildNGramSequence(List<String> tokenCollection, int n) {
        List<String> generatedNGrams = new ArrayList<>();
        if (tokenCollection == null || tokenCollection.size() < n || n <= 0) {
            return generatedNGrams;
        }
        for (int idx = 0; idx <= tokenCollection.size() - n; idx++) {
            StringBuilder stringBuilder = new StringBuilder();
            for (int offset = 0; offset < n; offset++) {
                stringBuilder.append(tokenCollection.get(idx + offset));
                if (offset < n - 1) {
                    stringBuilder.append(" ");
                }
            }
            generatedNGrams.add(stringBuilder.toString());
        }
        return generatedNGrams;
    }

    // 8. Уникальные элементы
    public static Set<String> convertToUniqueSet(List<String> inputList) {
        return new LinkedHashSet<>(inputList);
    }

    // 9. Пересечение множеств
    public static int computeIntersectionCount(Set<String> setOne, Set<String> setTwo) {
        if (setOne.isEmpty() || setTwo.isEmpty()) {
            return 0;
        }
        int sharedCount = 0;
        for (String element : setOne) {
            if (setTwo.contains(element)) {
                sharedCount++;
            }
        }
        return sharedCount;
    }

    // 10. Объединение множеств
    public static int computeUnionCount(Set<String> setOne, Set<String> setTwo) {
        Set<String> unionSet = new HashSet<>(setOne);
        unionSet.addAll(setTwo);
        return unionSet.size();
    }

    // 11. Коэффициент Жаккара
    public static double evaluateJaccardMetric(int intersection, int union) {
        if (union == 0) {
            return 0.0;
        }
        return ((double) intersection / union) * 100.0;
    }

    // 12. Вердикт риска
    public static String computeRiskLevel(double wordPercentage, double ngramPercentage, int sizeA, int sizeB, int n) {
        double evaluationMetric = (sizeA < n || sizeB < n) ? wordPercentage : ngramPercentage;

        if (evaluationMetric > 50.0) {
            return "HIGH SIMILARITY";
        } else if (evaluationMetric >= 20.0) {
            return "MODERATE SIMILARITY";
        } else {
            return "LOW SIMILARITY";
        }
    }

    // 13. Поиск совпадающих фраз
    public static List<String> locateMatchingPhrases(List<String> ngramsListA, Set<String> ngramsSetB) {
        List<String> matchingList = new ArrayList<>();
        Set<String> trackingSet = new HashSet<>();
        for (String phrase : ngramsListA) {
            if (ngramsSetB.contains(phrase) && !trackingSet.contains(phrase)) {
                matchingList.add(phrase);
                trackingSet.add(phrase);
            }
        }
        return matchingList;
    }

    // 14. Частота слов
    public static Map<String, Integer> calculateFrequencies(List<String> tokens) {
        Map<String, Integer> frequencyMap = new HashMap<>();
        for (String token : tokens) {
            frequencyMap.put(token, frequencyMap.getOrDefault(token, 0) + 1);
        }
        return frequencyMap;
    }

    // 15. Топ общих ключевых слов
    public static List<String> findTopCommonKeywords(List<String> tokensA, List<String> tokensB, int limitCount) {
        Map<String, Integer> mapA = calculateFrequencies(tokensA);
        Map<String, Integer> mapB = calculateFrequencies(tokensB);

        List<String> intersectionWords = new ArrayList<>();
        for (String term : mapA.keySet()) {
            if (mapB.containsKey(term)) {
                intersectionWords.add(term);
            }
        }

        intersectionWords.sort((termX, termY) -> {
            int cumulativeX = mapA.get(termX) + mapB.get(termX);
            int cumulativeY = mapA.get(termY) + mapB.get(termY);
            return Integer.compare(cumulativeY, cumulativeX);
        });

        List<String> topKeywordsOutput = new ArrayList<>();
        int bounds = Math.min(limitCount, intersectionWords.size());
        for (int idx = 0; idx < bounds; idx++) {
            String activeTerm = intersectionWords.get(idx);
            topKeywordsOutput.add(String.format("- %s (A: %d, B: %d)", activeTerm, mapA.get(activeTerm), mapB.get(activeTerm)));
        }
        return topKeywordsOutput;
    }

    // 16. Генерация текста отчета
    public static String generateReportContent(
            String docNameA, int tokenCountA,
            String docNameB, int tokenCountB,
            double jaccardWords, int interWords, int unionWords,
            double jaccardNgrams, int interNgrams, int unionNgrams,
            String verdictText, List<String> matchedPhrasesList, List<String> keywordsList) {

        StringBuilder builder = new StringBuilder();
        builder.append("=== PLAGIARISM & SIMILARITY REPORT ===\n");
        builder.append(String.format("Document A: %s (%d words)\n", docNameA, tokenCountA));
        builder.append(String.format("Document B: %s (%d words)\n\n", docNameB, tokenCountB));

        builder.append("--- SIMILARITY METRICS ---\n");
        builder.append(String.format(Locale.US, "Unique Word Similarity (Jaccard):   %.2f%% (%d / %d unique words)\n",
                jaccardWords, interWords, unionWords));
        builder.append(String.format(Locale.US, "3-Gram Phrase Similarity (Jaccard): %.2f%% (%d / %d phrases)\n",
                jaccardNgrams, interNgrams, unionNgrams));
        builder.append(String.format("Overall Risk Verdict:               %s\n\n", verdictText));

        builder.append("--- MATCHED PHRASES (3-GRAMS) ---\n");
        if (matchedPhrasesList.isEmpty()) {
            builder.append("None\n");
        } else {
            for (int i = 0; i < matchedPhrasesList.size(); i++) {
                builder.append(String.format("%d. \"%s\"\n", i + 1, matchedPhrasesList.get(i)));
            }
        }
        builder.append("\n");

        builder.append("--- SHARED KEYWORDS (TOP FREQUENCY) ---\n");
        if (keywordsList.isEmpty()) {
            builder.append("None\n");
        } else {
            for (String keywordItem : keywordsList) {
                builder.append(keywordItem).append("\n");
            }
        }

        return builder.toString();
    }

    // Автоматические тесты
    public static void executeAutomatedTests() {
        try {
            Files.createDirectories(Paths.get("tests"));
            Files.createDirectories(Paths.get("output"));

            Files.write(Paths.get("tests/doc1.txt"), "Modern computer systems use different data structures to organize information. Hash maps help programmers find stored data quickly.".getBytes(StandardCharsets.UTF_8));
            Files.write(Paths.get("tests/doc2.txt"), "Computer technology has changed the way people store and manage information. Programmers often use efficient methods to search for data.".getBytes(StandardCharsets.UTF_8));

            Files.write(Paths.get("tests/doc3.txt"), "Artificial intelligence is becoming an important part of modern technology. It helps people solve problems and process information faster.".getBytes(StandardCharsets.UTF_8));
            Files.write(Paths.get("tests/doc4.txt"), "Artificial intelligence is becoming an important part of modern technology. It helps people solve problems and process information faster.".getBytes(StandardCharsets.UTF_8));

            Files.write(Paths.get("tests/doc5.txt"), "The mountains were covered with fresh snow. Several birds were flying above the quiet forest.".getBytes(StandardCharsets.UTF_8));
            Files.write(Paths.get("tests/doc6.txt"), "Professional football players train every day to improve their skills. The team won an important championship last weekend.".getBytes(StandardCharsets.UTF_8));

            Files.write(Paths.get("tests/doc7.txt"), "".getBytes(StandardCharsets.UTF_8));
            Files.write(Paths.get("tests/doc8.txt"), "".getBytes(StandardCharsets.UTF_8));

            executeComparisonPipeline("tests/doc1.txt", "tests/doc2.txt", "output/report_output_1.txt");
            executeComparisonPipeline("tests/doc3.txt", "tests/doc4.txt", "output/report_output_2.txt");
            executeComparisonPipeline("tests/doc5.txt", "tests/doc6.txt", "output/report_output_3.txt");
            executeComparisonPipeline("tests/doc7.txt", "tests/doc8.txt", "output/report_output_4.txt");

            System.out.println("\nAll test scenarios successfully executed and stored in the 'output/' folder.");
        } catch (IOException exception) {
            System.err.println("Execution failure during automated tests: " + exception.getMessage());
        }
    }
}