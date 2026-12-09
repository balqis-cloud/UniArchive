; SOAL KODE GANJIL

; ============================================================
;  SISTEM ROTASI SATPAM BANK - HIGH ALERT
;  AVR ATmega8515 - Timer0 Overflow + External Interrupt INT0

.include "m8515def.inc"

; ============================================================
;  REGISTER DEFINITIONS
; ============================================================
.def temp           = r16
.def count_shift    = r17
.def persiapan      = r18     
.def alert_flag     = r19     
.def count_alert    = r20

; ============================================================
;  LED PATTERNS
; ============================================================
.equ LED_JAGA       = 0b00000001
.equ LED_REST       = 0b10000000
.equ LED_OFF        = 0b00000000
.equ LED_STANDBY    = 0b01111110

; ============================================================
;  INTERRUPT VECTORS
; ============================================================
.org $00
    rjmp MAIN

; TODO! - Set Interrupt Vectors
.org $01
	rjmp INTERRUPT_HIGH_ALERT

.org $07
	rjmp INTERRUPT_SWITCH_SHIFT

; ============================================================
;  INITIALIZATION
; ============================================================
MAIN:
; TODO! - CLEAR VARIABLES
    clr count_shift
    clr persiapan
    clr alert_flag
    clr count_alert

INIT_STACK_POINTER:
    ; TODO! - Setup Stack Pointer
    ldi temp, high(RAMEND)
	out SPH, temp
	ldi temp, low(RAMEND)
	out SPL, temp

INIT_PORTS:
    ; TODO! - Configure Input Pin
	ldi temp, $00		; Input di PORTD
	out DDRD, temp

    ldi temp, $FF		
	out DDRA, temp		; Satpam A

	ldi temp, $FF		
	out DDRB, temp		; Satpam B

	ldi temp, $FF	
	out DDRC, temp		; Satpam C

INIT_INT_INTERRUPT:
    ; TODO! - Setup Timer0 Overflow Interrupt
    ldi temp, (1 << CS02) | (1 << CS00)
	out TCCR0, temp

	ldi temp, (1 << TOIE0)
	out TIMSK, temp

INIT_EXT_INTERRUPT:
    ; TODO! - Setup External Interrupt INT0
    ldi temp, 0b01000000
	out GICR, temp

	ldi temp, 0b00001111
	out MCUCR, temp
	sei

; ============================================================
;  MAIN LOOP
; ============================================================
CHECK_STATUS:
    sbrs alert_flag, 0
    rjmp CHECK_SHIFT
    cpi count_alert, 0
    breq NORMAL
    rjmp SET_ALL_ALERT

NORMAL:
    clr alert_flag
    rjmp CHECK_SHIFT

; ============================================================
;  CODE SEGMENT
; ============================================================
CHECK_SHIFT:
    cpi count_shift, 1
    breq SHIFT_2
    brlo SHIFT_1
    brne SHIFT_3

; ============================SHIFT 1=========================
SHIFT_1:
    ldi temp, LED_JAGA
    out PORTA, temp
    out PORTB, temp

    sbrs persiapan, 0       
    rjmp SHIFT_1_NORMAL 

    ldi temp, LED_OFF
    out PORTC, temp
    rcall DELAY

    ldi temp, LED_STANDBY
    out PORTC, temp
    rcall DELAY

    clr persiapan
    inc count_shift
    ldi temp, 3
    cpse count_shift, temp
    rjmp CHECK_STATUS
    clr count_shift
    rjmp CHECK_STATUS

SHIFT_1_NORMAL:
    ldi temp, LED_REST
    out PORTC, temp
    rcall DELAY
    rjmp CHECK_STATUS

; ============================SHIFT 2=========================
SHIFT_2:
    ldi temp, LED_JAGA
    out PORTB, temp
    out PORTC, temp

    sbrs persiapan, 0
    rjmp SHIFT_2_NORMAL

    ldi temp, LED_OFF
    out PORTA, temp
    rcall DELAY

    ldi temp, LED_STANDBY
    out PORTA, temp
    rcall DELAY

    clr persiapan
    inc count_shift
    ldi temp, 3
    cpse count_shift, temp
    rjmp CHECK_STATUS
    clr count_shift
    rjmp CHECK_STATUS

SHIFT_2_NORMAL:
    ldi temp, LED_REST
    out PORTA, temp
    rcall DELAY
    rjmp CHECK_STATUS

; ============================SHIFT 3=========================
SHIFT_3:
    ldi temp, LED_JAGA
    out PORTC, temp
    out PORTA, temp
	
    sbrs persiapan, 0
    rjmp SHIFT_3_NORMAL

    ldi temp, LED_OFF
    out PORTB, temp
    rcall DELAY

    ldi temp, LED_STANDBY
    out PORTB, temp
    rcall DELAY

    clr persiapan
    inc count_shift
    ldi temp, 3
    cpse count_shift, temp
    rjmp CHECK_STATUS
    clr count_shift
    rjmp CHECK_STATUS

SHIFT_3_NORMAL:
    ldi temp, LED_REST
    out PORTB, temp
    rcall DELAY
    rjmp CHECK_STATUS

; ============================================================
;  HIGH ALERT
; ============================================================
SET_ALL_ALERT:
    dec count_alert
    ldi temp, LED_JAGA
    out PORTA, temp
    out PORTB, temp
    out PORTC, temp
    rcall DELAY
    rjmp CHECK_STATUS

; ============================================================
;  TIMER0 OVERFLOW ISR
; ============================================================
INTERRUPT_SWITCH_SHIFT:
	; TODO! - Handle Timer0 Overflow Interrupt
    ldi persiapan, 1
	rjmp EXIT_INTERRUPT

; ============================================================
;  INT0 ISR - HIGH ALERT (rising edge)
; ============================================================
INTERRUPT_HIGH_ALERT:
    ; TODO! - Handle External Interrupt
	ldi temp, 1
	mov alert_flag, temp
	
	ldi temp, 10
	mov count_alert, temp
	rjmp EXIT_INTERRUPT

EXIT_INTERRUPT:
    reti

; ============================================================
;  DELAY ~2.5ms @ 8MHz
; ============================================================
DELAY:
    ldi  r22, 125
    ldi  r23, 249
L2:
    dec  r23
    brne L2
    dec  r22
    brne L2
    nop
    ret
