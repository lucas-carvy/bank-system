package service;

import entity.AbstractAccount;
import entity.AccountsData;

public class AccountTransfer {


    public static void TransferMethod(Integer accountNumberOut, Integer accountNumberIn, Double quantity){
        for(AbstractAccount abs : AccountsData.accounts) {
            if (abs.getNumberAccount().equals(accountNumberOut) && abs.getMoneyInAccount() > 0.00 && abs.getMoneyInAccount() > quantity) {
                abs.removeMoneyInAccount(quantity);
            }
        }
            for(AbstractAccount abs2 : AccountsData.accounts) {
                if (abs2.getNumberAccount().equals(accountNumberIn)) {
                    abs2.addMoneyInAccount(quantity);
                }
            }




    }




}
