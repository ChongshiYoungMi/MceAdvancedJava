package edu.mce.subhiksha.mobileshop;

import edu.mce.subhiksha.mobileshop.models.Mobile;
import edu.mce.subhiksha.mobileshop.services.MobileService;
import edu.mce.subhiksha.mobileshop.services.StreamServices;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        /*
        List<Mobile> mobiles = new ArrayList<Mobile>();
        mobiles.add(new Mobile(1001L,"Samsung","Galaxy S24",2024,45000.00));
        mobiles.add(new Mobile(1002L,"Apple","Iphone 16",2025,75000.00));
        mobiles.add(new Mobile(1003L,"Redmi","Note 10",2023,35000.00));

        System.out.printf("%-10s%-15s%-25s%-10s%-15s\n","Id","Brand","Model","Year","Price");

        for(Mobile mobile:mobiles){
            System.out.println(mobile);
        }*/
        /*

        MobileService service = new MobileService();
        Scanner scan = new Scanner(System.in);
        int choice = 0;
        while(choice != 6){
            System.out.println("1.Create, 2.Read All, 3.Update, 4.Delete, 5.Read One, 6.Exit. Enter Your Choice:");
            choice=scan.nextInt(); scan.nextLine();
            switch(choice) {
                case 1: service.createMobile();break;
                case 2: service.readMobiles(); break;
                case 3: service.updateMobile();break;
                case 4: service.deleteMobile(); break;
                case 5: service.readMobile(); break;
                default:
                    choice = 6;

            }

        }

        System.out.println("EXIT");

         */

        StreamServices ss = new StreamServices();
        ss.filterMobileByBrand();
        ss.filterMobileByPrice();
        ss.showAllMobiles();
    }
}


