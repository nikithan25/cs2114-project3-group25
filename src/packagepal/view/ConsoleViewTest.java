
package packagepal.view;

import student.TestCase;
import java.io.ByteArrayOutputStream;
import java.io.ByteArrayInputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Scanner;

import packagepal.model.Package;
import packagepal.model.PackageStatus;
import packagepal.model.PickupRequest;

/**
 * Tests the ConsoleView class.
 *
 * @author Muhammad Zenoor Hayat Bhatti
 * @version 2026.11.17
 */
public class ConsoleViewTest extends TestCase
{
    private ConsoleView view;
    private ByteArrayOutputStream output;
    private PrintStream originalOut;

    /**
     * Sets up the test before each test method.
     */
    @Override
    public void setUp()
    {
        originalOut = System.out;
        output = new ByteArrayOutputStream();

        System.setOut(new PrintStream(output));
        view = new ConsoleView();
    }

    /**
     * Restores the original console output.
     */
    @Override
    public void tearDown()
    {
        System.setOut(originalOut);
    }

    /**
     * Tests whether the menu displays correctly.
     */
    public void testShowMenu()
    {
        view.showMenu();

        String result = output.toString();

        assertTrue(result.contains("PACKAGE PAL"));
        assertTrue(result.contains("Check in for package pickup"));
        assertTrue(result.contains("View waiting queue"));
        assertTrue(result.contains("Process next pickup"));
        assertTrue(result.contains("Exit"));
    }

    /**
     * Tests displaying a normal message.
     */
    public void testShowMessage()
    {
        view.showMessage("Pickup successful!");

        assertTrue(
            output.toString().contains("Pickup successful!"));
    }

    /**
     * Tests displaying an error message.
     */
    public void testShowError()
    {
        view.showError("Invalid package ID");

        assertTrue(
            output.toString().contains(
                "Error: Invalid package ID"));
    }

    /**
     * Tests displaying an empty pickup queue.
     */
    public void testShowEmptyQueue()
    {
        view.showQueue(new ArrayList<PickupRequest>(), 0);

        String result = output.toString();

        assertTrue(result.contains("Total students waiting: 0"));
        assertTrue(result.contains(
            "No students are currently waiting."));
    }

    /**
     * Tests displaying a null waiting list.
     */
    public void testShowNullQueue()
    {
        view.showQueue(null, 0);

        assertTrue(output.toString().contains(
            "No students are currently waiting."));
    }

    /**
     * Tests displaying a queue with students.
     */
    public void testShowQueueWithStudents()
    {
        ArrayList<PickupRequest> waiting = new ArrayList<>();

        Package pkg = new Package(
            "P100", "Ali", PackageStatus.READY);

        waiting.add(new PickupRequest(pkg));

        view.showQueue(waiting, 1);

        String result = output.toString();

        assertTrue(result.contains("Total students waiting: 1"));
        assertTrue(result.contains("Position: 1"));
        assertTrue(result.contains("Student: Ali"));
        assertTrue(result.contains("Package ID: P100"));
        assertTrue(result.contains("Status: READY"));
    }

    /**
     * Tests displaying multiple students in queue order.
     */
    public void testShowMultipleStudents()
    {
        ArrayList<PickupRequest> waiting = new ArrayList<>();

        waiting.add(new PickupRequest(
            new Package("P100", "Ali", PackageStatus.READY)));

        waiting.add(new PickupRequest(
            new Package("P101", "Sara", PackageStatus.READY)));

        view.showQueue(waiting, 2);

        String result = output.toString();

        assertTrue(result.contains("Student: Ali"));
        assertTrue(result.contains("Student: Sara"));
        assertTrue(result.indexOf("Student: Ali")
            < result.indexOf("Student: Sara"));
        assertTrue(result.contains("Position: 2"));
    }

    /**
     * Tests that prompt reads the entered name.
     */
    public void testPrompt()
    {
        String input = "Ali\n";

        ConsoleView inputView = createInputView(input);

        String result =
            inputView.prompt("Enter student name: ");

        assertEquals("Ali", result);
        assertTrue(output.toString().contains(
            "Enter student name: "));
    }

    /**
     * Tests accepting yes for priority.
     */
    public void testPromptPriorityYes()
    {
        ConsoleView inputView = createInputView("yes\n");

        assertTrue(inputView.promptPriority());
    }

    /**
     * Tests accepting no for priority.
     */
    public void testPromptPriorityNo()
    {
        ConsoleView inputView = createInputView("no\n");

        assertFalse(inputView.promptPriority());
    }

    /**
     * Tests rejecting invalid priority input.
     */
    public void testPromptPriorityInvalid()
    {
        ConsoleView inputView =
            createInputView("maybe\nyes\n");

        assertTrue(inputView.promptPriority());

        assertTrue(output.toString().contains(
            "Error: Please enter yes or no."));
    }

    /**
     * Creates a view with simulated keyboard input.
     *
     * @param input the simulated input
     * @return a ConsoleView using that input
     */
    private ConsoleView createInputView(String input)
    {
        ByteArrayInputStream stream =
            new ByteArrayInputStream(
                input.getBytes(StandardCharsets.UTF_8));

        return new ConsoleView(new Scanner(stream));
    }
}