package com.model;
/**
 * HurricaneReliefApplication is the facade for the system. The UI and driver talk to this class
 * instead of reaching into the user, shelter, relief request and hurricane lists directly.
 * @author Fantastic Four
 */
import java.io.IOException;
import java.util.ArrayList;
import java.util.UUID;
/**
 * HurricaneReliefApplication is the facade for the system. The UI and driver talk to this class
 * instead of reaching into the user, shelter, relief request and hurricane lists directly.
 * @author Fantastic Four
 */
import com.location.Address;
import com.location.MapTools;

/**
 * HurricaneReliefApplication is the facade for the system. The UI and driver talk to this class
 * instead of reaching into the user, shelter, relief request and hurricane lists directly.
 * @author Fantastic Four
 */
public class HurricaneReliefApplication {
    private UserList userList;
    private ShelterList shelterList;
    private ReliefRequestList reliefRequestList;
    private User currentUser;

    /**
     * HurricaneReliefApplication constructor loads the lists of users, shelters, relief requests and hurricanes
     */
    public HurricaneReliefApplication() {
        userList = UserList.getInstance();
        shelterList = ShelterList.getInstance();
        reliefRequestList = ReliefRequestList.getInstance();
    }


    /**
     * Logs in and remembers the user if the credentials match.
     * @param username the user's username
     * @param password the user's password
     * @return the login result
     */
     public boolean createAccount(String firstName, String lastName,
            String username, String password, String email,
            String dateOfBirth, String address, String city, String state, 
            String zipCode, String language, boolean isAdmin, UserType userType) {

        return userList.addUser(firstName, lastName, username, password,
                email, dateOfBirth, address, city, state, zipCode, language, isAdmin, userType);
    }
    /**
     * Logs in and remembers the user if the credentials match.
     * @param username the user's username
     * @param password the user's password
     * @return the login result
     */
    public boolean login(String username, String password) {
        User user = userList.getUser(username);
        if (user == null) {
            return false;
        }
        if (user.login(username, password))
            currentUser = user;
        return user.login(username, password);
    }
    /**
     * Logs out the current user.
     * @return true if logout was successful, false otherwise
     */
    public boolean logout() {
        currentUser = null;
        return true;
    }
    /**
     * Creates a new relief request for the current user.
     * @param isIndoors whether the user is indoors
     * @param isMobile whether the user is mobile
     * @param needsMedicalAssistance whether the user needs medical assistance
     * @param stayingHome whether the user is staying home
     * @param hasPet whether the user has a pet
     * @param skillsNeed the skills needed for the relief request
     * @return the created ReliefRequest object
     */
    public ReliefRequest createReliefRequest(User user, boolean isIndoors, boolean isMobile, boolean needsMedicalAssistance, boolean stayingHome, boolean hasPet, Skills skillsNeed) {
        return reliefRequestList.addReliefRequest(user, isIndoors, isMobile, needsMedicalAssistance, stayingHome, hasPet, skillsNeed);
    }
    /**
     * Adds a party member to a relief request.
     * @param request the relief request to which the party member will be added
     * @param name the name of the party member
     * @param yearBorn the year the party member was born
     * @param needsMedicalAssistance whether the party member needs medical assistance
     * @param type the type of being (e.g., PERSON, DOG, CAT)
     */
    public void addPartyMember(ReliefRequest request, String name, String yearBorn, boolean needsMedicalAssistance, Being type) {
        reliefRequestList.addPartyMember(request, name, yearBorn, needsMedicalAssistance, type);
    }
    /**
     * Adds occupants to a shelter.
     * @param shelter the shelter to which occupants will be added
     * @param newOccupants the list of new occupants to add
     */
    public void addShelterOccupants(Shelter shelter, ArrayList<PartyMember> newOccupants) {
        shelterList.addOccupants(shelter, newOccupants);
    }
    /**
     * Finds the closest matching shelter for a relief request based on the number of people and the request details.
     * @param numPeople the number of people in the relief request
     * @param reliefRequest the relief request to match with a shelter
     * @return the closest matching Shelter object, or null if no suitable shelter is found
     */
    public Shelter closestMatchingShelter(int numPeople, ReliefRequest reliefRequest) throws IOException, InterruptedException {
        return ShelterList.getInstance().closestMatchingShelter(numPeople, reliefRequest);
    }

    /**
     * Assigns a relief request to a volunteer.
     * @param numPeople the number of people in the relief request
     * @param reliefRequest the relief request to assign
     * @param volunteer the volunteer to whom the request will be assigned
     * @param isAdmin whether the user is an administrator
     * @return true if the assignment was successful, false otherwise
     */
    public boolean assignReliefRequest(int numPeople, ReliefRequest reliefRequest, Volunteer volunteer, boolean isAdmin) throws InterruptedException {
        return ShelterList.getInstance().assignReliefRequest(numPeople, reliefRequest, volunteer, isAdmin);
    }

    /**
     * getCurrentUser gets the current user
     * @return current user, or null if nobody is logged in
     */
    public User getCurrentUser() {
        return currentUser;
    }

    /**
     * getUser gets the user that matches the input username
     * @param username user username
     * @return a user with matching username as parameter
     */
    public User getUser(String username) {
        return userList.getUser(username);
    }

