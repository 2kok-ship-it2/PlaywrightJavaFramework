package tests;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;

public class DataDriverDemoTest {

    @DataProvider(name="basicData") // multi dimensional array of objects
    public Object[][] basicData(){
        return new Object[][] { {"user1@gmail.com", "password1"}, {"testuser2@gmail.com", "password2"}, {"testuser3@gmail.com", "password3"}};
    }

    @Test(dataProvider = "basicData")
    public void testFillForm(String email, String password){
        System.out.println("Executing test");
        System.out.println(email);
        System.out.println(password);
        System.out.println();
    }


    @DataProvider(name="hashmapData") // multi dimensional array of objects
    public Object[][] hashmapData(){

        HashMap<String, String> user1 = new HashMap<String, String>();
        user1.put("email", "user1@gmail.com");
        user1.put("password", "password1");

        HashMap<String, String> user2 = new HashMap<String, String>();
        user2.put("email", "user2@gmail.com");
        user2.put("password", "password2");

        return new Object[][] { {user1}, {user2}};
    }

    @Test(dataProvider = "hashmapData")
    public void hashmapDataTest(HashMap<String, String> data){

        System.out.println("Using hashmap");
        System.out.println(data.get("email"));
        System.out.println(data.get("password"));
        System.out.println();
    }

    // better to read the data from a json file and create a hash map in a dedicated utility
    @DataProvider(name="jsonData") // multi dimensional array of objects
    public Object[][] jsonData() throws IOException {
        String jsonContent = new String(Files.readAllBytes(
                Paths.get(System.getProperty("user.dir") + "/src/test/resources/testdata_tc1.json")));
        Type type = new TypeToken<List<HashMap<String, String>>>() {
        }.getType();
        List<HashMap<String, String>> list = new Gson().fromJson(jsonContent, type);
        Object[][] table = new Object[list.size()][1];
        for (int i = 0; i < list.size(); i++) {
            table[i][0] = list.get(i);
        }
        return table;

    }


    @Test(dataProvider = "jsonData", groups = "smoke")
    public void jsonDataTest(HashMap<String, String> jsonData){
        System.out.println("Using jsonData");
        System.out.println(jsonData.get("email"));
        System.out.println(jsonData.get("password"));
        System.out.println();
    }
}
