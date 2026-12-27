//Name: Noble Ekpe Thompson
//Student ID: 22444775
//Question2: Inheritance

public class VipBus extends IntercityBus {
    private boolean hasWifi;

    public VipBus(String reg, int capacity, double baseFare, String company, boolean hasWifi){
        super(reg, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }
    @Override
    public double calculateFare(double km){
        return super.calculateFare(km) * 1.5;
    }
    @Override
    public String getDetails(){
        String wifiStatus = hasWifi ? "Yes" : "No";
        return super.getDetails() + " | Wi-fi: " + wifiStatus;
    }
}
