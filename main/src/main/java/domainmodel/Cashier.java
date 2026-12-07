package domainmodel;

import datasource.FileHandler;

import java.util.ArrayList;

public class Cashier {

    private ArrayList<Contingent> contingents = new ArrayList<>();
    private FileHandler fileHandler;

    public Cashier(){
        this(new FileHandler());
    }

    public Cashier(FileHandler fileHandler){
        this.fileHandler = fileHandler;
    }

    public void addContingent(Member member) {

        if (member == null) {
            throw new IllegalArgumentException("Member cannot be null");
        }

        for (Contingent fee : contingents) {

            if (fee.getMember().getId() == member.getId()) {
                throw new IllegalArgumentException(
                        "Member already has a contingent"
                );
            }
        }

        contingents.add(new Contingent(member));

        fileHandler.saveContingents(contingents);
    }

    public ArrayList<Contingent> getContingents() {

        return new ArrayList<>(contingents);
    }

    public double calculateTotalContingents() {

        double total = 0;

        for (Contingent fee : contingents) {
            total += fee.getAmount();
        }

        return total;
    }

    public ArrayList<Contingent> getUnpaidContingents() {

        ArrayList<Contingent> unpaidContingents = new ArrayList<>();

        for (Contingent fee : contingents) {

            if (!fee.isPaid()) {
                unpaidContingents.add(fee);
            }
        }

        return unpaidContingents;
    }

    public void initializeContingents(ArrayList<Member> members) {

        contingents = fileHandler.loadContingents(members);

        for (Member member : members) {

            boolean exists = false;

            for (Contingent fee : contingents) {

                if (fee.getMember().getId() == member.getId()) {
                    exists = true;
                    break;
                }
            }

            if (!exists) {
                contingents.add(new Contingent(member));
            }
        }

        fileHandler.saveContingents(contingents);
    }

    public void registerPayment(int memberId) {

        for (Contingent fee : contingents) {

            if (fee.getMember().getId() == memberId) {

                if (fee.isPaid()) {
                    throw new IllegalArgumentException(
                            "Member has already paid"
                    );
                }

                fee.registerPayment();

                fileHandler.saveContingents(contingents);

                return;
            }
        }

        throw new IllegalArgumentException("Member not found");
    }

    public ArrayList<Contingent> getPaidContingents() {

        ArrayList<Contingent> paidContingents = new ArrayList<>();

        for (Contingent fee : contingents) {

            if (fee.isPaid()) {
                paidContingents.add(fee);
            }
        }

        return paidContingents;
    }
}
