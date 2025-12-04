// Main.java
public class main {
    public static void main(String[] args) {
        System.out.println(" SISTEMA DE CONFIGURACION DE COMPUTADORAS\n");
        
        // 1. PATRÓN FACTORY METHOD - Crear procesadores
        System.out.println("1. PATRON FACTORY METHOD (Creacion de Procesadores)");
        System.out.println("---------------------------------------------------");
        
        ProcessorFactory intelFactory = new IntelProcessorFactory();
        Processor intelCPU = intelFactory.createProcessor();
        intelCPU.process();
        
        ProcessorFactory amdFactory = new AMDProcessorFactory();
        Processor amdCPU = amdFactory.createProcessor();
        amdCPU.process();
        
        // 2. PATRÓN ABSTRACT FACTORY - Crear familias de componentes
        System.out.println("\n2. PATRON ABSTRACT FACTORY (Familias de Componentes)");
        System.out.println("-----------------------------------------------------");
        
        ComponentFactory gamingFactory = new GamingComponentFactory();
        RAM gamingRAM = gamingFactory.createRAM();
        GPU gamingGPU = gamingFactory.createGPU();
        Storage gamingStorage = gamingFactory.createStorage();
        
        System.out.println("Componentes Gaming:");
        gamingRAM.getSpecs();
        gamingGPU.render();
        gamingStorage.store();
        
        ComponentFactory officeFactory = new OfficeComponentFactory();
        RAM officeRAM = officeFactory.createRAM();
        GPU officeGPU = officeFactory.createGPU();
        Storage officeStorage = officeFactory.createStorage();
        
        System.out.println("\nComponentes Oficina:");
        officeRAM.getSpecs();
        officeGPU.render();
        officeStorage.store();
        
        // 3. PATRÓN BUILDER - Construir computadora completa
        System.out.println("\n3. PATRON BUILDER (Construccion de Computadora)");
        System.out.println("------------------------------------------------");
        
        ComputerBuilder builder = new ComputerBuilder();
        Computer gamingPC = builder
            .setProcessor(intelCPU)
            .setRAM(gamingRAM)
            .setGPU(gamingGPU)
            .setStorage(gamingStorage)
            .setCaseName("RGB Gaming Tower")
            .setPowerSupply("850W Modular")
            .build();
        
        System.out.println("Computadora Gaming construida:");
        gamingPC.showSpecs();
        
        // Construir PC de oficina
        Computer officePC = builder
            .reset()
            .setProcessor(amdCPU)
            .setRAM(officeRAM)
            .setGPU(officeGPU)
            .setStorage(officeStorage)
            .setCaseName("Compact Office Case")
            .setPowerSupply("450W Standard")
            .build();
        
        System.out.println("\nComputadora de Oficina construida:");
        officePC.showSpecs();
        
        System.out.println("\n=== PROGRAMA FINALIZADO ===");
    }
}


// PATRÓN 1: FACTORY METHOD


// Producto abstracto
abstract class Processor {
    protected String brand;
    protected int cores;
    protected double ghz;
    
    public abstract void process();
    
    public void showInfo() {
        System.out.println("Procesador: " + brand + " - " + cores + " cores @ " + ghz + "GHz");
    }
}

// Productos concretos
class IntelProcessor extends Processor {
    public IntelProcessor() {
        this.brand = "Intel Core i9";
        this.cores = 16;
        this.ghz = 5.2;
    }
    
    @Override
    public void process() {
        System.out.println("✓ Procesador Intel creado");
        showInfo();
    }
}

class AMDProcessor extends Processor {
    public AMDProcessor() {
        this.brand = "AMD Ryzen 9";
        this.cores = 12;
        this.ghz = 4.9;
    }
    
    @Override
    public void process() {
        System.out.println("✓ Procesador AMD creado");
        showInfo();
    }
}

// Creador abstracto
abstract class ProcessorFactory {
    public abstract Processor createProcessor();
}

// Creadores concretos
class IntelProcessorFactory extends ProcessorFactory {
    @Override
    public Processor createProcessor() {
        return new IntelProcessor();
    }
}

