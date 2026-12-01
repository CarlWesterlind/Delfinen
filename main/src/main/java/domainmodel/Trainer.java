package domainmodel;

import domainmodel.Enum.Discipline;
import domainmodel.Enum.MemberStatus;
import jdk.jshell.Snippet;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;

public class Trainer {

    public ArrayList<CompetitiveSwimmer> getJuniorMembers(ArrayList<Member> members, LocalDate today) {
        ArrayList<CompetitiveSwimmer> juniorMembers = new ArrayList<>();

        for (Member member : members) {
            if (member instanceof CompetitiveSwimmer swimmer && member.isJunior(today)) {
                juniorMembers.add(swimmer);
            }
        }

        return juniorMembers;
    }

    public ArrayList<CompetitiveSwimmer> getSeniorMembers(ArrayList<Member> members, LocalDate today ) {
        ArrayList<CompetitiveSwimmer> seniorMembers = new ArrayList<>();

        for (Member member : members) {
            if (member instanceof CompetitiveSwimmer swimmer && !member.isJunior(today)) {
                seniorMembers.add(swimmer);
            }
        }

        return seniorMembers;
    }
    public ArrayList<CompetitiveSwimmer> getTop5(ArrayList<CompetitiveSwimmer> team, Discipline discipline){
        ArrayList<CompetitiveSwimmer> top5 = new ArrayList<>();
        for(CompetitiveSwimmer swimmer : team){
            if(swimmer.getBestTrainingResults(discipline) !=null){
                top5.add(swimmer);

            }
        }
        top5.sort(Comparator.comparingInt(s -> s.getBestTrainingResults(discipline).getTime()));
        return new ArrayList<>(top5.subList(0, Math.min(5, top5.size())));
    }

    public CompetitiveSwimmer findCompetetiveSwimmer(ArrayList<Member> members, int id){
        for(Member member : members){
            if(member instanceof CompetitiveSwimmer swimmer && swimmer.getId() == id){
                return swimmer;
            }
        }
        return null;
    }

    public ArrayList<CompetitiveSwimmer> findCompetitiveSwimmersByName(ArrayList<Member> members, String search) {
        ArrayList<CompetitiveSwimmer> matches = new ArrayList<>();
        String searchLower = search.toLowerCase();

        for (Member member : members) {
            if (member instanceof CompetitiveSwimmer swimmer
                    && swimmer.getName().toLowerCase().contains(searchLower)) {
                matches.add(swimmer);
            }
        }
        return matches;
    }


}