package org.example.javastreaming;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Arrays;
import java.util.List;

@SpringBootApplication
public class JavaStreamingApplication {

    public static void main(String[] args) {
        SpringApplication.run(JavaStreamingApplication.class, args);

        // Keep main very small. It only calls focused examples.
        runMapExamples();
        runFlatMapExamples();
    }

    private static void runMapExamples() {
        System.out.println("\n================ MAP EXAMPLES ================");

        List<String> names = List.of("Alice", "Bob", "Charlie");
        System.out.println("Original names: " + names);

        // map changes each item into exactly one new item.
        // Here each name becomes an uppercase version of the same name.
        List<String> uppercaseNames = names.stream()
                .map(String::toUpperCase)
                .toList();
        System.out.println("After map(String::toUpperCase): " + uppercaseNames);

        // map can also change the type.
        // Here each String becomes an Integer representing its length.
        List<Integer> nameLengths = names.stream()
                .map(String::length)
                .toList();
        System.out.println("After map(String::length): " + nameLengths);

        List<String> emailUserNames = List.of("alice01", "bob02", "charlie03");

        // Another map example: add a domain name to every username.
        // One input item still becomes one output item.
        List<String> emailAddresses = emailUserNames.stream()
                .map(userName -> userName + "@example.com")
                .toList();
        System.out.println("User names: " + emailUserNames);
        System.out.println("After map to email addresses: " + emailAddresses);
    }

    private static void runFlatMapExamples() {
        System.out.println("\n============== FLATMAP EXAMPLES ==============");

        List<String> phrases = List.of("Java streams are useful", "FlatMap combines many values");
        System.out.println("Original phrases: " + phrases);

        // map would give us one array per phrase.
        // So the shape would be: List<String[]> or Stream<String[]>
        List<String[]> wordsGroupedByPhrase = phrases.stream()
                .map(phrase -> phrase.toLowerCase().split("\\s+"))
                .toList();
        System.out.println("Using map only gives one array per phrase:");
        wordsGroupedByPhrase.forEach(wordArray -> System.out.println(Arrays.toString(wordArray)));

        // flatMap is different: each phrase becomes many words,
        // and flatMap merges all those smaller streams into one big stream.
        List<String> allWords = phrases.stream()
                .flatMap(phrase -> Arrays.stream(phrase.toLowerCase().split("\\s+")))
                .toList();
        System.out.println("Using flatMap gives one flat list of all words: " + allWords);

        List<List<Integer>> numberGroups = List.of(
                List.of(1, 2, 3),
                List.of(4, 5),
                List.of(6, 7, 8)
        );
        System.out.println("Nested number lists: " + numberGroups);

        // This is a second flatMap example with nested lists.
        // Each inner list becomes a stream, then flatMap joins them together.
        List<Integer> flattenedNumbers = numberGroups.stream()
                .flatMap(List::stream)
                .toList();
        System.out.println("After flatMap(List::stream): " + flattenedNumbers);
    }

}
