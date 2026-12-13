j = 5
while j<5:
    print(j, end = ", ")
    j -= 1

################################# Week 4 #################################
# 1) Prompt user for an integer
# 2) Check whether it is even or odd, using if
# 3) Print the info on the screen
num = int(input("Insert an integer: "))
if (num % 2) == 0:
    print("Your number is even")
else:
    print("Your number is odd")

if num % 2: # num%2 jadi True
    print("Your number is odd")
else:
    print("Your number is even")


n = int(input("Insert any positive integer: "))
for i in range(1, n+1):
    y = "[]" * i
    print(y, end = " ")
    print()

################################# Week 5 #################################
print("fasilkom"[2:6])

print("\x7a")

ord("z")

print("\U00000001")

################################# Week 6 #################################
def div3(num):
    return not (num%3)
print(div3(9))

def f(x):
    x = x+1
    print(x)
a = 5
b = f(a)
print(a,b)

def swap(a,b):
    a,b = b,a
    print(f"a = {a}, b = {b}")
x = 5
y = 8
print(x,y)
swap(x,y)
print(x,y)
#ganti ini:
def swap(listy):
    listy[0], listy[1]= listy[1], listy[0]
    print(f"Dalam swap: listy = {listy}")
x = 5
y = 8
listmine = [x,y]
print(listmine)
swap(listmine)
print(listmine)