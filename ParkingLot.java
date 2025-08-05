import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ParkingLot {
    private List<ParkingSpot> parkingSpots;
    private List<Reservation> reservations;
    private int reservationCounter;

    public ParkingLot(int totalSpots, double hourlyRate) {
        this.parkingSpots = new ArrayList<>();
        this.reservations = new ArrayList<>();
        this.reservationCounter = 1;

        for (int i = 1; i <= totalSpots; i++) {
            parkingSpots.add(new ParkingSpot(i, hourlyRate));
        }
    }

    public List<ParkingSpot> getAvailableSpots() {
        List<ParkingSpot> availableSpots = new ArrayList<>();
        for (ParkingSpot spot : parkingSpots) {
            if (spot.isAvailable()) {
                availableSpots.add(spot);
            }
        }
        return availableSpots;
    }

    public Reservation bookSpot(Vehicle vehicle) {
        for (ParkingSpot spot : parkingSpots) {
            if (spot.isAvailable()) {
                spot.setAvailable(false);
                Reservation reservation = new Reservation(reservationCounter++, vehicle, spot, LocalDateTime.now());
                reservations.add(reservation);
                return reservation;
            }
        }
        return null; // No available spots
    }

    public void releaseSpot(int reservationId) {
        for (Reservation reservation : reservations) {
            if (reservation.getReservationId() == reservationId && reservation.getExitTime() == null) {
                reservation.setExitTime(LocalDateTime.now());
                reservation.getParkingSpot().setAvailable(true);
                break;
            }
        }
    }

    public List<Reservation> getReservations() {
        return reservations;
    }
}