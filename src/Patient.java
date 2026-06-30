import java.util.UUID;

public class Patient {
    private String patientId;
    private String name;

    public Patient(String name) {
        this.patientId = UUID.randomUUID().toString();
        this.name = name;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }
}
