/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author yessm
 */
public class Client extends Person implements Payable {

    private final int memberId = 456;
    private final Amount balance = new Amount(50.00);

    public Client(String name) {
        super(name);
    }

    public Amount getBalance() {
        return balance;
    }

    @Override
    public boolean pay(Amount amount) {

        double finalValue = this.balance.getValue() - amount.getValue();

        this.balance.setValue(finalValue);

        return finalValue >= 0;
    }

}