class AMDProcessorFactory extends ProcessorFactory {
    @Override
    public Processor createProcessor() {
        return new AMDProcessor();
    }
}


// PATRÓN 2: ABSTRACT FACTORY


// Productos abstractos
interface RAM {
    void getSpecs();
}

interface GPU {
    void render();
}

interface Storage {
    void store();
}

// Familia Gaming
class GamingRAM implements RAM {
    @Override
    public void getSpecs() {
        System.out.println("  RAM: 32GB DDR5 6000MHz RGB");
    }
}

class GamingGPU implements GPU {
    @Override
    public void render() {
        System.out.println("  GPU: NVIDIA RTX 4090 24GB");
    }
}

class GamingStorage implements Storage {
    @Override
    public void store() {
        System.out.println("  Storage: 2TB NVMe Gen4 SSD");
    }
}

// Familia Office
class OfficeRAM implements RAM {
    @Override
    public void getSpecs() {
        System.out.println("  RAM: 16GB DDR4 3200MHz");
    }
}

class OfficeGPU implements GPU {
    @Override
    public void render() {
        System.out.println("  GPU: Integrada Intel UHD");
    }
}

class OfficeStorage implements Storage {
    @Override
    public void store() {
        System.out.println("  Storage: 512GB SATA SSD");
    }
}

// Fábrica abstracta
interface ComponentFactory {
    RAM createRAM();
    GPU createGPU();
    Storage createStorage();
}

// Fábricas concretas
class GamingComponentFactory implements ComponentFactory {
    @Override
    public RAM createRAM() {
        return new GamingRAM();
    }
    
    @Override
    public GPU createGPU() {
        return new GamingGPU();
    }
    
    @Override
    public Storage createStorage() {
        return new GamingStorage();
    }
}

class OfficeComponentFactory implements ComponentFactory {
    @Override
    public RAM createRAM() {
        return new OfficeRAM();
    }
    
    @Override
    public GPU createGPU() {
        return new OfficeGPU();
    }
    
    @Override
    public Storage createStorage() {
        return new OfficeStorage();
    }
}


// PATRÓN 3: BUILDER


// Producto complejo
class Computer {
    private Processor processor;
    private RAM ram;
    private GPU gpu;
    private Storage storage;
    private String caseName;
    private String powerSupply;
    
    public void setProcessor(Processor processor) {
        this.processor = processor;
    }
    
    public void setRAM(RAM ram) {
        this.ram = ram;
    }
    
    public void setGPU(GPU gpu) {
        this.gpu = gpu;
    }
    
    public void setStorage(Storage storage) {
        this.storage = storage;
    }
    
    public void setCaseName(String caseName) {
        this.caseName = caseName;
    }
    
    public void setPowerSupply(String powerSupply) {
        this.powerSupply = powerSupply;
    }
    
    public void showSpecs() {
        System.out.println("Especificaciones de la PC:");
        if (processor != null) processor.showInfo();
        if (ram != null) ram.getSpecs();
        if (gpu != null) gpu.render();
        if (storage != null) storage.store();
        System.out.println("  Case: " + caseName);
        System.out.println("  PSU: " + powerSupply);
    }
}

// Builder
class ComputerBuilder {
    private Computer computer;
    
    public ComputerBuilder() {
        this.computer = new Computer();
    }
    
    public ComputerBuilder reset() {
        this.computer = new Computer();
        return this;
    }
    
    public ComputerBuilder setProcessor(Processor processor) {
        computer.setProcessor(processor);
        return this;
    }
    
    public ComputerBuilder setRAM(RAM ram) {
        computer.setRAM(ram);
        return this;
    }
    
    public ComputerBuilder setGPU(GPU gpu) {
        computer.setGPU(gpu);
        return this;
    }
    
    public ComputerBuilder setStorage(Storage storage) {
        computer.setStorage(storage);
        return this;
    }
    
    public ComputerBuilder setCaseName(String caseName) {
        computer.setCaseName(caseName);
        return this;
    }
    
    public ComputerBuilder setPowerSupply(String powerSupply) {
        computer.setPowerSupply(powerSupply);
        return this;
    }
    
    public Computer build() {
        Computer result = this.computer;
        this.reset();
        return result;
    }
}