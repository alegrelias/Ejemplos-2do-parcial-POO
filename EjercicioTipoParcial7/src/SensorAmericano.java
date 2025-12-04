public class SensorAmericano implements Sensor{
    private double temperatura, humedad;

    public SensorAmericano(double temperatura, double humedad) {
        this.temperatura = temperatura;
        this.humedad = humedad;
    }

    @Override
    public double getTeperatura() {
        return temperatura;
    }

    @Override
    public double getHumedad() {
        return humedad;
    }
    
}
