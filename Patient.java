package Miniproject;

public class Patient extends User {

    private String email;
    private String appointmentDate;
    private Doctor consultedDoctor;

    public Patient(int id, int age, String name, String email, String appointmentDate) {
        super(id, age, name);
        this.email = email;
        this.appointmentDate = appointmentDate;
    }

    public String getEmail() {
        return email;
    }

    public void consultDoctor(Doctor doctor) throws DuplicateAppointmentException {

        if (this.consultedDoctor != null) {
            throw new DuplicateAppointmentException(
                "Duplicate appointment detected for patient: " + name
            );
        }
        this.consultedDoctor = doctor;
    }

    @Override
    public String toString() {
        return "Patient [ID=" + id +
               ", Name=" + name +
               ", Age=" + age +
               ", Email=" + email +
               ", Date=" + appointmentDate +
               ", Doctor=" + (consultedDoctor != null ? consultedDoctor.name : "Not Assigned") +
               "]";
    }
}
