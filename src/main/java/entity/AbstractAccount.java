package entity;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public abstract class AbstractAccount {

    protected Integer numberAccount;
    protected Double moneyInAccount;
    protected Client client;
    protected List<TransactionRegister> transactionRegisterList = new ArrayList<>();

    public AbstractAccount(Client client, Integer numberAccount, Double moneyInAccount) {
        this.numberAccount = numberAccount;
        this.moneyInAccount = moneyInAccount;
        this.client = client;
    }


    public Integer getNumberAccount() {
        return numberAccount;
    }

    public void setNumberAccount(Integer numberAccount) {
        this.numberAccount = numberAccount;
    }

    public Double getMoneyInAccount() {
        return moneyInAccount;
    }

    public List<TransactionRegister> getTransactionRegisterList() {
        return transactionRegisterList;
    }

    public abstract void addMoneyInAccount(Double quantity);

    public abstract void removeMoneyInAccount(Double quantity);

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        AbstractAccount that = (AbstractAccount) o;
        return Objects.equals(numberAccount, that.numberAccount) && Objects.equals(client, that.client);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numberAccount, client);
    }


}
