import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

public class SlotManager {
    private Map<String, Set<Slot>> doctortoSlotsMap;
    private Map<String, Slot> slotIdToSlotMap;
    private static SlotManager instance;
    private Map<String, Set<Slot>> slotIdToPatientInQueueMap;

    public SlotManager() {
        doctortoSlotsMap = new HashMap<>();
        slotIdToSlotMap = new HashMap<>();
    }

    public static SlotManager getInstance(){
        if(instance == null) instance = new SlotManager();
        return instance;
    }

    public void addDoctorSlots(String doctorId, Set<Slot> slots) throws Exception{
        boolean invalidSlot = slots.stream().anyMatch(slot -> ChronoUnit.MINUTES.between(slot.getStartTime(),slot.getEndTime()) != 30);
        if(invalidSlot) throw new Exception("Invalid Slot, please check!!!");

        doctortoSlotsMap.putIfAbsent(doctorId,new HashSet<>());
        doctortoSlotsMap.get(doctorId).addAll(slots);

        slots.forEach(slot -> slotIdToSlotMap.put(slot.getSlotId(), slot));
    }

    public void removeDoctorSlot(String slotId) throws Exception{
        if(!slotIdToSlotMap.containsKey(slotId)) {
            throw new Exception("Slot not exist");
        }
        Slot slot = slotIdToSlotMap.get(slotId);
        slotIdToSlotMap.remove(slotId);
        String doctorId = slot.getDoctorId();

        Set<Slot> slots = doctortoSlotsMap.get(doctorId);
        slots.remove(slot);
    }

    public Set<Slot> getSlotByDoctorId(String doctorId){
        return doctortoSlotsMap.getOrDefault(doctorId,new HashSet<>());
    }

    public Slot getSlotBySlotId(String slotId) {
        return slotIdToSlotMap.get(slotId);
    }

    public Slot getSlotByDoctorIdAndStartTime(String doctorId, LocalTime startTime){
        Set<Slot> slots = doctortoSlotsMap.get(doctorId);
        if(slots == null || slots.isEmpty()) {
            System.out.println("Slot not found for doctorId: "+ doctorId + " startTime: "+ startTime);
            return null;
        }
        return slots.stream().filter(slot -> slot.getStartTime().compareTo(startTime) == 0).findFirst().orElse(null);
    }

}
