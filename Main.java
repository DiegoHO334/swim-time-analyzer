import java.util.Scanner;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;

public class Main {

    static HashMap<String, Double> standards;

    public static void main(String[] args) {
        standards = DataLoader.loadFromCSV("standards.csv");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = Integer.parseInt(scanner.nextLine());
        String ageGroup = getAgeGroup(age);

        System.out.print("Enter your gender (M/F): ");
        String gender = scanner.nextLine().toUpperCase();

        System.out.print("Enter your course (SCY/LCM): ");
        String course = scanner.nextLine().toUpperCase();

        System.out.print("Enter your event (ex: 100 FR, 200 BK, 400 IM): ");
        String event = normalizeEvent(scanner.nextLine());

        System.out.print("Enter your time (ex: 1:23.45 or 54.32): ");
        double userTime = DataLoader.convertToSeconds(scanner.nextLine());

        System.out.println("\n--- Results for " + event + " (" + gender + ", Age " + age + ", " + course + ") ---");

        // Check motivational cuts
        String[] cutNames = {"B", "BB", "A", "AA", "AAA", "AAAA"};
        String achieved = "None";
        for (int i = cutNames.length - 1; i >= 0; i--) {
            String key = "MOTIVATIONAL_" + ageGroup + "_" + gender + "_" + course + "_" + event + "_" + cutNames[i];
            if (standards.containsKey(key) && userTime <= standards.get(key)) {
                achieved = cutNames[i];
                break;
            }
        }
        System.out.println("Motivational cut: " + achieved);

        // Check qualifying meets
        String[] meets = getMeetsForAge(age);
        List<String> qualified = new ArrayList<>();
        for (String meet : meets) {
            String ag;
            if (meet.equals("SECTIONALS") || meet.equals("GULF SENIOR") || meet.equals("JR NATIONALS") || meet.equals("US OPEN")) {
                ag = "OPEN";
            } else if (meet.equals("FUTURES") || meet.equals("US NATIONALS")) {
                ag = age <= 18 ? "18U" : "19O";
            } else {
                ag = ageGroup;
            }
    String key = meet + "_" + ag + "_" + gender + "_" + course + "_" + event;
    if (standards.containsKey(key) && userTime <= standards.get(key)) {
        qualified.add(meet);
    }
}

        if (qualified.isEmpty()) {
            System.out.println("No meet qualifications achieved.");
        } else {
            System.out.println("Qualifies for: " + String.join(", ", qualified));
        }

        scanner.close();
    }

    static String[] getMeetsForAge(int age) {
    if (age <= 14) {
        return new String[]{"GULF AG", "TAGS", "SECTIONALS", "GULF SENIOR", "FUTURES", "JR NATIONALS", "US NATIONALS", "US OPEN"};
    } else {
        return new String[]{"GULF SENIOR", "SECTIONALS", "FUTURES", "JR NATIONALS", "US NATIONALS", "US OPEN"};
    }
}

    static String getAgeGroup(int age) {
        if (age <= 10) return "10U";
        else if (age <= 12) return "1112";
        else if (age <= 14) return "1314";
        else if (age <= 16) return "1516";
        else return "1718";
    }

    static String normalizeEvent(String input) {
    input = input.toLowerCase().trim();

    // Figure out the stroke
    String stroke = "";
    if (input.contains("fly") || input.contains("butterfly") || input.contains("fl")) stroke = "FL";
    else if (input.contains("back") || input.contains("bk")) stroke = "BK";
    else if (input.contains("breast") || input.contains("br")) stroke = "BR";
    else if (input.contains("individual medley") || input.contains("medley") || input.contains(" im")) stroke = "IM";
    else if (input.contains("free") || input.contains("fr")) stroke = "FR";

    // Figure out the distance
    String distance = "";
    if (input.contains("1650")) distance = "1650";
    else if (input.contains("1000")) distance = "1000";
    else if (input.contains("500")) distance = "500";
    else if (input.contains("400")) distance = "400";
    else if (input.contains("200")) distance = "200";
    else if (input.contains("100")) distance = "100";
    else if (input.contains("50")) distance = "50";

    if (distance.isEmpty() || stroke.isEmpty()) return input.toUpperCase();
    return distance + " " + stroke;
}
}


