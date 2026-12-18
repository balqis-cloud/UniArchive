DDP 2-G Week 2



%5.3f

3.1457 --> 3.145



Two types of data in java:

\- Primitive Data Type --> Nilai

\- Reference --> Alamat



liat huruf depan

Primitive: noncapital --> boolean

Reference: capital --> Boolean



All class in java are reference data types



Every primitive data type in java, has their own reference.

Boolean --> Boolean

int --> Integer

double --> Double



Yang disimpen di memori --> alamat (reference)



harus ada tipe data dan sama



only one statement if there is not ({})



String --> reference, doesn't have primitive



Test.java

|

v

compile: javac Test.java

|

v

Test class (isinya byte code)

java Test (RUN)





\- Variable global: defined in class, all method can access



\- Variable local: defined in method, just in one method





**SWITCH STATEMENTS**

if (status == 0){

    ...

} else if (status == 1){

    ...

} else if (status == 2){

    ...

} else if (status == 3){

    ...

} else {

}



klo ga ada kondisi khusus, pake break;



case 0 = if / elif

default = else



Casting --> ubah tipe data



java.lang --> doesn't need to be imported



object = instance of class



**METHOD:**

\- Instance method: tied to objects

  (object-name).(method-name)

\- Static method: tied to class

  (class-name).(static-method)



random()		\[0,1)

random()\*10		\[0,10)

(int) random()\*10	\[0,9]

random()\*50		\[0,50)

(int) random()\*50	\[0,49]

50 + (int) random()\*50	\[50,99]



class name in java = class

mau buat object --> new (constructor)





Interned String, no need "new ..."

String message = "Welcome to Java";



String s1 = "DDP2";

String s2 = "DDP2";

s1 and s2 refers to the same location

String s3 = new String("DDP2");

s3 doesn't refer to the previous DDP2 string, it makes new location



class Main {

    public static void main(String\[] args) {

            String s1 = "a";

            String s2 = "b";

 

            System.out.println(s1.equals(s2));    //false

            System.out.println(s1.compareTo(s2)); //-1

    }

}

## 

## **LOOPS**



Pre-Increments == ++a --> a = a+1

Perubahan langsung



Post-Increments == a++

Perubahan tidak langsung, tunggu sekali loop





1. While
initialization
condition
update
2. For
3. Do-while





## **CLASS**



Scanner obj = new *Scanner*(System.in);

\--> Constructor



extends: ini inheritance



object is instance of a class

attribute = instance variable



this.nama --> refer ke object/constructor



#### **Overloading Constructor**

Ambiguous Overloading/Invocation:

Nama sama, type parameter beda



Nama sama, Beda isi parameter



Contoh:

public Crab(){

}

public Crab(GreenFootImage gi){

}





## **MODIFIER**

**private** (-) 	--> 	hanya terlihat dalam kelas itu sendiri

**default** 	--> 	bisa diakses dari luar kelas selama dalam 1 package (directory)

**protected** (#) 	--> 	bisa diakses dalam package yang sama, atau di luar, asal ada hubungan inheritance

**public** (+) 	--> 	bisa diakses dari mana aja

SEMAKIN KE BAWAH, visibility makin luas



### 

## **PARADIGM OF PROGRAMMING**

**Imperative**

* OOP

&#x20;  - Encapsulation: kelas yang ada method, property, atribut

&#x20;  - Inheritance: superclass and subclass (is-a relationship)

&#x20;  - Polymorphism:

&#x20;  - Abstractive:

**Declarative**

* Functional programming
* Logic programming





## **ARRAY**

arr --> array

arr\[i] --> array

arr\[i]\[j] --> array

arr\[i]\[j]\[k] --> nilai

