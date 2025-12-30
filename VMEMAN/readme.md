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

//-----------------------------------------------------//
Project Structure
CS471 Project/
│
├── VMEMAN/         # Virtual Memory Manager Problem
│   ├── src/
    ├── build/
│   └── reports/    # Reports Saved Here
│
└── build.gradle / settings.gradle
//-----------------------------------------------------//

//------------------------------------------------------//
Running the Program

Open terminal in the project directory
Build and run:
gradle build
gradle run
The program results will be saved to the reports folder
//-----------------------------------------------------//