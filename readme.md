//--------------------------------//
  CS471 Project – Stephen Usselman
//--------------------------------//

This project contains two separate programs implemented in Java:

//---------------------------------------------------------------------------------------------------------------------------------------------------//
1. Virtual Memory Manager (VMEMAN)
- Simulates page replacement algorithms: FIFO, LRU, MRU, and Optimal.
- Reads a text file of virtual addresses (Part2_ProjectData.txt) from the src/main/resources folder or a different file path if supplied via argument.
- Runs simulations for multiple page sizes (512, 1024, 2048 bytes) and number of frames (4, 8, 12).
- Outputs page fault statistics to both the console and a text file saved in the reports folder under the VMEMAN subproject root.
//---------------------------------------------------------------------------------------------------------------------------------------------------//
2. Producer-Consumer Simulation (PRODCONS)
- Simulates multiple producers and consumers working on a shared buffer.
- Generates a multi-page PDF report with aggregated statistics and charts for each simulation run.
- The PDF is saved in a reports folder under the PRODCONS subproject root.
//---------------------------------------------------------------------------------------------------------------------------------------------------//

//-----------------------------------------------------//
Project Structure
CS471 Project/
│
├── PRODCONS/       # Producer-Consumer Problem
│   ├── src/
    ├── build/
│   └── reports/    # Reports Saved Here
│
├── VMEMAN/         # Virtual Memory Manager Problem
│   ├── src/
    ├── build/
│   └── reports/    # Reports Saved Here
│
└── build.gradle / settings.gradle
//-----------------------------------------------------//

//----------------------------------------------------------------------------------------//
Running the Programs

Option 1: Run both programs from the root project

Open a terminal in the root project directory.
Build the project: gradle build
Run both programs: gradle run
All output reports will be saved to the reports folder in the corresponding subproject.
//----------------------------------------------------------------------------------------//
Option 2: Run an individual program

Change directory to the desired subproject:
cd VMEMAN OR cd PRODCONS
Build the project: gradle build
Run the program: gradle run
The program results will again be saved to the reports folder under the current subproject.
//----------------------------------------------------------------------------------------//