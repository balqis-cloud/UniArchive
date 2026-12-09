# lab07b.py
# This program draws a Hilbert curve fractal

import turtle as t
import random

t.tracer(3, 0) # Increase the first argument to speed up the drawing.
t.setworldcoordinates(0, 0, 700, 700)

LINE_LENGTH = 8 # Try changing the line length by a litte.
ANGLE = 90 # Try changing the turning angle by a few degrees.
LEVELS = 5 # Try changing the recursive level by a litte.

# function for changing the drawing color randomly
def changeColor():
    t.colormode(255)
    # create random color components
    r = int(random.random()*255)
    g = int(random.random()*255)
    b = int(random.random()*255)
    t.color(r, g, b)


# recursive function for drawing a quadrant
def hilbertCurveQuadrant(level, angle):
    if level == 0:
        # BASE CASE
        return
    else:
        # RECURSIVE CASE
        t.right(angle)
        hilbertCurveQuadrant(level - 1, -angle)
        changeColor()
        t.forward(LINE_LENGTH)
        t.left(angle)
        hilbertCurveQuadrant(level - 1, angle)
        changeColor()
        t.forward(LINE_LENGTH)
        hilbertCurveQuadrant(level - 1, angle)
        t.left(angle)
        changeColor()
        t.forward(LINE_LENGTH)
        hilbertCurveQuadrant(level - 1, -angle)
        t.right(angle)
        return

def hilbertCurve(startingPosition):
    # Move to starting position.t.penup()
    t.penup()
    t.goto(startingPosition)
    t.pendown()

    hilbertCurveQuadrant(LEVELS, ANGLE) # Draw lower left quadrant.
    changeColor()
    t.forward(LINE_LENGTH)

    hilbertCurveQuadrant(LEVELS, ANGLE) # Draw lower right quadrant.
    t.left(ANGLE)
    changeColor()
    t.forward(LINE_LENGTH)
    t.left(ANGLE)

    hilbertCurveQuadrant(LEVELS, ANGLE) # Draw upper right quadrant.
    changeColor()
    t.forward(LINE_LENGTH)

    hilbertCurveQuadrant(LEVELS, ANGLE) # Draw upper left quadrant.
    t.left(ANGLE)
    changeColor()
    t.forward(LINE_LENGTH)
    t.left(ANGLE)


t.title("A Colorful Hilbert Curve Fractal")
hilbertCurve((30, 350))
t.hideturtle()
t.exitonclick()