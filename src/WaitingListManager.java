import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

public class WaitingListManager {
    private Map<String, Queue<String>> slotIdToPatientIdWaitingQueue;
    private static WaitingListManager instance;

    private WaitingListManager(){
        slotIdToPatientIdWaitingQueue = new HashMap<>();
    }

    public static WaitingListManager getInstance(){
        if(instance == null) instance = new WaitingListManager();
        return instance;
    }

    public String getAndRemoveFirstPatientIdInWaitingList(String slotId) {
        Queue<String> waitingList = slotIdToPatientIdWaitingQueue.get(slotId);
        if(waitingList == null || waitingList.isEmpty()) {
            System.out.println("No Patient in Waiting List");
            return "";
        }
        return waitingList.poll();
    }

    public void addPatientToWaitingList(String slotId, String patientId){
        slotIdToPatientIdWaitingQueue.putIfAbsent(slotId, new LinkedList<>());
        slotIdToPatientIdWaitingQueue.get(slotId).add(patientId);
    }

}
