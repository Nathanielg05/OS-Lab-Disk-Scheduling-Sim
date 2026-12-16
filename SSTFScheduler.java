import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

//SSTF disk scheduling (goes through the list of requests and finds the closest distance for the head to go to)
public class SSTFScheduler {

    public static void compute(DiskRequest data, String outputFilename) throws IOException {
        List<Integer> remainingRequests = new ArrayList<>(data.getRequests());
        List<Integer> sequence = new ArrayList<>();
        
        int currentHead = data.getInitialHeadPosition();
        sequence.add(currentHead);

        int totalSeekTime = 0;

        // Find the closest request
        while (!remainingRequests.isEmpty()) {
            int closestIndex = 0;
            int minDistance = Math.abs(remainingRequests.get(0) - currentHead);

            // Scan remaining requests to find the minimum distance from current head
            for (int i = 1; i < remainingRequests.size(); i++) {
                int distance = Math.abs(remainingRequests.get(i) - currentHead);
                if (distance < minDistance) {
                    minDistance = distance;
                    closestIndex = i;
                }
            }

            // Move head to the chosen request track
            int nextTrack = remainingRequests.remove(closestIndex);
            totalSeekTime += minDistance;
            currentHead = nextTrack;
            sequence.add(currentHead);
        }

        // Write output to file
        writeOutput(outputFilename, sequence, totalSeekTime);
    }

    private static void writeOutput(String filename, List<Integer> sequence, int totalSeekTime) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(filename));
        
        // Formatting
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < sequence.size(); i++) {
            sb.append(sequence.get(i));
            if (i < sequence.size() - 1) {
                sb.append(",");
            }
        }
        writer.write(sb.toString());
        writer.newLine();
        
        writer.write(String.valueOf(totalSeekTime));
        writer.close();
    }
}