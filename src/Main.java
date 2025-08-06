import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        // Ölkələr və paytaxtları
        HashMap<String, String> countryToCapital = new HashMap<>();
        countryToCapital.put("Azərbaycan", "Bakı");
        countryToCapital.put("Türkiyə", "Ankara");
        countryToCapital.put("Rusiya", "Moskva");
        countryToCapital.put("Amerika", "Vaşinqton");

        // Paytaxtlar və əhaliləri
        HashMap<String, Integer> capitalToPopulation = new HashMap<>();
        capitalToPopulation.put("Bakı", 2300000);
        capitalToPopulation.put("Ankara", 5600000);
        capitalToPopulation.put("Moskva", 12500000);
        capitalToPopulation.put("Vaşinqton", 700000);

        // Nəticə
        HashMap<String, Integer> result = getCountryPopulation(countryToCapital, capitalToPopulation);

        // Göstər
        for (String country : result.keySet()) {
            System.out.println(country + " - " + result.get(country) + " nəfər");
        }
    }

    public static HashMap<String, Integer> getCountryPopulation(
            HashMap<String, String> countryToCapital,
            HashMap<String, Integer> capitalToPopulation) {

        HashMap<String, Integer> countryToPopulation = new HashMap<>();

        for (String country : countryToCapital.keySet()) {
            String capital = countryToCapital.get(country);
            Integer population = capitalToPopulation.get(capital);
            countryToPopulation.put(country, population);
        }

        return countryToPopulation;
    }
}