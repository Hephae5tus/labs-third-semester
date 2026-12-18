package org.example.parser;

import org.example.entity.Paragraph;
import org.example.entity.PunctuationMark;
import org.example.entity.Sentence;
import org.example.entity.Text;
import org.example.entity.Lexeme;
import org.example.entity.Word;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TextParser {

    private static final Pattern PARAGRAPH_SPLIT = Pattern.compile("\\n\\s*\\n+");
    private static final Pattern SENTENCE_SPLIT = Pattern.compile("(?<=[.!?…])\\s+");
    private static final Pattern LEXEME_TOKEN = Pattern.compile("([\\p{L}\\p{N}'-]+)|([^\\p{L}\\p{N}\\s]+)");

    private final TextNormalizer normalizer = new TextNormalizer();

    public Text parse(String raw) {
        String normalized = normalizer.normalize(raw);
        List<Paragraph> paragraphs = new ArrayList<>();

        String[] paragraphParts = PARAGRAPH_SPLIT.split(normalized);
        for (String paragraphPart : paragraphParts) {
            String trimmed = paragraphPart.trim();
            if (trimmed.isEmpty()) {
                continue;
            }
            paragraphs.add(parseParagraph(trimmed.replace('\n', ' ')));
        }

        if (paragraphs.isEmpty() && !normalized.isBlank()) {
            paragraphs.add(parseParagraph(normalized.replace('\n', ' ')));
        }

        return new Text(paragraphs);
    }

    private Paragraph parseParagraph(String paragraphText) {
        List<Sentence> sentences = new ArrayList<>();
        String collapsed = paragraphText.replaceAll(" +", " ").trim();
        if (collapsed.isEmpty()) {
            return new Paragraph(sentences);
        }

        String[] sentenceParts = SENTENCE_SPLIT.split(collapsed);
        for (String sentencePart : sentenceParts) {
            String trimmed = sentencePart.trim();
            if (!trimmed.isEmpty()) {
                sentences.add(parseSentence(trimmed));
            }
        }
        return new Paragraph(sentences);
    }

    private Sentence parseSentence(String sentenceText) {
        List<Lexeme> lexemes = new ArrayList<>();
        Matcher matcher = LEXEME_TOKEN.matcher(sentenceText);
        while (matcher.find()) {
            if (matcher.group(1) != null) {
                lexemes.add(Word.of(matcher.group(1)));
            } else if (matcher.group(2) != null) {
                lexemes.add(PunctuationMark.of(matcher.group(2)));
            }
        }
        return new Sentence(lexemes);
    }
}
