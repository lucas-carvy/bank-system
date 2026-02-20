package entity;

import java.time.Instant;
import java.util.List;

public class SavingsAccount extends AbstractAccount{


    public SavingsAccount(Client client, Integer numberAccount, Double moneyInAccount) {
        super(client, numberAccount, moneyInAccount);
    }

    @Override
    public void addMoneyInAccount(Double quantity) {
        if(quantity > 0) {
            this.moneyInAccount += quantity;
            transactionRegisterList.add(TransactionRegister.TransactionRegisterAdd(quantity, Instant.now(), null));
        }//else
        // throw new //
    }

    @Override
    public void removeMoneyInAccount(Double quantity) {
        if(quantity > 0) {
            this.moneyInAccount -= quantity;
            transactionRegisterList.add(TransactionRegister.TransactionRegisterRemove(quantity, Instant.now(), null));
        }//else
        // throw new //
    }

}
