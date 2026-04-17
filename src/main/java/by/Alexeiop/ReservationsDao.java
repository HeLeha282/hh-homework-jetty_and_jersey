package by.Alexeiop;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public class ReservationsDao {
  private static final HashMap<Integer, Reservation> db = new HashMap<>();
  private static Integer nextId = 2;

  public Reservation addReservation(ReservationDto reservationDto) {
    Reservation reservation = new Reservation(
        ++nextId,
        reservationDto.name(),
        reservationDto.startDate(),
        reservationDto.endDate()
        );
    db.put(reservation.id(), reservation);
    return reservation;
  }

  public Reservation getReservation(Integer id) {
    return db.get(id);
  }

  public List<Reservation> getAllReservations() {
    return new ArrayList<>(db.values());
  }

  public ReservationStat getStat() {
    return new ReservationStat(db.size());
  }

  public ReservationsDao() {
    db.put(1, new Reservation(1, "room", LocalDate.of(2025, 12, 31), LocalDate.of(2026, 12, 31)));
    db.put(2, new Reservation(2, "cafe", LocalDate.of(2026, 1, 1), LocalDate.of(2026, 2, 3)));
  }
}
