package org.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.entity.Text;
import org.example.entity.Word;
import org.example.io.TextFileReader;
import org.example.io.TextFileWriter;
import org.example.parser.TextParser;
import org.example.service.VowelRatioWordService;

import java.nio.file.Path;
import java.util.List;

public class Main {

    private static final Logger LOGGER = LogManager.getLogger(Main.class);
    private static final String INPUT_RESOURCE = "input-text.txt";
    private static final Path OUTPUT_PATH = Path.of("output", "words-by-vowel-ratio.txt");

    public static void main(String[] args) {
        try {
            TextFileReader reader = new TextFileReader();
            String raw = args.length > 0
                    ? reader.readFromPath(Path.of(args[0]))
                    : reader.readFromClasspath(INPUT_RESOURCE);

            TextParser parser = new TextParser();
            Text text = parser.parse(raw);
            LOGGER.info("Parsed paragraphs={}, words={}",
                    text.getParagraphs().size(), text.getWords().size());

            VowelRatioWordService service = new VowelRatioWordService();
            List<Word> sorted = service.sortByVowelRatioAscending(text);
            String report = service.formatReport(sorted);

            Path output = args.length > 1 ? Path.of(args[1]) : OUTPUT_PATH;
            new TextFileWriter().write(output, report);

            LOGGER.info("=== Task 7: words by vowel ratio ===");
            for (Word word : sorted) {
                LOGGER.info("{} -> ratio={}", word.asText(),
                        String.format(java.util.Locale.ROOT, "%.4f", word.vowelRatio()));
            }
            LOGGER.info("Result written to {}", output.toAbsolutePath());
        } catch (Exception ex) {
            LOGGER.error("Error", ex);
        }
    }
}
