package com.model;
import java.io.IOException;
import java.util.ArrayList;
import java.util.UUID;

import com.location.Address;
import com.location.MapTools;


/**
 * ReliefRequestList class contains a list of the relief requests
 * @author Fantastic Four
 */
public class ReliefRequestList {
    private static ReliefRequestList reliefRequestList;

    private ArrayList<ReliefRequest> reliefRequests;

    /**
     * ReliefRequestList constructor creates relief request list
     */
    private ReliefRequestList() {
        ArrayList<ReliefRequest> loaded = DataLoader.getReliefRequests();
        if (loaded != null) {
            this.reliefRequests = loaded;
        }
    }

    /**
     * getInstance gets an instance of relief request
     * @return ReliefRequestList representing instance of relief request
     */
    public static ReliefRequestList getInstance() {
        if (reliefRequestList == null) {
            reliefRequestList = new ReliefRequestList();
        }
        return reliefRequestList;
    }

    /**
     * getReliefRequests method gets the relief requests 
     * @return arrayList of relief requests
     */
    public ArrayList<ReliefRequest> getReliefRequests() {
        return this.reliefRequests;
    }

    /**
     * getReliefRequestById gets the relief request that matches the prodived id
     * @param id relief request uuid
     * @return relief request associated with specific uuid
     */
    public ReliefRequest getReliefRequestById(UUID id) {
        for (ReliefRequest request : reliefRequests) {
            if (request.getUuid().equals(id)) {
                return request;
            }
        }
        return null;
    }

    /**
     * getReliefRequest gets the relief request 
     * @param address user address
     * @param city user city
     * @param state user state
     * @param zipCode user zip code
     * @param submitterFirstName first name of person submitting request
     * @param submitterLastName last name of person submitting request
     * @return relief request matching given parameters
     */
    public ReliefRequest getReliefRequest(String address, String city, String state, String zipCode, String submitterFirstName, String submitterLastName) {
        for ( ReliefRequest reliefRequest : reliefRequests ) {
            if ( reliefRequest.getAddress().equals(address) && 
            reliefRequest.getCity().equals(city) && reliefRequest.getState().equals(state) && 
            reliefRequest.getZipCode().equals(zipCode) && reliefRequest.getUser().getFirstName().equals(submitterFirstName) && reliefRequest.getUser().getLastName().equals(submitterLastName)) 
                return reliefRequest;
        }
        return null;
    }

    public int getReliefRequestsComplete(ReliefRequestStatus status, Volunteer volunteer) {
        int num = 0;
        for (ReliefRequest reliefRequest : reliefRequests) {
            if (reliefRequest.getStatus().equals(ReliefRequestStatus.COMPLETED) && volunteer.getUuid().equals(reliefRequest.getAssignedVolunteerID())) {
                num += 1;
            }
        }
        return num;
    }

    public int getReliefRequestsOpen(ReliefRequestStatus status) {
        int num = 0;
        for (ReliefRequest reliefRequest : reliefRequests) {
            if (reliefRequest.getStatus().equals(ReliefRequestStatus.SUBMITTED)) {
                num += 1;
            }
        }
        return num;
    }

    public int getNumPeople(ReliefRequest request) {
        return Integer.parseInt(request.getNumPeople());
    }

    /**
     * Gives suggested request based on location
     * @param User the user who needs a suggested request
     */
    public ReliefRequest getSuggestedRequest(Volunteer volunteer) // only Volunteers need a suggested request
            throws IOException, InterruptedException {
        String address = volunteer.getAddress();
        String city = volunteer.getCity();
        String state = volunteer.getState();
        String zipCode = volunteer.getZipCode();
        Address userAddress = new Address(address, city, state, zipCode);
        // first select requests with needed Skills that match the Volunteer's 
        ArrayList<ReliefRequest> matchingRequests = matchingSkillReliefRequest(volunteer.getSkills());
        if (matchingRequests.isEmpty())
            return null;
        Address[] addresses = ReliefRequestAddresses(matchingRequests);
        MapTools mapTools = MapTools.getInstance();
        // then select the closest address out of the matching requests
        Address closestAddress = mapTools.findClosestAddress(userAddress, addresses);
        ReliefRequest matchingRequest = getReliefRequest(closestAddress);
        return matchingRequest;
    }

    /**
     * addReliefRequest adds relief requests to the arraylist
     * @param requestWriter user writing request
     * @param address user address
     * @return boolean of if request was added or not
     */
    public ReliefRequest addReliefRequest(User user, boolean isIndoors, boolean isMobile, boolean needsMedicalAssistance, boolean stayingHome, boolean hasPet, Skills skillsNeed) {
        ReliefRequest request = new ReliefRequest(user.getUuid(), user.getAddress(), user.getCity(), user.getState(), user.getZipCode(), isIndoors, isMobile, needsMedicalAssistance, ReliefRequestStatus.SUBMITTED, 0, stayingHome, hasPet, skillsNeed);
        reliefRequests.add(request);
        return request;
    }

