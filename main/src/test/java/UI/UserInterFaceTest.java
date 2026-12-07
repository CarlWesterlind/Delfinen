package UI;

import datasource.FileHandler;
import domainmodel.Cashier;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.api.Test;
import domainmodel.CEO;
import java.nio.file.Path;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static org.junit.jupiter.api.Assertions.*;

public class UserInterFaceTest {

    @TempDir
    Path tempDir;

    @Test
    void juniorSwimmerIsDisplayedWithDisciplines() {
        // Arrange
        String birthDate = LocalDate.now().minusYears(15)
                .format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));

        String input = String.join("\n",
                "1",
                "3",
                "Anna",
                birthDate,
                "1",
                "2",
                "0",
                "0",
                "3",
                "1",
                "0",
                "0"
        ) + "\n";

        // Act
        String result = runProgram(input);

        // Assert
        assertTrue(result.contains("Junior Team:"));
        assertTrue(result.contains(
                "Anna | Disciplines: butterfly, freestyle | Status: AKTIVE"
        ));
    }

    @Test
    void emptyJuniorTeamDisplaysMessage() {
        // Arrange
        String input = String.join("\n",
                "3",
                "1",
                "0",
                "0"
        ) + "\n";

        // Act
        String result = runProgram(input);

        // Assert
        assertTrue(result.contains("Junior Team:"));
        assertTrue(result.contains(
                "There are no swimmers on this team."
        ));
    }

    @Test
    void juniorSwimmerWithOneDisciplineIsDisplayed() {
        // Arrange
        String birthDate = LocalDate.now().minusYears(15)
                .format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));

        String input = String.join("\n",
                "1",
                "3",
                "Peter",
                birthDate,
                "2",
                "0",
                "0",
                "3",
                "1",
                "0",
                "0"
        ) + "\n";

        // Act
        String result = runProgram(input);

        // Assert
        assertTrue(result.lines().anyMatch(
                line -> line.equals(
                        "Peter | Disciplines: freestyle | Status: AKTIVE"
                )
        ));
    }

    @Test
    void multipleJuniorSwimmersAreDisplayed() {
        // Arrange
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy");

        String annaBirthDate = LocalDate.now()
                .minusYears(15).format(formatter);

        String peterBirthDate = LocalDate.now()
                .minusYears(16).format(formatter);

        String input = String.join("\n",
                "1",
                "3",
                "Anna",
                annaBirthDate,
                "1",
                "2",
                "0",
                "3",
                "Peter",
                peterBirthDate,
                "3",
                "0",
                "0",
                "3",
                "1",
                "0",
                "0"
        ) + "\n";

        // Act
        String result = runProgram(input);

        // Assert
        assertTrue(result.lines().anyMatch(
                line -> line.equals(
                        "Anna | Disciplines: butterfly, freestyle | Status: AKTIVE"
                )
        ));

        assertTrue(result.lines().anyMatch(
                line -> line.equals(
                        "Peter | Disciplines: backstroke | Status: AKTIVE"
                )
        ));
    }

    @Test
    void seniorSwimmerIsNotDisplayedOnJuniorTeam() {
        // Arrange
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy");

        String juniorBirthDate = LocalDate.now()
                .minusYears(15).format(formatter);

        String seniorBirthDate = LocalDate.now()
                .minusYears(25).format(formatter);

        String input = String.join("\n",
                "1",
                "3",
                "Anna",
                juniorBirthDate,
                "1",
                "0",
                "3",
                "Mikkel",
                seniorBirthDate,
                "2",
                "0",
                "0",
                "3",
                "1",
                "0",
                "0"
        ) + "\n";

        // Act
        String result = runProgram(input);

        // Assert
        assertTrue(result.lines().anyMatch(
                line -> line.equals(
                        "Anna | Disciplines: butterfly | Status: AKTIVE"
                )
        ));

        assertFalse(result.contains(
                "Mikkel | Disciplines:"
        ));
    }

    @Test
    void firstTrainingTimeDisplaysNewBest() {
        int swimmerId = 1;

        String birthDate = LocalDate.now().minusYears(15)
                .format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));

        String input = String.join("\n",
                "1",
                "3",
                "Anna",
                birthDate,
                "2",
                "0",
                "0",
                "3",
                "4",
                String.valueOf(swimmerId),
                "2",
                "1:05.32",
                "25-11-2026",
                "0",
                "0"
        ) + "\n";

        String result = runProgram(input);

        assertTrue(result.contains(
                "New best time for Anna: 1:05.32"));
    }

    @Test
    void betterTrainingTimeDisplaysNewBest() {
        int swimmerId = 1;

        String birthDate = LocalDate.now().minusYears(15)
                .format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));

        String input = String.join("\n",
                "1",
                "3",
                "Anna",
                birthDate,
                "2",
                "0",
                "0",
                "3",
                "4",
                String.valueOf(swimmerId),
                "2",
                "1:05.32",
                "20-11-2026",
                "4",
                String.valueOf(swimmerId),
                "2",
                "1:02.50",
                "25-11-2026",
                "0",
                "0"
        ) + "\n";

        String result = runProgram(input);

        assertTrue(result.contains(
                "New best time for Anna: 1:05.32"));

        assertTrue(result.contains(
                "New best time for Anna: 1:02.50"));
    }

    @Test
    void slowerTrainingTimeDisplaysOldBest() {
        int swimmerId = 1;

        String birthDate = LocalDate.now().minusYears(15)
                .format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));

        String input = String.join("\n",
                "1",
                "3",
                "Anna",
                birthDate,
                "2",
                "0",
                "0",
                "3",
                "4",
                String.valueOf(swimmerId),
                "2",
                "1:05.32",
                "20-11-2026",
                "4",
                String.valueOf(swimmerId),
                "2",
                "1:08.10",
                "25-11-2026",
                "0",
                "0"
        ) + "\n";

        String result = runProgram(input);

        assertTrue(result.contains(
                "New best time for Anna: 1:05.32"));

        assertTrue(result.contains(
                "Not better than the current best time 1:05.32 " +
                        "(2026-11-20). The old time is kept."));

        assertFalse(result.contains(
                "New best time for Anna: 1:08.10"));
    }

    @Test
    void inactiveDisciplineDisplaysError() {
        int swimmerId = 1;

        String birthDate = LocalDate.now().minusYears(15)
                .format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));

        String input = String.join("\n",
                "1",
                "3",
                "Anna",
                birthDate,
                "2",
                "0",
                "0",
                "3",
                "4",
                String.valueOf(swimmerId),
                "1",
                "1:05.32",
                "25-11-2026",
                "0",
                "0"
        ) + "\n";

        String result = runProgram(input);

        assertTrue(result.contains(
                "Anna is not active in BUTTERFLY"));

        assertFalse(result.contains(
                "New best time for Anna:"));
    }

    // Supplerende test til US10, som sikrer, at et ukendt
    // medlems-ID håndteres korrekt i brugergrænsefladen.

    @Test
    void unknownSwimmerIdDisplaysError() {
        int unknownId = 99;

        String input = String.join("\n",
                "3",
                "4",
                String.valueOf(unknownId),
                "0",
                "0"
        ) + "\n";

        String result = runProgram(input);

        assertTrue(result.contains(
                "No competitive swimmer with ID " + unknownId));

        assertFalse(result.contains(
                "New best time for"));
    }

    // Supplerende test til US10, som sikrer, at træneren
