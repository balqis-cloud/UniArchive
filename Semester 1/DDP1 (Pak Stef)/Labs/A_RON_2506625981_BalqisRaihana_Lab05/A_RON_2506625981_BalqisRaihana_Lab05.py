# BALQIS RAIHANA 2506625981
# Kelas A
# Lab 05 -- 2025 

import string
# string of all lowercase and uppercase letters:
# 'abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ'
lowerupper = string.ascii_letters
def main():
    # Gather input from the user:
    # keyword, input file name, output file name, kind of operation
    keyword = input("Enter the secret keyword: ")
    in_name = input("Enter the input file name (including .txt): ")
    out_name = input("Enter the output file name (including .txt): ")
    operation = input("(E)ncrypt or (D)ecrypt? ")

    # Read all of the text out of the file as a string
    inf = open(in_name, "r")
    text = inf.read()
    inf.close()

    # Create dictionaries for encryption and decryption
    # Put the dictionaries in a list:
    # dictioEnc -- list of dictionaries for encryption
    # dictioDec -- list of dictionaries for decryption
    keylen = len(keyword)
    dictioEnc = []
    dictioDec = []
    for i in range(0,keylen):
        slice_keyword = lowerupper.index(keyword[i])
        d0 = dict(zip(lowerupper, lowerupper[slice_keyword:] + lowerupper[:slice_keyword]))
        dictioEnc.append(d0)
        d1 = dict(zip(lowerupper[slice_keyword:] + lowerupper[:slice_keyword], lowerupper))
        dictioDec.append(d1)

    # Encrypt or decrypt the text string provided by the user, character
    # by character, using the dictionaries
    result = "" # accumulate the result of encryption/decryption here
    for i in range(0, len(text)):
        char = text[i]
        
        if char in lowerupper:
            # pilih dictionary yang akan digunakan
            if operation.upper() == "E":
                result += dictioEnc[i%keylen][char]
            else:
                result += dictioDec[i%keylen][char]

        else:
            # menghiraukan tanda baca
            result += char

    # Save the result to a file
    print(f"The result has been saved to the file: {out_name}")
    outf = open(out_name, "w")
    outf.write(result)
    outf.close()

if __name__ == '__main__':
    main()