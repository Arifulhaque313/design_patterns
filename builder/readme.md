# 🏗️ Builder Design Pattern

## 📖 Definition

The Builder pattern is a **creational design pattern** that constructs complex objects step by step. It allows you to create different types and representations of an object using the same construction code. Instead of creating objects directly with constructors, the Builder pattern provides a separate Builder class that handles the construction process.

## ✅ Benefits

- **🎯 Flexibility**: Create objects with different configurations without multiple constructors
- **📚 Readability**: Method chaining makes code more readable and self-documenting
- **🔒 Immutability**: Can create immutable objects by building them once
- **🛡️ Validation**: Validate object state before construction
- **🔧 Control**: Step-by-step construction with optional parameters
- **♻️ Reusability**: Same builder can create multiple object variations

## ❓ What Problems Can We Solve

- **🏗️ Complex Object Creation**: Objects with many optional parameters
- **🔢 Constructor Overloading**: Avoiding telescoping constructor anti-pattern
- **📋 Parameter Validation**: Ensuring object consistency before creation
- **🎨 Object Variations**: Creating different representations of the same object
- **🔐 Immutable Objects**: Building immutable objects safely

## 🕐 When Can We Use It

- When creating objects with **many optional parameters**
- When object creation involves **multiple steps**
- When you need **different representations** of the same object
- When constructor has **too many parameters** (more than 4-5)
- When creating **immutable objects** with complex initialization
- When **validation** is required before object creation

## 🛠️ How Can We Use It

### Basic Structure:
```java
// 1. Create Builder interface/class
// 2. Implement concrete builders
// 3. Use builder to construct objects
// 4. Optionally add Director for complex construction sequences
```

### Implementation Steps:
1. **📋 Define the product** (object to be built)
2. **🏗️ Create Builder interface** with construction methods
3. **🔨 Implement concrete builders** for different variations
4. **👨‍💼 Add Director** (optional) for construction sequences
5. **🎯 Use the builder** to create objects

## 🧠 Overall Concept

The Builder pattern separates the **construction** of a complex object from its **representation**. It works like building a house:

```
🏠 House (Product)
├── 🧱 Walls
├── 🚪 Doors  
├── 🪟 Windows
└── 🏠 Roof

🏗️ Builder constructs each part step by step
👨‍💼 Director (optional) orchestrates the construction sequence
```

**Key Components:**
- **📦 Product**: The complex object being built
- **🏗️ Builder**: Interface defining construction steps  
- **🔨 ConcreteBuilder**: Implements building steps for specific product variation
- **👨‍💼 Director**: Orchestrates construction sequence (optional)

## ⚖️ Comparison with Others

| Pattern | Purpose | When to Use | Key Difference |
|---------|---------|-------------|----------------|
| 🏗️ **Builder** | Step-by-step object construction | Complex objects, many parameters | Focuses on **construction process** |
| 🏭 **Factory Method** | Object creation through inheritance | Unknown object types at runtime | Focuses on **what** to create |
| 🏪 **Abstract Factory** | Families of related objects | Multiple product families | Focuses on **families** of objects |
| 🔄 **Prototype** | Object creation by cloning | Expensive object creation | Focuses on **cloning** existing objects |

## 💡 Related Example

### 🍕 Pizza Builder Example

```java
// 📦 Product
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
    
    // 🏗️ Static Builder Class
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
            // 🛡️ Validation can be added here
            if (size == null || size.isEmpty()) {
                throw new IllegalStateException("Size must be specified");
            }
            return new Pizza(this);
        }
    }
}

// 🎯 Usage
public class PizzaExample {
    public static void main(String[] args) {
        // 🍕 Create different pizza variations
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
                
        System.out.println(margherita);
        System.out.println(pepperoniPizza);
    }
}
```

### 🏠 House Builder with Director Example

```java
// 📦 Product
public class House {
    private String foundation;
    private String structure;
    private String roof;
    private String interior;
    
    // Setters and toString method...
}

// 🏗️ Builder Interface
public interface HouseBuilder {
    HouseBuilder buildFoundation();
    HouseBuilder buildStructure();
    HouseBuilder buildRoof();
    HouseBuilder buildInterior();
    House getResult();
}

// 🔨 Concrete Builders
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

// 👨‍💼 Director
public class ConstructionDirector {
    public House constructHouse(HouseBuilder builder) {
        return builder
                .buildFoundation()
                .buildStructure()
                .buildRoof()
                .buildInterior()
                .getResult();
    }
}

// 🎯 Usage
ConstructionDirector director = new ConstructionDirector();
ModernHouseBuilder builder = new ModernHouseBuilder();
House modernHouse = director.constructHouse(builder);
```

## 🎯 Key Takeaways

- **🏗️ Builder** = Step-by-step construction of complex objects
- **✅ Use when** = Many parameters, complex creation, need validation
- **🎯 Benefits** = Flexibility, readability, immutability, control
- **🔗 Method chaining** makes code fluent and readable
- **🛡️ Validation** ensures object consistency
- **♻️ Reusable** builders can create multiple object variations

---
*Happy Building! 🏗️✨*