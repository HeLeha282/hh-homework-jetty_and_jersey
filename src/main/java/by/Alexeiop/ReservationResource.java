package by.Alexeiop;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/reservations")
@Produces(MediaType.APPLICATION_JSON)
public class ReservationResource {
  private static final ReservationsDao reservationsDao = new ReservationsDao();

  @GET
  public List<Reservation> getReservations () {
    return reservationsDao.getAllReservations();
  }

  @Path("/stat")
  @GET
  public ReservationStat getReservationsStat () {
    return reservationsDao.getStat();
  }

  @Path("/{id}")
  @GET
  public Response getReservation (@PathParam("id") Integer id) {
    if (id == null || id <= 0) {
      return Response.status(Response.Status.BAD_REQUEST)
          .entity("Invalid ID: must be a positive integer")
          .build();
    }

    Reservation reservation = reservationsDao.getReservation(id);
    if(reservation == null) {
      return Response.status(Response.Status.NOT_FOUND)
          .entity("Reservation not found: ")
          .build();
    }
    return Response.ok(reservation).build();
  }

  private boolean isCorrectDateReservation(ReservationDto reservationDto) {
    if (reservationDto.startDate().isAfter(reservationDto.endDate())) {
      return false;
    }
    return true;
  }

  @POST
  @Consumes({MediaType.APPLICATION_JSON})
  public Response AddReservation(ReservationDto reservationDto){
    if (reservationDto == null) {
      return Response.status(Response.Status.BAD_REQUEST)
          .entity("Request body is required")
          .build();
    }

    if (!isCorrectDateReservation(reservationDto)) {
      return Response.status(Response.Status.BAD_REQUEST)
          .entity("Uncorrected date reservation")
          .build();
    }

    Reservation created = reservationsDao.addReservation(reservationDto);
    return Response.status(Response.Status.CREATED)
        .entity(created)
        .build();
  }
}
