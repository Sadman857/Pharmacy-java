package Entity;

public abstract class Medicine {

    private String id;
    private String name;
    private double price;
    private double quantity;
    private String expiryDate;

    public Medicine() {
        
    }

    public Medicine(String id, String name, double price, double quantity, String expiryDate) {
        
        System.out.println("Medicine");

        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.expiryDate = expiryDate;
    }

    public void setId(String id) {
        if (id.length() >= 5) {
            this.id = id;
        } else {
            System.out.println("Invalid ID");
        }
    }

    public String getId() {
        return id;
    }

    public void setName(String name) {
       
            this.name = name ;
        
    }

    public String getName() {
        return name;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Invalid Price");
        }
    }

    public double getPrice() {
        return price;
    }

    public void setQuantity(double quantity) {
        if (quantity >= 0) {
            this.quantity = quantity;
        } else {
            System.out.println("Invalid Quantity");
        }
    }

    public double getQuantity() {
        return quantity;
    }

    public void setExpiryDate(String expiryDate) {
       
            this.expiryDate = expiryDate;
        
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public abstract void displayDetails();

    public abstract String toString();

    public abstract String toFileString();
}