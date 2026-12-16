import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

//Reads the input file
public class InputReader {

    public static DiskRequest readInput(String filename) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(filename));
        
        // Read the number of requests
        int numRequests = Integer.parseInt(reader.readLine().trim());
        
        // Read the initial head position
        int initialHead = Integer.parseInt(reader.readLine().trim());
        
        // Read remaining lines as track requests
        List<Integer> requests = new ArrayList<>();
        String line;
        while ((line = reader.readLine()) != null) {
            if (!line.trim().isEmpty()) {
                requests.add(Integer.parseInt(line.trim()));
            }
        }
        
        reader.close();
        return new DiskRequest(numRequests, initialHead, requests);
    }
}