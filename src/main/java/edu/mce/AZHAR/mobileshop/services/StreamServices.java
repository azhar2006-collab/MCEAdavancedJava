package edu.mce.AZHAR.mobileshop.services;

import edu.mce.AZHAR.mobileshop.models.Mobile;
import edu.mce.AZHAR.mobileshop.repositories.MobileRepositories;

import java.util.List;
import java.util.Scanner;

public class StreamServices {
    private MobileRepositories repo;
    private Scanner Scan;
    private List<Mobile> mobiles;

    public StreamServices() {
        repo = new MobileRepositories();
        Scan = new Scanner(System.in);
        mobiles = repo.readMobiles();
    }
    public void showallmobiles(){
        for(int index=0;index<mobiles.size();index++)
            System.out.println(mobiles.get(index));
        }

    public void fliterMobilesByBrand(){
        String brand;
        System.out.println("Enter Brand to Fliter:");
        brand=Scan.nextLine();
        mobiles.stream()
                .filter((mobile) -> mobile.getPrice() > price)
                .forEach(System.out::println);

    }
    }

