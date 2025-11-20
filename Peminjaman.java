import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Buku {
    private final String isbn;
    private final String judul;

    public Buku(String isbn, String judul) {
        this.isbn = isbn;
        this.judul = judul;
    }

    public String getIsbn() { return isbn; }
    public String getJudul() { return judul; }
}

class Mahasiswa {
    private final String nim;
    private final String nama;
    private final List<Buku> pinjaman = new ArrayList<>();

    public Mahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
    }

    public String getNim() { return nim; }
    public String getNama() { return nama; }

    public void pinjam(Buku b) {
        if (b != null) pinjaman.add(b);
    }

    public List<Buku> getPinjaman() {
        return new ArrayList<>(pinjaman);
    }
}

public class Peminjaman {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("======================================================");
        System.out.print("Nim     : ");
        String nim = in.nextLine().trim();
        System.out.print("Nama    : ");
        String nama = in.nextLine().trim();

        Mahasiswa m = new Mahasiswa(nim, nama);

        while (true) {
            System.out.print("Tambah buku? (y/n): ");
            String jaw = in.nextLine().trim().toLowerCase();
            if (!jaw.equals("y")) break;

            System.out.print("No ISBN : ");
            String isbn = in.nextLine().trim();
            System.out.print("Judul    : ");
            String judul = in.nextLine().trim();

            m.pinjam(new Buku(isbn, judul));
            System.out.println("Buku ditambahkan.");
        }

        // cetak hasil
        System.out.println();
        System.out.println("======================================================");
        System.out.println();
        System.out.println("Nim     : " + m.getNim());
        System.out.println("Nama    : " + m.getNama());
        System.out.println();
        printTable(m.getPinjaman());
        in.close();
    }

    private static void printTable(List<Buku> daftar) {
        int noW = 4;
        int isbnW = 36;
        int judulW = 80;

        String sep = repeat("-", noW + isbnW + judulW + 10);
        System.out.println(sep);
        String header = String.format("| %-2s | %-"+(isbnW-2)+"s | %-"+(judulW-2)+"s |",
                "No", "Isbn", "Judul");
        System.out.println(header);
        System.out.println(sep);

        int no = 1;
        for (Buku b : daftar) {
            // wrap long text minimally: here we print single line truncated if too long
            String isbn = truncate(b.getIsbn(), isbnW-2);
            String judul = truncate(b.getJudul(), judulW-2);
            System.out.printf("| %2d | %-"+(isbnW-2)+"s | %-"+(judulW-2)+"s |%n", no++, isbn, judul);
        }

        System.out.println(sep);
    }

    private static String repeat(String s, int count) {
        StringBuilder sb = new StringBuilder(count);
        for (int i = 0; i < count; i++) sb.append(s);
        return sb.toString();
    }

    private static String truncate(String s, int max) {
        if (s == null) return "";
        return s.length() <= max ? s : s.substring(0, max-3) + "...";
    }
}