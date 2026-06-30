import java.time.LocalTime;
import java.util.Objects;
import java.util.UUID;

public class Slot {
    private String slotId;
    private LocalTime startTime;
    private LocalTime endTime;
    private String doctorId;
    private String patientId;

    public Slot(LocalTime startTime, LocalTime endTime, String doctorId) {
        this.slotId = UUID.randomUUID().toString();
        this.startTime = startTime;
        this.endTime = endTime;
        this.doctorId = doctorId;
        this.patientId = null;
    }

    public String getSlotId() {
        return slotId;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public String getPatientId() {
        return patientId;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Slot other = (Slot) obj;

        return Objects.equals(doctorId, other.doctorId)
                && Objects.equals(startTime, other.startTime)
                && Objects.equals(endTime, other.endTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(doctorId, startTime, endTime);
    }
}
