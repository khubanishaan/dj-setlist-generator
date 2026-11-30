# DJ Setlist Generator

A Java-based command-line application that helps DJs organize songs into a recommended setlist based on BPM and genre compatibility.

## The Problem

As someone interested in DJing and music, I find that organizing songs into a setlist can be time-consuming, especially when trying to create smooth transitions between different BPMs and genres. Manually deciding which songs work well together can be frustrating, particularly when working with a large collection of music.

## Project Goal

The goal of this project is to develop a tool that automatically arranges songs into a recommended playing order based on BPM differences and genre similarity, making DJ setlist planning easier.

## Features

- Manually enter songs with their title, artist, BPM, and genre.
- Validate song information to prevent empty fields and invalid BPM values.
- Store entered songs in an ArrayList during the current session.
- View the current song collection.
- Generate a setlist using a BPM and genre compatibility algorithm.
- Display the generated setlist in the terminal.
- Export the generated setlist as a TXT or CSV file with a custom filename.
- Open CSV exports in spreadsheet applications such as Excel or Google Sheets.
- Automatically organize exported files in a `setlists/` folder.
- Prevent existing setlist files from being accidentally overwritten.
- Handle commas and quotation marks within CSV text fields.

## How It Works

When the program starts, the user begins with an empty song collection.

The user can add songs through a command-line menu, view their song collection, and generate a recommended setlist. The program calculates compatibility based on BPM differences and genre similarity, then arranges the songs in a recommended order.

After generating a setlist, the user can view it in the terminal and optionally export it as a TXT or CSV file.

Songs are temporarily stored during the current program session and are not automatically loaded when the program restarts.

### Setlist Generation Algorithm

The application uses a greedy algorithm to recommend song transitions.

Each transition is assigned a cost using the following formula:

**Transition Cost = |BPM1 - BPM2| + Genre Penalty**

- Same genre: penalty of 0
- Different genre: penalty of 10
- Lower transition cost indicates a more compatible transition according to the program's scoring system.

The algorithm follows these steps:

1. Create a copy of the original song collection.
2. Select the song with the lowest BPM as the starting song.
3. Calculate the transition cost between the current song and every remaining song.
4. Choose the remaining song with the lowest transition cost.
5. Add that song to the setlist and remove it from the remaining collection.
6. Repeat until every song has been included.

The genre penalty of 10 is an initial design choice that balances BPM similarity with genre consistency.

Because this is a greedy algorithm, it chooses the best immediate transition rather than evaluating every possible ordering. Therefore, it does not guarantee the globally optimal setlist.

### System Flowchart

The following diagram illustrates the project's system workflow.

![DJ Setlist Generator System Flowchart](docs/system-flowchart.png)

The implementation was refined during development. The current application stores songs temporarily in memory and exports generated setlists to TXT or CSV files.

## Tech Stack

- **Language:** Java 26
- **Libraries:** Java standard library, including Scanner, ArrayList, BufferedWriter, and java.nio.file utilities
- **Algorithm:** Greedy selection based on BPM differences and genre compatibility
- **Data Storage:** ArrayList for temporary song storage and TXT or CSV files for exported setlists
- **User Interface:** Command-line interface (CLI)
- **Development Tools:** IntelliJ IDEA, Git, and GitHub
- **External APIs:** None

## Installation and Setup

### Requirements

To run this project, install:

- Java Development Kit (JDK) 26
- Git (to clone the repository)

IntelliJ IDEA is optional.

### Step 1: Clone the Repository

Open Terminal and run:

```bash
git clone https://github.com/khubanishaan/dj-setlist-generator.git
cd dj-setlist-generator
```

### Step 2: Verify Java Installation

```bash
java -version
javac -version
```

Both commands should report Java 26.

### Step 3: Compile the Application

Run these commands from the project root directory:

```bash
mkdir -p out/terminal-test
javac -d out/terminal-test src/Main.java src/Song.java src/SetlistGenerator.java
```

### Step 4: Run the Application

```bash
java -cp out/terminal-test Main
```

The application should display the main menu.

## Example Usage

### Main Menu

```text
===== DJ SETLIST GENERATOR =====
1. Add Song
2. View Songs
3. Generate Setlist
4. Exit
Enter your choice:
```

### Example Input

The user can select option `1` to add songs.

```text
Enter your choice: 1
Enter song title: Song A
Enter artist: Artist A
Enter BPM: 120
Enter genre: House
Song added successfully!
Total songs: 1
```

The user can repeat this process to add more songs.

Example song collection:

