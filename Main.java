import java.util.Scanner;

class Mahasiswa {
    String nim, nama;
    int nilai;
    char grade;

    Mahasiswa(String nim, String nama, int nilai) {
        this.nim = nim;
        this.nama = nama;
        this.nilai = nilai; 
        this.grade = hitungGrade();
    }

    char hitungGrade() {
        if (nilai >= 80 && nilai <= 100) return  'A';
        else if (nilai >= 70 ) return  'B';
        else if (nilai >= 60 ) return  'C';
        else if (nilai >= 50 ) return  'D';
        else if (nilai >= 0 ) return  'E';
        else return 'X';
    }


    void tampil() {
        if (grade == 'X') {
            System.out.println("Input nilai anda salah"); 
        } else {
            System.out.println("NIM  " + nim);
            System.out.println("Nama " + nama);
            System.out.println("Nilai" + nilai);
            System.out.println("Grade" + grade);
            System.out.println("==================================");

        }
    }
}

public class Main  {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Jumlah Mahasiswa: ");
        int n = input.nextInt();
        input.nextLine();

        Mahasiswa[] mhs = new Mahasiswa[n];

        int totalNilai = 0;
        int lulus = 0, tidakLulus = 0;
        int ountA = 0, countB = 0;
        int validData = 0; // 

        for (int i = 0; i < n; i++) {
            System.out.println("\nData Mahasiswa ke-" + (i + 1));

            System.out.println("NIM  : ");
            String nim = input.nextLine();

            System.out.println("Nama :");
            String nama = input.nextLine();

            System.out.println("Nilai :");
            int nilai = input.nextInt();
            input.nextLine();

            mhs[i] = new Mahasiswa(nim, nama, nilai);
            mhs[i].tampil();

            // hanya proses jika nilai valid
            if (nilai >=  0 && nilai <= 100){
                totalNilai += nilai;
                validData++;

                if (mhs[i].grade =='A') countB++;
                else if (mhs[i].grade =='B') countB++;

                if (mhs[i].grade == 'A' || mhs[i].grade == 'B' || mhs[i].grade == 'C'){
                    lulus++;
                } else{
                    tidakLulus++;

                }

            }
        }
        
        double rata =0;
        if (validData > 0){
            rata = (double) totalNilai / validData;
        }

        System.out.println("\nJumlah Mahasiswa: " + n);
        System.out.println("Jumlah Mahasiswa yg Lulus: " + lulus);
        System.out.println("Jumlah Mahasiswa yg Tidak Lulus: " + tidakLulus);
        System.out.println("Jumlah Mahasiswa dengan Nilai A: " + countB);
        System.out.println("Jumlah Mahasiswa dengan Nilai B: " + countB);
        System.out.println("Rata-rata nilai mahasiswa: " + rata);

        input.close();

    }
}