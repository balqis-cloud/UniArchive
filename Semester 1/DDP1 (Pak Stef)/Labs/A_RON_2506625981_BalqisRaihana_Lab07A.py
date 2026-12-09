# BALQIS RAIHANA 2506625981
# Kelas A
# Lab 07 -- 2025

# *******************************************************************
# lab07a.py
#
# Recursively translates words into digits
# *******************************************************************
def main():
    words = input("Please give a sequence of words: ")
    listOfWords = words.split()
    showDigits(listOfWords)

# Recursive function for translating a list of numeric words
# into a sequence of digits and print them
def showDigits(listOfWords):
    if len(listOfWords) == 1: # base case
        return printDigit(listOfWords[0])
    else: # recursive case
        return printDigit(listOfWords[0]), showDigits(listOfWords[1:])


# Function for translating one word and printing the digit
def printDigit(word):
#use a dictionary
    dictio = {"zero" : 0, "one" : 1, "two": 2, "three" : 3, "four": 4, 
    "five" : 5, "six" : 6, "seven" : 7, "eight" : 8, "nine" : 9}
    print(dictio.get(word), end = "")

if __name__ == '__main__':
    main()