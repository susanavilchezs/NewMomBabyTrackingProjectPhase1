import java.util.List;
import java.util.Scanner;

public class FeedingApp {

    public static void main(String[] args) {

        FeedingManager manager = new FeedingManager();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {

            System.out.println("\n--- Baby Feeding Tracker ---");
            System.out.println("1. Load Records From File");
            System.out.println("2. Add Record");
            System.out.println("3. View All Records");
            System.out.println("4. Remove Record");
            System.out.println("5. Update Record");
            System.out.println("6. Calculate Average Amount");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");

            String input = scanner.nextLine();

            int choice;

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid menu option.");
                continue;
            }

            switch (choice) {

                case 1:
                    System.out.print("Enter file path: ");
                    String filePath = scanner.nextLine();

                    if (manager.loadFromFile(filePath)) {
                        System.out.println("File loaded successfully.");
                    } else {
                        System.out.println("Invalid file.");
                    }
                    break;

                case 2:
                    System.out.print("Baby Name: ");
                    String babyName = scanner.nextLine();

                    System.out.print("Feeding Type: ");
                    String feedingType = scanner.nextLine();

                    double amount;
                    try {
                        System.out.print("Amount (oz): ");
                        amount = Double.parseDouble(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid amount.");
                        break;
                    }

                    System.out.print("Feeding Time: ");
                    String feedingTime = scanner.nextLine();

                    int duration;
                    try {
                        System.out.print("Duration (minutes): ");
                        duration = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid duration.");
                        break;
                    }

                    System.out.print("Notes: ");
                    String notes = scanner.nextLine();

                    FeedingRecord record = new FeedingRecord(
                            babyName, feedingType, amount,
                            feedingTime, duration, notes
                    );

                    manager.addRecord(record);
                    System.out.println("Record added.");
                    break;

                case 3:
                    List<FeedingRecord> records = manager.getAllRecords();

                    if (records.isEmpty()) {
                        System.out.println("No records found.");
                    } else {
                        for (int i = 0; i < records.size(); i++) {
                            FeedingRecord r = records.get(i);
                            System.out.println(i + ": "
                                    + r.getBabyName() + " | "
                                    + r.getFeedingType() + " | "
                                    + r.getAmountOz() + " oz | "
                                    + r.getFeedingTime() + " | "
                                    + r.getDurationMinutes() + " min | "
                                    + r.getNotes());

                        }
                    }
                    break;

                case 4:
                    System.out.print("Enter index to remove: ");
                    try {
                        int index = Integer.parseInt(scanner.nextLine());
                        if (manager.removeRecord(index)) {
                            System.out.println("Record removed.");
                        } else {
                            System.out.println("Invalid index.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number.");
                    }
                    break;

                case 5:
                    System.out.print("Enter index to update: ");
                    int updateIndex;

                    try {
                        updateIndex = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid index.");
                        break;
                    }

                    System.out.print("New Baby Name: ");
                    String newName = scanner.nextLine();

                    System.out.print("New Feeding Type: ");
                    String newType = scanner.nextLine();

                    double newAmount;
                    try {
                        System.out.print("New Amount (oz): ");
                        newAmount = Double.parseDouble(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid amount.");
                        break;
                    }

                    System.out.print("New Feeding Time: ");
                    String newTime = scanner.nextLine();

                    int newDuration;
                    try {
                        System.out.print("New Duration (minutes): ");
                        newDuration = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid duration.");
                        break;
                    }

                    System.out.print("New Notes: ");
                    String newNotes = scanner.nextLine();

                    FeedingRecord updated = new FeedingRecord(
                            newName, newType, newAmount,
                            newTime, newDuration, newNotes
                    );

                    if (manager.updateRecord(updateIndex, updated)) {
                        System.out.println("Record updated.");
                    } else {
                        System.out.println("Invalid index.");
                    }
                    break;

                case 6:
                    double avg = manager.calculateAverageAmount();
                    System.out.println("Average Amount: " + avg + " oz");
                    break;

                case 7:
                    running = false;
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }

        scanner.close();
    }
}