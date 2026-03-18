
package pkg60_music_player;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;


public class Main {

    
    public static void main(String[] args) {
        // How to PLAY AUDIO with java (.wav, .au, .aiff)
        
        String filePath = ""; //COPY THE FILE PATH HERE (with \\)
        File file = new File(filePath);
        
        try(AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
                Scanner scanner = new Scanner(System.in)){
           
            
            
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            
            
            
            String response ="";
            
            while(!response.equals("Q")){
                
                System.out.println("P = play");
                System.out.println("S = stop");
                System.out.println("R = reset");
                System.out.println("Q = quit");
                
                response = scanner.next().toUpperCase();
                
                switch(response){
                    case "P" -> clip.start();
                    case "S" -> clip.stop();
                    case "R" -> clip.setMicrosecondPosition(0);
                    case "Q" -> clip.close();
                    default -> System.out.println("Invalid choice");
                }
                
                
            }
            
            
            
        }
        catch(FileNotFoundException e){
            System.out.println("Could not locate file");
        }
        catch(UnsupportedAudioFileException e){
            System.out.println("Audiofile is not supprted");
        }
        catch(LineUnavailableException e){
            System.out.println("Unable to access audio resource");
        }
        catch(IOException e){
            System.out.println("Something went wrong");
        }
        finally{
            System.out.println("Bye!");
        }
        
        
        
    }
    
}
