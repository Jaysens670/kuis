import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

// Enum for furniture materials
enum Bahan {
    KAYU("Kayu"),
    BESI("Besi"),
    PLASTIK("Plastik"),
    KACA("Kaca"),
    KULIT("Kulit");
    
    private final String nama;
    
    Bahan(String nama) {
        this.nama = nama;
    }
    
    public String getNama() {
        return nama;
    }
}

// Interface for foldable furniture
interface Lipatable {
    String lipat();
}

// Abstract class for furniture
abstract class Furnitur {
    protected final Bahan bahanUtama;
    protected final double berat;
    
    public Furnitur(Bahan bahanUtama, double berat) {
        this.bahanUtama = bahanUtama;
        this.berat = berat;
    }
    
    public Bahan getBahanUtama() {
        return bahanUtama;
    }
    
    public double getBerat() {
        return berat;
    }
    
    public abstract String getNamaProduk();
}

// Chair class
class Kursi extends Furnitur {
    private final boolean adaSandaran;
    
    public Kursi(Bahan bahanUtama, double berat, boolean adaSandaran) {
        super(bahanUtama, berat);
        this.adaSandaran = adaSandaran;
    }
    
    public boolean isAdaSandaran() {
        return adaSandaran;
    }
    
    @Override
    public String getNamaProduk() {
        String jenis = adaSandaran ? "biasa" : "tanpa sandaran";
        return String.format("Kursi %s %s Berat %.1fkg", jenis, bahanUtama.getNama(), berat);
    }
}

// Table class
class Meja extends Furnitur {
    private final int jumlahLaci;
    
    public Meja(Bahan bahanUtama, double berat, int jumlahLaci) {
        super(bahanUtama, berat);
        this.jumlahLaci = jumlahLaci;
    }
    
    public int getJumlahLaci() {
        return jumlahLaci;
    }
    
    @Override
    public String getNamaProduk() {
        return String.format("Meja biasa %s Berat %.1fkg", bahanUtama.getNama(), berat);
    }
}

// Folding table class implementing Lipatable interface
class MejaLipat extends Furnitur implements Lipatable {
    
    public MejaLipat(Bahan bahanUtama, double berat) {
        super(bahanUtama, berat);
    }
    
    @Override
    public String getNamaProduk() {
        return String.format("Meja lipat %s Berat %.1fkg", bahanUtama.getNama(), berat);
    }
    
    @Override
    public String lipat() {
        return "Meja lipat dapat dilipat untuk menghemat ruang";
    }
}

// Sofa class
class Sofa extends Furnitur {
    private final int jumlahDudukan;
    
    public Sofa(Bahan bahanUtama, double berat, int jumlahDudukan) {
        super(bahanUtama, berat);
        this.jumlahDudukan = jumlahDudukan;
    }
    
    public int getJumlahDudukan() {
        return jumlahDudukan;
    }
    
    @Override
    public String getNamaProduk() {
        return String.format("Sofa %s Berat %.1fkg", bahanUtama.getNama(), berat);
    }
}

// Factory class with method overloading
class FurnitureFactory {
    
    // Overloaded methods for creating different furniture types
    public static Kursi createKursi(Bahan bahan, double berat, boolean adaSandaran) {
        return new Kursi(bahan, berat, adaSandaran);
    }
    
    public static Meja createMeja(Bahan bahan, double berat, int jumlahLaci) {
        return new Meja(bahan, berat, jumlahLaci);
    }
    
    public static MejaLipat createMejaLipat(Bahan bahan, double berat) {
        return new MejaLipat(bahan, berat);
    }
    
    public static Sofa createSofa(Bahan bahan, double berat, int jumlahDudukan) {
        return new Sofa(bahan, berat, jumlahDudukan);
    }
    
    // Overloaded methods with default parameters
    public static Kursi createKursi(Bahan bahan, double berat) {
        return new Kursi(bahan, berat, true); // default with backrest
    }
    
