package by.Alexeiop;


import java.time.LocalDate;

public record Reservation (
    int id,
    String name,
    LocalDate startDate,
    LocalDate endDate
)
{
}
