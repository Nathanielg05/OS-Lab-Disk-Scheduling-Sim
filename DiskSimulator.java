import java.io.IOException;

//Main class to execute functions and output fo respective files 
public class DiskSimulator {
    public static void main(String[] args) {
        String inputFileName = "Dinput.data";
        String fcfsOutputFileName = "FCFSoutput.data";
        String sstfOutputFileName = "SSTFoutput.data";

        try {
            //Read disk requests from Dinput.data
            DiskRequest diskRequest = InputReader.readInput(inputFileName);
            System.out.println("Successfully loaded input data from " + inputFileName);

            //Execute FCFS
            FCFSScheduler.compute(diskRequest, fcfsOutputFileName);
            System.out.println("FCFS simulation complete. Output: " + fcfsOutputFileName);

            //Execute SSTF
            SSTFScheduler.compute(diskRequest, sstfOutputFileName);
            System.out.println("SSTF simulation complete. Output: " + sstfOutputFileName);

        } catch (IOException e) {
            System.err.println("File I/O Error: " + e.getMessage());
            e.printStackTrace();
        } catch (NumberFormatException e) {
            System.err.println("Data Format Error: Ensure all values in Dinput.data are integers " + e.getMessage());
        }
    }
}