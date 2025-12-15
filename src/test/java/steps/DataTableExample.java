package steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.DataTableType;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;


import java.util.List;
import java.util.Map;

public class DataTableExample {

    @Given("^When user enters username and password$")
    public void getAsMapWithHeaders(DataTable dataTableasMap) {
        List<Map<String, String>> datatableMap = dataTableasMap.asMaps(String.class, String.class);
        for (Map<String, String> m : datatableMap) {
            System.out.println(m.get("username"));
            System.out.println(m.get("password"));
        }
    }

    @Given("When user enters username and password using DirectlyMap")
    public void getAsMapWithHeaderswithDirectMap(List<Map<String, String>> map) {
        //List<Map<String, String>> datatableMap = dataTableasMap.asMaps(String.class, String.class);
        for (Map<String, String> m : map) {
            System.out.println(m.get("username1"));
            System.out.println(m.get("password1"));
        }
    }


    @Given("^When user enters username and password without Header$")
    public void getAsMapWithHeaders2D(List<List<String>> list) {
        //List<Map<String, String>> datatableMap = dataTableasMap.asMaps(String.class, String.class);
        for (List<String> m : list) {
            System.out.println(m.get(0));
            System.out.println(m.get(1));
        }
    }

    @Given("^When user enters username and password without Header with DataTble$")
    public void getAsMapWithHeaders2DwithDatatable(DataTable dataTable) {
        List<List<String>> list = dataTable.asLists(String.class);
        //List<Map<String, String>> datatableMap = dataTableasMap.asMaps(String.class, String.class);
        for (List<String> m : list) {
            System.out.println(m.get(0));
            System.out.println(m.get(1));
        }
    }

    @Given("^When user enters username and password with header$")
    public void getAsMapWithHeaderswithHeader(List<Map<String, String>> list) {
        //List<Map<String, String>> datatableMap = dataTableasMap.asMaps(String.class, String.class);
        for (Map<String, String> m : list) {
            System.out.println(m.get("username"));
            System.out.println(m.get("password"));
        }
    }

    @Given("^When user enters username and password with header and datatble$")
    public void getAsMapWithHeaderswithHeaderandDatatable(DataTable dataTable) {
        List<Map<String, String>> datatableMap = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> m : datatableMap) {
            System.out.println(m.get("username"));
            System.out.println(m.get("password"));
        }
    }

    @When("User enters login details")
    public void user_enters_login_details(DataTable dataTable) {
        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);

        String username = data.get(0).get("username");
        String password =data.get(0).get("password");
        System.out.println("Username: " + username + ", Password: " + password);
    }

    // Register the DataTableType
    @DataTableType
    public User userEntrya(Map<String, String> entry) {
        return new User(
                entry.get("userName"),
                entry.get("password"),
                Integer.parseInt(entry.get("rollNo")),
                Boolean.parseBoolean(entry.get("isCheck"))
        );
    }


    @Given("the following users exist")
    public void the_following_users_exist(DataTable dataTable) {
        // Convert DataTable to list of custom objects
        List<User> users = dataTable.asList(User.class);

        // Print to verify
        for (User user : users) {
            System.out.println(user.getUserName());
            System.out.println(user.getPassword());
            System.out.println(user.getRollNo());
            System.out.println(user.isCheck());
        }
    }

}
