# Java SoundPlaying
## Project Description
### Project Overview
This java project was initially developed in August of 2024 as a response to my interest in pitch recognition. I later continued the project from January to February of 2026, to where the project now is in its current state.
### Goals
 1. Understand frequencies and producing them using Java
 2. Produce all 12 Western-music tones
 3. Produce basic dyads and triads
### Purpose and Functionality
I created this project in order to practice my abilities with pitch recognition and Java programming. The simplest level of each was to create a list of the names and frequencies of all 12 tones used in western music. After creating these lists, randomized numbers are used to produce a unique sequence of these tones, each of which the user attempts to guess the pitch of. Correct guesses will reward the user a higher score. 
## Structural Arrangement
### Setup Data
This section of the project contains all of the lists which get referenced by game rounds. These lists are:
1. MASTER_FREQUENCIES - Frequencies of western music tones - one octave
2. MASTER_NAMES_SHARP - Names of western music tones using sharps
3. MASTER_NAMES_FLAT - Names of western music tones using flats
4. CHORD_NOTE_FREQUENCIES - Frequencies of western music tones - extras necessary for higher-pitched chords

   a. Creating a chord using a randomized number 1-12 to get a pitch and then get
   subsequent pitches for the third and fifth notes of the chord would work, but only
   for approximately the first half of the list. If the random number was above 6, then
   the note needed for the fifth would be out of the range of the other list of western
   music tones. 
6. NOTES_FOR_CHORDS - Indication of how many chromatic steps (individual notes) each note in a chord is above the root

   a. Major chord contains 0 (representing the root), 4 (representing a major 3rd), and
   7 (representing a perfect 5th)

   b. Minor chord contains 0 (representing the root), 3 (representing a minor 3rd), and
   7 (representing a perfect 5th)

   c. Diminished chord contains 0 (representing the root), 3 (representing a minor
   3rd), and 6 (representing a diminished 5th)

   d. Augmented chord contains 0 (representing the root), 4 (representing a major 3rd),
   and 8 (representing an augmented 5th)

There are also basic variables for this game, such as the duration (milliseconds) that something is to be played for, score of the player, scanner, randomNumber, chordType, and notes list (this list initially is the same as the master lists, but removes values once they have been played and the user makes a guess, so that pitches are not repeated.
### First Game Round
The first round of this game was the simplest to design. Only one note will be played, so the function call to generateTone will be relatively simple in comparison to the function calls in later rounds to generateChord. In the first round, a for loop is set up to iterate 12 times. In each of the iterations, one random number, and thus a new random pitch, is produced, then guessed by the user, and lastly it is removed from the possible list of numbers to be generated. When the user guesses the name of the note right, using either flat or sharp notation (if necessary), their score is increased by 1. After all 12 notes have been played in a random order, the system outputs the score of the user, and then moves onto the next round. I chose not to add a minimum score needed to move onto the next round because the objective of the program is to generally improve pitch recognition, not to perfect it. Pitch recognition does build upon itself, but it is not necessary to learn it in that order (i.e. you can learn to recognize a chord’s quality without knowing it’s notes).
### Other Game Rounds
All other rounds of the game are fundamentally the same code and structure. The only differences between the first round and other rounds are that more notes are used for chords, and the frequencies must be split in the generateChord method, rather than the single frequency in the generateTone method. The higher frequencies in the original set of 12 tones require notes which were outside of the original 12 tones in order to produce their chords, thus I created  the extra lists mentioned in 2.1. Setup Data. For each round 2-5, the program takes data from NOTES_FOR_CHORDS on what notes are used for the chord and sends them to GenerateChord. This plays the note, then the user must guess (1) the root note of the chord, (2) the quality of the chord. 1 point is awarded if they correctly guess both, otherwise 0 points are awarded.
### GenerateTone
This method is responsible for producing one pitch, taking in two parameters: frequency of pitch (in hertz) and duration (in milliseconds) of the sound. Using the javax.sound.sampled library, the method synthesizes the waveform corresponding to the inputted frequency and plays it through the system’s audio output. This is only used in the first round, but is similar to GenerateTone, which is used for all following rounds.
### GenerateChord
This method is responsible for producing chords composed of multiple notes. GenerateChord takes three parameters: the root note’s frequency, the duration of the chord, and a string indicating the chord type (Major, Minor, Diminished, or Augmented). The method calculates frequencies of additional notes using MASTER_FREQUENCIES and the NOTES_FOR_CHORDS interval patterns. The method then synthesizes all three notes and plays them together through the system’s audio output. This is used in rounds 2-5, where the user must identify the root note and quality of chords.
## Reflection
### Challenges
The main challenge of this project was understanding how to create chords. Once I created the generateTone function, I was able to understand its parameters and how I could easily make alterations to its inputs to create all tones, and how to set up the guessing features. However, generating chords was much more complicated because of the math statements used to play all 3 frequencies at once.
The only other challenge faced in this project was the reworking done when I continued this project. Initially, this project had quite large amounts of redundant code, however, the project was not set up in a way to easily replace the redundancies with method calls or more efficient storage methods. Because of my originally intricate structure, partially replacing old code and adding in debugging statements led to very little progress being made in a given programming session. At this point, I began to use ChatGPT to take the code for rounds 2-5 and remove the outdated sections in preparation for insertion of the new segments I created for the rounds. Once I made the proper sections for round 2, I used ChatGPT to add in the same code in rounds 3-5, with the only difference being the access to which chord type is in the round. After these sections were reworked and once again operational, I had a slight bit (under 5 minutes) of reorganization to do in the generateChord method in order to fit a more efficient structure.
## Resources
### Works Cited
This project was not based on the knowledge gained from any website. 
### AI(s) Used
Copilot - initial understanding of playing audio through the system audio output

ChatGPT - general mind mapping of project scope and hasty replacements of outdated code when new features were implemented.
