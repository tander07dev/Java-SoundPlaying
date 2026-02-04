import javax.sound.sampled.*;
import java.lang.Math;
import java.util.ArrayList;
import java.util.Scanner;
public class SoundPlaying {
	
	static final int[] MASTER_FREQUENCIES = {
			262, 277, 294, 311, 330, 349, 370, 392, 415, 440, 466, 494
	};

	static final String[] MASTER_NAMES_SHARP = {
			"C", "C#", "D", "D#", "E", "F", "F#", "G", "G#", "A", "A#", "B"
	};

	static final String[] MASTER_NAMES_FLAT = {
			"C", "Db", "D", "Eb", "E", "F", "Gb", "G", "Ab", "A", "Bb", "B"
	};

	static final int[] CHORD_NOTE_FREQUENCIES = {
	        261, 277, 293, 311, 329, 349, 369, 392, 415, 440, 466, 493
	};

	static final int[][] NOTES_FOR_CHORDS = {
	        {0, 4, 7},   // Major
	        {0, 3, 7},   // Minor
	        {0, 3, 6},   // Diminished
	        {0, 4, 8}    // Augmented
	};
	
	static ArrayList<Integer> newNoteList() {
	    ArrayList<Integer> list = new ArrayList<>();
	    for (int f : MASTER_FREQUENCIES) {
	        list.add(f);
	    }
	    return list;
	}

	static ArrayList<String[]> newNameList() {
	    ArrayList<String[]> list = new ArrayList<>();
	    list.add(MASTER_NAMES_SHARP.clone());
	    list.add(MASTER_NAMES_FLAT.clone());
	    return list;
	}

    public static void main(String[] args) throws LineUnavailableException {
    	
    	// Initial lists, variables, etc.    	
    	int duration = 1000;
        int score = 0;
        Scanner myObj = new Scanner(System.in);
        int randomNumber;
        String chordType;
        
        ArrayList<Integer> notes;

    
        
     // Round 1
        System.out.println("Round 1: Note Pitches.");

        ArrayList<Integer> tempNotes = newNoteList(); // copy for selection
        score = 0;

        for (int i = 0; i < MASTER_FREQUENCIES.length; i++) {
            randomNumber = (int) (Math.random() * tempNotes.size());
            int currentNote = tempNotes.get(randomNumber);

            System.out.println("Current Score: " + score + ". Submit Note:");
            generateTone(currentNote, duration);

            // Find correct index in MASTER_FREQUENCIES
            int correctIndex = -1;
            for (int j = 0; j < MASTER_FREQUENCIES.length; j++) {
                if (MASTER_FREQUENCIES[j] == currentNote) {
                    correctIndex = j;
                    break;
                }
            }
            //System.out.println(MASTER_NAMES_FLAT[correctIndex]);
            String guess = myObj.nextLine();
           
            String correctAnswerSharp = MASTER_NAMES_SHARP[correctIndex];
            String correctAnswerFlat = MASTER_NAMES_FLAT[correctIndex];
            

            if (guess.equals(correctAnswerSharp) || guess.equals(correctAnswerFlat)) {
                score++;
            }

            // remove note from tempNotes so it isn't repeated
            tempNotes.remove(randomNumber);
        }

        System.out.println("Round 1 Final Score: " + score + ".\n");

        
       
     // Round 2: Major Chords
        System.out.println("Round 2: Major Chords.");
        notes = newNoteList();
        
        score = 0;
        chordType = "Major";

        for (int i = 0; i < notes.size(); i++) {
            randomNumber = (int) (Math.random() * notes.size());
            System.out.println("Current Score: " + score + ". Submit Chord:");
            generateChord(notes.get(randomNumber), duration, chordType);

            String guess = myObj.nextLine();
            String correctAnswer = MASTER_NAMES_SHARP[randomNumber] + "M";
            if (guess.equals(correctAnswer) || guess.equals(MASTER_NAMES_FLAT[randomNumber] + "M")) {
                score++;
            }

            notes.remove(randomNumber);
        }
        System.out.println("Round 2 Final Score: " + score + ".\n");

        
        
        // Round 3: Minor Chords
        System.out.println("Round 3: Minor Chords.");
        notes = newNoteList();
        
        score = 0;
        chordType = "Minor";

        for (int i = 0; i < notes.size(); i++) {
            randomNumber = (int) (Math.random() * notes.size());
            System.out.println("Current Score: " + score + ". Submit Chord:");
            generateChord(notes.get(randomNumber), duration, chordType);

            String guess = myObj.nextLine();
            String correctAnswer = MASTER_NAMES_SHARP[randomNumber] + "m";
            if (guess.equals(correctAnswer) || guess.equals(MASTER_NAMES_FLAT[randomNumber] + "m")) {
                score++;
            }

            notes.remove(randomNumber);
        }
        System.out.println("Round 3 Final Score: " + score + ".\n");

        
        
        // Round 4: Diminished Chords
        System.out.println("Round 4: Diminished Chords.");
        notes = newNoteList();
        
        score = 0;
        chordType = "Diminished";

        for (int i = 0; i < notes.size(); i++) {
            randomNumber = (int) (Math.random() * notes.size());
            System.out.println("Current Score: " + score + ". Submit Chord:");
            generateChord(notes.get(randomNumber), duration, chordType);

            String guess = myObj.nextLine();
            String correctAnswer = MASTER_NAMES_SHARP[randomNumber] + "dim";
            if (guess.equals(correctAnswer) || guess.equals(MASTER_NAMES_FLAT[randomNumber] + "dim")) {
                score++;
            }

            notes.remove(randomNumber);
        }
        System.out.println("Round 4 Final Score: " + score + ".\n");

        
        
        // Round 5: Augmented Chords
        System.out.println("Round 5: Augmented Chords.");
        notes = newNoteList();
        
        score = 0;
        chordType = "Augmented";

        for (int i = 0; i < notes.size(); i++) {
            randomNumber = (int) (Math.random() * notes.size());
            System.out.println("Current Score: " + score + ". Submit Chord:");
            generateChord(notes.get(randomNumber), duration, chordType);

            String guess = myObj.nextLine();
            String correctAnswer = MASTER_NAMES_SHARP[randomNumber] + "aug";
            if (guess.equals(correctAnswer) || guess.equals(MASTER_NAMES_FLAT[randomNumber] + "aug")) {
                score++;
            }

            notes.remove(randomNumber);
        }
        System.out.println("Round 5 Final Score: " + score + ".\n");

        
        
        myObj.close();
    }
    static void generateTone(float frequency, int duration) throws LineUnavailableException {
        float sampleRate = 44100;
        byte[] buf = new byte[1];
        AudioFormat af = new AudioFormat(sampleRate, 8, 1, true, false);
        SourceDataLine sdl = AudioSystem.getSourceDataLine(af);
        sdl.open(af);
        sdl.start();
        for (int i = 0; i < duration * (int) sampleRate / 1000; i++) {
            double angle = i / (sampleRate / frequency) * 2.0 * Math.PI;
            buf[0] = (byte) (Math.sin(angle) * 127.0);
            sdl.write(buf, 0, 1);
        }
        sdl.drain();
        sdl.stop();
        sdl.close();
    }
    
