Homework 9 

Finally, the overall group project ends with Homework 9. The final homework aims to elevate what was 
completed in the previous assignments and fully achieve the team's vision. The goal of the first 
assignment was to build the blueprint, and the second was to install the groundwork and build the 
engine, but now, finally, the team has implemented the final and most important touches to the game: 
the visuals. The assignment was more about completing the project's finishing touches than building 
a program from the ground up. A text-based version of the game was completed in the previous 
assignment, but the whole purpose of the project is to develop a game with visuals. It gives the 
user a better understanding of what is happening through images and creativity rather than reading 
through every event. The team added a view package that takes control of how the visuals operate, 
with aspects such as layout and design, along with its approach, such as movement of the avatar and 
putting the user in their point of view. There are additional layers to the development, as well as 
the addition of photos that will pop up based on where the user is in the story of the game. The 
evolution of the UMLs is also slightly different with the addition of the visuals. Rather than there 
being such an influx of entities that would have such a significant impact on the overall structure 
of the design, this was more of one large entity being integrated into the UML, breaking down the 
visual aspect of the game and how it interacts with the other entities around it. Overall, the 
program's structure is quite similar to how the program ran before, just with an additional layer 
that allows the user to see and play the game through images and engagement. 

java -jar game_engine.jar json_files/align_quest_game_elements.json –text
java -jar game_engine.jar json_files/align_quest_game_elements.json –graphics
java -jar game_engine.jar json_files/align_quest_game_elements.json –batch myInput.txt
java -jar game_engine.jar json_files/align_quest_game_elements.json –batch myInput.txt myOutput.txt