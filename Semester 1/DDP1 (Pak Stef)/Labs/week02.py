########## ws1 nomor 2 ##########
ord("0") #cari ordo binernya
ord("k")
chr(90) #cari apa characternya dari ordo biner
bin(5) #cari angka biner dari ordo biner
bin(209)


########## ws1 nomor 3 ##########
a = 5
b = 8
print(a,b)
temp = a
a = b
b = temp
print(a,b)
# Ada cara singkat
a = 5
b = 8
print(a,b) 
a,b = b,a       #cuma python yang bisa
print(a,b)


x = (a := 15)
print(x)

########## KAMIS 4-9-25 ##########
for i in [0,1,2,3]:
    print(i)

#Lakukan penjumlahan terhadap 1,2,3,...,100

# for <var> in <sequence>:
#   <body>

total = 0
for num in range(1,101):
    total = total + num # sama aja kayak total += num
print(f"Total = {total}")

total = 0
for num in [1,2,3,4,5]:
    total += num
print(total)

print(list(range(20)))
for i in range(20):
    print(i, end=" ")

print(list(range(20,0,-1)))

########## ws1 nomor 12 ##########
num = 1
while num <= 130:
    num *= 2
print(num)

########## ws1 nomor 13 ##########
x = 100
while x >= 4:
    print(x, end=", ")
    x -= 4
print(0)

x = 100
while True:
    if x > 0:
        print(x, end=", ")
        x -= 4
    else:
        print(x)
        break

bin(2345)