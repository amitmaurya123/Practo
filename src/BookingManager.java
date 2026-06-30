import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BookingManager {
    private Map<String, List<Booking>> patientIdToBookingMap;
    private Map<String, Booking> bookingIdToBookingMap;
    private static BookingManager instance;
    private SlotManager slotManager;
    private WaitingListManager waitingListManager;

    private BookingManager() {
        slotManager = SlotManager.getInstance();
        patientIdToBookingMap = new HashMap<>();
        bookingIdToBookingMap = new HashMap<>();
        waitingListManager = WaitingListManager.getInstance();
    }

    public static BookingManager getInstance(){
        if(instance == null) instance = new BookingManager();
        return instance;
    }

    public String bookAppointment(String patientId, String doctorId, LocalTime startTime){
        Slot slot = slotManager.getSlotByDoctorIdAndStartTime(doctorId,startTime);
        if(slot == null){
            System.out.println("No such slot exists");
            return "";
        }
        if(slot.getPatientId() != null && !patientId.equals(slot.getPatientId())) {
            System.out.println("Slot already taken by someone else");
            waitingListManager.addPatientToWaitingList(slot.getSlotId(), patientId);
            return "";
        }

        if(patientId.equals(slot.getPatientId())) {
            System.out.println("Duplicate request, already booked by you");
            return "";
        }
        Booking booking = new Booking(slot.getSlotId(),doctorId,patientId);
        patientIdToBookingMap.putIfAbsent(patientId,new ArrayList<>());
        patientIdToBookingMap.get(patientId).add(booking);
        bookingIdToBookingMap.put(booking.getBookingId(),booking);
        slot.setPatientId(patientId);
        return booking.getBookingId();
    }

    public boolean cancelBooking(String bookingId){
        Booking booking = bookingIdToBookingMap.get(bookingId);
        if(booking == null){
            System.out.println("Booking not found");
            return false;
        }
        String patientId = booking.getPatientId();
        String doctorId = booking.getDoctorId();
        String slotId = booking.getSlotId();

        patientIdToBookingMap.get(patientId).remove(booking);

        bookingIdToBookingMap.remove(bookingId);
        Slot slot = slotManager.getSlotBySlotId(slotId);
        slot.setPatientId(null);

        String newPatientId = waitingListManager.getAndRemoveFirstPatientIdInWaitingList(slotId);
        if(newPatientId == null || newPatientId.isBlank()) {
            return true;
        }


        bookAppointment(newPatientId,doctorId,slot.getStartTime());
        System.out.println("New Booking done for first waiting list patient id " + newPatientId);
        return true;
    }


}
