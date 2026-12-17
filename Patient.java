//660610683 Athikan Thoyaem
public class Patient {
    private int id;                                         // patient's ID
    private String name;                                    // patient's full name
    private int birthYear;                                  // patient's year of birth (CE)
    private double height;                                  // patient's height in centimeters
    private double weight;                                  // patient's weight in kilograms
    private String bloodGroup;                              // patient's blood group
    private String phoneNumber;                             // patient's phone number
    private boolean validateNameLength(String name){
        return (name != null && name.length() <= 30);       // name lenght must be less than 30 characters
    }
    public Patient(int id, String name, int birthYear, double height, double weight, String bloodGroup, String phoneNumber){
        this.id = id;
        if(validateNameLength(name))
            this.name = name ;              //assign the input name if it is valid
        else
            this.name = "Unknown";          //default name when input is invalid

        if(1900 <= birthYear && birthYear <= 2026)    //this year is 2026
            this.birthYear = birthYear;
        else
            this.birthYear = 2000;          // default birth year when input is invalid
        if(30 <= height && height <= 300)   // Thai height range 30-300 cm.
            this.height = height ;
        else
            this.height = 160 ;             // average Thai height
        if (0.5 <= weight && weight<= 500)  // Thai weight range 0.5-500 kg
            this.weight = weight ;
        else
            this.weight = 60 ;                                   // average Thai weight
        if (bloodGroup != null &&                                // Check whether the blood group is not null
                (bloodGroup.equalsIgnoreCase("A") ||             // Check whether the blood group is A, B, AB, or O (ignore uppercase and lowercase)
                bloodGroup.equalsIgnoreCase("B") ||
                bloodGroup.equalsIgnoreCase("AB") ||
                bloodGroup.equalsIgnoreCase("O")))
                this.bloodGroup = bloodGroup.toUpperCase();     // Convert the blood group to uppercase and assign it to the bloodGroup field
        else
            this.bloodGroup = "Unknown";                        // If the blood group is invalid, assign "Unknown" as the default value
        if (phoneNumber != null &&
                phoneNumber.matches("[0-9+() -]{7,20}") &&      // Check that the phone number is 7–20 characters long
                phoneNumber.matches(".*[0-9].*")) {             // and contains only digits, '+', parentheses, spaces, or hyphens
            this.phoneNumber = phoneNumber;                     // Assign the valid phone number to the phoneNumber field
        }
        else
            this.phoneNumber = "Unknown";                       // If the phone number is invalid, assign "Unknown" as the default value
    }

    // Constructor with 5 parameters
    public Patient(int id, String name, int birthYear, double height, double weight){
        this(id, name, birthYear, height, weight, "Unknown", "Unknown");                // Use "Unknown" as default values for blood group and phone number
    }
    // Default constructor
    public Patient(){
        this(999, "Unknown", 2026, 160, 60, "Unknown", "Unknown");                      // if nothing is provided, use default values for all fields
    }


    // Getter methods: Return the value of each private field
    public int getId() {
        return this.id;                                                 //if without "this." it can still link to fields
    }
    public String getName() {
        return this.name;                                          // Getter method: Return the patient's name
    }
    public int getBirthYear() {
        return this.birthYear;                      // Getter method: Return the patient's birthYear
    }
    public double getHeight() {
        return this.height;                         // Getter method: Return the patient's height
    }
    public double getWeight() {
        return this.weight;                         // Getter method: Return the patient's weight
    }
    public String getBloodGroup() {
        return bloodGroup;                          // Getter method: Return the patient's blood group
    }
    public String getPhoneNumber() {
        return phoneNumber;                         // Getter method: Return the patient's phone number
    }

    public int getAge(int currentYear){
        if (currentYear >= 2000)                     //assumption is that the system is used after 2000
                return currentYear - birthYear;
        return -1;                                  // Return -1 to indicate that the current year is invalid
    }

    public String getDetails(int currentYear) {
        return "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + "\n" +
                "Patient Height (cm): " + height + "\n" +
                "Patient Weight (kg): " + weight + "\n" +
                "Blood Group: " + bloodGroup + "\n" +
                "Phone Number: " + phoneNumber + "\n" +
                "BMI: " + String.format("%.2f", getBMI()) ;
    }
    public double getBMI(){
        double heightInMeter = height / 100.0;                  // Convert height from centimeters to meters
        return weight / (heightInMeter * heightInMeter);        // Calculate BMI using weight and height
    }
}