// kan indtaste en ny tid efter en ugyldig indtastning.

    @Test
    void invalidTimeAllowsRetry() {
        int swimmerId = 1;

        String birthDate = LocalDate.now().minusYears(15)
                .format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));

        String input = String.join("\n",
                "1",
                "3",
                "Anna",
                birthDate,
                "2",
                "0",
                "0",
                "3",
                "4",
                String.valueOf(swimmerId),
                "2",
                "1:60.32",
                "1:05.32",
                "25-11-2026",
                "0",
                "0"
        ) + "\n";

        String result = runProgram(input);

        assertTrue(result.contains("Invalid Time"));

        assertTrue(result.contains(
                "New best time for Anna: 1:05.32"));

        assertFalse(result.contains(
                "New best time for Anna: 1:60.32"));
    }

    @Test
    void competitionResultIsRegistered() {
        int swimmerId = 1;

        String birthDate = LocalDate.now().minusYears(15)
                .format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));

        String input = String.join("\n",
                "1",
                "3",
                "Anna",
                birthDate,
                "2",
                "0",
                "0",
                "3",
                "5",
                String.valueOf(swimmerId),
                "2",
                "Copenhagen Open",
                "25-11-2026",
                "2",
                "1:05.32",
                "6",
                String.valueOf(swimmerId),
                "0",
                "0"
        ) + "\n";

        String result = runProgram(input);

        assertTrue(result.contains(
                "Result registered for Anna: Copenhagen Open" +
                        " | FREESTYLE | Place 2 | 1:05.32"));

        assertTrue(result.contains(
                "Copenhagen Open | 25-11-2026" +
                        " | FREESTYLE | Place 2 | 1:05.32"));
    }

    @Test
    void inactiveCompetitionDisciplineDisplaysError() {
        int swimmerId = 1;

        String birthDate = LocalDate.now().minusYears(15)
                .format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));

        String input = String.join("\n",
                "1",
                "3",
                "Anna",
                birthDate,
                "2",
                "0",
                "0",
                "3",
                "5",
                String.valueOf(swimmerId),
                "1",
                "6",
                String.valueOf(swimmerId),
                "0",
                "0"
        ) + "\n";

        String result = runProgram(input);

        assertTrue(result.contains(
                "Anna is not active in BUTTERFLY"));

        assertFalse(result.contains(
                "Result registered for Anna:"));

        assertTrue(result.contains(
                "No competition results registered"));
    }

    @Test
    void invalidCompetitionTimeAllowsRetry() {
        int swimmerId = 1;

        String birthDate = LocalDate.now().minusYears(15)
                .format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));

        String input = String.join("\n",
                "1",
                "3",
                "Anna",
                birthDate,
                "2",
                "0",
                "0",
                "3",
                "5",
                String.valueOf(swimmerId),
                "2",
                "Copenhagen Open",
                "25-11-2026",
                "2",
                "1:60.32",
                "1:05.32",
                "0",
                "0"
        ) + "\n";

        String result = runProgram(input);

        assertTrue(result.contains("Invalid Time"));

        assertTrue(result.contains(
                "Result registered for Anna: Copenhagen Open" +
                        " | FREESTYLE | Place 2 | 1:05.32"));

        assertFalse(result.contains(
                "Result registered for Anna: Copenhagen Open" +
                        " | FREESTYLE | Place 2 | 1:60.32"));
    }

    @Test
    void invalidDateAllowsRetry() {
        int swimmerId = 1;

        String birthDate = LocalDate.now().minusYears(15)
                .format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));

        String input = String.join("\n",
                "1",
                "3",
                "Anna",
                birthDate,
                "2",
                "0",
                "0",
                "3",
                "5",
                String.valueOf(swimmerId),
                "2",
                "Copenhagen Open",
                "25-13-2026",
                "25-11-2026",
                "2",
                "1:05.32",
                "6",
                String.valueOf(swimmerId),
                "0",
                "0"
        ) + "\n";

        String result = runProgram(input);

        assertTrue(result.contains(
                "\"25-13-2026\" is not a date! : dd-MM-yyyy"));

        assertTrue(result.contains(
                "Result registered for Anna: Copenhagen Open" +
                        " | FREESTYLE | Place 2 | 1:05.32"));

        assertTrue(result.contains(
                "Copenhagen Open | 25-11-2026" +
                        " | FREESTYLE | Place 2 | 1:05.32"));
    }

    @Test
    void invalidPlacementAllowsRetry() {
        int swimmerId = 1;

        String birthDate = LocalDate.now().minusYears(15)
                .format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));

        String input = String.join("\n",
                "1",
                "3",
                "Anna",
                birthDate,
                "2",
                "0",
                "0",
                "3",
                "5",
                String.valueOf(swimmerId),
                "2",
                "Copenhagen Open",
                "25-11-2026",
                "0",
                "-1",
                "2",
                "1:05.32",
                "6",
                String.valueOf(swimmerId),
                "0",
                "0"
        ) + "\n";

        String result = runProgram(input);

        assertTrue(result.contains(
                "The placement must be at least 1 or higher"));

        assertTrue(result.contains(
                "Result registered for Anna: Copenhagen Open" +
                        " | FREESTYLE | Place 2 | 1:05.32"));

        assertTrue(result.contains(
                "Copenhagen Open | 25-11-2026" +
                        " | FREESTYLE | Place 2 | 1:05.32"));
    }

    @Test
    void nonNumericPlacementAllowsRetry() {
        int swimmerId = 1;

        String birthDate = LocalDate.now().minusYears(15)
                .format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));

        String input = String.join("\n",
                "1",
                "3",
                "Anna",
                birthDate,
                "2",
                "0",
                "0",
                "3",
                "5",
                String.valueOf(swimmerId),
                "2",
                "Copenhagen Open",
                "25-11-2026",
                "abc",
                "2",
                "1:05.32",
                "6",
                String.valueOf(swimmerId),
                "0",
                "0"
        ) + "\n";

        String result = runProgram(input);

        assertTrue(result.contains(
                "\"abc\" is not a number."));

        assertTrue(result.contains(
                "Result registered for Anna: Copenhagen Open" +
                        " | FREESTYLE | Place 2 | 1:05.32"));

        assertTrue(result.contains(
                "Copenhagen Open | 25-11-2026" +
                        " | FREESTYLE | Place 2 | 1:05.32"));
    }

    // Supplerende test til US11, som sikrer, at træneren
