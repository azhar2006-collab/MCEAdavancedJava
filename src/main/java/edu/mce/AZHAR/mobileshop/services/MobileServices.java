package edu.mce.AZHAR.mobileshop.services;


import edu.mce.AZHAR.mobileshop.models.Mobile;
import edu.mce.AZHAR.mobileshop.repositories.MobileRepositories;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;


public class MobileServices {
    private MobileRepositories repo;
    private Scanner Scan;

    public MobileServices() {
        repo = new MobileRepositories();
        Scan = new Scanner(System.in);
    }

    public void readMobiles(){
        List<Mobile> mobiles=repo.readMobiles();
        System.out.printf("%-10s%-15s%-25s%-10s%-15s%n","Id","Brand","Model","year","price");
        for(Mobile mobile :mobiles)

            System.out.println(mobile);

    }
    public void createMobile(){
        Mobile mobile = new Mobile();
        System.out.println("Enter Mobile Brand:"); mobile.setBrand(Scan.nextLine());
        System.out.println("Enter Mobile Model:"); mobile.setModel(Scan.nextLine());
        System.out.println("Enter Mobile Year Launched:"); mobile.setYear_launched(Scan.nextInt()); Scan.nextLine();
        System.out.println("Enter Mobile Price:"); mobile.setPrice(Scan.nextDouble()); Scan.nextLine();
        repo.createMobile(mobile);
        System.out.println("Mobile Created Successfully");

    }
    public void updateMobile(){
        Mobile mobile = new Mobile();
        System.out.println("Enter Mobile Id to Update:");
        mobile.setId(Scan.nextLong());
        Scan.nextLine();

        System.out.println("Enter Updated Brand value:");
        mobile.setBrand(Scan.nextLine());

        System.out.println("Enter Updated Mobile Model value:");
        mobile.setModel(Scan.nextLine());

        System.out.println("Enter Updated Mobile Year Launched value:");
        mobile.setYear_launched(Scan.nextInt());
        Scan.nextLine();

        System.out.println("Enter Updated Mobile Price value:");
        mobile.setPrice(Scan.nextDouble());
        Scan.nextLine();

        repo.updateMobile(mobile);
        System.out.println("Mobile Updated Successfully");
    }

    public void deleteMobile(){
        Long id=0L;
        System.out.println("Enter Mobile Id to Delete:");
        id = Scan.nextLong();
        Scan.nextLine();
        repo.deleteMobile(id);
        System.out.println("Mobile Deleted Successfully");
    }
    public void readMobile(){
        Long id;
        System.out.println("Enter Mobile Id to Delete:");
        id = Scan.nextLong();
        Mobile mobile =repo.readMobile(id);
        System.out.printf("%-10s%-15s%-25s%-10s%-15s%n","ID","Brand,Model,Year,Price");
        System.out.println("Mobile Deleted Successfully");
    }

}

