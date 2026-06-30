import java.util.UUID;

public class Booking {
    private String bookingId;
    private String patientId;
    private String doctorId;
    private String slotId;

    public Booking(String slotId, String doctorId, String patientId) {
        this.bookingId = UUID.randomUUID().toString();
        this.slotId = slotId;
        this.doctorId = doctorId;
        this.patientId = patientId;
    }

    public String getBookingId() {
        return bookingId;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public String getSlotId() {
        return slotId;
    }
}
