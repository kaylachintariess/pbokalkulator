package pbokalkulator;

public class KalkulatorScientific extends KalkulatorDasar {

    // Polymorphism: Override method parent
    public String getInfoMode() {
        return "Scientific Mode";
    }

    public double pangkat(double basis, double eksponen) {
        double hasil = Math.pow(basis, eksponen);
        setHasilTerakhir(hasil);
        return hasil;
    }

    public double kuadrat(double a) {
        double hasil = a * a;
        setHasilTerakhir(hasil);
        return hasil;
    }

    public double akarKuadrat(double a) {
        if (a < 0) {
            throw new IllegalArgumentException("Akar bilangan negatif tidak valid");
        }
        double hasil = Math.sqrt(a);
        setHasilTerakhir(hasil);
        return hasil;
    }

    public double logaritma(double a) {
        if (a <= 0) {
            throw new IllegalArgumentException("Log harus lebih dari 0");
        }
        double hasil = Math.log10(a);
        setHasilTerakhir(hasil);
        return hasil;
    }

    public double ln(double a) {
        if (a <= 0) {
            throw new IllegalArgumentException("Ln harus lebih dari 0");
        }
        double hasil = Math.log(a);
        setHasilTerakhir(hasil);
        return hasil;
    }

    public double sin(double derajat) {
        double hasil = Math.sin(Math.toRadians(derajat));
        setHasilTerakhir(hasil);
        return hasil;
    }

    public double cos(double derajat) {
        double hasil = Math.cos(Math.toRadians(derajat));
        setHasilTerakhir(hasil);
        return hasil;
    }

    public double tan(double derajat) {
        if (Math.abs(derajat % 180) == 90) {
            throw new ArithmeticException("tan(" + derajat + "°) tidak terdefinisi");
        }
        double hasil = Math.tan(Math.toRadians(derajat));
        setHasilTerakhir(hasil);
        return hasil;
    }

    public long faktorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Faktorial tidak boleh negatif");
        }
        if (n > 20) {
            throw new IllegalArgumentException("Maksimal faktorial adalah 20!");
        }
        long hasil = 1;
        for (int i = 2; i <= n; i++) {
            hasil *= i;
        }
        setHasilTerakhir(hasil);
        return hasil;
    }

    protected void setHasilTerakhir(double hasil) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}