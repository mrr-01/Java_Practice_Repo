import java.util.*;
public class Computer{
    String brand;
    double screen;
    int ram;
    int storage;
    String architecture;
    String type;

    Scanner scanner = new Scanner(System.in);
    // public Computer(String brand, double screen, int ram, int storage, String architecture, String type){
    //     this.brand = brand;
    //     this.screen = screen;
    //     this.ram = ram;
    //     this.storage = storage;
    //     this.architecture = architecture;
    //     this.type = type;
    // }
    public Computer(){

    }
    void setBrand(){
        System.out.println("Enter the brand name: ");
        brand = scanner.nextLine();
    }

    void setScreenSize(){
        System.out.println("Enter the screen size: ");
        screen = scanner.nextDouble();
    }

    void setRamSize(){
        System.out.println("Enter the RAM Size: ");
        ram = scanner.nextInt();
    }
    void setStorageSize(){
        System.out.println("Enter the Storage Size: ");
        storage = scanner.nextInt();
    }

    void setArchitecture(){
        System.out.println("Enter the Architecture Type: ");
        architecture = scanner.nextLine();
    }

    // void setType(){
    //     System.out.println("Enter the Device Type: ");
    //     type = scanner.nextLine();
    // }
    // Set All Attributes
    void setAll(){
        setBrand();
        setScreenSize();
        setRamSize();
        setStorageSize();
        setArchitecture();
        //setType();
    }
    String getBrand(){
        return brand;
    }
    Double getScreen(){
        return screen;
    }
    int getRamSize(){
        return ram;
    }
    int getStorageSize(){
        return storage;
    }
    String getArchitecture(){
        return architecture;
    }
    String getDeviceType(){
        return type;
    }

    void getDeviceInfo(){
        System.out.println(getBrand());
        System.out.println(getScreen());
        System.out.println(getRamSize());
        System.out.println(getStorageSize());
        System.out.println(getArchitecture());
        //System.out.println(getDeviceType());


    }
}
public void main(String[] args){
    // Computer comp1 = new Computer("Lenovo", 15.6, 16, 256, "x86", "Laptop");
    Computer comp1 = new Computer();
    comp1.setAll();
    comp1.getDeviceInfo();
}
