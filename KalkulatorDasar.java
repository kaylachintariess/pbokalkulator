package pbokalkulator;

public class KalkulatorDasar {
    
    private double hasilTerakhir;

    public KalkulatorDasar() {
        this.hasilTerakhir = 0.0;
    }

    public double getHasilTerakhir() {
        return hasilTerakhir;
    }

    protected void setHasilTerakhir(double hasil) {
        this.hasilTerakhir = hasil;
    }
    
    public double tambah(double a, double b) {
        hasilTerakhir = a + b;
        return hasilTerakhir;
    }

    public double tambah(double a, double b, double c) {
        hasilTerakhir = a + b + c;
        return hasilTerakhir;
    }

    public double kurang(double a, double b) {
        hasilTerakhir = a - b;
        return hasilTerakhir;
    }

    public double kali(double a, double b) {
        hasilTerakhir = a * b;
        return hasilTerakhir;
    }

    public double bagi(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Tidak bisa membagi dengan nol");
        }
        hasilTerakhir = a / b;
        return hasilTerakhir;
    }

    public double persen(double a) {
        hasilTerakhir = a / 100.0;
        return hasilTerakhir;
    }

    public String getInfoMode() {
        return "Kalkulator Dasar";
    }
}