package domainmodel;

import domainmodel.Enum.Discipline;
import domainmodel.Enum.MemberStatus;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class TrainerTest {
    @Test
    void moreThanFiveCompetitiveSwimmerGivesOnlyFiveFastes(){
        Trainer trainer = new Trainer();
        ArrayList<Discipline> disciplines = new ArrayList<>();
        disciplines.add(Discipline.BREASTSTROKE);

        ArrayList<CompetitiveSwimmer> team = new ArrayList<>();
        for(int i =1 ; i <= 7; i++){
            CompetitiveSwimmer competitiveSwimmer = new CompetitiveSwimmer(i, " Sara" , LocalDate.of(2015, 1, 1), MemberStatus.AKTIVE, disciplines);
            competitiveSwimmer.registerTrainingTime(Discipline.BREASTSTROKE, 6000 + i * 100, LocalDate.of(2026, 11, 1));
            team.add(competitiveSwimmer);
        }
        ArrayList<CompetitiveSwimmer> top = trainer.getTop5(team, Discipline.BREASTSTROKE);
        assertEquals(5, top.size());
        assertEquals(1, top.get(0).getId());
    }

}