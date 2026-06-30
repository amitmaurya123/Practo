import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;

public class Main {

    public static void main(String[] args) {

        SlotManager slotManager = SlotManager.getInstance();
        BookingManager bookingManager = BookingManager.getInstance();

        // Register Doctors
        Doctor curious = new Doctor("Curious", Speciality.CARDIOLOGIST);
        Doctor dreadful = new Doctor("Dreadful", Speciality.DERMATOLOGIST);
        Doctor daring = new Doctor("Daring", Speciality.DERMATOLOGIST);

        System.out.println("Welcome Dr. " + curious.getName() + " !!");
        System.out.println("Welcome Dr. " + dreadful.getName() + " !!");

        // Invalid slot (not 30 mins)
        try {
            Set<Slot> invalidSlots = new HashSet<>();
            invalidSlots.add(
                    new Slot(
                            LocalTime.of(9, 30),
                            LocalTime.of(10, 30),
                            curious.getDoctorId()));

            slotManager.addDoctorSlots(curious.getDoctorId(), invalidSlots);
        } catch (Exception e) {
            System.out.println("Sorry Dr. Curious slots are 30 mins only");
        }

        // Doctor Curious slots
        try {
            Set<Slot> slots = new HashSet<>();
            slots.add(new Slot(
                    LocalTime.of(9, 30),
                    LocalTime.of(10, 0),
                    curious.getDoctorId()));

            slots.add(new Slot(
                    LocalTime.of(12, 30),
                    LocalTime.of(13, 0),
                    curious.getDoctorId()));

            slots.add(new Slot(
                    LocalTime.of(16, 0),
                    LocalTime.of(16, 30),
                    curious.getDoctorId()));

            slotManager.addDoctorSlots(curious.getDoctorId(), slots);

            System.out.println("Done Doc!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }


        // Doctor Dreadful slots
        try {
            Set<Slot> slots = new HashSet<>();

            slots.add(new Slot(
                    LocalTime.of(9, 30),
                    LocalTime.of(10, 0),
                    dreadful.getDoctorId()));

            slots.add(new Slot(
                    LocalTime.of(12, 30),
                    LocalTime.of(13, 0),
                    dreadful.getDoctorId()));

            slots.add(new Slot(
                    LocalTime.of(16, 0),
                    LocalTime.of(16, 30),
                    dreadful.getDoctorId()));

            slotManager.addDoctorSlots(dreadful.getDoctorId(), slots);

            System.out.println("Done Doc!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        // Show Cardiologist slots
        System.out.println("\nAvailable Cardiologist Slots");
        slotManager.getSlotByDoctorId(curious.getDoctorId())
                .stream()
                .sorted((a, b) -> a.getStartTime().compareTo(b.getStartTime()))
                .forEach(slot ->
                        System.out.println(
                                "Dr." + curious.getName() +
                                        ": (" +
                                        slot.getStartTime() +
                                        "-" +
                                        slot.getEndTime() +
                                        ")"));

        // Create patient
        Patient patientA = new Patient("PatientA");

        // Book appointment
        String bookingId = bookingManager.bookAppointment(
                patientA.getPatientId(),
                curious.getDoctorId(),
                LocalTime.of(12, 30));

        System.out.println("\nBooked. Booking id: " + bookingId);

        String bookingId2 = bookingManager.bookAppointment(
                patientA.getPatientId(),
                curious.getDoctorId(),
                LocalTime.of(12, 30));

        System.out.println("\nBooked. Booking id: " + bookingId2);

        // Another patient
        Patient patientB = new Patient("PatientB");

        String bookingId3 = bookingManager.bookAppointment(
                patientB.getPatientId(),
                curious.getDoctorId(),
                LocalTime.of(12, 30));

        System.out.println("Booked. Booking id: " + bookingId3);

        // Cancel booking
        bookingManager.cancelBooking(bookingId);
        System.out.println("Booking Cancelled");



        // Register Dr Daring
        System.out.println("\nWelcome Dr. " + daring.getName() + " !!");

        try {
            Set<Slot> slots = new HashSet<>();

            slots.add(new Slot(
                    LocalTime.of(11, 30),
                    LocalTime.of(12, 0),
                    daring.getDoctorId()));

            slots.add(new Slot(
                    LocalTime.of(14, 0),
                    LocalTime.of(14, 30),
                    daring.getDoctorId()));

            slotManager.addDoctorSlots(daring.getDoctorId(), slots);

            System.out.println("Done Doc!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        // Show Dermatologist availability
        System.out.println("\nAvailable Dermatologist Slots");

        slotManager.getSlotByDoctorId(dreadful.getDoctorId())
                .stream()
                .sorted((a, b) -> a.getStartTime().compareTo(b.getStartTime()))
                .forEach(slot ->
                        System.out.println(
                                "Dr." + dreadful.getName() +
                                        ": (" +
                                        slot.getStartTime() +
                                        "-" +
                                        slot.getEndTime() +
                                        ")"));

        slotManager.getSlotByDoctorId(daring.getDoctorId())
                .stream()
                .sorted((a, b) -> a.getStartTime().compareTo(b.getStartTime()))
                .forEach(slot ->
                        System.out.println(
                                "Dr." + daring.getName() +
                                        ": (" +
                                        slot.getStartTime() +
                                        "-" +
                                        slot.getEndTime() +
                                        ")"));
    }
}