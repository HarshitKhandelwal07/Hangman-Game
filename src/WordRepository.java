import java.util.ArrayList;
import java.util.Random;

public class WordRepository {

    private ArrayList<String> words;

    public WordRepository() {
        words = new ArrayList<>();

        words.add("computer");
        words.add("programming");
        words.add("java");
        words.add("developer");
        words.add("collection");
        words.add("inheritance");
        words.add("polymorphism");
        words.add("encapsulation");
        words.add("algorithm");
        words.add("interface");
    }

    public String getRandomWord() {
        Random random = new Random();
        return words.get(random.nextInt(words.size()));
    }
}