; Program Sistem Analisis Tingkat Korupsi
; R16 = Skor keparahan awal (5)
; R17 = Pengaruh transaksi (P)
; R18 = Keuntungan transaksi (K)
; R20 = Skor akhir

start:
	; Inisialisasi skor awal
	LDI R16, 5			; skor awal = 5

	; NPM 2506625981
	LDI R17, 2			; Pengaruh (P) = 2
	LDI R18, 5			; Keuntungan (K) = 5

	ADD R16, R17
      

cek_keuntungan_besar:
	CPI R18, 5			
	BRLO keuntungan_kecil

	ADD R16, R18
	RJMP cek_skor

keuntungan_kecil:
	INC R16

cek_skor:
	CPI R16, 12
	BRLO bukti_lemah

	MOV R20, R16
	RJMP selesai

bukti_lemah:
	CLR R20

selesai:
   RJMP selesai
