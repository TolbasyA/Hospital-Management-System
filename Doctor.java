public class Doctor {
    private int doctorId;
    private String name;
    private String specialty;
    private int yearsOfExperience;

    public Doctor(int doctorId, String name, String specialty, int yearsOfExperience) {
        this.doctorId = doctorId;
        this.name = name;
        this.specialty = specialty;
        this.yearsOfExperience = yearsOfExperience;
    }

    // logic (2+)
    public boolean isExperienced() { return yearsOfExperience >= 5; }

    public String getLevel() {
        if (yearsOfExperience >= 10) return "SENIOR";
        if (yearsOfExperience >= 5) return "MIDDLE";
        return "JUNIOR";
    }

    // getters
    public int getDoctorId() { return doctorId; }
    public String getName() { return name; }
    public String getSpecialty() { return specialty; }
    public int getYearsOfExperience() { return yearsOfExperience; }

    // setters
    public void setDoctorId(int doctorId) { this.doctorId = doctorId; }
    public void setName(String name) { this.name = name; }
    public void setSpecialty(String specialty) { this.specialty = specialty; }
    public void setYearsOfExperience(int yearsOfExperience) { this.yearsOfExperience = yearsOfExperience; }

    @Override
    public String toString() {
        return "Doctor{id=" + doctorId + ", name='" + name + "', specialty='" + specialty +
                "', years=" + yearsOfExperience + "}";
    }
}