    public static Meja createMeja(Bahan bahan, double berat) {
        return new Meja(bahan, berat, 0); // default without drawers
    }
    
    public static Sofa createSofa(Bahan bahan, double berat) {
        return new Sofa(bahan, berat, 3); // default 3 seats
    }
}

// Model class for managing furniture list
class FurnitureModel {
    private final List<Furnitur> furnitureList;
    
    public FurnitureModel() {
        this.furnitureList = new ArrayList<>();
    }
    
    public void addFurniture(Furnitur furnitur) {
        furnitureList.add(furnitur);
    }
    
    public List<Furnitur> getAllFurniture() {
        return new ArrayList<>(furnitureList);
    }
    
    public int getFurnitureCount() {
        return furnitureList.size();
    }
}

class CLIUtil {
    private static Scanner scanner;

    static {
        scanner = new Scanner(System.in);
    }

    public static int getInt() {
        return scanner.nextInt();
    }

    public static double getDouble() {
        return scanner.nextDouble();
    }

    public static boolean getBoolean() {
        String input = scanner.next().toLowerCase();
        return input.equals("y") || input.equals("yes") || input.equals("ya");
    }
}

class FurniturView {
    private final FurnitureController controller;
    
    public FurniturView(FurnitureController controller) {
        this.controller = controller;
    }

    public void render() {
        int menu = this.getMenuInput();
        while (menu != 0) {
            this.handleMenu(menu);
            menu = this.getMenuInput();
        }
        System.out.println("Keluar dari program...");
    }

    private int getMenuInput() {
        System.out.println("Menu:");
        System.out.println("1. Tambah furnitur");
        System.out.println("2. Tampilkan semua");
        System.out.println("0. Keluar");
        System.out.print("Pilihanmu: ");
        return CLIUtil.getInt();
    }

    private int getMenuFurnitur() {
        System.out.println("Menu:");
        System.out.println("1. Meja");
        System.out.println("2. Kursi");
        System.out.println("3. Meja lipat");
        System.out.println("4. Sofa");
        System.out.println("0. Keluar");
        System.out.print("Pilihanmu: ");
        return CLIUtil.getInt();
    }
    
    private void handleMenu(int menu) {
        switch (menu) {
            case 1:
                this.handleAddFurnitur();
                break;
            case 2:
                this.displayAllFurniture();
                break;
            default:
                System.out.println("Pilihan tidak valid. Silakan coba lagi.");
        }
    }
    
    private void handleAddFurnitur() {
        int pilihan = this.getMenuFurnitur();
        while (pilihan != 0) {
            this.handleFurniturChoice(pilihan);
            pilihan = this.getMenuFurnitur();
        }
    }
    
    private void handleFurniturChoice(int choice) {
        switch (choice) {
            case 1:
                this.addMeja();
                break;
            case 2:
                this.addKursi();
                break;
            case 3:
                this.addMejaLipat();
                break;
            case 4:
                this.addSofa();
                break;
            default:
                System.out.println("Pilihan tidak valid.");
        }
    }
    
    private void addMeja() {
        System.out.println("\nPilih bahan:");
        System.out.println("1. Kayu");
        System.out.println("2. Besi");
        System.out.println("3. Plastik");
        System.out.println("4. Kaca");
        System.out.println("5. Kulit");
        System.out.print("Pilihan: ");
        int bahanChoice = CLIUtil.getInt();
        Bahan bahan = this.getBahanFromChoice(bahanChoice);
        
        System.out.print("Masukkan berat (kg): ");
        double berat = CLIUtil.getDouble();
        
        System.out.print("Masukkan jumlah laci: ");
        int jumlahLaci = CLIUtil.getInt();
        
        Meja meja = FurnitureFactory.createMeja(bahan, berat, jumlahLaci);
        controller.addFurniture(meja);
        System.out.println("Meja berhasil ditambahkan!");
    }
    
