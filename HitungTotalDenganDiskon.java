import java.util.Scanner;
public class HitungTotalDenganDiskon{
    public static void main(String[] args) {
        //Hitung Total Belanja Dengan Diskon dan Kembalian
        //total=harga*jumlahbeli, Diskon, uang, Kembalian = Uang - Total Bayar
        //1.Deklarasi Variabel
        Scanner sc = new Scanner(System.in);
        double total, harga, jumlah, diskon, hasildiskon, uang, kembalian, tobayar;

        //2.input data
        System.out.print("Masukan Uang = ");
        uang=sc.nextDouble();
        System.out.print("Masukan Harga = ");
        harga=sc.nextDouble();
        System.out.print("Masukan Jumlah = ");
        jumlah=sc.nextDouble();
        System.out.print("Masukan Diskon (%) = ");
        diskon=sc.nextDouble();
        //3.proses
        total=harga*jumlah;
        hasildiskon=total*(diskon / 100.0);
        tobayar=total-hasildiskon;
        kembalian=uang-tobayar;
        //4.output
        System.out.println("Total biaya = "+total);
        System.out.println("Diskon Hasil = "+hasildiskon);
        System.out.println("Total bayar = "+tobayar);
        System.out.println("Kembalian = "+kembalian);
    }
}