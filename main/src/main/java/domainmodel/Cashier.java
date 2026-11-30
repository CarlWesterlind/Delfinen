package domainmodel;

import java.util.ArrayList;

public class Cashier {

    private ArrayList<Contingent> contingents = new ArrayList<>();

    public void addContingent(Member member) {
        contingents.add(new Contingent(member));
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

        for (Member member : members) {

            boolean exists = false;

            for (Contingent fee : contingents) {
                if (fee.getMember().getId() == member.getId()) {
                    exists = true;
                    break;
                }
            }

            if (!exists) {
                addContingent(member);
            }
        }
    }
}
