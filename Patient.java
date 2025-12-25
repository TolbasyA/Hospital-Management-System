public class Patient {
    private int patientId;
    private String name;
    private int age;
    private String disease;

    public Patient(int patientId, String name, int age, String disease) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.disease = disease;
    }

    // logic (2+)
    public boolean isSenior() { return age >= 60; }

    public String riskLevel() {
        if (age >= 60) return "HIGH";
        if (age >= 18) return "MEDIUM";
        return "LOW";
    }

    // getters
    public int getPatientId() { return patientId; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getDisease() { return disease; }

    // setters
    public void setPatientId(int patientId) { this.patientId = patientId; }
    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setDisease(String disease) { this.disease = disease; }

    @Override
    public String toString() {
        return "Patient{id=" + patientId + ", name='" + name + "', age=" + age + ", disease='" + disease + "'}";
    }
}