package staticKeywordsCode;

class Employee {

    int employeeId;
    String employeeName;
    static String companyName = "KtsTechAi";

    Employee(int id, String name) {
        employeeId = id;
        employeeName = name;
    }

    void display() {
        System.out.println(employeeId + " " + employeeName + " " + companyName);
    }
}

