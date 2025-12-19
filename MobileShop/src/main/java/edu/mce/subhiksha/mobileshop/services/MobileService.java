package edu.mce.subhiksha.mobileshop.services;

import edu.mce.subhiksha.mobileshop.models.Mobile;
import edu.mce.subhiksha.mobileshop.repositories.MobileRepository;
import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;
import java.util.List;

public class MobileService {
    private MobileRepository repo = null;
    private Scanner scan = null;

    public MobileService(){
        repo = new MobileRepository();
        scan = new Scanner(System.in);
    }
    public void readMobiles(){
        List<Mobile> mobiles = repo.readMobiles();
        System.out.printf("%-10s%-15s%-25s%-10s%-15s\n","Id","Brand","Model","Year","Price");
        for(Mobile mobile:mobiles)
            System.out.println(mobile);
    }
    public void createMobile(){
        Mobile mobile = new Mobile();
        System.out.println("Enter Mobile Brand:");mobile.setBrand(scan.nextLine());
        System.out.println("Enter Mobile Model:");mobile.setModel(scan.nextLine());
        System.out.println("Enter Mobile Year_Launched:");mobile.setYear_Launched(scan.nextInt());scan.nextLine();
        System.out.println("Enter Mobile Price:");mobile.setPrice(scan.nextDouble());scan.nextLine();
        repo.createMobile(mobile);
        System.out.println("Mobile Created Successfully");
    }
    public void updateMobile(){
        Mobile mobile = new Mobile();

        System.out.println("Enter Mobile Id to Update:");mobile.setId(scan.nextLong()); scan.nextLine();
        System.out.println("Enter Updated Brand value:");mobile.setBrand(scan.nextLine());
        System.out.println("Enter Updated Mobile Model value:");mobile.setModel(scan.nextLine());
        System.out.println("Enter Updated Mobile Year Launched value:");mobile.setYear_Launched(scan.nextInt());scan.nextLine();
        System.out.println("Enter Updated Mobile Price value:");mobile.setPrice(scan.nextDouble()); scan.nextLine();
        repo.updateMobile(mobile);
        System.out.println("Mobile Updated Successfully");
    }
    public void deleteMobile(){
        Long id;
        System.out.println("Enter Mobile Id to Delete:");id = scan.nextLong();
        scan.nextLine();
        repo.deleteMobile(id);
        System.out.println("Mobile Deleted successfully");
    }
    public void readMobile(){
        Long id;
        System.out.println("Enter Mobile Id:"); id = scan.nextLong(); scan.nextLine();
        Mobile mobile = repo.readMobile(id);
        System.out.printf("%-10%-15%-25%-10s%-15s\n","Id","Brand", "Model", "Year","Price");
        System.out.println(mobile);
    }
    }


