package general;

import java.security.SecureRandom;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.ThreadLocalRandom;

public class CredentialGenerator {

    private static final String LETTERS = "abcdefghijklmnopqrstuvwxyz";
    private static final String NUMBERS = "0123456789";
    private static final String ALL_CHARACTERS = LETTERS + NUMBERS;
    private static final int DEFAULT = 16;
    private static final int MINIMUM = 8;

    // Метод для генерации случайной строки стандартной длины
    public static String getRandomString() {
        StringBuilder sb = new StringBuilder();
        SecureRandom random = new SecureRandom();
        String characterSet = ALL_CHARACTERS;

        for (int i = 0; i < DEFAULT; i++) {
            sb.append(characterSet.charAt(random.nextInt(characterSet.length())));
        }

        return sb.toString();
    }

    // Метод для генерации случайной строки минимальной длины
    public static String getRandomShortString() {
        //StringBuilder sb = new StringBuilder();
        //SecureRandom random = new SecureRandom();
        String characterSet = ALL_CHARACTERS;

        for (int i = 0; i < MINIMUM; i++) {
            sb.append(characterSet.charAt(random.nextInt(characterSet.length())));
        }

        return sb.toString();
    }

    // Метод для генерации случайной даты
    public static String getRandomDate() {
        return LocalDate.now().plusDays(ThreadLocalRandom.current().nextInt(DEFAULT)).format(DateTimeFormatter.ISO_DATE);
    }
}
