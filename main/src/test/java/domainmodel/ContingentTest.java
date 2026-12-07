package domainmodel;

import domainmodel.Enum.MemberStatus;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ContingentTest {
    @Test
    void seniorOver60PaysDiscountedFee() {
        LocalDate today = LocalDate.of(2026, 12, 7);
        Member member = new Member(1, "Janne", LocalDate.of(1961, 12, 7), MemberStatus.AKTIVE);
        Contingent contingent = new Contingent(member, today);

        double fee = contingent.calculateFee(today);

        assertEquals(1200, fee);
    }

    @Test
    void juniorUnder18Pays() {
        LocalDate today = LocalDate.of(2026, 12, 7);
        Member member = new Member(1, "Pelle", LocalDate.of(2011, 12, 7), MemberStatus.AKTIVE);
        Contingent contingent = new Contingent(member, today);
        double fee = contingent.calculateFee(today);

        assertEquals(1000, fee);
    }

    @Test
    void seniorOver18PaysFullAmount() {
        LocalDate today = LocalDate.of(2026, 12, 7);
        Member member = new Member(1, "Anna", LocalDate.of(1996, 12, 7), MemberStatus.AKTIVE);
        Contingent contingent = new Contingent(member, today);
        double fee = contingent.calculateFee(today);

        assertEquals(1600, fee);
    }

    @Test
    void seniorPassivePays() {
        LocalDate today = LocalDate.of(2026, 12, 7);
        Member member = new Member(1, "Anna", LocalDate.of(1996, 12, 7), MemberStatus.PASSIVE);
        Contingent contingent = new Contingent(member, today);

        double fee = contingent.calculateFee(today);

        assertEquals(500, fee);
    }

    @Test
    void juniorDayBefore18() {
        LocalDate today = LocalDate.of(2026, 12, 7);
        Member member = new Member(1, "Siri", LocalDate.of(2008, 12, 8), MemberStatus.AKTIVE);
        Contingent contingent = new Contingent(member, today);
        double fee = contingent.calculateFee(today);

        assertEquals(1000, fee);
    }

    @Test
    void seniorDayBefore60() {
        LocalDate today = LocalDate.of(2026, 12, 7);
        Member member = new Member(1, "Anders", LocalDate.of(1966, 12, 8), MemberStatus.AKTIVE);
        Contingent contingent = new Contingent(member, today);
        double fee = contingent.calculateFee(today);

        assertEquals(1600, fee);
    }

    @Test
    void passivOver60() {
        LocalDate today = LocalDate.of(2026, 12, 7);
        Member member = new Member(1, "Andera", LocalDate.of(1961, 12, 7), MemberStatus.PASSIVE);
        Contingent contingent = new Contingent(member, today);
        double fee = contingent.calculateFee(today);

        assertEquals(500, fee);
    }
    @Test
    void on18BirthdayPaysSeniorFee(){
        LocalDate today = LocalDate.of(2026, 12, 7);
        Member member = new Member(1, "Ole", LocalDate.of(2008, 12, 7), MemberStatus.AKTIVE);
        Contingent contingent = new Contingent(member, today);
        double fee = contingent.calculateFee(today);

        assertEquals(1600, fee);

    }
    @Test
    void on60BirthdayPaysDiscountedFee(){
        LocalDate today = LocalDate.of(2026,12,7);
        Member member = new Member(1,"Anders", LocalDate.of(1966,12,7),MemberStatus.AKTIVE);
        Contingent contingent = new Contingent(member, today);
        double fee = contingent.calculateFee(today);

        assertEquals(1200, fee);
    }

}