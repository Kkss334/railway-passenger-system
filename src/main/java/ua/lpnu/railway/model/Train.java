package ua.lpnu.railway.model;

public class Train {
    private Long id;
    private String trainNumber;
    private String trainType;
    private int totalSeats;

    public Train() {}

    public Train(Long id, String trainNumber, String trainType, int totalSeats) {
        this.id = id;
        this.trainNumber = trainNumber;
        this.trainType = trainType;
        this.totalSeats = totalSeats;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTrainNumber() { return trainNumber; }
    public void setTrainNumber(String trainNumber) { this.trainNumber = trainNumber; }
    public String getTrainType() { return trainType; }
    public void setTrainType(String trainType) { this.trainType = trainType; }
    public int getTotalSeats() { return totalSeats; }
    public void setTotalSeats(int totalSeats) { this.totalSeats = totalSeats; }
}
