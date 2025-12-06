package aoc2023.day05;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Almanach {

    private final List<List<Long>> seeds = new ArrayList<>();

    private final List<Page> seedToSoil = new ArrayList<>();

    private final List<Page> soilToFertilizer = new ArrayList<>();

    private final List<Page> fertilizerToWater = new ArrayList<>();

    private final List<Page> waterToLight = new ArrayList<>();

    private final List<Page> lightToTemperature = new ArrayList<>();

    private final List<Page> temperatureToHumidity = new ArrayList<>();

    private final List<Page> humidityToLocation = new ArrayList<>();

    public void addSeedToSoil(Page page) {
        seedToSoil.add(page);
    }

    public void addSoilToFertilizer(Page page) {
        soilToFertilizer.add(page);
    }

    public void addFertilizerToWater(Page page) {
        fertilizerToWater.add(page);
    }

    public void addWaterToLight(Page page) {
        waterToLight.add(page);
    }

    public void addLightToTemperature(Page page) {
        lightToTemperature.add(page);
    }

    public void addTemperatureToHumidity(Page page) {
        temperatureToHumidity.add(page);
    }

    public void addHumidityToLocation(Page page) {
        humidityToLocation.add(page);
    }

    public void addSeed(List<Long> seed) {
        seeds.add(seed);
    }
    public List<Page> getSeedToSoil() {
        return seedToSoil;
    }

    public List<Page> getSoilToFertilizer() {
        return soilToFertilizer;
    }

    public List<Page> getFertilizerToWater() {
        return fertilizerToWater;
    }

    public List<Page> getWaterToLight() {
        return waterToLight;
    }

    public List<Page> getLightToTemperature() {
        return lightToTemperature;
    }

    public List<Page> getTemperatureToHumidity() {
        return temperatureToHumidity;
    }

    public List<Page> getHumidityToLocation() {
        return humidityToLocation;
    }

    public List<List<Long>> getSeeds() {
        return seeds;
    }

    public Long computeLowestLocation() {
        Long lowest = null;
        Map<Long, Long> results = new HashMap<>();

        for (List<Long> seedSets : this.getSeeds()) {
            for (Long seed = seedSets.get(0); seed < seedSets.get(0) + seedSets.get(1); seed++) {
                if (seed == null) {
                    continue;
                }

                //System.out.println("seed " + prettyfy(seed));

                long soil = computePages(seed, seedToSoil);

                long fertilizer = computePages(soil, soilToFertilizer);

                long water = computePages(fertilizer, fertilizerToWater);

                long light = computePages(water, waterToLight);

                long temperature = computePages(light, lightToTemperature);

                long humidity = computePages(temperature, temperatureToHumidity);

                long location = computePages(humidity, humidityToLocation);

                if (lowest == null || location < lowest) {
                    lowest = location;
                }
                //System.out.println();
            }
        }

        return lowest;
    }

    public long computePages(long input, List<Page> pages) {
        for (Page page : pages) {
            if (input >= page.getSource() && input < page.getSource() + page.getRange()) {
                /*System.out.println("input " + prettyfy(input) + " / source " + prettyfy(page.getSource()) + " - " + prettyfy(page.getSource() + page.getRange())
                        + " / range " + prettyfy(page.getRange())
                        + " / destination " + prettyfy(page.getDestination()) + " - " + prettyfy(page.getDestination() + page.getRange())
                        + " / actual " + prettyfy(input + (page.getDestination() - page.getSource())));*/
                return input + (page.getDestination() - page.getSource());
            }
        }

        //System.out.println("input/output " + prettyfy(input));
        return input;
    }

    public String prettyfy(long val) {
        DecimalFormat formatter = new DecimalFormat("#,###");
        return formatter.format(val);
    }
}
