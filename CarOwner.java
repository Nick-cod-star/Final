import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;
/**
 * This java application represents a car ownerclass which extends the Citizen class 
 * with registration details.
 * @author Cristian Paraschiv
 * @verssion v1.0
 * @since 05/17/2026
 */


public class CarOwner extends Citizen {
    private String license;
    private int month;
    private int year;

    /**
     * Default constructor sett default fields and chaining to the super no-arg constructor.
     */
    public CarOwner() {
        super();
        this.license = "Not Assigned";
        this.month = 0;
        this.year = 0;
    }

    /**
     * Parameterized constructor to initialize ownership profile properties.
     * @param inFirst   The first name.
     * @param inLast    The last name.
     * @param inLicense The vehicle license plate.
     * @param inMonth   The registration month.
     * @param inYear    The registration year.
     */
    public CarOwner(String inFirst, String inLast, String inLicense, int inMonth, int inYear) {
        super(inFirst, inLast);
        this.license = inLicense;
        this.month = inMonth;
        this.year = inYear;
    }

    public void setLicense(String inLicense) {
        this.license = inLicense;
    }

    public String getLicense() {
        return this.license;
    }

    public void setMonth(int inMonth) {
        this.month = inMonth;
    }

    public int getMonth() {
        return this.month;
    }

    public void setYear(int inYear) {
        this.year = inYear;
    }

    public int getYear() {
        return this.year;
    }

    /**
     * The string representation formatting overriddes citizen identities and date pairs side-by-side.
     * * @return Tabbed output alignment record string.
     */
    @Override
    public String toString() {
        return super.toString() + "\t" + license + "\t" + month + "/" + year;
    }
}