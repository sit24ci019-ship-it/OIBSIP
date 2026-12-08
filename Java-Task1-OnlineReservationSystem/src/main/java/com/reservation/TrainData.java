package com.reservation;

import java.util.HashMap;
import java.util.Map;

public class TrainData {

    private static final Map<String, String> trains = new HashMap<>();

    static {
        trains.put("12340", "Coalfield Express");
        trains.put("12341", "Agnibina Express");
        trains.put("12342", "Agnibina Express");
        trains.put("12343", "Darjeeling Mail");
        trains.put("12344", "Darjeeling Mail");
        trains.put("12345", "Saraighat Express");
        trains.put("12346", "Saraighat Express");
        trains.put("12347", "Rampurhat Express");
        trains.put("12348", "Rampurhat Express");
    }

    public static String getTrainName(String trainNumber) {
        return trains.get(trainNumber);
    }
}