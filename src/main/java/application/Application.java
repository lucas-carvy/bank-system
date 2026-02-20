package application;

import entity.*;
import service.AccountTransfer;

import java.util.Locale;
import java.util.Scanner;

public class Application {
    static void main() {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);


        Client[] clients = new Client[2];
        int i;
        for (i = 0;i <= 1;i++) {
            System.out.println("Client name" + i);
            String name = sc.next();
            System.out.println("Client ID" + i);
            Integer ID = sc.nextInt();

            Client client = new Client(name, ID);
            clients[i] = client;
        }


        //JUST FOR TEST!!//////////

            System.out.println("Number client account 1");
            int numberAccount1 = sc.nextInt();
            AbstractAccount abs1 = new SavingsAccount(clients[0], numberAccount1, 100.00);
            AccountsData.accounts.add(abs1);

        System.out.println("Number client account 2");
        int numberAccount2 = sc.nextInt();
        AbstractAccount abs2 = new CheckingAccount(clients[1], numberAccount2, 70.00);
        AccountsData.accounts.add(abs2);




        System.out.println("Quantity to transfer account 1 to 2:");
        double quantity = sc.nextDouble();

        AccountTransfer.TransferMethod(numberAccount1, numberAccount2, quantity);


        System.out.println("Money account 1: " + abs1.getMoneyInAccount() + "    Money account 2: " + abs2.getMoneyInAccount());
        System.out.println(abs1.getTransactionRegisterList().get(0));
        System.out.println(abs2.getTransactionRegisterList().get(0));

        //JUST FOR TEST!!//////////



        sc.close();




        }
    }

