# BALQIS RAIHANA 2506625981
# Kelas A
# Lab 02 -- 2025 -- Number Conversions

# -----------------------------------beginning of program------------------------------------------------------------

print('Lab 02 DDP 1 -- 2025 -- Number Conversions\n')
print('From decimal to hexadecimal and binary')
print('--------------------------------------')

# read the user's input
myInt = int(input('Give a positive decimal integer: '))
# convert the integer stored in myInt to hex digits using a while loop
hexstr = '' # accumulator for hex digits, starting with empty string
temp = myInt
while temp > 0:
    hexdigit = temp % 16
    if hexdigit < 10: #get one hex digit: 0,1,2,3,4,5,6,7,8,9
        hexstr = str(hexdigit) + hexstr
    else: #get one hex digit: A, B, C, D, E, F
        hexstr = 'ABCDEF'[hexdigit-10:hexdigit-9] + hexstr
    temp = temp//16
print(f'The hexadecimal representation of {myInt} is 0x{hexstr}')

# convert the integer stored in myInt to binary digits using a while loop
binstr = ''
temp = myInt
while temp > 0:
    bindigit = temp % 2
    binstr = str(bindigit) + binstr
    temp = temp//2
print(f'The binary representation of {myInt} is 0b{binstr}')

print()
print('From binary to decimal')
print('----------------------')

# read the binary string from the user

binstr = input('Give a positive binary integer: ')

# convert the binary string to a correct decimal integer using a for loop
temp = binstr[2:] # remove '0b' using string slicing
temp = temp[::-1] # reverse the string
newInt = 0 # accumulator for decimal value
power = 0
for i in temp:
    if i == str(0): # which digit?
        bin_digit = 0
    else:
        bin_digit = 2 ** power
    newInt = newInt + bin_digit # add the appropriate power
    power +=1

print(f'The decimal representation of {binstr} is {newInt}')
print()
input('Press Enter to continue ...') # hold the screen display

# -------------------------------------------end of program------------------------------------------------