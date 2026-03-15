package com.hoanglinh.spring_boot_template.dto;

import lombok.Data;
import java.util.List;

@Data
public class DictionaryApiResponse {
    private String word;
    private String phonetic;
    private List<Phonetic> phonetics;
    private List<Meaning> meanings;
    private License license;
    private List<String> sourceUrls;

    @Data
    public static class Phonetic {
        private String text;
        private String audio;
        private String sourceUrl;
        private License license;
    }

    @Data
    public static class Meaning {
        private String partOfSpeech;
        private List<Definition> definitions;
        private List<String> synonyms;
        private List<String> antonyms;
    }

    @Data
    public static class Definition {
        private String definition;
        private String example;
        private List<String> synonyms;
        private List<String> antonyms;
    }

    @Data
    public static class License {
        private String name;
        private String url;
    }
}