    static void generateChord(int rootFrequency, int duration, String chordType) throws LineUnavailableException {
        float sampleRate = 44100;
        byte[] buf = new byte[1];
        AudioFormat af = new AudioFormat(sampleRate, 8, 1, true, false);
        SourceDataLine sdl = AudioSystem.getSourceDataLine(af);
        sdl.open(af);
        sdl.start();

        // Determine the other two notes in the chord based on chordType
        int frequency2 = 0;
        int frequency3 = 0;

        // Find the index of the root note in MASTER_FREQUENCIES
        int rootIndex = -1;
        for (int i = 0; i < MASTER_FREQUENCIES.length; i++) {
            if (MASTER_FREQUENCIES[i] == rootFrequency) {
                rootIndex = i;
                break;
            }
        }
        if (rootIndex == -1) {
            System.out.println("Error: root note not found in MASTER_FREQUENCIES");
            return;
        }

        switch (chordType) {
            case "Major":
                frequency2 = MASTER_FREQUENCIES[(rootIndex + 4) % 12];
                frequency3 = MASTER_FREQUENCIES[(rootIndex + 7) % 12];
                break;
            case "Minor":
                frequency2 = MASTER_FREQUENCIES[(rootIndex + 3) % 12];
                frequency3 = MASTER_FREQUENCIES[(rootIndex + 7) % 12];
                break;
            case "Diminished":
                frequency2 = MASTER_FREQUENCIES[(rootIndex + 3) % 12];
                frequency3 = MASTER_FREQUENCIES[(rootIndex + 6) % 12];
                break;
            case "Augmented":
                frequency2 = MASTER_FREQUENCIES[(rootIndex + 4) % 12];
                frequency3 = MASTER_FREQUENCIES[(rootIndex + 8) % 12];
                break;
        }

        for (int i = 0; i < duration * (int) sampleRate / 1000; i++) {
            double angle1 = i / (sampleRate / rootFrequency) * 2.0 * Math.PI;
            double angle2 = i / (sampleRate / frequency2) * 2.0 * Math.PI;
            double angle3 = i / (sampleRate / frequency3) * 2.0 * Math.PI;
            buf[0] = (byte) ((Math.sin(angle1) + Math.sin(angle2) + Math.sin(angle3)) * 42.3333);
            sdl.write(buf, 0, 1);
        }
        sdl.drain();
        sdl.stop();
        sdl.close();
    }

}