public abstract class Ticket {
    // Declare superclass Ticket variables, applies to objects that "is-a" Ticket.
    private String tag, carMake, carModel, carColor;

    public Ticket(String tag, String carMake, String carModel, String carColor) {
        this.tag = tag; this.carMake = carMake; this.carModel = carModel; this.carColor = carColor;
    }

    // Method to be overridden by sub-classes
    // R
    public abstract double getCharge();
    public abstract void printTicket();
    

    // SET & GET methods for 'tag'

    public void setTag(String tag) {
        if (tag.length() > 6) {
            throw new IllegalArgumentException("Entry too long, expected 6 characters/numbers");
        }
        this.tag = tag;
    }
    
    public String getTag() { return tag; }

    // SET & GET methods for 'carMake'
    public void setCarMake(String carMake) {
        this.carMake = carMake;
    }

    public String getCarMake() { return carMake; }

    // SET & GET methods for 'carModel'
    public void setCarModel(String carModel) {
        this.carModel = carModel;
    }

    public String getCarModel() { return carModel; }

    // SET & GET methods for 'carColor'
    public void setCarColor(String carColor) {
        this.carColor = carColor;
    }

    public String getCarColor() { return carColor; }
}