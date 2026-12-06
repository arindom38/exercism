public class CarsAssemble {

    public double productionRatePerHour(int speed) {
        double failureRate = switch(speed){
            case 1,2,3,4 -> 0;
            case 5,6,7,8 -> .10;
            case 9 -> .20;
            default -> .23;
        };

        var prodRate = speed * 221;
        return prodRate - (prodRate * failureRate);
    }

    public int workingItemsPerMinute(int speed) {
       return  (int) productionRatePerHour(speed) / 60;
    }
}
