# BALQIS RAIHANA 2506625981
import turtle

turtle.bgcolor("black")
turtle.shape("turtle")

# TODO: Buatlah rumah kreatif kalian di sini!
turtle.width(5)
turtle.speed(5)
turtle.penup()

turtle.pendown()
turtle.color("black")
turtle.fillcolor("wheat2")
turtle.begin_fill()

turtle.goto(0,0)
turtle.forward(500)
turtle.right(90)
turtle.forward(200)
turtle.right(90)
turtle.forward(500)
turtle.right(90)
turtle.forward(200)

turtle.penup()
turtle.end_fill()

#
turtle.goto(-15,0)
turtle.pendown()
turtle.color("black")
turtle.fillcolor("brown")
turtle.begin_fill()

turtle.right(90)
turtle.forward(530)
turtle.right(-120)
turtle.forward(530)
turtle.right(-120)
turtle.forward(530)

turtle.penup()
turtle.end_fill()

# pintu
turtle.goto(225,-200)
turtle.pendown()
turtle.color("black")
turtle.fillcolor("hotpink")
turtle.begin_fill()

turtle.left(30)
turtle.left(90)
turtle.forward(50)
turtle.left(90)
turtle.forward(100)
turtle.left(90)
turtle.forward(50)
turtle.left(90)
turtle.forward(100)

turtle.penup()
turtle.end_fill()

turtle.hideturtle()
turtle.exitonclick()