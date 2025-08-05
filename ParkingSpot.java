public class ParkingSpot {
    private int spotId;
    private boolean isAvailable;
    private double hourlyRate;

    public ParkingSpot(int spotId, double hourlyRate) {
        this.spotId = spotId;
        this.hourlyRate = hourlyRate;
        this.isAvailable = true; 
    }

    public int getSpotId() {
        return spotId;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }

    public double getHourlyRate() {
        return hourlyRate;
  }
}
