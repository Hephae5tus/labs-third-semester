package org.example.service;

import org.example.entity.Text;
import org.example.entity.Word;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/**
 * Lab 9, task 7: sort words by ascending vowel ratio (vowels / letters).
 */
public class VowelRatioWordService {

    public List<Word> sortByVowelRatioAscending(Text text) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }
        List<Word> words = new ArrayList<>(text.getWords());
        words.sort(Comparator
                .comparingDouble(Word::vowelRatio)
                .thenComparing(word -> word.asText().toLowerCase(Locale.ROOT)));
        return words;
    }

    public String formatReport(List<Word> sortedWords) {
        StringBuilder builder = new StringBuilder();
        builder.append("Words sorted by ascending vowel ratio (vowels/letters)")
                .append(System.lineSeparator());
        for (Word word : sortedWords) {
            builder.append(String.format(Locale.ROOT, "%s\tletters=%d\tvowels=%d\tratio=%.4f",
                            word.asText(), word.letterCount(), word.vowelCount(), word.vowelRatio()))
                    .append(System.lineSeparator());
        }
        return builder.toString();
    }
}
