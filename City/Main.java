package City;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<String> cities = List.of(
                "Киев", "Львов", "Одесса", "Харьков", "Киев",
                "Днепр", "Запорожье", "Львов", "Киев", "Винница",
                "Полтава", "Херсон", "Николаев", "Киев", "Львов"
        );

        System.out.println("=== Работа со списком городов ===\n");

        System.out.println("1. Все города в списке:");
        cities.stream()
                .forEach(city -> System.out.print(city + " "));
        System.out.println("\n");

        System.out.println("2. Города длиной больше 6 символов:");
        cities.stream()
                .filter(city -> city.length() > 6)
                .distinct() // убираем дубликаты для читаемости
                .forEach(city -> System.out.println("   - " + city));
        System.out.println();

        System.out.print("3. Введите название города для подсчёта: ");
        String targetCity = scanner.nextLine();

        long cityCount = cities.stream()
                .filter(city -> city.equalsIgnoreCase(targetCity))
                .count();

        System.out.println("   Город '" + targetCity + "' встречается: " + cityCount + " раз(а)\n");

        // 4. Подсчитать все города на указанную букву
        System.out.print("4. Введите букву для поиска городов: ");
        String input = scanner.nextLine();

        char targetLetter = input.length() > 0 ? input.charAt(0) : ' ';
        String targetLetterStr = String.valueOf(targetLetter);

        long startsWithCount = cities.stream()
                .filter(city -> city.toLowerCase()
                        .startsWith(targetLetterStr.toLowerCase()))
                .count();

        System.out.println("   Количество городов на букву '" + targetLetter + "': " + startsWithCount);

        System.out.println("   Найденные города:");
        cities.stream()
                .filter(city -> city.toLowerCase()
                        .startsWith(targetLetterStr.toLowerCase()))
                .distinct()
                .forEach(city -> System.out.println("   - " + city));

        scanner.close();
    }
}