// kan indtaste et gyldigt stævnenavn efter en tom indtastning.

    @Test
    void blankMeetNameAllowsRetry() {
        int swimmerId = 1;

        String birthDate = LocalDate.now().minusYears(15)
                .format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));

        String input = String.join("\n",
                "1",
                "3",
                "Anna",
                birthDate,
                "2",
                "0",
                "0",
                "3",
                "5",
                String.valueOf(swimmerId),
                "2",
                "",
                "   ",
                "Copenhagen Open",
                "25-11-2026",
                "2",
                "1:05.32",
                "6",
                String.valueOf(swimmerId),
                "0",
                "0"
        ) + "\n";

        String result = runProgram(input);

        assertTrue(result.contains(
                "The meet must have a name"));

        assertTrue(result.contains(
                "Result registered for Anna: Copenhagen Open" +
                        " | FREESTYLE | Place 2 | 1:05.32"));

        assertTrue(result.contains(
                "Copenhagen Open | 25-11-2026" +
                        " | FREESTYLE | Place 2 | 1:05.32"));
    }

    private String runProgram(String input) {
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try {
            System.setIn(new ByteArrayInputStream(input.getBytes()));
            System.setOut(new PrintStream(output));

            FileHandler fileHandler = new FileHandler(
                    tempDir.resolve("members.csv").toFile(),
                    tempDir.resolve("contingents.csv").toFile()
            );

            CEO ceo = new CEO(fileHandler);
            Cashier cashier = new Cashier(fileHandler);

            UserInterFace ui = new UserInterFace(ceo, cashier);
            ui.startProgram();

            return output.toString();
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
    }

}