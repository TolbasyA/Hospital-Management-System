public class Appointment {
    private int appointmentId;
    private Patient patient;
    private Doctor doctor;
    private String date; // simple string for week2

    public Appointment(int appointmentId, Patient patient, Doctor doctor, String date) {
        this.appointmentId = appointmentId;
        this.patient = patient;
        this.doctor = doctor;
        this.date = date;
    }

    // logic (2+)
    public void reschedule(String newDate) { this.date = newDate; }

    public String summary() {
        return "Appointment#" + appointmentId + " | " + date +
                " | Patient: " + patient.getName() +
                " | Doctor: " + doctor.getName();
    }

    // getters
    public int getAppointmentId() { return appointmentId; }
    public Patient getPatient() { return patient; }
    public Doctor getDoctor() { return doctor; }
    public String getDate() { return date; }

    // setters
    public void setAppointmentId(int appointmentId) { this.appointmentId = appointmentId; }
    public void setPatient(Patient patient) { this.patient = patient; }
    public void setDoctor(Doctor doctor) { this.doctor = doctor; }
    public void setDate(String date) { this.date = date; }

    @Override
    public String toString() {
        return "Appointment{id=" + appointmentId + ", patient=" + patient.getName() +
                ", doctor=" + doctor.getName() + ", date='" + date + "'}";
    }
}