| Title | Artist | BPM | Genre |
|---|---|---|---|
| Song A | Artist A | 120 | House |
| Song B | Artist B | 128 | EDM |
| Song C | Artist C | 123 | House |
| Song D | Artist D | 130 | EDM |

### Example Generated Setlist

After entering the songs, the user selects option `3`.

```text
===== GENERATED DJ SETLIST =====
1. Song A | Artist A | 120 BPM | House
2. Song C | Artist C | 123 BPM | House
3. Song B | Artist B | 128 BPM | EDM
4. Song D | Artist D | 130 BPM | EDM
```

The program begins with the lowest-BPM song and chooses each following song using its transition cost.

### Exporting a Setlist

After generating a setlist, the program asks whether the user wants to save it.

```text
Would you like to save this setlist? (Y/N): Y

Choose export format:
1. TXT
2. CSV
Enter your choice: 2

Enter a filename (without extension): party
Setlist saved successfully to setlists/party.csv!
```

Selecting option `1` exports the setlist as a TXT file, while option `2` exports it as a CSV file.

Both formats are saved inside the `setlists/` folder, which is created automatically if it does not already exist.

Generated files are excluded from Git version control. If a file with the chosen name and extension already exists, the program prevents it from being overwritten.

### Example CSV Output

```csv
Number,Title,Artist,BPM,Genre
1,"Song A","Artist A",120,"House"
2,"Song C","Artist C",123,"House"
3,"Song B","Artist B",128,"EDM"
4,"Song D","Artist D",130,"EDM"
```

CSV export uses quotation marks around text fields and escapes internal quotation marks so song titles or artist names containing commas can be read correctly by spreadsheet applications.

## Project Structure

```text
dj-setlist-generator/
├── docs/
│   ├── eisenhower-matrix.pdf
│   └── system-flowchart.png
├── src/
│   ├── Main.java
│   ├── Song.java
│   └── SetlistGenerator.java
├── tests/
│   └── AlgorithmTest.java
├── .gitignore
└── README.md
```

The `out/` and `setlists/` folders are generated locally when compiling the program or saving setlists.

### Source Files

- **Main.java:** Handles the menu, song input, validation, setlist display, and TXT/CSV export.
- **Song.java:** Represents each song using its title, artist, BPM, and genre.
- **SetlistGenerator.java:** Calculates transition costs and generates the recommended song order.

### Algorithm Testing

`AlgorithmTest.java` contains tests used to check the setlist-generation algorithm during development.

To compile and run it from Terminal:

```bash
mkdir -p out/terminal-test
javac -d out/terminal-test src/Song.java src/SetlistGenerator.java tests/AlgorithmTest.java
java -cp out/terminal-test AlgorithmTest
```

These tests were successfully executed during MVP development.

## Project Roadmap

### Completed MVP

- [x] Set up the Java project and GitHub repository.
- [x] Create the Song class.
- [x] Implement manual song entry and validation.
- [x] Create the command-line menu.
- [x] Develop the BPM and genre compatibility algorithm.
- [x] Test the algorithm with different song combinations.
- [x] Generate and display recommended setlists.
- [x] Implement optional TXT export.
- [x] Add filename validation and prevent accidental overwriting.
- [x] Organize and clean up the Java code.
- [x] Test the program from IntelliJ and Terminal.
- [x] Verify the MVP using a fresh GitHub clone.

### Additional Feature

- [x] Implement CSV setlist export.
- [x] Add CSV formatting with headers and escaped text fields.

### Future Improvements

- [ ] Detect large BPM gaps and recommend bridging songs.
- [ ] Allow users to insert bridging songs into generated setlists.
- [ ] Import song collections from CSV files.
- [ ] Add musical key and energy levels to improve recommendations.
- [ ] Allow users to manually rearrange generated setlists.
- [ ] Develop a web interface using Java, Spring Boot, HTML, and CSS.

## Project Documentation

- [Eisenhower Matrix](docs/eisenhower-matrix.pdf)
- [System Flowchart](docs/system-flowchart.png)

These documents describe the original project planning and development priorities.

## Demo

[The video walkthrough will be linked here after recording.](https://drive.google.com/file/d/1kQZeRGM_cDHw9Vmko8WtgV99QekCetv2/view?usp=sharing)

## Development Status

The core MVP has been implemented and tested successfully.

CSV export has also been implemented as an additional feature. Both TXT and CSV exports have been tested.

Potential future enhancements are listed under Future Improvements.

## Author

**Shaan Khubani**

Purdue University — CS 193 Final Project
