# Calculate the area and circumference of a circle
# from its radius.
# Step 1: Prompt for a radius.
# Step 2: Apply the area formula.
# Step 3: Print out the results.
import math
radius_str = input("Enter the radius of your circle: ")
radius_int = int(radius_str)
circumference = 2 * math.pi * radius_int
area = math.pi * (radius_int ** 2)
print(f"The cirumference is: {circumference:0.2f}")
print(f"The area is: {area:0.2f}")

# 0.2f : ngasih pembulatan 2 di belakang koma
someone = input("Name")
print("something", someone)
# (,) --> jadi spasi

print(12, "x", 15, "=", 12*15)
print(12, "x", 15, end = " = "); print(12*15)
(input("Give me a value"))

# Continuation
print("this is an example \
    of continuation")

my_int = 2
my_int = my_int + 3
print(my_int)

var = "bravo"
type(var)
"bravo".capitalize()

print(int("101",2))

y = 5/3
v = 5//3
print(y,v)

20%-7

principal = float(input("Principal: "))
apr = float(input("Interest rate: "))
for i in range(10):
    principal *= (1 + apr)
print("The value after 10 years:", principal)