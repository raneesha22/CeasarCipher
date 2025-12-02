public class Ceasarcipher {
    public static String encrypt(String your_text, int shift) {
        StringBuilder result = new StringBuilder();

        for (char character : your_text.toCharArray()) {  // for the iteration, chararray is also a method
            if (Character.isLetter(character)) {
                char base = Character.isLowerCase(character) ? 'a' : 'A';
                char shifted = (char) ((character - base + shift) % 26 + base);
                result.append(shifted);
            } else {
                result.append(character);  //if it's like a punctuation
            }
        }

        return result.toString();

    }
}

