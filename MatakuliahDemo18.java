import java.util.Scanner;

public class MatakuliahDemo18 {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah mata kuliah : ");
        int jumlah = sc.nextInt();

        Matakuliah18[] arrayOfMatakuliah = new Matakuliah18[jumlah];
        String kode, nama, dummy;
        int sks, jumlahJam;

        for (int i = 0; i < arrayOfMatakuliah.length; i++) {
            arrayOfMatakuliah[i] = new Matakuliah18();
            System.out.println("Data Matakuliah ke-" + (i+1));
            arrayOfMatakuliah[i].tambahData(sc);
            System.out.println("----------------------");
        }

        for (int i = 0 ; i < arrayOfMatakuliah.length ; i++) {
            System.out.println("Data Matakuliah ke-"+(i+1));
            arrayOfMatakuliah[i].cetakInfo();
        }
     }
}
