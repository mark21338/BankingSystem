import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

public class BankingSystemTest {

    private final InputStream systemIn = System.in;
    private final PrintStream systemOut = System.out;
    private ByteArrayOutputStream testOut;

    @BeforeEach
    public void setUp() {
        testOut = new ByteArrayOutputStream();
        System.setOut(new PrintStream(testOut));
    }

    @AfterEach
    public void restoreSystemInputOutput() {
        System.setIn(systemIn);
        System.setOut(systemOut);
    }

    // Helper method to simulate keyboard input
    private void provideInput(String input) {
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);
    }

    // Helper method to capture console output
    private String getOutput() {
        return testOut.toString();
    }

    // TC-01: Display account
    @Test
    public void testTC01_DisplayAccount() {
        provideInput("1\n4\n"); // 1 to display, 4 to exit
        BankingSystem.main(new String[]{});
        String output = getOutput();
        assertTrue(output.contains("Account Name: John"));
        assertTrue(output.contains("Balance: 1000.00"));
    }

    // TC-02: Valid deposit
    @Test
    public void testTC02_ValidDeposit() {
        provideInput("2\n500\n4\n");
        BankingSystem.main(new String[]{});
        String output = getOutput();
        assertTrue(output.contains("Deposit successful!"));
        assertTrue(output.contains("New Balance: 1500.00"));
    }

    // TC-03: Zero/negative deposit
    @Test
    public void testTC03_ZeroNegativeDeposit() {
        provideInput("2\n0\n2\n-50\n4\n");
        BankingSystem.main(new String[]{});
        String output = getOutput();
        assertTrue(output.contains("Deposit amount must be greater than zero"));
    }

    // TC-04: Valid withdrawal
    @Test
    public void testTC04_ValidWithdrawal() {
        provideInput("3\n200\n4\n");
        BankingSystem.main(new String[]{});
        String output = getOutput();
        assertTrue(output.contains("Withdrawal successful!"));
        assertTrue(output.contains("New Balance: 800.00"));
    }

    // TC-05: Withdraw more than balance
    @Test
    public void testTC05_WithdrawMoreThanBalance() {
        provideInput("3\n99999\n4\n");
        BankingSystem.main(new String[]{});
        String output = getOutput();
        assertTrue(output.contains("Insufficient balance."));
    }

    // TC-06: Negative withdrawal
    @Test
    public void testTC06_NegativeWithdrawal() {
        provideInput("3\n-100\n4\n");
        BankingSystem.main(new String[]{});
        String output = getOutput();
        assertTrue(output.contains("Withdrawal amount must be greater than zero"));
    }

    // TC-07: Non-numeric input
    @Test
    public void testTC07_NonNumericInput() {
        provideInput("abc\n4\n");
        BankingSystem.main(new String[]{});
        String output = getOutput();
        assertTrue(output.contains("Invalid input"));
    }

    // TC-08: Invalid menu choice
    @Test
    public void testTC08_InvalidMenuChoice() {
        provideInput("9\n4\n");
        BankingSystem.main(new String[]{});
        String output = getOutput();
        assertTrue(output.contains("Invalid choice"));
    }

    // TC-09: More than 2 decimals
    @Test
    public void testTC09_MoreThan2Decimals() {
        provideInput("2\n1.234\n4\n");
        BankingSystem.main(new String[]{});
        String output = getOutput();
        assertTrue(output.contains("cannot have more than 2 decimal places"));
    }

    // TC-10: Exit
    @Test
    public void testTC10_Exit() {
        provideInput("4\n");
        BankingSystem.main(new String[]{});
        String output = getOutput();
        assertTrue(output.contains("Thank you for banking!"));
    }
}