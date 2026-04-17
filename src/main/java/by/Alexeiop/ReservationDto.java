package by.Alexeiop;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record ReservationDto (
    String name,
    LocalDate startDate,
    LocalDate endDate
)
{
}
