import java.util.Arrays;
import java.util.LinkedList;

public class StrukturData {
    public static void main(String[] args) {
        
        System.out.println("======TUGAS 1 STRUKTUR DATA========\n");

        // 1. Variable Float

        Float StrukturBaris = 85.75f;
        System.out.println("1. StrukturBaris (Float) = " + StrukturBaris);

        // 2. Variable String

        String SusunanKataBaru = "Pemrograman Struktur Data Java";
        System.out.println("2. SusunanKataBaru (String) = " + SusunanKataBaru);

        //3. Variable Array 1 Dimensi

        int[] DelapanAngka = {10,12,18,23,33,58,67,82};
        System.out.println("3. DelapanAngka (Array 1 dimensi) = ");
        for (int angka : DelapanAngka){
            System.out.println(angka + "");
        }
        System.out.println();

        // 4. Array 2 Dimensi

        String[][] DuaAngka = {
            {"2", "4", "6"},
            {"8", "10", "12"},
            {"14", "16", "18"}
        };
        System.out.println("4. DuaAngka (Array 2 dimensi) =");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.println(DuaAngka[i][j] + "\t");
            }
            System.out.println();
        }

        // 5. LinkedList

        LinkedList<Integer> UrutanListAngka = new LinkedList<>(
            Arrays.asList(15,28,33,47,59)
        );
        System.out.println("5. LinkedList Urutan List Angka = " + UrutanListAngka);
        System.out.println("\nPROGRAM SELESAI.");
    }
}
