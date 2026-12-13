' Bahas Quiz 5: Recursive '

#1
def operation(lst, index1 = 0, index2 = 1):
    lst[index1], lst[index2] = lst[index2], lst[index1]

numList = [2, 9]
print(numList[::-1]) # prints [9, 2]

print(numList) # prints [2, 9]

operation(numList)
print(numList) # prints [9, 2] 

numList = operation(numList)
print(numList) # prints None
# ga ada return apa apa

#2
def sumSquare(lst):
    if lst == []: # len(lst == 0)
        return 0
    else:
        return lst[0] ** 2 + sumSquare(lst[1:])

# Klo boleh pake sum:
def sumz(lst):
    return sum(item**2 for item in lst)
lst = [2, -3, 5]
sumz(lst)
sumSquare(lst)

#3b
def checksumNPM(npm):
    a = 3 * (npm[0] + npm[2] + npm[4] + npm[6] + npm[8])
    b = npm[1] + npm[3] + npm[5] + npm[7]
    return (a + b) % 7
checksumNPM([2,5,0,6,6,2,5,9,8])

#4
def maxi(L):
    if len(L) == 1:
        return L[0]
    else:
        if L[0] > maxi(L[1:]):
            return L[0]
        else:
            return maxi(L[1:])
maxi([2,1,555,11141,414,62551,5,235,14,14,115,5525])

#5 
# ini algoritma Euclid GCD
def g(a, b):
    if b == 0: return a
    else: return g(b, a%b)
g(15, 51)

def f(a, b):
    return a if b == 0 else f(b, a%b)  # ternary operator
f(15, 51)