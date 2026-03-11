package utils;

import com.github.javafaker.Faker;

import java.util.Locale;

public class RandomUtils {
    static Faker faker = new Faker(new Locale("ru"));

    static public int getRandomCityIndex(){
        return faker.number().numberBetween(0,14);
    }
    static public int getRandomCategoryIndex(){
        return faker.number().numberBetween(0,94);
    }
    static public String getRandomSearchQuerry(){
        return faker.color().name();
    }
    static public int getRandomSearchQuerryIndex(){
        return faker.number().numberBetween(0,9);
    }
    static public String getRandomBrand(){
        return faker.options().option("Audi", "BWM", "Mercedes-Benz","Mitsubishi","Nissan","Toyota");
    }
    static public String getRandomModel(String brand){
        return switch (brand) {
            case "Audi" -> faker.options().option("A4", "A6", "A8");
            case "BMW" -> faker.options().option("3 series", "5 series", "7 series");
            case "Mercedes-Benz" -> faker.options().option("C-Class", "E-Class", "S-Class");
            case "Mitsubishi" -> faker.options().option("Pajero", "L200", "Pajero Sport");
            case "Nissan" -> faker.options().option("Patrol", "Navara", "Pathfinder");
            case "Toyota" -> faker.options().option("Land Cruiser", "Hilux", "Fortuner");
            default -> null;
        };
    }
    static public String getRandomGeneration(String model){
        return switch (model){
            case "A4" -> faker.options().option("A4 (B9) (2015)", "A4 (B8) (2008)", "A4 (B7) (2004)");
            case "A6" -> faker.options().option("A6 (C8) (2018)", "A6 (C7) (2011)", "A6 (C6) (2004)");
            case "A8" -> faker.options().option("A8 (D5) (2018)", "A8 (D4) (2010)", "A8 (D3) (2003)");
            case "3 series" -> faker.options().option("3 series (G20) (2018)", "3 series (F30) (2011)", "3 series (E90) (2005)");
            case "5 series" -> faker.options().option("5 series (G60) (2023)", "5 series (G30) (2017)", "5 series (F18) (2010)");
            case "7 series" -> faker.options().option("7 series (G70) (2022)", "7 series (G11/G12) (2015)", "7 series (F01/F02) (2008)");
            case "C-Class" -> faker.options().option("C-Class (W206) (2021)", "C-Class (W205) (2014)", "C-Class (W204) (2007)");
            case "E-Class" -> faker.options().option("E-Class (W214) (2024)", "E-Class (W213) (2016)", "E-Class (W212) (2009)");
            case "S-Class" -> faker.options().option("S-Class (W223) (2021)", "S-Class (W222) (2013)", "S-Class (W221) (2005)");
            case "Pajero" -> faker.options().option("Pajero (4G) (2006)", "Pajero (3G) (1999)", "Pajero (2G) (1991)");
            case "Pajero Sport" -> faker.options().option("Pajero Sport (3G) (2015)", "Pajero Sport (2G) (2008)", "Pajero Sport (1G) (1997)");
            case "L200" -> faker.options().option("L200 (6G) (2023)", "L200 (5G) (2015)", "L200 (4G) (2006)");
            case "Patrol" -> faker.options().option("Patrol (Y60) (1987)", "Patrol (Y61) (1997)", "Patrol (Y63) (2024)");
            case "Navara" -> faker.options().option("Navara (3G) (2014)", "Navara (2G) (2004)", "Navara (1G) (1997)");
            case "Pathfinder" -> faker.options().option("Pathfinder (3G) (2004)", "Pathfinder (2G) (1995)", "Pathfinder (4G) (2012)");
            case "Land Cruiser" -> faker.options().option("Land Cruiser 300 (2021)", "Land Cruiser 200 (2007)", "Land Cruiser 100 (1998)");
            case "Hilux" -> faker.options().option("Hilux (8G) (2015)", "Hilux (7G) (2005)", "Hilux (6G) (1997)");
            case "Fortuner" -> faker.options().option("Fortuner (2G) (2015)", "Fortuner (1G) (2004)");
            default -> null;
        };
    }

}
