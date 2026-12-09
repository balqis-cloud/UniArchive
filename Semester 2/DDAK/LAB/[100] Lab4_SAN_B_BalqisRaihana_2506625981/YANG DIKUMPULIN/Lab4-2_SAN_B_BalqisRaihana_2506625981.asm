; ============================================================
; PROJECT HAIL MARY — Mission Stack Calculator
; Ryland Grace, PhD — Mission to Tau Ceti
; ATmega8515 | Stack-based Arithmetic Unit
; ============================================================
; PUSH = menyimpan hasil perhitungan sementara ke stack
;        (seperti Grace mencatat di whiteboard darurat)
; POP  = mengambil kembali nilai untuk operasi berikutnya
;        (seperti Grace mengingat kembali setelah amnesia)
; ============================================================

.include "m8515def.inc"

; Definisi Register
.def temp   = r16   ; Register sementara
.def op1    = r17   ; Operand 1
.def op2    = r18   ; Operand 2
.def result = r19   ; Hasil perhitungan sementara

; Definisi Konstanta
.equ MISSION_SCORE = 0x1A0 	; Alamat untuk menyimpan hasil akhir
.equ DIGIT_NPM = 1    		; TODO: isi dengan digit terakhir NPM Anda

; ---------------------------------
; Bagian inisialisasi
; ---------------------------------
RESET:
    ; Inisialisasi stack pointer
    LDI temp, LOW(RAMEND)  ; Ambil byte bawah dari RAMEND
    OUT SPL, temp          ; Simpan ke Stack Pointer Low
    LDI temp, HIGH(RAMEND) ; Ambil byte atas dari RAMEND
    OUT SPH, temp          ; Simpan ke Stack Pointer High

; ---------------------------------
; Program utama
; Digit NPM mod 4 = 0 ? (120 / 8) + (250 - 15 * 12)
; 	(total_fuel / efficiency_factor) + (max_capacity - burn_rate * days_elapsed)
;   "Grace menghitung ulang estimasi bahan bakar Astrophage
;    setelah menemukan kebocoran di tangki cadangan."
;
; Digit NPM mod 4 = 1 ? 220 - ((24 + 40) / 8 * 15)
; 	base_xenonite - ((grace_offer + rocky_offer) / exchange_rate * transport_cycles)
;   "Rocky menawarkan xenonite. Grace menghitung nilai tukar
;    sebelum menyetujui trade protocol antar spesies."
;
; Digit NPM mod 4 = 2 ? ((25 * 6) + (222 - 120)) / 4
;	((speed_factor * time_units) + (planned_coord - actual_coord)) / correction_divisor
;   "Koreksi lintasan menuju Tau Ceti — setiap unit delta
;    menentukan apakah Hail Mary akan sampai atau tersesat."
;
; Digit NPM mod 4 = 3 ? 15 + 4 * ((60 - 12) / 2)
;	base_thrust + burn_multiplier * ((max_cycles - heat_loss) / throttle_factor)
;   "Spin drive overheat. Grace mengoptimasi siklus thrust
;    agar kapal tidak hancur sebelum sampai tujuan."
; ---------------------------------
main:
    ; Langkah 1 — hitung [ketik sub-operasi pertama di sini]
	LDI op1, 24
	LDI op2, 40
	RCALL add_op	; op1 = 64 _ result = 64
    push result

    ; Langkah 2 — hitung [ketik sub-operasi kedua di sini]
	RCALL div_by_2
    RCALL div_by_2
	RCALL div_by_2
	push result

    ; Langkah 3 — hitung [ketik sub-operasi ketiga di sini]
	POP op1
	LDI op2, 15
	RCALL mul_op
    push result

    ; Langkah 4 — hitung [ketik sub-operasi keempat di sini]
	POP op2
	LDI op1, 220
	RCALL sub_op
    push result

    ; Simpan hasil akhir ke memori
    sts MISSION_SCORE, result

    ; Endless loop
    rjmp forever

forever:
    rjmp forever

; ---------------------------------
; Fungsi operasi aritmatika
; ---------------------------------
add_op:
    ; Implementasi operasi penjumlahan
    add op1, op2    ; op1 = op1 + op2
    mov result, op1
    ret

sub_op:
    ; Implementasi operasi pengurangan
    sub op1, op2    ; op1 = op1 - op2
    mov result, op1
    ret

mul_op:
    ; Implementasi operasi perkalian
    mul op1, op2    ; op1 * op2 ? r0:r1
    mov result, r0  ; Ambil byte rendah hasil perkalian
    ret

div_by_2:
    ; Implementasi pembagian dengan 2 (logical shift right)
    mov result, op1
    lsr result      ; result = op1 >> 1
    mov op1, result ; update op1 agar bisa langsung rcall lagi
    ret

; End of program — "It's the sign of the times! We got to get away!"
