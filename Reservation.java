import java.time.LocalDateTime;

public class Reservation {
    private int reservationId;
    private Vehicle vehicle;
    private ParkingSpot parkingSpot;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private double totalFee;

    public Reservation(int reservationId, Vehicle vehicle, ParkingSpot parkingSpot, LocalDateTime entryTime) {
        this.reservationId = reservationId;
        this.vehicle = vehicle;
        this.parkingSpot = parkingSpot;
        this.entryTime = entryTime;
        this.exitTime = null;
        this.totalFee = 0.0;
    }

    public int getReservationId() {
        return reservationId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public ParkingSpot getParkingSpot() {
        return parkingSpot;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public void setExitTime(LocalDateTime exitTime) {
        this.exitTime = exitTime;
        calculateTotalFee();
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }

    public double getTotalFee() {
        return totalFee;
    }

    private void calculateTotalFee() {
        if (exitTime != null && entryTime != null) {
            long durationInHours = java.time.Duration.between(entryTime, exitTime).toHours();
            this.totalFee = durationInHours * parkingSpot.getHourlyRate();
        }
    }
}