def box(width = 10, length = 10, height = 10):
    print(width, length, height) 

box(4) # 4 10 10
box(height = 9) # 10 10 9
box(8,2,1) # 8 2 1
box(length = 9, height = 8, width = 121) # 121 9 8

print(box.__name__)
kotak = box
kotak()
print(kotak.__name__)

help(str.upper)

def my_function():
    x = 10  # Local variable
    print(x)  # Accessible here
my_function()

# Different namespaces can have same variable names
x = "global x"

def test_namespace():
    x = "local x"
    print(f"Local x: {x}")

test_namespace()
print(f"Global x: {x}")