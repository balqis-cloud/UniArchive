; ============================================================
;  SISTEM ROTASI SATPAM BANK - HIGH ALERT
;  AVR ATmega8515 - Timer0 Overflow + External Interrupt INT0

.include "m8515def.inc"

; ============================================================
;  REGISTER DEFINITIONS
; ============================================================
.def temp           = ...
.def count_shift    = ...
.def persiapan      = ...     
.def alert_flag     = ...     
.def count_alert    = ...

; ============================================================
;  LED PATTERNS
; ============================================================
.equ LED_JAGA       = ...
.equ LED_REST       = ...
.equ LED_OFF        = ...
.equ LED_STANDBY    = ...

; ============================================================
;  INTERRUPT VECTORS
; ============================================================
.org $00
    rjmp MAIN

; TODO! - Set Interrupt Vectors
...

; ============================================================
;  INITIALIZATION
; ============================================================
MAIN:
; TODO! - CLEAR VARIABLES
    ... count_shift
    ... persiapan
    ... alert_flag
    ... count_alert

INIT_STACK_POINTER:
    ; TODO! - Setup Stack Pointer
    ...

INIT_PORTS:
    ; TODO! - Configure Input Pin
    ...

INIT_INT_INTERRUPT:
    ; TODO! - Setup Timer0 Overflow Interrupt
    ...

INIT_EXT_INTERRUPT:
    ; TODO! - Setup External Interrupt INT0
    ...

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
    cpi count_shift, ...
    ... SHIFT_2
    ... SHIFT_1
    ... SHIFT_3

SHIFT_1:
    ldi temp, ...
    out ..., temp
    out ..., temp

    sbrs persiapan, 0       
    rjmp SHIFT_1_NORMAL  

    ldi temp, ...
    out ..., temp
    rcall DELAY

    ldi temp, ...
    out ..., temp
    rcall DELAY

    ... persiapan
    ... count_shift
    ldi temp, 3
    cpse ..., temp
    rjmp CHECK_STATUS
    ... count_shift
    rjmp CHECK_STATUS

SHIFT_1_NORMAL:
    ldi temp, ...
    out ..., temp
    rcall DELAY
    rjmp CHECK_STATUS

SHIFT_2:
    ldi temp, ...
    out ..., temp
    out ..., temp

    sbrs persiapan, 0
    rjmp SHIFT_2_NORMAL

    ldi temp, ...
    out ..., temp
    rcall DELAY

    ldi temp, ...
    out ..., temp
    rcall DELAY

    ... persiapan
    ... count_shift
    ldi temp, 3
    cpse ..., temp
    rjmp CHECK_STATUS
    ... count_shift
    rjmp CHECK_STATUS

SHIFT_2_NORMAL:
    ldi temp, ...
    out ..., temp
    rcall DELAY
    rjmp CHECK_STATUS

SHIFT_3:
    ldi temp, ...
    out ..., temp
    out ..., temp

    sbrs persiapan, 0
    rjmp SHIFT_3_NORMAL

    ldi temp, ...
    out ..., temp
    rcall DELAY

    ldi temp, ...
    out ..., temp
    rcall DELAY

    ... persiapan
    ... count_shift
    ldi temp, 3
    cpse ..., temp
    rjmp CHECK_STATUS
    ... count_shift
    rjmp CHECK_STATUS

SHIFT_3_NORMAL:
    ldi temp, ...
    out ..., temp
    rcall DELAY
    rjmp CHECK_STATUS

; ============================================================
;  HIGH ALERT
; ============================================================
SET_ALL_ALERT:
    dec count_alert
    ldi temp, ...
    out ..., temp
    out ..., temp
    out ..., temp
    rcall DELAY
    rjmp CHECK_STATUS

; ============================================================
;  TIMER0 OVERFLOW ISR
; ============================================================
INTERRUPT_SWITCH_SHIFT:
	; TODO! - Handle Timer0 Overflow Interrupt
    ...

; ============================================================
;  INT0 ISR - HIGH ALERT (rising edge)
; ============================================================
INTERRUPT_HIGH_ALERT:
    ; TODO! - Handle External Interrupt
	...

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
