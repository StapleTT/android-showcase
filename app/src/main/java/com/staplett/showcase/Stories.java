package com.staplett.showcase;

final class Stories {
    static final String[] TITLES = {"Space Adventure", "The Unusual Picnic", "A Magical School Day"};
    static final String[] PROMPTS = {"Adjective", "Animal", "Place", "Verb (base form)",
            "Plural noun", "Food", "Number", "Emotion"};

    private Stories() { }

    static String build(int story, String[] words) {
        if (story < 0 || story >= TITLES.length || words.length != PROMPTS.length) {
            throw new IllegalArgumentException("Choose a story and supply eight words.");
        }
        for (String word : words) {
            if (word == null || word.trim().isEmpty()) {
                throw new IllegalArgumentException("Every word is required.");
            }
        }
        String adjective = words[0].trim(), animal = words[1].trim(), place = words[2].trim();
        String verb = words[3].trim(), nouns = words[4].trim(), food = words[5].trim();
        String number = words[6].trim(), emotion = words[7].trim();
        switch (story) {
            case 0:
                return "Our " + adjective + " spaceship landed near " + place + ". A " + animal
                        + " greeted us and asked us to " + verb + ". We collected " + number + " "
                        + nouns + " and traded them for " + food + ". Mission Control felt "
                        + emotion + " when we brought our new friend home!";
            case 1:
                return "We planned a " + adjective + " picnic at " + place + ". Suddenly, a "
                        + animal + " arrived carrying " + number + " " + nouns + ". It wanted to "
                        + verb + " before lunch. We shared our " + food + " and felt " + emotion
                        + ". Next time, our unexpected guest is bringing dessert!";
            default:
                return "At our " + adjective + " school in " + place + ", the teacher was a "
                        + animal + ". Our first lesson was how to " + verb + ". We turned "
                        + number + " " + nouns + " into " + food + ". Everyone felt " + emotion
                        + ", especially when the homework started talking!";
        }
    }
}
