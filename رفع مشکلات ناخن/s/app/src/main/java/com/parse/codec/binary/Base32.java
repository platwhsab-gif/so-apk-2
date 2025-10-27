package com.parse.codec.binary;

/* loaded from: classes.dex */
public class Base32 extends BaseNCodec {
    private static final int BITS_PER_ENCODED_BYTE = 5;
    private static final int BYTES_PER_ENCODED_BLOCK = 8;
    private static final int BYTES_PER_UNENCODED_BLOCK = 5;
    private static final byte[] CHUNK_SEPARATOR = {13, 10};
    private static final byte[] DECODE_TABLE = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 63, -1, -1, 26, 27, 28, 29, 30, 31, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25};
    private static final byte[] ENCODE_TABLE = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 50, 51, 52, 53, 54, 55};
    private static final byte[] HEX_DECODE_TABLE = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 63, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, -1, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32};
    private static final byte[] HEX_ENCODE_TABLE = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86};
    private static final int MASK_5BITS = 31;
    private long bitWorkArea;
    private final int decodeSize;
    private final byte[] decodeTable;
    private final int encodeSize;
    private final byte[] encodeTable;
    private final byte[] lineSeparator;

    public Base32() {
        this(false);
    }

    public Base32(boolean useHex) {
        this(0, null, useHex);
    }

    public Base32(int lineLength) {
        this(lineLength, CHUNK_SEPARATOR);
    }

    public Base32(int lineLength, byte[] lineSeparator) {
        this(lineLength, lineSeparator, false);
    }

    public Base32(int lineLength, byte[] lineSeparator, boolean useHex) {
        super(5, 8, lineLength, lineSeparator == null ? 0 : lineSeparator.length);
        if (useHex) {
            this.encodeTable = HEX_ENCODE_TABLE;
            this.decodeTable = HEX_DECODE_TABLE;
        } else {
            this.encodeTable = ENCODE_TABLE;
            this.decodeTable = DECODE_TABLE;
        }
        if (lineLength > 0) {
            if (lineSeparator == null) {
                throw new IllegalArgumentException("lineLength " + lineLength + " > 0, but lineSeparator is null");
            }
            if (containsAlphabetOrPad(lineSeparator)) {
                String sep = StringUtils.newStringUtf8(lineSeparator);
                throw new IllegalArgumentException("lineSeparator must not contain Base32 characters: [" + sep + "]");
            }
            this.encodeSize = lineSeparator.length + 8;
            this.lineSeparator = new byte[lineSeparator.length];
            System.arraycopy(lineSeparator, 0, this.lineSeparator, 0, lineSeparator.length);
        } else {
            this.encodeSize = 8;
            this.lineSeparator = null;
        }
        this.decodeSize = this.encodeSize - 1;
    }

    @Override // com.parse.codec.binary.BaseNCodec
    void decode(byte[] in, int inPos, int inAvail) {
        int result;
        if (!this.eof) {
            if (inAvail < 0) {
                this.eof = true;
            }
            int i = 0;
            int inPos2 = inPos;
            while (true) {
                if (i >= inAvail) {
                    break;
                }
                int inPos3 = inPos2 + 1;
                byte b = in[inPos2];
                if (b == 61) {
                    this.eof = true;
                    break;
                }
                ensureBufferSize(this.decodeSize);
                if (b >= 0 && b < this.decodeTable.length && (result = this.decodeTable[b]) >= 0) {
                    this.modulus = (this.modulus + 1) % 8;
                    this.bitWorkArea = (this.bitWorkArea << 5) + result;
                    if (this.modulus == 0) {
                        byte[] bArr = this.buffer;
                        int i2 = this.pos;
                        this.pos = i2 + 1;
                        bArr[i2] = (byte) ((this.bitWorkArea >> 32) & 255);
                        byte[] bArr2 = this.buffer;
                        int i3 = this.pos;
                        this.pos = i3 + 1;
                        bArr2[i3] = (byte) ((this.bitWorkArea >> 24) & 255);
                        byte[] bArr3 = this.buffer;
                        int i4 = this.pos;
                        this.pos = i4 + 1;
                        bArr3[i4] = (byte) ((this.bitWorkArea >> 16) & 255);
                        byte[] bArr4 = this.buffer;
                        int i5 = this.pos;
                        this.pos = i5 + 1;
                        bArr4[i5] = (byte) ((this.bitWorkArea >> 8) & 255);
                        byte[] bArr5 = this.buffer;
                        int i6 = this.pos;
                        this.pos = i6 + 1;
                        bArr5[i6] = (byte) (this.bitWorkArea & 255);
                    }
                }
                i++;
                inPos2 = inPos3;
            }
            if (this.eof && this.modulus >= 2) {
                ensureBufferSize(this.decodeSize);
                switch (this.modulus) {
                    case 2:
                        byte[] bArr6 = this.buffer;
                        int i7 = this.pos;
                        this.pos = i7 + 1;
                        bArr6[i7] = (byte) ((this.bitWorkArea >> 2) & 255);
                        break;
                    case 3:
                        byte[] bArr7 = this.buffer;
                        int i8 = this.pos;
                        this.pos = i8 + 1;
                        bArr7[i8] = (byte) ((this.bitWorkArea >> 7) & 255);
                        break;
                    case 4:
                        this.bitWorkArea >>= 4;
                        byte[] bArr8 = this.buffer;
                        int i9 = this.pos;
                        this.pos = i9 + 1;
                        bArr8[i9] = (byte) ((this.bitWorkArea >> 8) & 255);
                        byte[] bArr9 = this.buffer;
                        int i10 = this.pos;
                        this.pos = i10 + 1;
                        bArr9[i10] = (byte) (this.bitWorkArea & 255);
                        break;
                    case 5:
                        this.bitWorkArea >>= 1;
                        byte[] bArr10 = this.buffer;
                        int i11 = this.pos;
                        this.pos = i11 + 1;
                        bArr10[i11] = (byte) ((this.bitWorkArea >> 16) & 255);
                        byte[] bArr11 = this.buffer;
                        int i12 = this.pos;
                        this.pos = i12 + 1;
                        bArr11[i12] = (byte) ((this.bitWorkArea >> 8) & 255);
                        byte[] bArr12 = this.buffer;
                        int i13 = this.pos;
                        this.pos = i13 + 1;
                        bArr12[i13] = (byte) (this.bitWorkArea & 255);
                        break;
                    case 6:
                        this.bitWorkArea >>= 6;
                        byte[] bArr13 = this.buffer;
                        int i14 = this.pos;
                        this.pos = i14 + 1;
                        bArr13[i14] = (byte) ((this.bitWorkArea >> 16) & 255);
                        byte[] bArr14 = this.buffer;
                        int i15 = this.pos;
                        this.pos = i15 + 1;
                        bArr14[i15] = (byte) ((this.bitWorkArea >> 8) & 255);
                        byte[] bArr15 = this.buffer;
                        int i16 = this.pos;
                        this.pos = i16 + 1;
                        bArr15[i16] = (byte) (this.bitWorkArea & 255);
                        break;
                    case 7:
                        this.bitWorkArea >>= 3;
                        byte[] bArr16 = this.buffer;
                        int i17 = this.pos;
                        this.pos = i17 + 1;
                        bArr16[i17] = (byte) ((this.bitWorkArea >> 24) & 255);
                        byte[] bArr17 = this.buffer;
                        int i18 = this.pos;
                        this.pos = i18 + 1;
                        bArr17[i18] = (byte) ((this.bitWorkArea >> 16) & 255);
                        byte[] bArr18 = this.buffer;
                        int i19 = this.pos;
                        this.pos = i19 + 1;
                        bArr18[i19] = (byte) ((this.bitWorkArea >> 8) & 255);
                        byte[] bArr19 = this.buffer;
                        int i20 = this.pos;
                        this.pos = i20 + 1;
                        bArr19[i20] = (byte) (this.bitWorkArea & 255);
                        break;
                }
            }
        }
    }

    @Override // com.parse.codec.binary.BaseNCodec
    void encode(byte[] bArr, int inPos, int inAvail) {
        if (!this.eof) {
            if (inAvail < 0) {
                this.eof = true;
                if (this.modulus != 0 || this.lineLength != 0) {
                    ensureBufferSize(this.encodeSize);
                    int savedPos = this.pos;
                    switch (this.modulus) {
                        case 1:
                            byte[] bArr2 = this.buffer;
                            int i = this.pos;
                            this.pos = i + 1;
                            bArr2[i] = this.encodeTable[((int) (this.bitWorkArea >> 3)) & 31];
                            byte[] bArr3 = this.buffer;
                            int i2 = this.pos;
                            this.pos = i2 + 1;
                            bArr3[i2] = this.encodeTable[((int) (this.bitWorkArea << 2)) & 31];
                            byte[] bArr4 = this.buffer;
                            int i3 = this.pos;
                            this.pos = i3 + 1;
                            bArr4[i3] = 61;
                            byte[] bArr5 = this.buffer;
                            int i4 = this.pos;
                            this.pos = i4 + 1;
                            bArr5[i4] = 61;
                            byte[] bArr6 = this.buffer;
                            int i5 = this.pos;
                            this.pos = i5 + 1;
                            bArr6[i5] = 61;
                            byte[] bArr7 = this.buffer;
                            int i6 = this.pos;
                            this.pos = i6 + 1;
                            bArr7[i6] = 61;
                            byte[] bArr8 = this.buffer;
                            int i7 = this.pos;
                            this.pos = i7 + 1;
                            bArr8[i7] = 61;
                            byte[] bArr9 = this.buffer;
                            int i8 = this.pos;
                            this.pos = i8 + 1;
                            bArr9[i8] = 61;
                            break;
                        case 2:
                            byte[] bArr10 = this.buffer;
                            int i9 = this.pos;
                            this.pos = i9 + 1;
                            bArr10[i9] = this.encodeTable[((int) (this.bitWorkArea >> 11)) & 31];
                            byte[] bArr11 = this.buffer;
                            int i10 = this.pos;
                            this.pos = i10 + 1;
                            bArr11[i10] = this.encodeTable[((int) (this.bitWorkArea >> 6)) & 31];
                            byte[] bArr12 = this.buffer;
                            int i11 = this.pos;
                            this.pos = i11 + 1;
                            bArr12[i11] = this.encodeTable[((int) (this.bitWorkArea >> 1)) & 31];
                            byte[] bArr13 = this.buffer;
                            int i12 = this.pos;
                            this.pos = i12 + 1;
                            bArr13[i12] = this.encodeTable[((int) (this.bitWorkArea << 4)) & 31];
                            byte[] bArr14 = this.buffer;
                            int i13 = this.pos;
                            this.pos = i13 + 1;
                            bArr14[i13] = 61;
                            byte[] bArr15 = this.buffer;
                            int i14 = this.pos;
                            this.pos = i14 + 1;
                            bArr15[i14] = 61;
                            byte[] bArr16 = this.buffer;
                            int i15 = this.pos;
                            this.pos = i15 + 1;
                            bArr16[i15] = 61;
                            byte[] bArr17 = this.buffer;
                            int i16 = this.pos;
                            this.pos = i16 + 1;
                            bArr17[i16] = 61;
                            break;
                        case 3:
                            byte[] bArr18 = this.buffer;
                            int i17 = this.pos;
                            this.pos = i17 + 1;
                            bArr18[i17] = this.encodeTable[((int) (this.bitWorkArea >> 19)) & 31];
                            byte[] bArr19 = this.buffer;
                            int i18 = this.pos;
                            this.pos = i18 + 1;
                            bArr19[i18] = this.encodeTable[((int) (this.bitWorkArea >> 14)) & 31];
                            byte[] bArr20 = this.buffer;
                            int i19 = this.pos;
                            this.pos = i19 + 1;
                            bArr20[i19] = this.encodeTable[((int) (this.bitWorkArea >> 9)) & 31];
                            byte[] bArr21 = this.buffer;
                            int i20 = this.pos;
                            this.pos = i20 + 1;
                            bArr21[i20] = this.encodeTable[((int) (this.bitWorkArea >> 4)) & 31];
                            byte[] bArr22 = this.buffer;
                            int i21 = this.pos;
                            this.pos = i21 + 1;
                            bArr22[i21] = this.encodeTable[((int) (this.bitWorkArea << 1)) & 31];
                            byte[] bArr23 = this.buffer;
                            int i22 = this.pos;
                            this.pos = i22 + 1;
                            bArr23[i22] = 61;
                            byte[] bArr24 = this.buffer;
                            int i23 = this.pos;
                            this.pos = i23 + 1;
                            bArr24[i23] = 61;
                            byte[] bArr25 = this.buffer;
                            int i24 = this.pos;
                            this.pos = i24 + 1;
                            bArr25[i24] = 61;
                            break;
                        case 4:
                            byte[] bArr26 = this.buffer;
                            int i25 = this.pos;
                            this.pos = i25 + 1;
                            bArr26[i25] = this.encodeTable[((int) (this.bitWorkArea >> 27)) & 31];
                            byte[] bArr27 = this.buffer;
                            int i26 = this.pos;
                            this.pos = i26 + 1;
                            bArr27[i26] = this.encodeTable[((int) (this.bitWorkArea >> 22)) & 31];
                            byte[] bArr28 = this.buffer;
                            int i27 = this.pos;
                            this.pos = i27 + 1;
                            bArr28[i27] = this.encodeTable[((int) (this.bitWorkArea >> 17)) & 31];
                            byte[] bArr29 = this.buffer;
                            int i28 = this.pos;
                            this.pos = i28 + 1;
                            bArr29[i28] = this.encodeTable[((int) (this.bitWorkArea >> 12)) & 31];
                            byte[] bArr30 = this.buffer;
                            int i29 = this.pos;
                            this.pos = i29 + 1;
                            bArr30[i29] = this.encodeTable[((int) (this.bitWorkArea >> 7)) & 31];
                            byte[] bArr31 = this.buffer;
                            int i30 = this.pos;
                            this.pos = i30 + 1;
                            bArr31[i30] = this.encodeTable[((int) (this.bitWorkArea >> 2)) & 31];
                            byte[] bArr32 = this.buffer;
                            int i31 = this.pos;
                            this.pos = i31 + 1;
                            bArr32[i31] = this.encodeTable[((int) (this.bitWorkArea << 3)) & 31];
                            byte[] bArr33 = this.buffer;
                            int i32 = this.pos;
                            this.pos = i32 + 1;
                            bArr33[i32] = 61;
                            break;
                    }
                    this.currentLinePos += this.pos - savedPos;
                    if (this.lineLength > 0 && this.currentLinePos > 0) {
                        System.arraycopy(this.lineSeparator, 0, this.buffer, this.pos, this.lineSeparator.length);
                        this.pos += this.lineSeparator.length;
                        return;
                    }
                    return;
                }
                return;
            }
            int i33 = 0;
            int inPos2 = inPos;
            while (i33 < inAvail) {
                ensureBufferSize(this.encodeSize);
                this.modulus = (this.modulus + 1) % 5;
                int inPos3 = inPos2 + 1;
                int i34 = bArr[inPos2];
                if (i34 < 0) {
                    i34 += 256;
                }
                this.bitWorkArea = (this.bitWorkArea << 8) + i34;
                if (this.modulus == 0) {
                    byte[] bArr34 = this.buffer;
                    int i35 = this.pos;
                    this.pos = i35 + 1;
                    bArr34[i35] = this.encodeTable[((int) (this.bitWorkArea >> 35)) & 31];
                    byte[] bArr35 = this.buffer;
                    int i36 = this.pos;
                    this.pos = i36 + 1;
                    bArr35[i36] = this.encodeTable[((int) (this.bitWorkArea >> 30)) & 31];
                    byte[] bArr36 = this.buffer;
                    int i37 = this.pos;
                    this.pos = i37 + 1;
                    bArr36[i37] = this.encodeTable[((int) (this.bitWorkArea >> 25)) & 31];
                    byte[] bArr37 = this.buffer;
                    int i38 = this.pos;
                    this.pos = i38 + 1;
                    bArr37[i38] = this.encodeTable[((int) (this.bitWorkArea >> 20)) & 31];
                    byte[] bArr38 = this.buffer;
                    int i39 = this.pos;
                    this.pos = i39 + 1;
                    bArr38[i39] = this.encodeTable[((int) (this.bitWorkArea >> 15)) & 31];
                    byte[] bArr39 = this.buffer;
                    int i40 = this.pos;
                    this.pos = i40 + 1;
                    bArr39[i40] = this.encodeTable[((int) (this.bitWorkArea >> 10)) & 31];
                    byte[] bArr40 = this.buffer;
                    int i41 = this.pos;
                    this.pos = i41 + 1;
                    bArr40[i41] = this.encodeTable[((int) (this.bitWorkArea >> 5)) & 31];
                    byte[] bArr41 = this.buffer;
                    int i42 = this.pos;
                    this.pos = i42 + 1;
                    bArr41[i42] = this.encodeTable[((int) this.bitWorkArea) & 31];
                    this.currentLinePos += 8;
                    if (this.lineLength > 0 && this.lineLength <= this.currentLinePos) {
                        System.arraycopy(this.lineSeparator, 0, this.buffer, this.pos, this.lineSeparator.length);
                        this.pos += this.lineSeparator.length;
                        this.currentLinePos = 0;
                    }
                }
                i33++;
                inPos2 = inPos3;
            }
        }
    }

    @Override // com.parse.codec.binary.BaseNCodec
    public boolean isInAlphabet(byte octet) {
        return octet >= 0 && octet < this.decodeTable.length && this.decodeTable[octet] != -1;
    }
}
