package entity;

import java.time.Instant;
import java.util.List;

import static entity.TransactionRegister.TransactionRegisterAdd;

public class CheckingAccount extends AbstractAccount{

    private Double limit = null;

    public CheckingAccount(Client client, Integer numberAccount, Double moneyInAccount) {
        super(client, numberAccount, moneyInAccount);
    }


    public Double getLimit() {
        return limit;
    }

    public void setLimit(Double limit) {
        this.limit = limit;
    }

    @Override
    public void addMoneyInAccount(Double quantity) {
        if(quantity > 0) {
            this.moneyInAccount += quantity;
            transactionRegisterList.add(TransactionRegister.TransactionRegisterAdd(quantity, Instant.now(), null));
        } //else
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
