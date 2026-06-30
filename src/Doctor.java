import java.util.UUID;

public class Doctor {
    private String doctorId;
    private String name;
    private Speciality speciality;


    public Doctor(String name, Speciality speciality) {
        this.doctorId = UUID.randomUUID().toString();
        this.name = name;
        this.speciality = speciality;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public String getName() {
        return name;
    }

    public Speciality getSpeciality() {
        return speciality;
    }
}
