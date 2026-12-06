public class JedliksToyCar {
    private int distance = 0;
    private int batteryPer = 100;

    public static JedliksToyCar buy() {
        return new JedliksToyCar();
        
    }

    public String distanceDisplay() {
        return String.format("Driven %d meters",distance);
    }

    public String batteryDisplay() {
        return batteryPer > 0 ?  String.format("Battery at %d%%",batteryPer): "Battery empty";
    }

    public void drive() {
        if(batteryPer > 0){
            distance += 20;
            batteryPer--;
        }
    }
}
