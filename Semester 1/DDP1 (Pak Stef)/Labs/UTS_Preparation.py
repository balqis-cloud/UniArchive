def totalCapitalizedWords(sentence):
    words = sentence.split()
    return len([word for word in words if word[0].isupper()])
print(totalCapitalizedWords("Mau makan SUshi deh sumpah DEH eJ"))

def totalUppercaseWords(sentence):
    count = 0
    words = sentence.split()
    for word in words:
        if word[0].isupper():
            count += 1
        else:
            count += 0
    return count
print(totalUppercaseWords("Mau makan SUshi deh sumpah DEH eJ"))

def upperAJA(k):
    kt = k.split()
    return [kata for kata in kt if kata[0].isupper()]
print(upperAJA("Mau makan SUshi deh sumpah DEH eJ"))

def WordsInString(sentence):
    return sentence.split()
print(WordsInString("Hello nama gw dek Pacil dek Depe gitu ya"))

def totalKata(k):
    return len(k.split())
print(totalKata("Hello nama gw dek Pacil dek Depe gitu ya"))

list1 = [40,30,20,10]
list2 = list1
list3 = list1[:]
list2[2] = 2
print(list2)
print(list1 is list2)
print(list1 is list3)
print(id(list1), id(list2), id(list3))
print(list3)

lst = ['satu','\x64\x75\x61','tiga','empat']
lst2 = [kata[::-2] for kata in lst]
print(lst2)
print(lst[1][:1])

import copy
a = [[1, 2], [3, 4]]
shallow = a[:]             # shallow copy
deep = copy.deepcopy(a)    # deep copy
shallow[0][0] = 99
deep[0][0] = 99
print("a:", a)
print("shallow:", shallow)
print("deep:", deep)
shallow.pop()

# make a fuction for
lizt = [1, 2, 3,4,5,6]
#So that they are the squared numbers #[1,4,9,25,36]
def square(f):
    return [num**2 for num in f]
print(square(lizt))

lizt = [4,3,27,9,8888]
lizt = lizt.sort()
print(lizt)



'  BAHAS UTS '
# Essay 4
name_of_file = input("input file name = ")
opened_file = open(name_of_file, "r")
conctents = opened_file.read().split()
count = 0
for word in contents:
    if len(word)%2 == 1:
        count += 1
print(f"There are {count} words with odd lenght")
opened_file.close()

# Essay 5
def convolution(A, B):
    nA = len(A)
    nB = len(B)
    nC =  nA + nB - 1
    C = nC * [0]
    for i in range(nC):
        for j in range(i + 1):
            if j < nA and (i - j) < nB:
                C[i] = C[i] + A[j] * B[i - j]
    return C