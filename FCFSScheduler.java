import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

//FCFS disk scheduling (Requests are serviced in the exact order they appear in the input file)
public class FCFSScheduler {

    public static void compute(DiskRequest data, String outputFilename) throws IOException {
        List<Integer> sequence = new ArrayList<>();
        
        // starts at head and moves in order
        sequence.add(data.getInitialHeadPosition());
        sequence.addAll(data.getRequests());

        // Calculate total seek time by summing absolute differences betweenvtracks
        int totalSeekTime = 0;
        for (int i = 0; i < sequence.size() - 1; i++) {
            totalSeekTime += Math.abs(sequence.get(i + 1) - sequence.get(i));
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