 import java.io.IOException;
/**
 * Driver testing coordinator managing data collection cycles and tracking report tasks.
 * @author Cristian Paraschiv
 * @version v1.0
 * @since 05/17/2026
 */
public class RegistrationDemo {
    public static void main(String[] args) {
        try {
            RegistrationMethods dmv = new RegistrationMethods();

            dmv.setFileNames();

            int size = dmv.getArraySize();

            CarOwner[] ltState = new CarOwner[size];

            dmv.processTextToArray(ltState);

            dmv.printArrayToFile("List of Car Owners", ltState);

            CarOwner[] overdue = dmv.flagOverdueOwners(ltState);

            dmv.printArrayToFile("Owners with Expired Registration", overdue);

            CarOwner[] almostDue = dmv.flagAlmostDueOwners(ltState);

            dmv.printArrayToFile("Owners with registration expiring in three months or less",
            almostDue);

            System.out.println("\nProcess complete! Report logs successfully compiled and written.");
            System.out.println("Output File Destination Location: " + dmv.getOutputFileName());

        } catch (IOException e) {
            System.out.println("An I/O exception occurred while processing the files: " 
            + e.getMessage());
        }
    }
}