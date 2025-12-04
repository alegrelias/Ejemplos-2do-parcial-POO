public class DeutchSensor {
    private double temperatur, feuchtigkeit;

    public DeutchSensor(double temperatur, double feuchtigkeit) {
        this.temperatur = temperatur;
        this.feuchtigkeit = feuchtigkeit;
    }

    public double bekkomenTemperatur(){
        return temperatur;
    }

    public double bekkomenFeuchtigkeit(){
        return feuchtigkeit;
    }
}
