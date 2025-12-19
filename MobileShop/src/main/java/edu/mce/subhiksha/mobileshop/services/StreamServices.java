package edu.mce.subhiksha.mobileshop.services;

import edu.mce.subhiksha.mobileshop.models.Mobile;
import edu.mce.subhiksha.mobileshop.repositories.MobileRepository;
import edu.mce.subhiksha.mobileshop.utils.BrandFilter;
import edu.mce.subhiksha.mobileshop.utils.PriceFilter;

import java.util.List;
import java.util.Scanner;

public class StreamServices {
    private MobileRepository repo;
    private Scanner scan;
    private List<Mobile> mobiles;

    public StreamServices(){
        repo = new MobileRepository();
        scan = new Scanner(System.in);
        mobiles = repo.readMobiles();
    }
    public void showAllMobiles(){
        for(int index =0;index<mobiles.size();index++)
            System.out.println(mobiles.get(index));

    }
public void filterMobileByBrand(){
    String brand;
    System.out.println("enter Brand Name to Filter:");
    brand = scan.nextLine();
    mobiles.removeIf(new BrandFilter(brand));
    
}
    public void filterMobileByPrice() {
        Double price;
        System.out.println("enter Price to Filter:");
        price = scan.nextDouble();scan.nextLine();
        mobiles.removeIf(new PriceFilter(price));
    }

    }