    private void addKursi() {
        System.out.println("\nPilih bahan:");
        System.out.println("1. Kayu");
        System.out.println("2. Besi");
        System.out.println("3. Plastik");
        System.out.println("4. Kaca");
        System.out.println("5. Kulit");
        System.out.print("Pilihan: ");
        int bahanChoice = CLIUtil.getInt();
        Bahan bahan = this.getBahanFromChoice(bahanChoice);
        
        System.out.print("Masukkan berat (kg): ");
        double berat = CLIUtil.getDouble();
        
        System.out.print("Apakah kursi memiliki sandaran? (y/n): ");
        boolean adaSandaran = CLIUtil.getBoolean();
        
        Kursi kursi = FurnitureFactory.createKursi(bahan, berat, adaSandaran);
        controller.addFurniture(kursi);
        System.out.println("Kursi berhasil ditambahkan!");
    }
    
    private void addMejaLipat() {
        System.out.println("\nPilih bahan:");
        System.out.println("1. Kayu");
        System.out.println("2. Besi");
        System.out.println("3. Plastik");
        System.out.println("4. Kaca");
        System.out.println("5. Kulit");
        System.out.print("Pilihan: ");
        int bahanChoice = CLIUtil.getInt();
        Bahan bahan = this.getBahanFromChoice(bahanChoice);
        
        System.out.print("Masukkan berat (kg): ");
        double berat = CLIUtil.getDouble();
        
        MejaLipat mejaLipat = FurnitureFactory.createMejaLipat(bahan, berat);
        controller.addFurniture(mejaLipat);
        System.out.println("Meja lipat berhasil ditambahkan!");
        System.out.println(mejaLipat.lipat()); // Demonstrate interface usage
    }
    
    private void addSofa() {
        System.out.println("\nPilih bahan:");
        System.out.println("1. Kayu");
        System.out.println("2. Besi");
        System.out.println("3. Plastik");
        System.out.println("4. Kaca");
        System.out.println("5. Kulit");
        System.out.print("Pilihan: ");
        int bahanChoice = CLIUtil.getInt();
        Bahan bahan = this.getBahanFromChoice(bahanChoice);
        
        System.out.print("Masukkan berat (kg): ");
        double berat = CLIUtil.getDouble();
        
        System.out.print("Masukkan jumlah dudukan: ");
        int jumlahDudukan = CLIUtil.getInt();
        
        Sofa sofa = FurnitureFactory.createSofa(bahan, berat, jumlahDudukan);
        controller.addFurniture(sofa);
        System.out.println("Sofa berhasil ditambahkan!");
    }
    
    private void displayAllFurniture() {
        List<Furnitur> furnitureList = controller.getAllFurniture();
        if (furnitureList.isEmpty()) {
            System.out.println("Belum ada furnitur yang ditambahkan.");
            return;
        }
        
        for (int i = 0; i < furnitureList.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, furnitureList.get(i).getNamaProduk());
        }
    }
    
    private Bahan getBahanFromChoice(int choice) {
        switch (choice) {
            case 1: return Bahan.KAYU;
            case 2: return Bahan.BESI;
            case 3: return Bahan.PLASTIK;
            case 4: return Bahan.KACA;
            case 5: return Bahan.KULIT;
            default: return Bahan.KAYU;
        }
    }
}

// Controller class for handling business logic
class FurnitureController {
    private final FurnitureModel model;
    
    public FurnitureController(FurnitureModel model) {
        this.model = model;
    }
    
    public void addFurniture(Furnitur furnitur) {
        model.addFurniture(furnitur);
    }
    
    public List<Furnitur> getAllFurniture() {
        return model.getAllFurniture();
    }
    
    public int getFurnitureCount() {
        return model.getFurnitureCount();
    }
}

public class App {

    public static void main(String[] args) {
        // Initialize MVC components
        FurnitureModel model = new FurnitureModel();
        FurnitureController controller = new FurnitureController(model);
        FurniturView view = new FurniturView(controller);
        
        // Run the application
        view.render();
    }
}
}