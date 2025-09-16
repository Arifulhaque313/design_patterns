// ===== EXAMPLE 1: PIZZA BUILDER (Static Nested Builder) =====

// Product
public class Pizza {
    private String size;
    private boolean cheese;
    private boolean pepperoni;
    private boolean mushrooms;
    private String crustType;
    
    // Constructor accessible only to builder
    Pizza(PizzaBuilder builder) {
        this.size = builder.size;
        this.cheese = builder.cheese;
        this.pepperoni = builder.pepperoni;
        this.mushrooms = builder.mushrooms;
        this.crustType = builder.crustType;
    }
    
    @Override
    public String toString() {
        return "Pizza: " + size + " with " + crustType + " crust" +
               (cheese ? ", cheese" : "") +
               (pepperoni ? ", pepperoni" : "") +
               (mushrooms ? ", mushrooms" : "");
    }
    
    // Static Builder Class
    public static class PizzaBuilder {
        private String size;
        private boolean cheese = false;
        private boolean pepperoni = false;
        private boolean mushrooms = false;
        private String crustType = "regular";
        
        public PizzaBuilder(String size) {
            this.size = size;
        }
        
        public PizzaBuilder addCheese() {
            this.cheese = true;
            return this;
        }
        
        public PizzaBuilder addPepperoni() {
            this.pepperoni = true;
            return this;
        }
        
        public PizzaBuilder addMushrooms() {
            this.mushrooms = true;
            return this;
        }
        
        public PizzaBuilder crustType(String crustType) {
            this.crustType = crustType;
            return this;
        }
        
        public Pizza build() {
            // Validation can be added here
            if (size == null || size.isEmpty()) {
                throw new IllegalStateException("Size must be specified");
            }
            return new Pizza(this);
        }
    }
}

// Usage of Pizza Builder
public class PizzaExample {
    public static void main(String[] args) {
        // Create different pizza variations
        Pizza margherita = new Pizza.PizzaBuilder("Large")
                .addCheese()
                .crustType("thin")
                .build();
                
        Pizza pepperoniPizza = new Pizza.PizzaBuilder("Medium")
                .addCheese()
                .addPepperoni()
                .addMushrooms()
                .crustType("thick")
                .build();
                
        Pizza simplePizza = new Pizza.PizzaBuilder("Small").build();
                
        System.out.println(margherita);
        System.out.println(pepperoniPizza);
        System.out.println(simplePizza);
    }
}

// ===== EXAMPLE 2: HOUSE BUILDER WITH DIRECTOR =====

// Product
public class House {
    private String foundation;
    private String structure;
    private String roof;
    private String interior;
    
    public void setFoundation(String foundation) {
        this.foundation = foundation;
    }
    
    public void setStructure(String structure) {
        this.structure = structure;
    }
    
    public void setRoof(String roof) {
        this.roof = roof;
    }
    
    public void setInterior(String interior) {
        this.interior = interior;
    }
    
    @Override
    public String toString() {
        return "House:\n" +
               "- Foundation: " + foundation + "\n" +
               "- Structure: " + structure + "\n" +
               "- Roof: " + roof + "\n" +
               "- Interior: " + interior;
    }
}

// Builder Interface
public interface HouseBuilder {
    HouseBuilder buildFoundation();
    HouseBuilder buildStructure();
    HouseBuilder buildRoof();
    HouseBuilder buildInterior();
    House getResult();
}

// Concrete Builder 1: Modern House
public class ModernHouseBuilder implements HouseBuilder {
    private House house = new House();
    
    public HouseBuilder buildFoundation() {
        house.setFoundation("Concrete foundation");
        return this;
    }
    
    public HouseBuilder buildStructure() {
        house.setStructure("Steel and glass structure");
        return this;
    }
    
    public HouseBuilder buildRoof() {
        house.setRoof("Flat roof");
        return this;
    }
    
    public HouseBuilder buildInterior() {
        house.setInterior("Minimalist interior");
        return this;
    }
    
    public House getResult() {
        return house;
    }
}

// Concrete Builder 2: Traditional House
public class TraditionalHouseBuilder implements HouseBuilder {
    private House house = new House();
    
    public HouseBuilder buildFoundation() {
        house.setFoundation("Stone foundation");
        return this;
    }
    
    public HouseBuilder buildStructure() {
        house.setStructure("Wood and brick structure");
        return this;
    }
    
    public HouseBuilder buildRoof() {
        house.setRoof("Sloped tile roof");
        return this;
    }
    
    public HouseBuilder buildInterior() {
        house.setInterior("Classic interior");
        return this;
    }
    
    public House getResult() {
        return house;
    }
}

