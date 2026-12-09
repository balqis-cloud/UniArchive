.include "m8515def.inc"

.def temp        = r16
.def count_shift = r17
.def persiapan   = r18
.def alert_flag  = r19
.def count_alert = r20

.equ LED_JAGA    = 0x01
.equ LED_REST    = 0x80
.equ LED_OFF     = 0x00
.equ LED_STANDBY = 0x7E

.org $00
    rjmp MAIN
.org $01
    rjmp INTERRUPT_HIGH_ALERT
.org $06
    rjmp INTERRUPT_SWITCH_SHIFT

MAIN:
    clr count_shift
    clr persiapan
    clr alert_flag
    clr count_alert
    ldi temp, 1
    mov count_shift, temp

    ldi temp, HIGH(RAMEND)
    out SPH, temp
    ldi temp, LOW(RAMEND)
    out SPL, temp

    ldi temp, 0xFF
    out DDRA, temp
    out DDRB, temp
    out DDRC, temp

    ldi temp, 0x00
    out DDRD, temp
    out PORTD, temp

    ldi temp, LED_OFF
    out PORTA, temp
    out PORTB, temp
    out PORTC, temp

    ; Timer0 prescaler 1024
    ldi temp, (1<<CS02)|(1<<CS00)
    out TCCR0, temp
    ldi temp, (1<<TOIE0)
    out TIMSK, temp

    ; INT0 rising edge
    ldi temp, (1<<ISC01)|(1<<ISC00)
    out MCUCR, temp
    ldi temp, (1<<INT0)
    out GICR, temp

    sei

; ============================================================
; MAIN LOOP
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

CHECK_SHIFT:
    cpi count_shift, 2
    breq SHIFT_2
    brlo SHIFT_1
    rjmp SHIFT_3

; ============================================================
; SHIFT 1
; ============================================================
SHIFT_1:
    ldi temp, LED_JAGA
    out PORTA, temp
    out PORTB, temp

    sbrs persiapan, 0
    rjmp SHIFT_1_NORMAL

    ldi temp, LED_REST
    out PORTC, temp
    rcall DELAY

    ldi temp, LED_OFF
    out PORTC, temp
    rcall DELAY

    clr persiapan
    inc count_shift
    rjmp CHECK_STATUS

SHIFT_1_NORMAL:
    ldi temp, LED_STANDBY
    out PORTC, temp
    rcall DELAY
    ldi temp, LED_OFF
    out PORTC, temp
    rcall DELAY
    rjmp CHECK_STATUS

; ============================================================
; SHIFT 2
; ============================================================
SHIFT_2:
    ldi temp, LED_JAGA
    out PORTB, temp
    out PORTC, temp

    sbrs persiapan, 0
    rjmp SHIFT_2_NORMAL

    ldi temp, LED_REST
    out PORTA, temp
    rcall DELAY

    ldi temp, LED_OFF
    out PORTA, temp
    rcall DELAY

    clr persiapan
    inc count_shift
    rjmp CHECK_STATUS

SHIFT_2_NORMAL:
    ldi temp, LED_STANDBY
    out PORTA, temp
    rcall DELAY
    ldi temp, LED_OFF
    out PORTA, temp
    rcall DELAY
    rjmp CHECK_STATUS

; ============================================================
; SHIFT 3
; ============================================================
SHIFT_3:
    ldi temp, LED_JAGA
    out PORTC, temp
    out PORTA, temp

    sbrs persiapan, 0
    rjmp SHIFT_3_NORMAL

    ldi temp, LED_REST
    out PORTB, temp
    rcall DELAY

    ldi temp, LED_OFF
    out PORTB, temp
    rcall DELAY

    clr persiapan
    ldi temp, 1
    mov count_shift, temp
    rjmp CHECK_STATUS

SHIFT_3_NORMAL:
    ldi temp, LED_STANDBY
    out PORTB, temp
    rcall DELAY
    ldi temp, LED_OFF
    out PORTB, temp
    rcall DELAY
    rjmp CHECK_STATUS

; ============================================================
; HIGH ALERT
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
; ISR
; ============================================================
INTERRUPT_SWITCH_SHIFT:
    push temp
    in temp, SREG
    push temp
    ldi temp, 1
    mov persiapan, temp
    pop temp
    out SREG, temp
    pop temp
    reti

INTERRUPT_HIGH_ALERT:
    push temp
    in temp, SREG
    push temp
    ldi temp, 1
    mov alert_flag, temp
    ldi temp, 10
    mov count_alert, temp
    pop temp
    out SREG, temp
    pop temp
    reti

; ============================================================
; DELAY
; ============================================================
DELAY:
    ldi r22, 125
    ldi r23, 249
L2:
    dec r23
    brne L2
    dec r22
    brne L2
    nop
    ret
