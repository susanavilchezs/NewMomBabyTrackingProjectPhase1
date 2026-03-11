public class FeedingRecord {

    private String babyName;
    private String feedingType;
    private double amountOz;
    private String feedingTime;
    private int durationMinutes;
    private String notes;


    public FeedingRecord(String babyName, String feedingType, double amountOz,
                         String feedingTime, int durationMinutes, String notes) {

        this.babyName = babyName;
        this.feedingType = feedingType;
        this.amountOz = amountOz;
        this.feedingTime = feedingTime;
        this.durationMinutes = durationMinutes;
        this.notes = notes;
    }

    public String getBabyName() {
        return babyName;
    }

    public String getFeedingType() {
        return feedingType;
    }

    public double getAmountOz() {
        return amountOz;
    }

    public String getFeedingTime() {
        return feedingTime;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getNotes() {
        return notes;
    }
}