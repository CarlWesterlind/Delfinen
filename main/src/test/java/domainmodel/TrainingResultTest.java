package domainmodel;

import domainmodel.Enum.Discipline;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class TrainingResultTest {

    // Vi anvender én samlet test med tre assertions, da vi tester
    // én samlet funktionalitet: at objektet gemmer og returnerer
    // disciplin, tid og dato korrekt.
    // Tre separate tests ville medføre unødvendig gentagelse af kode.
    @Test
    void trainingResultStoresCorrectValues() {
        Discipline discipline = Discipline.FREESTYLE;
        int time = 6532;
        LocalDate date = LocalDate.of(2026, 11, 25);

        TrainingResult result = new TrainingResult(discipline, time, date);

        assertEquals(discipline, result.getDiscipline());
        assertEquals(time, result.getTime());
        assertEquals(date, result.getDate());
    }


}