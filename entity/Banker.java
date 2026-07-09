package entity;

import util.Helper;

public class Banker extends User{
   private String employeeId;

    public Banker(String userName, String account, String password) {
        super(userName, account, password);
        setRole("BANKER");
        this.employeeId = Helper.generateEmployeeId();
    }


    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }
}