    /**
     * getUsers returns users
     * @return ArrayList of users
     */
    public ArrayList<User> getUsers() {
        return userList.getUsers();
    }

    /**
     * addUser method adds a user
     * @param firstName user first name
     * @param lastName user last name
     * @param username user username
     * @param password user password
     * @param email user email
     * @param dateOfBirth user birthday
     * @param address user address
     * @param zipCode user zip code
     * @param language user language
     * @param isAdmin checks if user is an administrator
     * @return boolean true if user was added and didn't already exist
     */
    public boolean addUser(String firstName, String lastName, String username, String password,
    String email, String dateOfBirth, String address, String city, String state, String zipCode, String language, boolean isAdmin, UserType userType) {
        return userList.addUser(firstName, lastName, username, password, email,
                dateOfBirth, address, city, state, zipCode, language, isAdmin, userType);
    }

    /**
     * getSuggestedRequest gets the suggested relief request for a volunteer
     * @param volunteer volunteer
     * @return suggested relief request for the volunteer
     */
    public ReliefRequest getSuggestedRequest(Volunteer volunteer) 
    throws IOException, InterruptedException {
        return reliefRequestList.getSuggestedRequest(volunteer);
    }

    /**
     * seeNearbyShelters finds the shelters in the logged in user's zip code
     * @return ArrayList of shelters in the user's zip code (empty if nobody is logged in)
     */
    public ArrayList<Shelter> seeNearbyShelters() {
        if (currentUser == null) {
            return new ArrayList<Shelter>();
        }
        return getSheltersByZip(currentUser.getZipCode());
    }

    /**
     * getSheltersByZip finds the shelters in a zip code
     * @param zipCode zip code to search
     * @return ArrayList of shelters in that zip code
     */
    public ArrayList<Shelter> getSheltersByZip(String zipCode) {
        ArrayList<Shelter> shelters = new ArrayList<>();
        Shelter shelter = shelterList.getShelter("", "", "", zipCode);
        if (shelter != null) {
            shelters.add(shelter);
        }
        return shelters;
    }
    /**
     * getSheltersByCity finds the shelters in a city
     * @param city city to search
     * @return ArrayList of shelters in that city
     */

    public String requestsToString(Volunteer volunteer) throws IOException, InterruptedException {
        return "\nSUGGESTED REQUEST BY LOCATION AND SKILLS NEEDED: \n" + getSuggestedRequest(volunteer).toString() + "\n\nALL REQUESTS: \n" + reliefRequestList.toString();
    }


    // ------------------------------------------------------------------
    // Volunteer actions
    // ------------------------------------------------------------------


    /**
     * acceptRequest lets the logged in volunteer accept a submitted relief request
     * @param id relief request id
     * @return message saying what happened
     */
    public String acceptRequest(UUID id) {
        if (!(currentUser instanceof Volunteer)) {
            return "Only volunteers can accept relief requests.";
        }
        ReliefRequest request = reliefRequestList.getReliefRequestById(id);
        if (request == null) {
            return "Relief request not found.";
        }
        if (request.getStatus() != ReliefRequestStatus.SUBMITTED) {
            return "This relief request has already been accepted.";
        }
        ((Volunteer)currentUser).acceptRequest(request);
        return "Relief request accepted.";
    }

    /**
     * markCompleteRequest lets the logged in admin mark an accepted relief request as complete
     * @param id relief request id
     * @param isAdmin 
     * @return Whether marking as complete was successful
     */
    public String markCompleteRequest(ReliefRequest request, boolean isAdmin) {
        return reliefRequestList.markCompleteRequest(request, isAdmin);
    }
    /**
     * getReliefRequest gets the relief request that matches the input parameters
     * @param address relief request address
     * @param city relief request city
     * @param state relief request state
     * @param zipCode relief request zip code
     * @param submitterFirstName relief request submitter first name
     * @param submitterLastName relief request submitter last name
     * @return a relief request with matching parameters as input
     */
    public ReliefRequest getReliefRequest(String address, String city, String state, String zipCode, String submitterFirstName, String submitterLastName) {
        return reliefRequestList.getReliefRequest(address, city, state, zipCode, submitterFirstName, submitterLastName);
    }
    /**
     * getShelter gets the shelter that matches the input parameters
     * @param address shelter address
     * @param city shelter city
     * @param state shelter state
     * @param zipCode shelter zip code
     * @return a shelter with matching parameters as input
     */
    public Shelter getShelter(String address, String city, String state, String zipCode) {
        return shelterList.getShelter(address, city, state, zipCode);
    }
    /**
     * setNumberOfOccupants sets the number of occupants in a shelter
     * @param shelter shelter to set number of occupants
     * @param numberOfOccupants number of occupants to set
     * @param isAdmin checks if user is an administrator
     */
    public void setNumberOfOccupants(Shelter shelter, int numberOfOccupants, boolean isAdmin) {
        shelter.setNumberOfOccupants(numberOfOccupants, isAdmin);
    }

    /**
     * save saves the users, shelters, relief requests and hurricanes
     * @return true if everything was saved
     */
    public boolean save() {
        boolean saved = userList.save();
        saved = shelterList.save() && saved;
        saved = reliefRequestList.save() && saved;
        return saved;
    }
}
