
package domainmodel;

import domainmodel.Enum.Discipline;
import domainmodel.Enum.MemberStatus;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class TrainerTest {

    @Test
    void moreThanFiveCompetitiveSwimmerGivesOnlyFiveFastes() {
        Trainer trainer = new Trainer();
        ArrayList<Discipline> disciplines = new ArrayList<>();
        disciplines.add(Discipline.BREASTSTROKE);

        ArrayList<CompetitiveSwimmer> team = new ArrayList<>();
        for (int i = 1; i <= 7; i++) {
            CompetitiveSwimmer competitiveSwimmer = new CompetitiveSwimmer(
                    i, " Sara", LocalDate.of(2015, 1, 1),
                    MemberStatus.AKTIVE, disciplines);

            competitiveSwimmer.registerTrainingTime(
                    Discipline.BREASTSTROKE, 6000 + i * 100,
                    LocalDate.of(2026, 11, 1));

            team.add(competitiveSwimmer);
        }

        ArrayList<CompetitiveSwimmer> top =
                trainer.getTop5(team, Discipline.BREASTSTROKE);

        assertEquals(5, top.size());
        assertEquals(1, top.get(0).getId());
    }

    // Disse tests er ikke selvstændige acceptkriterier i US10,
    // men understøtter det første acceptkriterium ved at sikre,
    // at træneren kan finde den korrekte konkurrencesvømmer,
    // inden en træningstid registreres.
    @Test
    void findCompetitiveSwimmerById() {
        Trainer trainer = new Trainer();

        ArrayList<Discipline> disciplines = new ArrayList<>();
        disciplines.add(Discipline.FREESTYLE);

        CompetitiveSwimmer anna = new CompetitiveSwimmer(
                1, "Anna", LocalDate.of(2003, 5, 12),
                MemberStatus.AKTIVE, disciplines);

        CompetitiveSwimmer peter = new CompetitiveSwimmer(
                2, "Peter", LocalDate.of(2005, 8, 15),
                MemberStatus.AKTIVE, disciplines);

        ArrayList<Member> members = new ArrayList<>();
        members.add(anna);
        members.add(peter);

        CompetitiveSwimmer result =
                trainer.findCompetetiveSwimmer(members, 2);

        assertSame(peter, result);
    }

    @Test
    void unknownIdReturnsNull() {
        Trainer trainer = new Trainer();

        ArrayList<Discipline> disciplines = new ArrayList<>();
        disciplines.add(Discipline.FREESTYLE);

        CompetitiveSwimmer anna = new CompetitiveSwimmer(
                1, "Anna", LocalDate.of(2003, 5, 12),
                MemberStatus.AKTIVE, disciplines);

        ArrayList<Member> members = new ArrayList<>();
        members.add(anna);

        CompetitiveSwimmer result =
                trainer.findCompetetiveSwimmer(members, 99);

        assertNull(result);
    }

    @Test
    void regularMemberReturnsNull() {
        Trainer trainer = new Trainer();

        Member anna = new Member(
                1, "Anna", LocalDate.of(2003, 5, 12),
                MemberStatus.AKTIVE);

        ArrayList<Member> members = new ArrayList<>();
        members.add(anna);

        CompetitiveSwimmer result =
                trainer.findCompetetiveSwimmer(members, 1);

        assertNull(result);
    }

    @Test
    void emptyMemberListReturnsNull() {
        Trainer trainer = new Trainer();

        ArrayList<Member> members = new ArrayList<>();

        CompetitiveSwimmer result =
                trainer.findCompetetiveSwimmer(members, 1);

        assertNull(result);
    }
}
