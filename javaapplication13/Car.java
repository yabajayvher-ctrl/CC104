package javaapplication13;
import java.text.DecimalFormat;
import java.time.Year;
import java.util.Objects;


public class Car {

    private int carId;
    private String companyName;
    private String modelName;
    private int year;
    private double mileage; // internal representation in miles (or km) as double

    // Service tracking
    private double lastServiceMileage; // mileage recorded at last service
    public static final double DEFAULT_SERVICE_INTERVAL = 10000.0; // miles/km between services
    private double serviceInterval = DEFAULT_SERVICE_INTERVAL;

    // Feature: static counter to track how many Car objects have been created
    private static int carCounter = 0;

    // Constructor with auto-assigned id
    public Car(String companyName, String modelName, int year, double initialMileage) {
        this.carId = ++carCounter;
        setCompanyName(companyName);
        setModelName(modelName);
        setYear(year);
        setMileageInternal(initialMileage);
        this.lastServiceMileage = Math.floor(this.mileage / serviceInterval) * serviceInterval;
    }

    // Constructor with explicit id (keeps counter consistent)
    public Car(int id, String companyName, String modelName, int year, double initialMileage) {
        setCarId(id);
        setCompanyName(companyName);
        setModelName(modelName);
        setYear(year);
        setMileageInternal(initialMileage);
        this.lastServiceMileage = Math.floor(this.mileage / serviceInterval) * serviceInterval;
    }

    // Public getters and setters for companyName, modelName, and year
         public int getCarId() {
        return carId;
    }

        public void setCarId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("carId must be positive");
        }
        this.carId = id;
        if (id > carCounter) {
            carCounter = id;
        }
    }

        public String getCompanyName() {
        return companyName;
    }

        public void setCompanyName(String companyName) {
        if (companyName == null) {
            throw new IllegalArgumentException("companyName cannot be null");
        }
        String trimmed = companyName.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("companyName cannot be empty");
        }
        this.companyName = trimmed;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        if (modelName == null) {
            throw new IllegalArgumentException("modelName cannot be null");
        }
        String trimmed = modelName.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("modelName cannot be empty");
        }
        this.modelName = trimmed;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        int currentYear = Year.now().getValue();
        if (year < 1886 || year > currentYear + 1) { // first car historically ~1886, allow next-year models
            throw new IllegalArgumentException("year must be between 1886 and " + (currentYear + 1));
        }
        this.year = year;
    }

    // Public getter for mileage that returns a formatted string 
    public String getMileage() {
        DecimalFormat df = new DecimalFormat("#,##0.0");
        return df.format(mileage) + " miles";
    }

    // Controlled method to increment the odometer
    public void drive(double distance) {
        if (Double.isNaN(distance) || Double.isInfinite(distance)) {
            throw new IllegalArgumentException("distance must be a finite number");
        }
        if (distance < 0) {
            throw new IllegalArgumentException("distance cannot be negative");
        }
        this.mileage = roundToOneDecimal(this.mileage + distance);
    }

    // Service-related feature: check if the car needs service based on the service interval
    public boolean needsService() {
        return (mileage - lastServiceMileage) >= serviceInterval;
    }

    // Perform service: records the current mileage as the last service mileage
    public void performService() {
        this.lastServiceMileage = mileage;
    }

    // Optionally let callers change the service interval (e.g., different vehicle types)
    public void setServiceInterval(double serviceInterval) {
        if (serviceInterval <= 0) {
            throw new IllegalArgumentException("serviceInterval must be positive");
        }
        this.serviceInterval = serviceInterval;
    }

    public double getServiceInterval() {
        return serviceInterval;
    }

    // Internal helper to set initial mileage (not exposed as public setter).
    private void setMileageInternal(double mileage) {
        if (Double.isNaN(mileage) || Double.isInfinite(mileage)) {
            throw new IllegalArgumentException("mileage must be a finite number");
        }
        if (mileage < 0) {
            throw new IllegalArgumentException("mileage cannot be negative");
        }
        this.mileage = roundToOneDecimal(mileage);
    }

    private double roundToOneDecimal(double value) {
        return Math.round(value * 10.0) / 10.0;
    }

    public static int getCarCount() {
        return carCounter;
    }

    @Override
    public String toString() {
        return "Cars {" +
                "id: " + carId +
                ", company: " + companyName  +
                ", model: " + modelName +
                ", year: " + year +
                ", mileage: " + getMileage() +
                ", needsService: " + needsService() +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Car car = (Car) o;
        return carId == car.carId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(carId);
    }
}