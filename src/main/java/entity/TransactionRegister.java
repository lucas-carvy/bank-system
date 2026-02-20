package entity;

import java.time.Instant;

public class TransactionRegister {

    private Double quantity;
    private Instant time;
    private String action;

    public TransactionRegister(){

    }

    public TransactionRegister(Double quantity, Instant time, String action) {
        this.quantity = quantity;
        this.time = time;
        this.action = action;
    }

    public static TransactionRegister TransactionRegisterAdd(Double quantity, Instant time, String action) {
        return new TransactionRegister(quantity, time, "Added");

    }

    public static TransactionRegister TransactionRegisterRemove(Double quantity, Instant time, String action) {
        return new TransactionRegister(quantity, time, "Removed");

    }


    @Override
    public String toString() {
        return action + quantity + "at" + time;
    }
}
