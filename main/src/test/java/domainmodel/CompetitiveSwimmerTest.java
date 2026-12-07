package domainmodel;

import domainmodel.Enum.Discipline;
import domainmodel.Enum.MemberStatus;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class CompetitiveSwimmerTest {
    @Test
    void swimmerWithoutDisciplineRejected(){
        assertThrows(IllegalArgumentException.class,() -> new CompetitiveSwimmer(2, "Sara", LocalDate.of(2003,2,12) ,MemberStatus.AKTIVE, new ArrayList<>()));
    }
    @Test
    void swimmerWithAllDisciplineIsAccepted (){
        ArrayList<Discipline> disciplines = new ArrayList<>();
        disciplines.add(Discipline.FREESTYLE);
        disciplines.add(Discipline.BACKSTROKE);
        disciplines.add(Discipline.BREASTSTROKE);
        disciplines.add(Discipline.BUTTERFLY);
        assertDoesNotThrow(() -> new CompetitiveSwimmer(2,"Sara", LocalDate.of(2003,2,12), MemberStatus.AKTIVE, disciplines));
    }

    @Test
    void swimmerWithOneDisciplineIsAccepted(){
        ArrayList<Discipline> disciplines = new ArrayList<>();
        disciplines.add(Discipline.FREESTYLE);
        assertDoesNotThrow(()-> new CompetitiveSwimmer(3, "Pelle", LocalDate.of(2002,3,12), MemberStatus.AKTIVE, disciplines));
    }

    @Test
    void noTrainingResultReturnsNull() {
        ArrayList<Discipline> disciplines = new ArrayList<>();
        disciplines.add(Discipline.FREESTYLE);

        CompetitiveSwimmer swimmer = new CompetitiveSwimmer(
                4, "Anna", LocalDate.of(2003, 5, 12),
                MemberStatus.AKTIVE, disciplines);

        TrainingResult result =
                swimmer.getBestTrainingResults(Discipline.FREESTYLE);

        assertNull(result);
    }

    @Test
    void registerFirstTrainingTime() {
        ArrayList<Discipline> disciplines = new ArrayList<>();
        disciplines.add(Discipline.FREESTYLE);

        CompetitiveSwimmer swimmer = new CompetitiveSwimmer(
                4, "Anna", LocalDate.of(2003, 5, 12),
                MemberStatus.AKTIVE, disciplines);

        LocalDate date = LocalDate.of(2026, 11, 25);
        int time = 6532;

        boolean registered = swimmer.registerTrainingTime(
                Discipline.FREESTYLE, time, date);

        TrainingResult result =
                swimmer.getBestTrainingResults(Discipline.FREESTYLE);

        assertTrue(registered);
        assertNotNull(result);
        assertEquals(Discipline.FREESTYLE, result.getDiscipline());
        assertEquals(time, result.getTime());
        assertEquals(date, result.getDate());
    }

    @Test
    void betterTrainingTimeReplacesOldTime() {
        ArrayList<Discipline> disciplines = new ArrayList<>();
        disciplines.add(Discipline.FREESTYLE);

        CompetitiveSwimmer swimmer = new CompetitiveSwimmer(
                4, "Anna", LocalDate.of(2003, 5, 12),
                MemberStatus.AKTIVE, disciplines);

        LocalDate oldDate = LocalDate.of(2026, 11, 20);
        LocalDate newDate = LocalDate.of(2026, 11, 25);

        swimmer.registerTrainingTime(
                Discipline.FREESTYLE, 6532, oldDate);

        boolean registered = swimmer.registerTrainingTime(
                Discipline.FREESTYLE, 6250, newDate);

        TrainingResult result =
                swimmer.getBestTrainingResults(Discipline.FREESTYLE);

        assertTrue(registered);
        assertNotNull(result);
        assertEquals(6250, result.getTime());
        assertEquals(newDate, result.getDate());
    }

    @Test
    void slowerTrainingTimeKeepsOldTime() {
        ArrayList<Discipline> disciplines = new ArrayList<>();
        disciplines.add(Discipline.FREESTYLE);

        CompetitiveSwimmer swimmer = new CompetitiveSwimmer(
                4, "Anna", LocalDate.of(2003, 5, 12),
                MemberStatus.AKTIVE, disciplines);

        LocalDate oldDate = LocalDate.of(2026, 11, 20);
        LocalDate newDate = LocalDate.of(2026, 11, 25);

        swimmer.registerTrainingTime(
                Discipline.FREESTYLE, 6532, oldDate);

        boolean registered = swimmer.registerTrainingTime(
                Discipline.FREESTYLE, 6810, newDate);

        TrainingResult result =
                swimmer.getBestTrainingResults(Discipline.FREESTYLE);

        assertFalse(registered);
        assertNotNull(result);
        assertEquals(6532, result.getTime());
        assertEquals(oldDate, result.getDate());
    }

    @Test
    void equalTrainingTimeKeepsOldTime() {
        ArrayList<Discipline> disciplines = new ArrayList<>();
        disciplines.add(Discipline.FREESTYLE);

        CompetitiveSwimmer swimmer = new CompetitiveSwimmer(
                4, "Anna", LocalDate.of(2003, 5, 12),
                MemberStatus.AKTIVE, disciplines);

        LocalDate oldDate = LocalDate.of(2026, 11, 20);
        LocalDate newDate = LocalDate.of(2026, 11, 25);

        swimmer.registerTrainingTime(
                Discipline.FREESTYLE, 6532, oldDate);

        boolean registered = swimmer.registerTrainingTime(
                Discipline.FREESTYLE, 6532, newDate);

        TrainingResult result =
                swimmer.getBestTrainingResults(Discipline.FREESTYLE);

        assertFalse(registered);
        assertNotNull(result);
        assertEquals(6532, result.getTime());
        assertEquals(oldDate, result.getDate());
    }

    @Test
    void inactiveDisciplineThrowsException() {
        ArrayList<Discipline> disciplines = new ArrayList<>();
        disciplines.add(Discipline.FREESTYLE);

        CompetitiveSwimmer swimmer = new CompetitiveSwimmer(
                4, "Anna", LocalDate.of(2003, 5, 12),
                MemberStatus.AKTIVE, disciplines);

        LocalDate date = LocalDate.of(2026, 11, 25);

        assertThrows(IllegalArgumentException.class,
                () -> swimmer.registerTrainingTime(
                        Discipline.BUTTERFLY, 6532, date));

        assertNull(swimmer.getBestTrainingResults(Discipline.BUTTERFLY));
    }

    // Testen er ikke et selvstændigt acceptkriterium i US10,
    // men sikrer, at træningsresultater håndteres separat for hver disciplin.
    // En forbedring i én disciplin må ikke påvirke resultatet i en anden.
    @Test
    void trainingResultsAreStoredSeparately() {
        ArrayList<Discipline> disciplines = new ArrayList<>();
        disciplines.add(Discipline.FREESTYLE);
        disciplines.add(Discipline.BUTTERFLY);

        CompetitiveSwimmer swimmer = new CompetitiveSwimmer(
                4, "Anna", LocalDate.of(2003, 5, 12),
                MemberStatus.AKTIVE, disciplines);

        LocalDate oldDate = LocalDate.of(2026, 11, 20);
        LocalDate newDate = LocalDate.of(2026, 11, 25);

        swimmer.registerTrainingTime(
                Discipline.FREESTYLE, 6532, oldDate);

        swimmer.registerTrainingTime(
                Discipline.BUTTERFLY, 7230, oldDate);

        swimmer.registerTrainingTime(
                Discipline.FREESTYLE, 6250, newDate);

        TrainingResult freestyleResult =
                swimmer.getBestTrainingResults(Discipline.FREESTYLE);

        TrainingResult butterflyResult =
                swimmer.getBestTrainingResults(Discipline.BUTTERFLY);

        assertNotNull(freestyleResult);
        assertNotNull(butterflyResult);

        assertEquals(6250, freestyleResult.getTime());
        assertEquals(newDate, freestyleResult.getDate());

        assertEquals(7230, butterflyResult.getTime());
        assertEquals(oldDate, butterflyResult.getDate());
    }

    @Test
    void registerCompetitionResult() {
        ArrayList<Discipline> disciplines = new ArrayList<>();
        disciplines.add(Discipline.FREESTYLE);

        CompetitiveSwimmer swimmer = new CompetitiveSwimmer(
                1, "Anna", LocalDate.of(2011, 5, 12),
                MemberStatus.AKTIVE, disciplines
        );

        LocalDate date = LocalDate.of(2026, 11, 25);

        swimmer.addCompetitionResult(
                "Copenhagen Open", date,
                Discipline.FREESTYLE, 2, 6532
        );

        ArrayList<CompetitionResult> results =
                swimmer.getCompetitionResults();

        assertEquals(1, results.size());

        CompetitionResult result = results.get(0);

        assertEquals("Copenhagen Open", result.getMeetName());
        assertEquals(date, result.getDate());
        assertEquals(Discipline.FREESTYLE, result.getDiscipline());
        assertEquals(2, result.getPlacement());
        assertEquals(6532, result.getTime());
    }

    @Test
    void inactiveDisciplineRejectsCompetitionResult() {
        ArrayList<Discipline> disciplines = new ArrayList<>();
        disciplines.add(Discipline.FREESTYLE);

        CompetitiveSwimmer swimmer = new CompetitiveSwimmer(
                1, "Anna", LocalDate.of(2011, 5, 12),
                MemberStatus.AKTIVE, disciplines
        );

        LocalDate date = LocalDate.of(2026, 11, 25);

        assertThrows(IllegalArgumentException.class, () ->
                swimmer.addCompetitionResult(
                        "Copenhagen Open", date,
                        Discipline.BUTTERFLY, 2, 6532
                )
        );

        assertTrue(swimmer.getCompetitionResults().isEmpty());
    }

    @Test
    void invalidPlacementIsRejected() {
        ArrayList<Discipline> disciplines = new ArrayList<>();
        disciplines.add(Discipline.FREESTYLE);

        CompetitiveSwimmer swimmer = new CompetitiveSwimmer(
                1, "Anna", LocalDate.of(2011, 5, 12),
                MemberStatus.AKTIVE, disciplines
        );

        LocalDate date = LocalDate.of(2026, 11, 25);

        assertThrows(IllegalArgumentException.class, () ->
                swimmer.addCompetitionResult(
                        "Copenhagen Open", date,
                        Discipline.FREESTYLE, 0, 6532
                )
        );

        assertThrows(IllegalArgumentException.class, () ->
                swimmer.addCompetitionResult(
                        "Copenhagen Open", date,
                        Discipline.FREESTYLE, -1, 6532
                )
        );

        assertTrue(swimmer.getCompetitionResults().isEmpty());
    }

    @Test
    void invalidCompetitionTimeIsRejected() {
        ArrayList<Discipline> disciplines = new ArrayList<>();
        disciplines.add(Discipline.FREESTYLE);

        CompetitiveSwimmer swimmer = new CompetitiveSwimmer(
                1, "Anna", LocalDate.of(2011, 5, 12),
                MemberStatus.AKTIVE, disciplines
        );

        LocalDate date = LocalDate.of(2026, 11, 25);

        assertThrows(IllegalArgumentException.class, () ->
                swimmer.addCompetitionResult(
                        "Copenhagen Open", date,
                        Discipline.FREESTYLE, 2, 0
                )
        );

        assertThrows(IllegalArgumentException.class, () ->
                swimmer.addCompetitionResult(
                        "Copenhagen Open", date,
                        Discipline.FREESTYLE, 2, -1
                )
        );

        assertTrue(swimmer.getCompetitionResults().isEmpty());
    }

    // Supplerende test, der sikrer, at et stævneresultat
    // ikke kan registreres med et tomt eller blankt stævnenavn.

    @Test
    void blankMeetNameIsRejected() {
        ArrayList<Discipline> disciplines = new ArrayList<>();
        disciplines.add(Discipline.FREESTYLE);

        CompetitiveSwimmer swimmer = new CompetitiveSwimmer(
                1, "Anna", LocalDate.of(2011, 5, 12),
                MemberStatus.AKTIVE, disciplines
        );

        LocalDate date = LocalDate.of(2026, 11, 25);

        assertThrows(IllegalArgumentException.class, () ->
                swimmer.addCompetitionResult(
                        "", date, Discipline.FREESTYLE, 2, 6532
                )
        );

        assertThrows(IllegalArgumentException.class, () ->
                swimmer.addCompetitionResult(
                        "   ", date, Discipline.FREESTYLE, 2, 6532
                )
        );

        assertTrue(swimmer.getCompetitionResults().isEmpty());
    }

    // Supplerende test, der sikrer, at et stævneresultat
    // ikke kan registreres med et manglende stævnenavn (null).

    @Test
    void nullMeetNameIsRejected() {
        ArrayList<Discipline> disciplines = new ArrayList<>();
        disciplines.add(Discipline.FREESTYLE);

        CompetitiveSwimmer swimmer = new CompetitiveSwimmer(
                1, "Anna", LocalDate.of(2011, 5, 12),
                MemberStatus.AKTIVE, disciplines
        );

        LocalDate date = LocalDate.of(2026, 11, 25);

        assertThrows(IllegalArgumentException.class, () ->
                swimmer.addCompetitionResult(
                        null, date, Discipline.FREESTYLE, 2, 6532
                )
        );

        assertTrue(swimmer.getCompetitionResults().isEmpty());
    }

    // Supplerende test, der sikrer, at flere stævneresultater
    // kan registreres i samme disciplin, uden at tidligere
    // resultater bliver overskrevet.

    @Test
    void multipleCompetitionResultsAreStored() {
        ArrayList<Discipline> disciplines = new ArrayList<>();
        disciplines.add(Discipline.FREESTYLE);

        CompetitiveSwimmer swimmer = new CompetitiveSwimmer(
                1, "Anna", LocalDate.of(2011, 5, 12),
                MemberStatus.AKTIVE, disciplines
        );

        LocalDate firstDate = LocalDate.of(2026, 11, 20);
        LocalDate secondDate = LocalDate.of(2026, 11, 25);

        swimmer.addCompetitionResult(
                "Copenhagen Open", firstDate,
                Discipline.FREESTYLE, 2, 6532
        );

        swimmer.addCompetitionResult(
                "Danish Championship", secondDate,
                Discipline.FREESTYLE, 3, 6810
        );

        ArrayList<CompetitionResult> results =
                swimmer.getCompetitionResults();

        assertEquals(2, results.size());

        assertEquals("Copenhagen Open", results.get(0).getMeetName());
        assertEquals(firstDate, results.get(0).getDate());
        assertEquals(6532, results.get(0).getTime());
        assertEquals(2, results.get(0).getPlacement());

        assertEquals("Danish Championship", results.get(1).getMeetName());
        assertEquals(secondDate, results.get(1).getDate());
        assertEquals(6810, results.get(1).getTime());
        assertEquals(3, results.get(1).getPlacement());
    }



}