package edu.mce.AZHAR.mobileshop;
import edu.mce.AZHAR.mobileshop.models.Mobile;
import edu.mce.AZHAR.mobileshop.services.MobileServices;
import edu.mce.AZHAR.mobileshop.services.StreamServices;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {



    static void main() {
        /*
        MobileServices services = new MobileServices();
        Scanner scan =new Scanner(System.in);
        int choice=0;
        while (choice!=6){
            System.out.println("1.create,2.read all,3.update,4.delete,5.read one. /nEnter your choice");
            choice= scan.nextInt();scan.nextLine();
            switch(choice){
                case 1:services.createMobile();break;
                case 2:services.readMobiles();break;
                case 3:services.updateMobile();break;
                case 4:services.deleteMobile();break;
                case 5:services.readMobile();break;

                default:
                    choice=6;
            }
        }
        System.out.println("EXIT");
        /*
         */

    StreamServices ss = new StreamServices();
    ss.Filtermobilesbybrand()
    ss.showallmobiles();
    }

    }