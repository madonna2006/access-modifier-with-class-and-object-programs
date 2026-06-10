// Q5: Hospital Patient Billing - Patient, InPatient, OutPatient

class Patient {
    private String patientId;
    private String name;
    private int age;
    private String disease;

    public Patient(String patientId, String name, int age, String disease) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.disease = disease;
    }

    public String getPatientId() { return patientId; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getDisease() { return disease; }

    public double calculateBill() {
        return 0;
    }

    public void displayBill() {
        System.out.println("--- Hospital Bill ---");
        System.out.println("Patient ID : " + patientId);
        System.out.println("Name       : " + name);
        System.out.println("Age        : " + age);
        System.out.println("Disease    : " + disease);
        System.out.printf("Total Bill : Rs.%.2f%n", calculateBill());
    }
}

class InPatient extends Patient {
    private int daysAdmitted;
    private double roomChargePerDay;
    private double medicationCost;
    private double surgeryCharge;

    public InPatient(String patientId, String name, int age, String disease,
                     int daysAdmitted, double roomChargePerDay, double medicationCost, double surgeryCharge) {
        super(patientId, name, age, disease);
        this.daysAdmitted = daysAdmitted;
        this.roomChargePerDay = roomChargePerDay;
        this.medicationCost = medicationCost;
        this.surgeryCharge = surgeryCharge;
    }

    @Override
    public double calculateBill() {
        return (roomChargePerDay * daysAdmitted) + medicationCost + surgeryCharge;
    }

    @Override
    public void displayBill() {
        super.displayBill();
        System.out.println("Type            : In-Patient");
        System.out.println("Days Admitted   : " + daysAdmitted);
        System.out.println("Room Charges    : Rs." + (roomChargePerDay * daysAdmitted));
        System.out.println("Medication      : Rs." + medicationCost);
        System.out.println("Surgery         : Rs." + surgeryCharge);
    }
}

class OutPatient extends Patient {
    private double consultationFee;
    private double labTestCost;
    private double medicationCost;

    public OutPatient(String patientId, String name, int age, String disease,
                      double consultationFee, double labTestCost, double medicationCost) {
        super(patientId, name, age, disease);
        this.consultationFee = consultationFee;
        this.labTestCost = labTestCost;
        this.medicationCost = medicationCost;
    }

    @Override
    public double calculateBill() {
        return consultationFee + labTestCost + medicationCost;
    }

    @Override
    public void displayBill() {
        super.displayBill();
        System.out.println("Type            : Out-Patient");
        System.out.println("Consultation    : Rs." + consultationFee);
        System.out.println("Lab Tests       : Rs." + labTestCost);
        System.out.println("Medication      : Rs." + medicationCost);
    }
}

public class Q5_HospitalBilling {
    public static void main(String[] args) {
        Patient[] patients = {
            new InPatient("P001", "Alice", 45, "Appendicitis", 5, 3000, 8000, 25000),
            new OutPatient("P002", "Bob", 30, "Fever", 500, 1500, 800)
        };

        for (Patient patient : patients) {
            patient.displayBill();
            System.out.println();
        }
    }
}