// Director
public class ConstructionDirector {
    public House constructHouse(HouseBuilder builder) {
        return builder
                .buildFoundation()
                .buildStructure()
                .buildRoof()
                .buildInterior()
                .getResult();
    }
    
    public House constructBasicHouse(HouseBuilder builder) {
        return builder
                .buildFoundation()
                .buildStructure()
                .getResult();
    }
}

// Usage of House Builder with Director
public class HouseExample {
    public static void main(String[] args) {
        ConstructionDirector director = new ConstructionDirector();
        
        // Build modern house
        ModernHouseBuilder modernBuilder = new ModernHouseBuilder();
        House modernHouse = director.constructHouse(modernBuilder);
        
        // Build traditional house
        TraditionalHouseBuilder traditionalBuilder = new TraditionalHouseBuilder();
        House traditionalHouse = director.constructHouse(traditionalBuilder);
        
        // Build basic house (without interior)
        ModernHouseBuilder basicBuilder = new ModernHouseBuilder();
        House basicHouse = director.constructBasicHouse(basicBuilder);
        
        System.out.println("=== MODERN HOUSE ===");
        System.out.println(modernHouse);
        System.out.println();
        
        System.out.println("=== TRADITIONAL HOUSE ===");
        System.out.println(traditionalHouse);
        System.out.println();
        
        System.out.println("=== BASIC HOUSE ===");
        System.out.println(basicHouse);
    }
}

// ===== EXAMPLE 3: CAR BUILDER (Complex Object) =====

// Product
public class Car {
    private String make;
    private String model;
    private int year;
    private String engine;
    private String transmission;
    private String color;
    private boolean sunroof;
    private boolean gps;
    private boolean heated_seats;
    
    public Car(CarBuilder builder) {
        this.make = builder.make;
        this.model = builder.model;
        this.year = builder.year;
        this.engine = builder.engine;
        this.transmission = builder.transmission;
        this.color = builder.color;
        this.sunroof = builder.sunroof;
        this.gps = builder.gps;
        this.heated_seats = builder.heated_seats;
    }
    
    @Override
    public String toString() {
        return "Car: " + year + " " + make + " " + model + "\n" +
               "- Engine: " + engine + "\n" +
               "- Transmission: " + transmission + "\n" +
               "- Color: " + color + "\n" +
               "- Sunroof: " + (sunroof ? "Yes" : "No") + "\n" +
               "- GPS: " + (gps ? "Yes" : "No") + "\n" +
               "- Heated Seats: " + (heated_seats ? "Yes" : "No");
    }
}

// Builder
public class CarBuilder {
    private String make;
    private String model;
    private int year;
    private String engine = "Standard Engine";
    private String transmission = "Manual";
    private String color = "White";
    private boolean sunroof = false;
    private boolean gps = false;
    private boolean heated_seats = false;
    
    public CarBuilder(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }
    
    public CarBuilder setEngine(String engine) {
        this.engine = engine;
        return this;
    }
    
    public CarBuilder setTransmission(String transmission) {
        this.transmission = transmission;
        return this;
    }
    
    public CarBuilder setColor(String color) {
        this.color = color;
        return this;
    }
    
    public CarBuilder addSunroof() {
        this.sunroof = true;
        return this;
    }
    
    public CarBuilder addGPS() {
        this.gps = true;
        return this;
    }
    
    public CarBuilder addHeatedSeats() {
        this.heated_seats = true;
        return this;
    }
    
    public Car build() {
        // Validation
        if (make == null || model == null) {
            throw new IllegalStateException("Make and model are required");
        }
        if (year < 1900 || year > 2030) {
            throw new IllegalStateException("Invalid year");
        }
        return new Car(this);
    }
}

// Usage of Car Builder
public class CarExample {
    public static void main(String[] args) {
        // Basic car
        Car basicCar = new CarBuilder("Toyota", "Camry", 2023)
                .build();
        
        // Luxury car with all options
        Car luxuryCar = new CarBuilder("BMW", "X5", 2023)
                .setEngine("V8 Turbo")
                .setTransmission("Automatic")
                .setColor("Black")
                .addSunroof()
                .addGPS()
                .addHeatedSeats()
                .build();
        
        // Sports car
        Car sportsCar = new CarBuilder("Porsche", "911", 2023)
                .setEngine("Flat-6 Turbo")
                .setTransmission("PDK")
                .setColor("Red")
                .addGPS()
                .build();
        
        System.out.println("=== BASIC CAR ===");
        System.out.println(basicCar);
        System.out.println();
        
        System.out.println("=== LUXURY CAR ===");
        System.out.println(luxuryCar);
        System.out.println();
        
        System.out.println("=== SPORTS CAR ===");
        System.out.println(sportsCar);
    }
}