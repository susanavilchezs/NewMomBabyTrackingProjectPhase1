import java.util.ArrayList;
import java.util.List;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FeedingManager {
    private List<FeedingRecord> records;

    public FeedingManager() {
        records = new ArrayList<>();
    }

    public boolean addRecord(FeedingRecord record) {
        if (record == null) {
            return false;
        }
        return records.add(record);
    }

    public boolean removeRecord(int index) {
        if (index < 0 || index >= records.size()) {
            return false;
        }
        records.remove(index);
        return true;
    }

    public boolean updateRecord(int index, FeedingRecord updatedRecord) {
        if (index < 0 || index >= records.size() || updatedRecord == null) {
            return false;
        }

        records.set(index, updatedRecord);
        return true;
    }

    public List<FeedingRecord> getAllRecords() {
        return new ArrayList<>(records);
    }

    public boolean loadFromFile(String filePath) {

        if (filePath == null || filePath.trim().isEmpty()) {
            return false;
        }

        File file = new File(filePath);

        if (!file.exists()) {
            return false;
        }

        try {
            Scanner fileScanner = new Scanner(file);

            while (fileScanner.hasNextLine()) {

                String line = fileScanner.nextLine();
                String[] parts = line.split(",");

                if (parts.length != 6) {
                    continue;
                }

                try {
                    String babyName = parts[0].trim();
                    String feedingType = parts[1].trim();
                    double amountOz = Double.parseDouble(parts[2].trim());
                    String feedingTime = parts[3].trim();
                    int durationMinutes = Integer.parseInt(parts[4].trim());
                    String notes = parts[5].trim();

                    FeedingRecord record = new FeedingRecord(
                            babyName,
                            feedingType,
                            amountOz,
                            feedingTime,
                            durationMinutes,
                            notes
                    );

                    records.add(record);

                } catch (NumberFormatException e) {
                    // skip invalid numeric line
                    continue;
                }
            }

            fileScanner.close();
            return true;

        } catch (FileNotFoundException e) {
            return false;
        }

    }
    public double calculateAverageAmount() {

        if (records.isEmpty()) {
            return 0.0;
        }

        double total = 0;

        for (FeedingRecord record : records) {
            total += record.getAmountOz();
        }

        return total / records.size();
    }
}
