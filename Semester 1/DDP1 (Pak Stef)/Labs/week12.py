import math

class Circle():

    def __init__(self, radius = 1):
        self._radius =  radius
        print(f"Call __init__ with radius = {radius}")
    
    def __str__(self):
        return f"Circle with radius of {radius}"

    def getPerimeter(self):
        return 2 * self._radius * math.pi

    def getArea(self):
        return math.pi * (self._radius ** 2)

    def setRadius(self, radius):
        self._radius = radius

bulat = Circle(9)


''' Worksheet 4 '''
class MyClass (object):
    def __init__(self):
        self.local_list = [ ]
        self.sum_int = 0
    def method1(self, param):
        for element in param:
            if element > 10: self.local_list.append(element)
    def method2(self):
        for element in self.local_list:
            self.sum_int += element
        return self.sum_int

inst1 = MyClass()
inst2 = MyClass()
inst1.method1([1,2,3])
print(inst1.local_list) # Line 1 = []
inst1.method1([10,11,12])
print(inst1.local_list) # Line 2 = [11, 12]
print(inst1.method2()) # Line 3 = 23
x = inst2.method2()
print(x) # Line 4 = 0

''' Implement a class that models a tally counter, a mechanical device that is used to 
count people-for example, to find out how many people attend a concert. Whenever the 
operator pushes a button, the counter value advances by one. We model this operation 
with a click method. A physical counter has a display to show the current value. In our 
simulation, we use a getValue method instead. '''

## tallyCounter.property
## This module defines the Counter Class
##

## Models a tally counter whose value can be incremented, viewed, set to a value or reset to 0

class Counter(object):
    def __init__(self):
        self._counter = 0
    def click(self):
        self._counter += 1
        self._counter = self._counter % 10000
        return self # supaya bisa c1.click().click().click()
    def setValue(self, value):
        self._counter = value
    def getValue(self):
        print(f"Nilai counter: {self._counter:04d}")
    def reset(self):
        self._counter = 0

# penggunaan
c1 = Counter()
for i in range(1000000):
    c1.getValue()
    c1.click()
c1.getValue()
c1.setValue(9999)
c1.click()
c1.getValue()

list1 = [10,20,30,[40,50]]
list2 = list1[:]
list1[0] = 15
list2[-1] = [88, 99]
print(list1)