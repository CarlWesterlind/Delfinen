package datasource;

import domainmodel.CompetitionResult;
import domainmodel.CompetitiveSwimmer;
import domainmodel.Enum.Discipline;
import domainmodel.Member;
import domainmodel.Enum.MemberStatus;
import domainmodel.TrainingResult;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class FileHandler {
   private static final String HEADER="id;name;birthdate;memberstatus;disciplines;trainingresults;competitionresults";
   private  final File file=new File("members.csv");


   public void Savememebers(ArrayList<Member>members) {
       try (PrintStream out = new PrintStream(file)) {
           out.println(HEADER);

           for (Member m : members) {
               String disciplines = "";
               String trainingResults = "";
               String competitionResults = "";
               if(m instanceof CompetitiveSwimmer swimmer){
                   ArrayList<String> names = new ArrayList<>();
                   for(Discipline discipline : swimmer.getDisciplines()){
                       names.add(discipline.name());
                   }
                   disciplines = String.join("|", names);
                   ArrayList<String> training = new ArrayList<>();
                   for(TrainingResult result : swimmer.getAllBestTrainingResult()){
                       training.add(result.getDiscipline().name() + "," + result.getTime() + "," + result.getDate());
                   }
                   trainingResults = String.join("|", training);

                   ArrayList<String> competition = new ArrayList<>();
                   for(CompetitionResult result : swimmer.getCompetitionResults()){
                       competition.add(result.getMeetName() + "," + result.getDate() + "," + result.getDiscipline().name()
                               + "," + result.getPlacement() + "," + result.getTime());
                   }
                   competitionResults = String.join("|", competition);
               }
               out.println(m.getId() + ";" + m.getName() + ";" + m.getBirthDate() + ";" + m.getMemberStatus()+ ";" + disciplines
                       + ";" + trainingResults + ";" + competitionResults);
           }
       } catch (FileNotFoundException e) {
           throw new RuntimeException(e);
       }
   }
       public ArrayList<Member> LoadMember() {
           ArrayList<Member> members = new ArrayList<>();
           if (!file.exists()) return members;

           try (Scanner sc = new Scanner(file)) {
               sc.nextLine();
               while (sc.hasNextLine()) {
                   String line = sc.nextLine().trim();
                   String[] p = line.split(";", -1);
                   try {
                       int id = Integer.parseInt(p[0].trim());
                       String name = p[1].trim();
                       LocalDate birthDate = LocalDate.parse(p[2].trim());
                       MemberStatus status = MemberStatus.valueOf(p[3].trim());
                       String disciplinesText = p.length > 4 ? p[4].trim() : "";
                       if(disciplinesText.isEmpty()){
                        members.add(new Member(id, name, birthDate, status));
                       }else {
                           ArrayList<Discipline> disciplines = new ArrayList<>();
                           for(String part : disciplinesText.split("\\|")){
                               disciplines.add(Discipline.valueOf(part));
                           }
                           CompetitiveSwimmer swimmer = new CompetitiveSwimmer(id, name, birthDate, status, disciplines);

                           String trainingText = p.length > 5 ? p[5].trim() : "";
                           if(!trainingText.isEmpty()){
                               for(String part : trainingText.split("\\|")){
                                   String[] t = part.split(",");
                                   swimmer.registerTrainingTime(Discipline.valueOf(t[0]), Integer.parseInt(t[1]), LocalDate.parse(t[2]));
                               }
                           }

                           String competitionText = p.length > 6 ? p[6].trim() : "";
                           if(!competitionText.isEmpty()){
                               for(String part : competitionText.split("\\|")){
                                   String[] c = part.split(",");
                                   swimmer.addCompetitionResult(c[0], LocalDate.parse(c[1]), Discipline.valueOf(c[2]),
                                           Integer.parseInt(c[3]), Integer.parseInt(c[4]));
                               }
                           }

                           members.add(swimmer);
                       }

                   } catch (RuntimeException e) {
                       System.out.println(" wrong line added  : " + line);
                   }

               }


           } catch (FileNotFoundException e) {
               System.out.println("No Members found :" + e.getMessage());
           }
         return members;

       }

       }
