
package com.Logicalstatements;

import java.util.Scanner;

public class TestDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String yn = "";
        double total_price = 0;

        do {

            System.out.println("Enter Category like Veg/Non-veg/Starters/Drinks :");

            String catg = sc.next().toLowerCase();

            switch (catg) {

            // ================= VEG =================

            case "veg" -> {

                String vyn = "";
                double veg_total_price = 0;

                do {

                    System.out.println("Enter the Item :");
                    System.out.println("pbm, dal, pvm, mtr, pal, chp, shp, mix, kof, chm, dum, vpl");

                    String veg_item = sc.next().toLowerCase();

                    switch (veg_item) {

                    case "pbm" -> {
                        System.out.println("PBM Paneer Butter Masala - Price is : 250/- rs");
                        double pbm_price = 250;
                        veg_total_price += pbm_price;
                    }

                    case "dal" -> {
                        System.out.println("Dal Tadka - Price is : 200/- rs");
                        double dal_price = 200;
                        veg_total_price += dal_price;
                    }

                    case "pvm" -> {
                        System.out.println("Paneer Tikka Masala - Price is : 280/- rs");
                        double pvm_price = 280;
                        veg_total_price += pvm_price;
                    }

                    case "mtr" -> {
                        System.out.println("Matar Paneer - Price is : 240/- rs");
                        double mtr_price = 240;
                        veg_total_price += mtr_price;
                    }

                    case "pal" -> {
                        System.out.println("Palak Paneer - Price is : 230/- rs");
                        double pal_price = 230;
                        veg_total_price += pal_price;
                    }

                    case "chp" -> {
                        System.out.println("Chilli Paneer - Price is : 220/- rs");
                        double chp_price = 220;
                        veg_total_price += chp_price;
                    }

                    case "shp" -> {
                        System.out.println("Shahi Paneer - Price is : 270/- rs");
                        double shp_price = 270;
                        veg_total_price += shp_price;
                    }

                    case "mix" -> {
                        System.out.println("Mix Veg Curry - Price is : 180/- rs");
                        double mix_price = 180;
                        veg_total_price += mix_price;
                    }

                    case "kof" -> {
                        System.out.println("Malai Kofta - Price is : 250/- rs");
                        double kof_price = 250;
                        veg_total_price += kof_price;
                    }

                    case "chm" -> {
                        System.out.println("Chana Masala - Price is : 190/- rs");
                        double chm_price = 190;
                        veg_total_price += chm_price;
                    }

                    case "dum" -> {
                        System.out.println("Dum Veg Biryani - Price is : 300/- rs");
                        double dum_price = 300;
                        veg_total_price += dum_price;
                    }

                    case "vpl" -> {
                        System.out.println("Veg Pulao - Price is : 280/- rs");
                        double vpl_price = 280;
                        veg_total_price += vpl_price;
                    }

                    default -> System.out.println("Entered Item is not available");

                    }

                    System.out.println("Do you want to continue with the Veg Items? Click Y for Yes N for No");
                    vyn = sc.next();

                } while (vyn.equalsIgnoreCase("y"));

                System.out.println("Veg Total Price is : " + veg_total_price);

                total_price += veg_total_price;

            }

            // ================= NON-VEG =================

            case "non-veg" -> {

                String nvyn = "";
                double non_veg_total_price = 0;

                do {

                    System.out.println("Enter the Item :");
                    System.out.println("mdb, cdb, cfb, pdb, fdb, egb, ch65, cfr, tka, mfr, pfr, cmd");

                    String non_veg_item = sc.next().toLowerCase();

                    switch (non_veg_item) {

                    case "mdb" -> {
                        System.out.println("Mutton Dum Biryani - Price is : 500/- rs");
                        double mdb_price = 500;
                        non_veg_total_price += mdb_price;
                    }

                    case "cdb" -> {
                        System.out.println("Chicken Dum Biryani - Price is : 350/- rs");
                        double cdb_price = 350;
                        non_veg_total_price += cdb_price;
                    }

                    case "cfb" -> {
                        System.out.println("Chicken Fry Biryani - Price is : 380/- rs");
                        double cfb_price = 380;
                        non_veg_total_price += cfb_price;
                    }

                    case "pdb" -> {
                        System.out.println("Prawns Dum Biryani - Price is : 450/- rs");
                        double pdb_price = 450;
                        non_veg_total_price += pdb_price;
                    }

                    case "fdb" -> {
                        System.out.println("Fish Dum Biryani - Price is : 400/- rs");
                        double fdb_price = 400;
                        non_veg_total_price += fdb_price;
                    }

                    case "egb" -> {
                        System.out.println("Egg Biryani - Price is : 220/- rs");
                        double egb_price = 220;
                        non_veg_total_price += egb_price;
                    }

                    case "ch65" -> {
                        System.out.println("Chicken 65 - Price is : 280/- rs");
                        double ch65_price = 280;
                        non_veg_total_price += ch65_price;
                    }

                    case "cfr" -> {
                        System.out.println("Chicken Fry - Price is : 300/- rs");
                        double cfr_price = 300;
                        non_veg_total_price += cfr_price;
                    }

                    case "tka" -> {
                        System.out.println("Chicken Tikka - Price is : 320/- rs");
                        double tka_price = 320;
                        non_veg_total_price += tka_price;
                    }

                    case "mfr" -> {
                        System.out.println("Mutton Fry - Price is : 450/- rs");
                        double mfr_price = 450;
                        non_veg_total_price += mfr_price;
                    }

                    case "pfr" -> {
                        System.out.println("Prawns Fry - Price is : 350/- rs");
                        double pfr_price = 350;
                        non_veg_total_price += pfr_price;
                    }

                    case "cmd" -> {
                        System.out.println("Chicken Mandi - Price is : 1550/- rs");
                        double cmd_price = 1550;
                        non_veg_total_price += cmd_price;
                    }

                    default -> System.out.println("Entered Item is not available");

                    }

                    System.out.println("Do you want to continue with Non-veg Items? Click Y for Yes N for No");
                    nvyn = sc.next();

                } while (nvyn.equalsIgnoreCase("y"));

                System.out.println("Non-veg Total Price is : " + non_veg_total_price);

                total_price += non_veg_total_price;

            }

            // ================= STARTERS =================

            case "starters" -> {

                String syn = "";
                double starters_total_price = 0;

                do {

                    System.out.println("Enter the Item :");
                    System.out.println("gobi, vp, fp, mch, pch, vman, chm65, chmnc, chfr, egg65");

                    String starter_item = sc.next().toLowerCase();

                    switch (starter_item) {

                    case "gobi" -> {
                        System.out.println("Gobi Manchurian - Price is : 180/- rs");
                        double gobi_price = 180;
                        starters_total_price += gobi_price;
                    }

                    case "vp" -> {
                        System.out.println("Veg Pakoda - Price is : 120/- rs");
                        double vp_price = 120;
                        starters_total_price += vp_price;
                    }

                    case "fp" -> {
                        System.out.println("French Fries - Price is : 150/- rs");
                        double fp_price = 150;
                        starters_total_price += fp_price;
                    }

                    case "mch" -> {
                        System.out.println("Mushroom 65 - Price is : 220/- rs");
                        double mch_price = 220;
                        starters_total_price += mch_price;
                    }

                    case "pch" -> {
                        System.out.println("Paneer Chilli - Price is : 240/- rs");
                        double pch_price = 240;
                        starters_total_price += pch_price;
                    }

                    case "vman" -> {
                        System.out.println("Veg Manchurian - Price is : 200/- rs");
                        double vman_price = 200;
                        starters_total_price += vman_price;
                    }

                    case "chm65" -> {
                        System.out.println("Chicken 65 - Price is : 280/- rs");
                        double chm65_price = 280;
                        starters_total_price += chm65_price;
                    }

                    case "chmnc" -> {
                        System.out.println("Chicken Manchurian - Price is : 300/- rs");
                        double chmnc_price = 300;
                        starters_total_price += chmnc_price;
                    }

                    case "chfr" -> {
                        System.out.println("Chicken Fry - Price is : 300/- rs");
                        double chfr_price = 300;
                        starters_total_price += chfr_price;
                    }

                    case "egg65" -> {
                        System.out.println("Egg 65 - Price is : 200/- rs");
                        double egg65_price = 200;
                        starters_total_price += egg65_price;
                    }

                    default -> System.out.println("Entered Item is not available");

                    }

                    System.out.println("Do you want to continue with Starters? Click Y for Yes N for No");
                    syn = sc.next();

                } while (syn.equalsIgnoreCase("y"));

                System.out.println("Starters Total Price is : " + starters_total_price);

                total_price += starters_total_price;

            }

            // ================= DRINKS =================

            case "drinks" -> {

                String dyn = "";
                double drinks_total_price = 0;

                do {

                    System.out.println("Enter the Item :");
                    System.out.println("pepesi, coke, sprite, fanta, maaza, thumsup, water, coffee, tea, milkshake, lemonjuice");

                    String drinks_item = sc.next().toLowerCase();

                    switch (drinks_item) {

                    case "pepesi" -> {
                        System.out.println("Pepsi - Price is : 100/- rs");
                        double pepesi_price = 100;
                        drinks_total_price += pepesi_price;
                    }

                    case "coke" -> {
                        System.out.println("Coke - Price is : 80/- rs");
                        double coke_price = 80;
                        drinks_total_price += coke_price;
                    }

                    case "sprite" -> {
                        System.out.println("Sprite - Price is : 70/- rs");
                        double sprite_price = 70;
                        drinks_total_price += sprite_price;
                    }

                    case "fanta" -> {
                        System.out.println("Fanta - Price is : 60/- rs");
                        double fanta_price = 60;
                        drinks_total_price += fanta_price;
                    }

                    case "maaza" -> {
                        System.out.println("Maaza - Price is : 50/- rs");
                        double maaza_price = 50;
                        drinks_total_price += maaza_price;
                    }

                    case "thumsup" -> {
                        System.out.println("Thums Up - Price is : 80/- rs");
                        double thumsup_price = 80;
                        drinks_total_price += thumsup_price;
                    }

                    case "water" -> {
                        System.out.println("Water Bottle - Price is : 20/- rs");
                        double water_price = 20;
                        drinks_total_price += water_price;
                    }

                    case "coffee" -> {
                        System.out.println("Coffee - Price is : 40/- rs");
                        double coffee_price = 40;
                        drinks_total_price += coffee_price;
                    }

                    case "tea" -> {
                        System.out.println("Tea - Price is : 20/- rs");
                        double tea_price = 20;
                        drinks_total_price += tea_price;
                    }

                    case "milkshake" -> {
                        System.out.println("Milkshake - Price is : 120/- rs");
                        double milkshake_price = 120;
                        drinks_total_price += milkshake_price;
                    }

                    case "lemonjuice" -> {
                        System.out.println("Lemon Juice - Price is : 40/- rs");
                        double lemonjuice_price = 40;
                        drinks_total_price += lemonjuice_price;
                    }

                    default -> System.out.println("Entered Item is not available");

                    }

                    System.out.println("Do you want to continue with Drinks? Click Y for Yes N for No");
                    dyn = sc.next();

                } while (dyn.equalsIgnoreCase("y"));

                System.out.println("Drinks Total Price is : " + drinks_total_price);

                total_price += drinks_total_price;

            }

            default -> System.out.println("Entered Category is not available!");

            }

            System.out.println("Do you want to continue with Categories? Click Y for Yes N for No");
            yn = sc.next();

        } while (yn.equalsIgnoreCase("y"));

        System.out.println("================================");
        System.out.println("Total Price : " + total_price);
        System.out.println("Thank You! Visit Again.");

        sc.close();

    }

}