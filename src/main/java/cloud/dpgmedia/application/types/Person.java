package cloud.dpgmedia.application.types;

import cloud.dpgmedia.application.customExceptions.InvalidWishCountException;
import cloud.dpgmedia.application.customExceptions.PersonException;

import java.time.LocalDate;

public class Person {
    private final Integer id;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private Behavior behavior;
    private Double latitude;
    private Double longitude;
    private Integer wishCount;


    public Person(
            Integer id,
            String firstName,
            String lastName,
            LocalDate dateOfBirth,
            Behavior behavior,
            Double latitude,
            Double longitude,
            Integer wishCount
    ) {
        validatePerson(firstName, lastName, dateOfBirth, behavior, latitude, longitude, wishCount);
        this.id = id;
        this.firstName = firstName.trim();
        this.lastName = lastName.trim();
        this.dateOfBirth = dateOfBirth;
        this.behavior = behavior;
        this.latitude = latitude;
        this.longitude = longitude;
        this.wishCount = wishCount;
    }

    public Person(
            String firstName,
            String lastName,
            LocalDate dateOfBirth,
            Behavior behavior,
            Double latitude,
            Double longitude,
            Integer wishCount
    ) {
        this(null, firstName, lastName, dateOfBirth, behavior, latitude, longitude, wishCount);
    }

    public Integer getId() {
        return this.id;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public LocalDate getDateOfBirth() {
        return this.dateOfBirth;
    }

    public Behavior getBehavior() {
        return this.behavior;
    }

    public Double getLatitude() {
        return this.latitude;
    }

    public Double getLongitude() {
        return this.longitude;
    }

    public Integer getWishCount() {
        return this.wishCount;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public void setBehavior(Behavior behavior) {
        this.behavior = behavior;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public void setWishCount(Integer wishCount) {
        this.wishCount = wishCount;
    }

    @Override
    public String toString() {
        return id + ": " + firstName + " " + lastName + ", Date of Birth: " + dateOfBirth + ", behavior: " + behavior + ", coords: " + latitude + "," + longitude + ", wishcount: " + wishCount + "\n";
    }

    private void validatePerson(
            String firstName,
            String lastName,
            LocalDate dateOfBirth,
            Behavior behavior,
            Double latitude,
            Double longitude,
            Integer wishCount
    ) throws PersonException {

        if (firstName == null || firstName.trim().isEmpty())
            throw new PersonException("Empty first name not allowed");
        if (lastName == null || lastName.trim().isEmpty())
            throw new PersonException("Empty last name not allowed");

        if (!firstName.matches("^[a-zA-Z\\-']+$"))
            throw new PersonException("First name can only contain letters, - and '");
        if (!lastName.matches("^[a-zA-Z\\-']+$"))
            throw new PersonException("Last name can only contain letters, - and '");

        if (dateOfBirth == null)
            throw new PersonException("Date of birth cannot be null");

        if (behavior == null)
            throw new PersonException("Behavior cannot be null");

        if (latitude == null || latitude < -90 || latitude > 90)
            throw new PersonException("Invalid latitude");

        if (longitude == null || longitude < -180 || longitude > 180)
            throw new PersonException("Invalid longitude");
    }
}