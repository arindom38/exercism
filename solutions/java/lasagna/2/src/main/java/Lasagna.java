public class Lasagna {
    private static final int EXPECTED_MINUTES_IN_OVEN = 40;
    private static final int PREP_TIME_IN_MINUTES_PER_LAYER = 2;
    public int expectedMinutesInOven(){
        return EXPECTED_MINUTES_IN_OVEN;
    }

    public int remainingMinutesInOven(int actualMinuteInOven){
        return expectedMinutesInOven() - actualMinuteInOven;
    }

    public int preparationTimeInMinutes(int layers){
        return layers * PREP_TIME_IN_MINUTES_PER_LAYER;
    }

    public int totalTimeInMinutes(int layers, int minuteInOven){
        return preparationTimeInMinutes(layers) + minuteInOven;
    }
}
