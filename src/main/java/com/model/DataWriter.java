package com.model;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

/**
 * DataWriter class handles saving data to JSON files.
 *
 * @author Fantastic Four
 */
public class DataWriter extends DataConstants {
    private static boolean writeJSONFile(String fileName, JSONArray jsonArray) {
        try (FileWriter file = new FileWriter(fileName)) {
            file.write(jsonArray.toJSONString());
            file.flush();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

/**
 * Saves the list of users to a JSON file.
 *
 * @return true if the save operation was successful, false otherwise
 */
@SuppressWarnings({"rawtypes", "unchecked"}) // JSONArray from json-simple extends raw ArrayList.
public static boolean saveUsers() {
    UserList userList = UserList.getInstance();

    if (userList == null || userList.getUsers() == null) {
        return false;
    }

    ArrayList<User> users = userList.getUsers();
    JSONArray jsonUsers = new JSONArray();

    for (User user : users) {
        if (user != null) {
            jsonUsers.add(getUserJSON(user));
        }
    }

    return writeJSONFile(USER_FILE_NAME, jsonUsers);
}
/**
     * Saves the list of shelters to a JSON file.
     *
     * @return true if the save operation was successful, false otherwise
     */
    @SuppressWarnings({"rawtypes", "unchecked"}) // JSONArray from json-simple extends raw ArrayList.
    public static boolean saveShelters() {
        ShelterList shelterList = ShelterList.getInstance();
        ArrayList<Shelter> shelters = shelterList.getShelters();
        JSONArray jsonShelters = new JSONArray();

        for(int i = 0; i < shelters.size(); i++) {
            jsonShelters.add(getShelterJSON(shelters.get(i)));
        }

        try(FileWriter file = new FileWriter(SHELTER_FILE_NAME)) {
            file.write(jsonShelters.toJSONString());
            file.flush();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }

    }
    /**
     * Saves the list of relief requests to a JSON file.
     *
     * @return true if the save operation was successful, false otherwise
     */
    @SuppressWarnings({"rawtypes", "unchecked"}) // JSONArray from json-simple extends raw ArrayList.
    public static boolean saveReliefRequests() {
        ReliefRequestList reliefRequestList = ReliefRequestList.getInstance();
        ArrayList<ReliefRequest> reliefRequests = reliefRequestList.getReliefRequests();
        JSONArray jsonRequests = new JSONArray();
        for (int i = 0; i < reliefRequests.size(); ++i ) {
            jsonRequests.add(getReliefRequestJSON(reliefRequests.get(i)));
        }
        try(FileWriter file = new FileWriter(RELIEF_REQUEST_FILE_NAME)) {
            file.write(jsonRequests.toJSONString());
            file.flush();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Saves all data (users, shelters, and relief requests) to their respective JSON files.
     *
     * @return true if all save operations were successful, false otherwise
     */
    @SuppressWarnings({"rawtypes", "unchecked"}) // JSONArray from json-simple extends raw ArrayList.
    public static JSONObject getShelterJSON(Shelter shelter) {
        JSONObject shelterDetails = new JSONObject();
        ArrayList<String> shelterResources = convertShelterResources(shelter.getShelterResources());
        JSONArray occupantArr = new JSONArray();
        ArrayList<PartyMember> partyMembers = shelter.getOccupants();
        for (int i = 0; i < partyMembers.size(); ++i) {
            occupantArr.add(getPartyMemberJSON(partyMembers.get(i)));
        }
        shelterDetails.put(SHELTER_UUID, shelter.getId().toString());
        shelterDetails.put(SHELTER_ADDRESS, shelter.getAddress());
        shelterDetails.put(SHELTER_CITY, shelter.getCity());
        shelterDetails.put(SHELTER_STATE, shelter.getState());
        shelterDetails.put(SHELTER_ZIP_CODE, shelter.getZipCode());
        shelterDetails.put(SHELTER_SHELTER_TYPE, shelter.getShelterType().str);
        shelterDetails.put(SHELTER_SHELTER_STATUS, shelter.getShelterStatus().str);
        shelterDetails.put(SHELTER_SHELTER_RESOURCES, shelterResources);
        shelterDetails.put(SHELTER_VISUAL_DESCRIPTION, shelter.getVisualDescription());
        shelterDetails.put(SHELTER_NUMBER_OF_OCCUPANTS, Integer.toString(shelter.getNumberOfOccupants()));
        shelterDetails.put(SHELTER_MAX_NUMBER_OF_OCCUPANTS, Integer.toString(shelter.getMaxNumberOfOccupants()));
        shelterDetails.put(SHELTER_MEDICAL_STAFF_AVAILABLE, Boolean.toString(shelter.getMedicalStaffAvailable()));
        shelterDetails.put(SHELTER_OCCUPANTS, occupantArr);
        return shelterDetails;
    }

    /**
     * Converts a list of ShelterResources into a list of strings.
     *
     * @param shelterResources the list of ShelterResources
     * @return a list of strings representing the shelter resources
     */
    private static ArrayList<String> convertShelterResources(ArrayList<ShelterResources> shelterResources) {
        ArrayList<String> shelterResourcesStr = new ArrayList<String>();
        for (int i = 0; i < shelterResources.size(); ++i) {
            shelterResourcesStr.add(shelterResources.get(i).name());
        }
        return shelterResourcesStr;
    }
    /**
     * Saves all data (users, shelters, and relief requests) to their respective JSON files.
     *
     * @return true if all save operations were successful, false otherwise
     */
    @SuppressWarnings({"rawtypes", "unchecked"}) // JSONObject from json-simple extends raw HashMap.
    public static JSONObject getUserJSON(User user) {
        JSONObject userDetails = new JSONObject();
        userDetails.put(USER_UUID, user.getUuid().toString());
        userDetails.put(USER_FIRST_NAME, user.getFirstName());
        userDetails.put(USER_LAST_NAME, user.getLastName());
        userDetails.put(USER_USERNAME, user.getUsername());
        userDetails.put(USER_PASSWORD, user.getPassword());
        userDetails.put(USER_EMAIL, user.getEmail());
        userDetails.put(USER_DATE_OF_BIRTH, user.getDateOfBirth());
        userDetails.put(USER_ADDRESS, user.getAddress());
        userDetails.put(USER_ZIP_CODE, user.getZipCode());
        userDetails.put(USER_CITY, user.getCity());
        userDetails.put(USER_STATE, user.getState());
        userDetails.put(USER_LANGUAGE, user.getLanguage());
        userDetails.put(USER_IS_ADMIN, Boolean.toString(user.isAdmin()));
        userDetails.put(USER_USER_TYPE, user.getUserType().str);
        if (user.getUserType().str.equals("VOLUNTEER")) {
            Volunteer volunteer = (Volunteer) user;
            userDetails.put(VOLUNTEER_SKILLS, volunteer.getSkills().str);
            userDetails.put(VOLUNTEER_FIRST_RESPONDER, Boolean.toString(volunteer.isFirstResponder()));
            userDetails.put(VOLUNTEER_CAN_SWIM, Boolean.toString(volunteer.canSwim()));
            userDetails.put(VOLUNTEER_IS_SHELTER_OWNER, Boolean.toString(volunteer.isShelterOwner()));
        }
        return userDetails;
    }
    /**
     * Saves all data (users, shelters, and relief requests) to their respective JSON files.
     *
     * @return true if all save operations were successful, false otherwise
     */
    @SuppressWarnings({"rawtypes", "unchecked"}) // JSONArray from json-simple extends raw ArrayList.
    public static JSONObject getReliefRequestJSON(ReliefRequest request) {
        JSONObject requestDetails = new JSONObject();
        JSONArray partyMemberArr = new JSONArray();
        ArrayList<PartyMember> partyMembers = request.getPartyMembers();
        for (int i = 0; i < partyMembers.size(); ++i) {
            partyMemberArr.add(getPartyMemberJSON(partyMembers.get(i)));
        }
        requestDetails.put(RELIEF_REQUEST_USER_UUID, request.getUserUuid().toString());
        requestDetails.put(RELIEF_REQUEST_UUID, request.getUuid().toString());
        requestDetails.put(RELIEF_REQUEST_ADDRESS, request.getAddress());
        requestDetails.put(RELIEF_REQUEST_CITY, request.getCity());
        requestDetails.put(RELIEF_REQUEST_STATE, request.getState());
        requestDetails.put(RELIEF_REQUEST_ZIP_CODE, request.getZipCode());
        requestDetails.put(RELIEF_REQUEST_PARTY_MEMBERS, partyMemberArr);
        requestDetails.put(RELIEF_REQUEST_IS_INDOORS, Boolean.toString(request.getIsIndoors()));
        requestDetails.put(RELIEF_REQUEST_IS_MOBILE, Boolean.toString(request.getIsMobile()));
        requestDetails.put(RELIEF_REQUEST_NEEDS_MEDICAL_ASSISTANCE, Boolean.toString(request.getNeedsMedicalAssistance()));
        requestDetails.put(RELIEF_REQUEST_STATUS, request.getStatus().str);
        requestDetails.put(RELIEF_REQUEST_ESTIMATED_ARRIVAL_MINUTES, Integer.toString(request.getEstimatedArrivalMinutes()));
        requestDetails.put(RELIEF_REQUEST_STAYING_HOME, Boolean.toString(request.getIsStayingHome()));
        requestDetails.put(RELIEF_REQUEST_HAS_PET, Boolean.toString(request.getHasPet()));
        requestDetails.put(RELIEF_REQUEST_SKILLS_NEED, request.getSkillsNeed().str);
        return requestDetails;
    }
    /**
     * Converts a PartyMember object into a JSONObject.
     *
     * @param partyMember the PartyMember object
     * @return a JSONObject representing the party member
     */
    @SuppressWarnings({"rawtypes", "unchecked"}) // JSONObject from json-simple extends raw HashMap.
    private static JSONObject getPartyMemberJSON(PartyMember partyMember) {
        JSONObject partyMemberDetails = new JSONObject();
        partyMemberDetails.put(PARTY_MEMBER_NAME, partyMember.getName());
        partyMemberDetails.put(PARTY_MEMBER_YEAR_BORN, partyMember.getYearBorn());
        partyMemberDetails.put(PARTY_MEMBER_NEEDS_MEDICAL_ASSISTANCE, Boolean.toString(partyMember.needsMedicalAssistance()));
        partyMemberDetails.put(PARTY_MEMBER_TYPE, partyMember.getType().str);
        return partyMemberDetails;
    }

}