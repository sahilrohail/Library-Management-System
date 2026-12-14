package Library;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Fine {
    public static final double RATE_PER_15_DAY = 100.0;

    public static long calculateLateDays(LocalDate dueDate, LocalDate returnDate) {
        if (returnDate.isAfter(dueDate)) {
            return ChronoUnit.DAYS.between(dueDate, returnDate);
        }
        return 0;
    }

    public static double calculateFine(LocalDate dueDate, LocalDate returnDate) {
        long lateDays = calculateLateDays(dueDate, returnDate);
        return lateDays * RATE_PER_15_DAY;
    }
}