 /**
 * This java application represents citizen in the country of Warner Brothers.
 * @author Cristian Paraschiv
 * @version v1.0
 * @since 05/17/2026
 */
public class Citizen {
    private String firstName;
    private String lastName;

    /**
     * Default constructor initializing name fields to "No Name".
     */
    public Citizen() {
        this.firstName = "No Name";
        this.lastName = "No Name";
    }

    /**
     * Parameterized constructor initializing a citizen with explicit names.
     * * @param inFirst The first name.
     * @param inLast  The last name.
     */
    public Citizen(String inFirst, String inLast) {
        this.firstName = inFirst;
        this.lastName = inLast;
    }

    public void setFirstName(String inFirst) {
        this.firstName = inFirst;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public void setLastName(String inLast) {
        this.lastName = inLast;
    }

    public String getLastName() {
        return this.lastName;
    }

    /**
     * Returns the full name structured as first name followed by last name.
     * * @return Formatted name string.
     */
    @Override
    public String toString() {
        return firstName + " " + lastName;
    }
}