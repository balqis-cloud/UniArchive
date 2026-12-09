.include "m8515def.inc"
.def temp = r17 ;temporary var
.def base = r18 ;Base number
.def exp = r19 	;Exponent
.def result = r25  ;Power Result

start: 
	ldi temp, low(RAMEND)		; temp = 
	out SPL, temp
	ldi temp, high(RAMEND)
	out SPH, temp				; SPH:SPL = 

getpower:
	ldi ZH, high(data*2)
	ldi ZL, low(data*2)
	lpm
	push r0	;KERJAKAN
	adiw ZL, 1					; Z pointer = 
	lpm			;KERJAKAN
	push r0	;KERJAKAN
	pop exp						; SPH:SPL = 	|	exp = 
	pop base
	rcall recpow

forever:
	rjmp forever

recpow:
	push temp
	push base
	push exp

basecase:
	tst exp			;KERJAKAN
	breq endcase	;KERJAKAN 					; RCALL PASTI ADA RET, RJMP GA NYIMPEN SESUATU DI STACK

reccase:
	mov temp, exp
	dec exp			;KERJAKAN
	rcall recpow
	mul result, base;KERJAKAN				
	mov result, r0	;KERJAKAN
	rjmp outrec

endcase:
	ldi result, 1	;KERJAKAN

outrec:
	pop exp		;KERJAKAN
	pop base	;KERJAKAN
	pop temp	;KERJAKAN
	ret

data: 
	.db 2,3
