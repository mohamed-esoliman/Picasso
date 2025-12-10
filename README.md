[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/n4JhxjZ1)
# Picasso

An application that allows the user to create expressions that
evaluate to colors and then eventually to images.

The given code base is a good start, but it is sparsely documented
(document each method/part after you understand what it's doing), and,
as your application grows, you may need to refactor.

See the specification for Picasso on the course web site.

**Team Phenom members:**
- Brenda
- Christian
- Kidus
- Kriya
- Mohamed
 

## Running Picasso

To run Picasso, run `picasso.Main`

## Project Organization

`src` - the source code for the project

`conf` - the configuration files for the project

`images` - contains some sample images generated from Picasso. Some of the expressions for these images can be found in the `expressions` directory.

## Code Base History

This code base originated as a project in a course at Duke University.  The professors realized that the code could be designed better and refactored.  This code base has some code leftover from the original version.

## Extensions

### Learning Mode 
Click  the learning button to see step how the expression you have typed into the expression input box is turned from infix to postfix notation. It shows: 

- What token is being processed 

- Current operator stack 

- Current postfix output 

- At end final Postfix expression 

### Click to see colors and coordinates

User can click the canvas and get the following information in the status bar, where values are in the range [-1, 1]:

- X and Y coordinates
- RGB values 

## Features 

### Error Display 
Invalid expressions show error messages in red colour at the bottom left of the window. Common Errors: 

-Missing operands

-Mismatched Parentheses 

-Using unknown functions or variables 