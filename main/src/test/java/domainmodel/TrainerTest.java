package domainmodel;

import domainmodel.Enum.Discipline;
import domainmodel.Enum.MemberStatus;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class TrainerTest {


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