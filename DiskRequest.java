import java.util.List;

//request configuration
public class DiskRequest {
    private int numberOfRequests;
    private int initialHeadPosition;
    private List<Integer> requests;

    public DiskRequest(int numberOfRequests, int initialHeadPosition, List<Integer> requests) {
        this.numberOfRequests = numberOfRequests;
        this.initialHeadPosition = initialHeadPosition;
        this.requests = requests;
    }

    public int getNumberOfRequests() {
        return numberOfRequests;
    }

    public int getInitialHeadPosition() {
        return initialHeadPosition;
    }

    public List<Integer> getRequests() {
        return requests;
    }
}