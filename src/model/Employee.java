/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author yessm
 */
public class Employee extends Person implements Logable {

    private final int employeeId = 123;
    private final String password = "test";

    public Employee(String name) {
        super(name);
    }

    

    @Override
    public boolean login(int user, String pw) {
        if (user == 123 && pw.equals("test")) {
            return true;
        } else {
            return false;
        }

    }
}
