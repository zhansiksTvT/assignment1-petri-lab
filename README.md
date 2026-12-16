# assignment1-petri-lab
OOP Java Assignment 1 - Petri Lab 







// 1. What the program does
This program is a small Petri dish with microbes. A microbe can eat, live, divide and die. Every tick, each microbe loses some energy. Big microbes lose more energy.If a microbe has 80 energy or more it divides into two microbes.If the energy is 0, the microbe dies.

//2. How to compile and run
```
javac -d out src/*.java
java -cp out Main
java -cp out PetriTest
```

//3. Screenshots


![Main](docs/screenshots/main.png)
![Tests](docs/screenshots/tests.png)

//4. Questions
//Why is there no setter for species, energy and generation?
Species never changes, so it is final. Energy changes only in eat(), live() and divide(),
because these methods check the rules. 
With a setter, anyone can put a wrong value,
for example energy 500. Generation is set only when the microbe is born.

//Why does tick() save `before`?
New daughters go to the end of the array. If I don't save `before`, the loop also goes to the new daughters in the same tick. They can't divide, but they call live() and lose
energy in their first tick. This is wrong. With `before`, only old microbes live in this tick.


//My bug
In toString() I forgot the spaces. The output was `KirillE.coligen1 | energy70`. I added spaces in the strings, and now it is `Kirill E.coli gen 1 | energy 70`.



//5. AI use
Tool: Claude.
I used it to understand the task, to check my code, to find bugs and to learn git commands.
It also wrote a part of the PetriTest because I didn`t know how to write tests and README
