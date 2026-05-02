package com.p2p;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;
import com.p2p.domain.Borrower;
import com.p2p.service.LoanService;

public class LoanServiceTest {


    @Test
    void shouldRejectLoanWhenBorrowerNotVerified() {
        // =====================================================
        // SCENARIO:
        // Borrower tidak terverifikasi (KYC = false)
        // Ketika borrower mengajukan pinjaman
        // Maka sistem harus menolak dengan melempar exception
        // =====================================================

        // =========================
        // Arrange (Initial Condition)
        // =========================
        // Borrower belum lolos proses KYC
        Borrower borrower = new Borrower(false, 700);

        // Service untuk pengajuan loan
        LoanService loanService = new LoanService();

        // Jumlah pinjaman valid
        BigDecimal amount = BigDecimal.valueOf(1000);

        // =========================
        // Act (Action)
        // =========================
        // Borrower mencoba mengajukan loan
        // loanService.createLoan(borrower, amount);

        // =========================
        // Act & Assert (Aksi & Pembuktian digabung)
        // =========================
        // Kita beri tahu sistem: "Tolong pastikan eksekusi kode di bawah ini 
        // berujung pada penolakan (melempar IllegalArgumentException)!"
        assertThrows(IllegalArgumentException.class, () -> {
            loanService.createLoan(borrower, amount);
        });
    }

    @Test
    void shouldRejectLoanWhenAmountIsZeroOrNegative(){

        Borrower borrower = new Borrower(true, 700);
        LoanService loanService = new LoanService();
        BigDecimal zeroAmount = BigDecimal.ZERO;
        BigDecimal negativeAmount = BigDecimal.valueOf(-1000);

        // loanService.createLoan(borrower, zeroAmount); // ketika sudah error ini, maka kode dibawahnya tidak akan dieksekusi
        // loanService.createLoan(borrower, negativeAmount);

        assertThrows(IllegalArgumentException.class, () -> {
            loanService.createLoan(borrower, zeroAmount);
        }); 

        assertThrows(IllegalArgumentException.class, () -> {
            loanService.createLoan(borrower, negativeAmount);
        }); 
    }

    @Test
    void shouldApproveLoanWhenCreditScoreHigh(){
        Borrower borrower = new Borrower(true, 700);
        LoanService loanService = new LoanService();
        BigDecimal amount = BigDecimal.valueOf(1000);

        var loan = loanService.createLoan(borrower, amount);

        assertEquals("APPROVED", loan.getStatus().name()); // name() untuk mengambil nama enum dalam bentuk string
    }

    @Test
    void shouldRejectLoanWhenCreditScoreLow(){
        Borrower borrower = new Borrower(true, 500);
        LoanService loanService = new LoanService();
        BigDecimal amount = BigDecimal.valueOf(1000);

        var loan = loanService.createLoan(borrower, amount);

        assertEquals("REJECTED", loan.getStatus().name()); 
    }
}
