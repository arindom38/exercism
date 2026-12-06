class NeedForSpeed {
    private int distance;
    private int battery;
    private final int speed;
    private final int batteryDrain;
    private static final int NITRO_CAR_SPEED = 50;
    private static final int NITRO_CAR_BATTERY_DRAIN = 4;
    NeedForSpeed(int speed, int batteryDrain) {
        this.speed = speed;
        this.batteryDrain = batteryDrain;
        this.distance = 0;
        this.battery = 100;
    }

    public boolean batteryDrained() {
       return battery < batteryDrain;
    }

    public int distanceDriven() {
       return distance;
    }

    public void drive() {
        if(!batteryDrained()){
            distance += speed;
            battery -= batteryDrain;
        }
    }

    public  int getSpeed(){
        return speed;
    }

    public int getBatteryDrain(){
        return batteryDrain;
    }

    public static NeedForSpeed nitro() {
        return new NeedForSpeed(NITRO_CAR_SPEED,NITRO_CAR_BATTERY_DRAIN);
    }
}

class RaceTrack {
    private final int distance;
    RaceTrack(int distance) {
        this.distance = distance;
    }

    public boolean canFinishRace(NeedForSpeed car) {
        return Math.ceil((double)distance / car.getSpeed()) * car.getBatteryDrain() <= 100;
    }
}
