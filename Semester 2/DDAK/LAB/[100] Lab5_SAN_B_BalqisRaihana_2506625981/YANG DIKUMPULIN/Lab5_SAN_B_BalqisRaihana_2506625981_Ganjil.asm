; SOAL KODE GANJIL

.include "m8515def.inc"

.def temp            = r16
.def led_data        = r17        ; tidak digunakan, tapi tidak masalah
.def counter_speed   = r21        ; 0 = LAMBAT, 1 = CEPAT  (INT1)
.def counter_group   = r22        ; 0 = RED, 1 = GREEN     (INT0)

.org $00
	rjmp MAIN
.org $01
	rjmp GANTI_GROUP
.org $02
	rjmp GANTI_SPEED

MAIN:
	; INIT STACK POINTER
	ldi temp, HIGH(RAMEND)
	out SPH, temp
	ldi temp, LOW(RAMEND)
	out SPL, temp

	; PORT
	ldi temp, 0b00000000        ; Port D = input (tombol)
	out DDRD, temp
	ldi temp, 0b11111111
	out DDRA, temp              ; Port A = output (LED merah)
	ldi temp, 0b11111111
	out DDRB, temp              ; Port B = output (LED hijau)

	; INTERRUPT
	; Rising edge kedua INT0 dan INT1
	ldi temp, 0b00001111
	out MCUCR, temp
	; Enable INT0 dan INT1
	ldi temp, 0b11000000
	out GICR, temp
	sei

	; Inisialisasi: RED, LAMBAT
	ldi counter_group, 0
	ldi counter_speed, 0

; ============================================================
; MAIN LOOP
; ============================================================

LED_RED:
	; Matikan semua LED di awal siklus
	ldi temp, 0x00
	out PORTA, temp

	; Cek apakah masih di group RED? Jika tidak, pindah ke GREEN
	cpi counter_group, 0
	brne LED_GREEN

	; Pola Pertama: genap (A0,A2,A4,A6) = 0b01010101 
	ldi temp, 0b01010101
	out PORTA, temp
	rcall DELAY_ON

	; Mati sejenak (transisi)
	ldi temp, 0x00
	out PORTA, temp
	rcall DELAY_SWITCH

	; Pola Kedua: ganjil (A1,A3,A5,A7) = 0b10101010
	ldi temp, 0b10101010
	out PORTA, temp
	rcall DELAY_OFF

	rjmp LED_RED


LED_GREEN:
    ; Matikan semua LED di awal siklus
    ldi temp, 0x00
    out PORTB, temp

    ; Cek apakah masih GREEN? Jika tidak, kembali ke RED
    cpi counter_group, 1
    brne LED_RED

    ; Step 0: semua LED mati
    rcall DELAY_OFF

    ; Step 1: B0 dan B7
    ldi temp, 0b10000001
    out PORTB, temp
    rcall DELAY_ON

    ; Step 2: + B1 dan B6
    ldi temp, 0b11000011
    out PORTB, temp
    rcall DELAY_OFF

    ; Step 3: + B2 dan B5
    ldi temp, 0b11100111
    out PORTB, temp
    rcall DELAY_ON

    ; Step 4: + B3 dan B4 (semua nyala)
    ldi temp, 0b11111111
    out PORTB, temp
    rcall DELAY_OFF

    rjmp LED_GREEN


; ============================================================
; INTERRUPT
; ============================================================

GANTI_GROUP:
	; Toggle bit 0 counter_group (0 ? 1)
	ldi temp, 0x01
	eor counter_group, temp
	reti

GANTI_SPEED:
	; Toggle bit 0 counter_speed (0 ? 1)
	ldi temp, 0x01
	eor counter_speed, temp
	reti


; ============================================================
; DELAY
; ============================================================

DELAY_ON:
	tst counter_speed
	brne DO_DELAY_ON_CEPAT
	rcall DELAY_ON_LAMBAT
	ret
DO_DELAY_ON_CEPAT:
	rcall DELAY_ON_CEPAT
	ret

DELAY_OFF:
	tst counter_speed
	brne DO_DELAY_OFF_CEPAT
	rcall DELAY_OFF_LAMBAT
	ret
DO_DELAY_OFF_CEPAT:
	rcall DELAY_OFF_CEPAT
	ret


;====================================================================
;  SUBROUTINE DELAY DIBAWAH HARUS DIGUNAKAN DAN TIDAK BOLEH DIUBAH!
;====================================================================

DELAY_ON_CEPAT:
        ldi  r20, 2
L2:     ldi  r18, 80
        ldi  r19, 200
L1:     dec  r19
        brne L1
        dec  r18
        brne L1
        dec  r20
        brne L2
        ret

DELAY_ON_LAMBAT:
        ldi  r20, 3
L4:     ldi  r18, 200
        ldi  r19, 255
L3:     dec  r19
        brne L3
        dec  r18
        brne L3
        dec  r20
        brne L4
        ret

DELAY_OFF_CEPAT:
        rjmp DELAY_ON_CEPAT

DELAY_OFF_LAMBAT:
        rjmp DELAY_ON_LAMBAT

DELAY_SWITCH:
        ldi  r18, 25
        ldi  r19, 62
L_BM:   dec  r19
        brne L_BM
        dec  r18
        brne L_BM
        ret
