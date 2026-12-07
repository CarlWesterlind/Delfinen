package domainmodel;

import domainmodel.Enum.Discipline;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class CompetitionResultTest {

    // Vi anvender én samlet test med fem assertions, da vi tester
    // én samlet funktionalitet: at stævneresultatet gemmer
    // og returnerer alle fem oplysninger korrekt.
    // Separate tests ville medføre unødvendig gentagelse af kode.

    @Test
    void competitionResultStoresCorrectValues() {
        String meetName = "Copenhagen Open";
        LocalDate date = LocalDate.of(2026, 11, 25);
        Discipline discipline = Discipline.FREESTYLE;
        int placement = 2;
        int time = 6532;

        CompetitionResult result = new CompetitionResult(
                meetName, date, discipline, placement, time
        );

        assertEquals(meetName, result.getMeetName());
        assertEquals(date, result.getDate());
        assertEquals(discipline, result.getDiscipline());
        assertEquals(placement, result.getPlacement());
        assertEquals(time, result.getTime());
    }


}