    /**
     * addReliefRequest adds an already-built relief request to the list
     * @param request the relief request to add
     * @return boolean true if the request was added (false if it was already in the list)
     */
    public boolean addReliefRequest(ReliefRequest request) {
        if (request == null || getReliefRequestById(request.getUuid()) != null) {
            return false;
        }
        reliefRequests.add(request);
        if (!DataWriter.saveReliefRequests()) {
            reliefRequests.remove(request);
            return false;
        }
        return true;
    }

    public boolean hasReliefRequest(User user) {
        for (ReliefRequest reliefRequest : reliefRequests) {
            if (user != null && user.getUuid().equals(reliefRequest.getUserUuid())) {
                return true;
            } 
        }
        return false;
    }

    /**
     * removeReliefRequest removes requests from the arrayList
     * @param id user uuid
     * @return boolean if request was properly removed
     */
    public boolean removeReliefRequest(ReliefRequest request) {
        if (request == null) {
            return false;
        }
        return reliefRequests.remove(request);
    }

    /**
     * addPartyMember adds a user to the relief request
     * @param user account user
     * @return boolean based on if party member was correctly added
     */
    public void addPartyMember(ReliefRequest request, String name, String yearBorn, boolean needsMedicalAssistance, Being type) {
        ArrayList<PartyMember> partyMembers = request.getPartyMembers();
        partyMembers.add(new PartyMember(name, yearBorn, needsMedicalAssistance, type));
        request.setPartyMembers(partyMembers);
    }

    /**
     * markCompleteRequest marks a relief request as completed
     * @param request relief request
     * @param isAdmin checks if the user is an administrator
     * @return boolean based on if the request was marked as completed
     */
    public String markCompleteRequest(ReliefRequest request, boolean isAdmin) {
        if (!isAdmin) {
            return "Error: only admin can mark request as completed!";
        }
        request.setStatus(ReliefRequestStatus.COMPLETED);
        return "Request marked complete";
    }

    /**
     * toString method prints relief request information
     * @return String representing organized relief request information
     */
    public String toString() {
        String str = "";
        for (ReliefRequest reliefRequest : reliefRequests) {
            if (reliefRequest.getStatus() == ReliefRequestStatus.SUBMITTED)
                str += "\n+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++\n" + reliefRequest.toString() + "\n";
        }
        return str;
    }

    /**
     * matchingSkillReliefRequest adds relief requests with that skill to an array list
     * @param skill user skill
     * @return arrayList of relief requests containing given skill
     */
    public ArrayList<ReliefRequest> matchingSkillReliefRequest(Skills skill) {
        ArrayList<ReliefRequest> matchingRequests = new ArrayList<ReliefRequest>();
        for( ReliefRequest reliefRequest : reliefRequests ) {
            if ( reliefRequest.getSkillsNeed() == skill && reliefRequest.getStatus() == ReliefRequestStatus.SUBMITTED ) {
                matchingRequests.add(reliefRequest);
            }
        }
        return matchingRequests;
    }

    /**
     * ReliefRequestAddresses gets the addresses of the relief requests
     * @param reliefRequests relief requests
     * @return array of addresses of the relief requests
     */
    private Address[] ReliefRequestAddresses(ArrayList<ReliefRequest> reliefRequests) {
        Address[] addresses = new Address[reliefRequests.size()];
        for (int i = 0; i < reliefRequests.size(); ++i) {
            ReliefRequest reliefRequest = reliefRequests.get(i);
            addresses[i] = new Address(reliefRequest.getAddress(), reliefRequest.getCity(), reliefRequest.getState(), reliefRequest.getZipCode());
        }
        return addresses;
    }

    /**
     * getReliefRequest gets the relief request based on address
     * @param address user address
     * @return relief request with provided address
     */
    private ReliefRequest getReliefRequest(Address address) {
        for ( ReliefRequest reliefRequest : reliefRequests ) {
            if (reliefRequest.getAddress().equals(address.getStreet()) && reliefRequest.getCity().equals(address.getCity()) && reliefRequest.getState().equals(address.getState()) && reliefRequest.getZipCode().equals(address.getZip())) 
                return reliefRequest;
        }
        return null;
    }

    public ReliefRequest getReliefRequest(User user) {
        for ( ReliefRequest reliefRequest : reliefRequests ) {
            if (reliefRequest.getUserUuid().equals(user.getUuid())) 
                return reliefRequest;
        }
        return null;
    }

    public ReliefRequest getAssignedRequest(User volunteer) {
        for (ReliefRequest request : reliefRequests) {
            if (volunteer.getUuid().equals(request.getAssignedVolunteerID())
                    && request.getStatus() != ReliefRequestStatus.COMPLETED) {
                return request;
            }
        }
        return null;
    }

    /**
     * save method saves the relief requests
     * @return boolean for if the relief requests were properly saved
     */
    public boolean save() {
        return DataWriter.saveReliefRequests();
    }
}