def fact(n):
    if n <= 1:
        return 1
    else:
        return n * fact(n-1)

def fibonacci(n):
    # base case
    if n == 0 or n == 1:
        return n
    
    # recursive
    else:
        return fibonacci(n-1) + fibonacci(n-2)

def printTriangle(n):
    if n < 1: return # base case
    printTriangle(n - 1)
    print("[]" * n)
printTriangle(9)

'''
Exercise(1)
Define a recursive function for computing the sum of elements 
from a given list of numbers, such as [9,-3, 2, 0, 5, -12]
'''
# klo pake loop
def loopSumList(L):
    total = 0
    for num in L:
        total += num
    return total

# cara 1
def sumList(L):
    # base case
    if L == []:
        return 0

    # recursive case
    else:
        return L[0] + sumList(L[1:])

# cara 2
def sumList2(L):
    if L == []:
        return 0
    else: 
        return L[-1] + sumList2(L[:-1])

'''
Exercise(2)
Define a recursive function for counting the number of digits in a string, such as "Year 2024"
'''
# pake loop
def countDigits(st):
    totalDigit = 0
    for item in st:
        if item.isdigit():
            totalDigit += 1
    return totalDigit

# pake recursive
def countDigit(st):
    if st == "":
        return 0
    else:
        return st[0].isdigit() + countDigit(st[1:])

def countDigit1(st):
    if st == "":
        return 0
    else:
        if st[0].isdigit():
            return 1 + countDigit1(st[1:])
        else:
            return countDigit1(st[1:])


############################################## WORKSHEETS 3 ##############################################

''' 1
Define a recursive function balik( ) that takes a nonnegative integer n as input and
prints the digits of n vertically, starting with the low-order digit, without using strings.
For example:
>>> balik(3124)
    4
    2
    1
    3
'''
def balik(n):
    if n<10:
        print(n)
    else:
        print(n%10)
        balik(n//10)

''' 2
Define a recursive function cetak( ) that takes a nonnegative integer n as input and
prints the digits of n vertically, starting with the high-order digit, without using strings.
For example:
>>> cetak(31245)
3
1
2
4
5
'''
def cetak(n):
    if n<10:
        print(n)
    else:
        cetak(n//10)
        print(n%10)
# Penjelasan
# cetak (3124)
#    cetak(312)
#        cetak(31)
#            cetak(3)
#            print(3)
#        print(1)
#    print(2)
# print(4)


''' 3
Define a recursive function mini( ) that takes a list of integers L as input and
returns the minimum element in L.
For example:

>>> mini([3, 0, -5, 6, -2, 3])
-5
>>> mini([8])
8
'''
def mini(L):
    if len(L) == 1:
        return L[0]
    if L[0] < mini(L[1:]):
        return L[0]
    else: 
        return mini(L[1:])

''' 4
Define a recursive function countneg( ) that takes a list of integers L as input and
returns the total number of negative integers in L.
For example:
>>> countneg([3, 0, -5, 6, -2])
2
>>> countneg([])
0
>>> countneg([23, 7, 9])
0
'''
def countneg(L):
    if len(L) == 0:
        return 0
    if L[0] < 0:
        return 1 + countneg(L[1:])
    else:
        return 0 + countneg(L[1:])


''' 5
Write a recursive function numOnes( ) that takes a nonnegative integer n as input and
returns the number of 1s in the binary representation of n, without using strings.
Use the fact that this is equal to the number of 1s in the binary representation of n//2 (integer
division), plus 1 if n is odd.
For example:
>>> numOnes(0) #0
0
>>> numOnes(1) #1
1
>>> numOnes(14) #1110
3
>>> numOnes(15) #1111
4
>>> numOnes(32) #100000
1
>>> numOnes(33) #100001
2
'''
def numOnes(n):
    if n == 0:
        return 0
    if n % 2 == 1:
        return 1 + numOnes(n//2)
    else:
        return 0 + numOnes(n//2)


''' 6
Define a recursive function sumDigit which takes a positive integer as argument and
return the sum of its digits. Don’t convert the integer to a string.
Examples:
>>> sumDigit(31209)
15
>>> sumDigit(1000)
1
'''
def sumDigit(n):
    if n < 10:
        return n
    else:
        return n%10 + sumDigit(n//10)


''' 7
Define a recursive function sumTo1Digit which takes a positive integer as argument
and return the sum of its digits down to one digit. Don’t convert the integer to a
string.
Examples:
>>> sumTo1Digit(31209) #3+1+2+0+9 = 15, 1+5 = 6
6
>>> sumTo1Digit(1000)
1
>>> sumTo1Digit(99999999999)
9
'''
def sumTo1Digit(n):
    if n < 10:
        return n
    else:
        m = n%10 + sumTo1Digit(n//10)
        return sumTo1Digit(m)


############################################## PPT 09 ##############################################
'''
• Problem: Test whether a sentence is a palindrome
• Palindrome: A string that is equal to itself when you reverse all
characters. Punctuation marks are ignored. Upper case and
lower case make no difference.
• Examples: (ignore punctuation and lower/upper cases)
• kodok
• nababan
• Step on no pets.
• Madam, I’m Adam!
• Never odd or even.
'''

def isPalindrome(text):
    length = len(text)
    if (length <= 1): return True # Base case for shortest strings.
    # Get first and last characters, converted to lowercase.
    firstChar = text[0].lower()
    lastChar = text[-1].lower()
    if firstChar.islower() and lastChar.islower():
        # Both are letters.
        if (firstChar == lastChar):
        # Remove both first and last character.
            shorter = text[1:-1]
            return isPalindrome(shorter)
        else:
            return False
    elif not lastChar.islower():
        # Remove last character.
        shorter = text[:-1]
        return isPalindrome(shorter)
    else:
        # Remove first character.
        shorter = text[1:]
        return isPalindrome(shorter)


''' 
Exercise:
• Design a recursive function that will list all permutations of a word.
• A permutation is a rearrangement of the letters.
• For example, the string "bat" has six permutations:
"bat" "bta" "abt" "atb" "tba" "tab"
• How many permutations does the string “abcd” have?
'''
# cara 1
def permute(string):

    if len(string) == 1:
        return [string]

    else:
        result = []
        for i in range(len(string)):
            first_char = string[i]
            remaining = string[:i] + string[i+1:]
            for perm in permute(remaining):
                result.append(first_char + perm)
    return result

# cara 2
def permute1(string):

    if len(string) == 1:
        return [string]

    else:
        result = []
        smallerPerms = permute1(string[1:])      # all permutations of the rest of the string
        for perm in smallerPerms:
            for pos in range(len(perm) + 1):     # all possible insertion positions
                newPerm = perm[:pos] + string[0] + perm[pos:]
                result.append(newPerm)
    return result