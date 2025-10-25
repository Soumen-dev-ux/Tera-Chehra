import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class TeraChehra {
    private static final String[] LYRICS = {
            "Berang hawayein",
            "Mujhe naa jaane",
            "De gayi sadaa",
            "Kyun abhi abhi",
            "Hai sarfaroshi",
            "Ye aashiqui bhi",
            "Jaayegi jaan meri",
            "Isme kabhi",
            "Zikr tumhara..."
    };

    
    private static final long[] TIMINGS = {4000, 5000, 7000, 9000, 11000, 13000, 15000, 17000, 18500};
    private static final int TYPING_SPEED_MS = 100; 
    
    public static void main(String[] args) {
        String songFilePath = "Tera_Chehra.wav";
        
        playLyricsWithAudio(songFilePath);
    }
    
    public static void playLyricsWithAudio(String audioPath) {
        File audioFile = new File(audioPath);
        if (!audioFile.exists()) {
            System.err.println("Error: Audio file not found at '" + audioPath + "'");
            System.err.println("Please update the 'songFilePath' variable with the correct path to your .wav file.");
            return;
        }

        try {
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile);
            Clip audioClip = AudioSystem.getClip();
            audioClip.open(audioStream);

            try {
                audioClip.start();

               
                long virtualTime = 0;

                for (int i = 0; i < LYRICS.length; i++) {
                    long targetTime = TIMINGS[i];
                    long delay = targetTime - virtualTime;

                    if (delay > 0) {
                        Thread.sleep(delay);
                    }
                    
                    String line = LYRICS[i];
                    typeOutLine(line);
                    virtualTime = targetTime + (long)line.length() * TYPING_SPEED_MS;
                }

                
                while (audioClip.isRunning()) {
                    Thread.sleep(100);
                }
            } finally {
                audioClip.close(); 
            }

            System.out.println("\nFor you.");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Animation interrupted.");
            e.printStackTrace();
        } catch (UnsupportedAudioFileException e) {
            System.err.println("Audio format not supported. Please use a .wav file.");
            e.printStackTrace();
        } catch (IOException | LineUnavailableException e) {
            System.err.println("Error playing audio.");
            e.printStackTrace();
        }
    }

    /**
     * Clears the current console line and types out the new text.
     * @param text The line of text to type.
     * @throws InterruptedException if the thread is interrupted while sleeping.
     */
    private static void typeOutLine(String text) throws InterruptedException {
        for (char c : text.toCharArray()) {
            System.out.print(c);
            
            System.out.flush();
            Thread.sleep(TYPING_SPEED_MS);
        }
       
        System.out.println();
    }
}