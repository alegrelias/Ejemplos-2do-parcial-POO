public class AdapterSensor implements Sensor{
    private DeutchSensor sensorAleman;

    public AdapterSensor(DeutchSensor sensorAleman) {
        this.sensorAleman = sensorAleman;
    }

    @Override
    public double getTeperatura() {
        double fahrenheit = sensorAleman.bekkomenTemperatur();

        return ((fahrenheit - 32) * (5.0 / 9.0));
    }

    @Override
    public double getHumedad() {
       return sensorAleman.bekkomenFeuchtigkeit();
    }
}
