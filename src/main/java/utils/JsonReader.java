package utils;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.InputStream;
import java.io.InputStreamReader;

public class JsonReader {

    public static Object[][] getLoginData() {
        return readUsers("testdata/users.json");
    }

    public static Object[][] getInvalidLoginData() {
        return readUsers("testdata/invalid-users.json");
    }

    public static Object[][] getEmployeeSearchData() {
        return readUsersWithField("testdata/users.json", "employeeName");
    }

    public static Object[][] getInvalidEmployeeSearchData() {
        return readUsersWithField("testdata/users.json", "invalidEmployeeName");
    }

    public static Object[][] getLastNameData() {
        return readUsersWithField("testdata/users.json", "lastName");
    }
    public static Object[][] getNewEmployeeData() {
        JsonArray jsonArray = readArray("testdata/users.json");
        Object[][] data = new Object[jsonArray.size()][4];
        for (int i = 0; i < jsonArray.size(); i++) {
            JsonObject obj = jsonArray.get(i).getAsJsonObject();
            data[i][0] = obj.get("username").getAsString();
            data[i][1] = obj.get("password").getAsString();
            data[i][2] = obj.get("firstName").getAsString();
            data[i][3] = obj.get("lastName").getAsString();
        }
        return data;
    }
    private static Object[][] readUsers(String path) {
        JsonArray jsonArray = readArray(path);
        Object[][] data = new Object[jsonArray.size()][2];
        for (int i = 0; i < jsonArray.size(); i++) {
            JsonObject obj = jsonArray.get(i).getAsJsonObject();
            data[i][0] = obj.get("username").getAsString();
            data[i][1] = obj.get("password").getAsString();
        }
        return data;
    }

    private static Object[][] readUsersWithField(String path, String field) {
        JsonArray jsonArray = readArray(path);
        Object[][] data = new Object[jsonArray.size()][3];
        for (int i = 0; i < jsonArray.size(); i++) {
            JsonObject obj = jsonArray.get(i).getAsJsonObject();
            data[i][0] = obj.get("username").getAsString();
            data[i][1] = obj.get("password").getAsString();
            data[i][2] = obj.get(field).getAsString();
        }
        return data;
    }

    private static JsonArray readArray(String path) {
        InputStream input = JsonReader.class.getClassLoader().getResourceAsStream(path);
        if (input == null) {
            throw new RuntimeException("JSON file not found: " + path);
        }
        return JsonParser.parseReader(new InputStreamReader(input)).getAsJsonArray();
    }
}