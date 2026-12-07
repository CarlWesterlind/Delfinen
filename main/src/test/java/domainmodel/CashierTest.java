package domainmodel;

import domainmodel.Enum.MemberStatus;
import org.junit.jupiter.api.Test;
import datasource.FileHandler;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class CashierTest {

    @TempDir
    Path tempDir;

    @Test
    void unpaidMembersAreReturned() {
        Cashier cashier = createCashier();

        Member anna = new Member(1, "Anna",
                LocalDate.now().minusYears(15), MemberStatus.AKTIVE);

        Member peter = new Member(2, "Peter",
                LocalDate.now().minusYears(25), MemberStatus.AKTIVE);

        cashier.addContingent(anna);
        cashier.addContingent(peter);

        ArrayList<Contingent> result = cashier.getUnpaidContingents();

        assertEquals(2, result.size());
        assertSame(anna, result.get(0).getMember());
        assertSame(peter, result.get(1).getMember());
    }

    @Test
    void paidMemberAreExcluded() {
        Cashier cashier = createCashier();

        Member anna = new Member(1, "Anna",
                LocalDate.now().minusYears(15), MemberStatus.AKTIVE);

        Member peter = new Member(2, "Peter",
                LocalDate.now().minusYears(25), MemberStatus.AKTIVE);

        cashier.addContingent(anna);
        cashier.addContingent(peter);

        cashier.getUnpaidContingents().get(0).registerPayment();

        ArrayList<Contingent> result = cashier.getUnpaidContingents();

        assertEquals(1, result.size());
        assertSame(peter, result.get(0).getMember());

    }

    @Test
    void unpaidContingentContainsCorrectInformation() {
        Cashier cashier = createCashier();

        Member anna = new Member(1, "Anna",
                LocalDate.now().minusYears(15), MemberStatus.AKTIVE);

        cashier.addContingent(anna);

        ArrayList<Contingent> result = cashier.getUnpaidContingents();

        assertEquals(1, result.size());

        Contingent fee = result.get(0);

        assertEquals(1, fee.getMember().getId());
        assertEquals("Anna", fee.getMember().getName());
        assertEquals(1000.0, fee.getAmount());

    }

    // Supplerende test til US7, som sikrer, at en tom
    // kontingentliste håndteres korrekt.
    @Test
    void emptyContingentListReturnsEmptyList() {
        Cashier cashier = createCashier();

        ArrayList<Contingent> result = cashier.getUnpaidContingents();

        assertTrue(result.isEmpty());

    }

    // Supplerende test til US7, som sikrer, at medlemmer
    // ikke får oprettet flere kontingenter ved gentagen initialisering.
    @Test
    void initializeContingentsDoesNotCreateDuplicates() {
        Cashier cashier = createCashier();

        Member anna = new Member(1, "Anna",
                LocalDate.now().minusYears(15), MemberStatus.AKTIVE);

        Member peter = new Member(2, "Peter",
                LocalDate.now().minusYears(25), MemberStatus.AKTIVE);

        ArrayList<Member> members = new ArrayList<>();
        members.add(anna);
        members.add(peter);

        cashier.initializeContingents(members);
        cashier.initializeContingents(members);

        ArrayList<Contingent> result = cashier.getUnpaidContingents();

        assertEquals(2, result.size());
        assertSame(anna, result.get(0).getMember());
        assertSame(peter, result.get(1).getMember());

    }

    private Cashier createCashier() {
        FileHandler fileHandler = new FileHandler(
                tempDir.resolve("members.csv").toFile(),
                tempDir.resolve("contingents.csv").toFile()
        );

        return new Cashier(fileHandler);
    }
}