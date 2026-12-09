.include "m8515def.inc"

.equ	DATA1	= 0x0060	;start address of SRAM array #1 --> Tabel A
.equ	DATA2	= 0x0080  	;start address of SRAM array #2 --> Tabel B
.def	temp	= r16		;temporary storage variable
.def	fib		= r17		;helper storage
.def	size	= r18		;size of block to be copied
	

START:
	ldi	temp,low(RAMEND)
	out	SPL,temp			;init Stack Pointer		
	ldi	temp,high(RAMEND)
	out	SPH,temp

INIT_BLOCK1:
	ldi	ZH,high(TABLE1*2)
	ldi	ZL,low(TABLE1*2)	; init Z-pointer
	ldi	YH,high(DATA1)
	ldi	YL,low(DATA1)		; init Y-pointer
	ldi	size, 3       		; set size
	rcall	FUNGSI_A	

INIT_BLOCK2:
	ldi	ZH,high(TABLE2*2)
	ldi	ZL,low(TABLE2*2)	; init Z-pointer
	ldi	XH,high(DATA1)
	ldi	XL,low(DATA1)		; init X-pointer
	ldi	YH,high(DATA2)         
	ldi	YL,low(DATA2)     	; reset Y-pointer
	ldi	size, 6       		; set size
	rcall	FUNGSI_B	


FOREVER:
	rjmp FOREVER


TABLE1:
    .db 0x01, 0x02, 0x03, 0x04, 0x05, 0x06		;start of table 1 (6 bytes)
	

TABLE2:
	.db 0x06, 0x02, 0x05, 0x09, 0x08, 0x01     ;start of table 2 (6 bytes)


FUNGSI_A:
    CLR fib              ; fib starts at 0
LOOP_A:
    LPM R19, Z+          ; read a
    LPM temp, Z+         ; read b
    ADD R19, temp		 ; compute a + b
    ST Y+, R19 			 ; store sum
    ADD fib, temp		 ; update fib
    ST Y+, fib           ; store fib
    DEC size
    BRNE LOOP_A
    RET

FUNGSI_B:
LOOP_B:
	LPM R20, Z+
	LD R21, X+
	MUL R20, R21
	ST Y+, R0
	CLR R1
	DEC size
	BRNE LOOP_B
	RET
