package com.bumptech.glide.gifdecoder;

import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.gifdecoder.GifDecoder;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes.dex */
public class StandardGifDecoder implements GifDecoder {

    /* renamed from: u, reason: collision with root package name */
    private static final String f3327u = "StandardGifDecoder";

    /* renamed from: a, reason: collision with root package name */
    private int[] f3328a;

    /* renamed from: b, reason: collision with root package name */
    private final int[] f3329b;

    /* renamed from: c, reason: collision with root package name */
    private final GifDecoder.BitmapProvider f3330c;

    /* renamed from: d, reason: collision with root package name */
    private ByteBuffer f3331d;

    /* renamed from: e, reason: collision with root package name */
    private byte[] f3332e;

    /* renamed from: f, reason: collision with root package name */
    private short[] f3333f;

    /* renamed from: g, reason: collision with root package name */
    private byte[] f3334g;

    /* renamed from: h, reason: collision with root package name */
    private byte[] f3335h;

    /* renamed from: i, reason: collision with root package name */
    private byte[] f3336i;

    /* renamed from: j, reason: collision with root package name */
    private int[] f3337j;

    /* renamed from: k, reason: collision with root package name */
    private int f3338k;

    /* renamed from: l, reason: collision with root package name */
    private GifHeader f3339l;

    /* renamed from: m, reason: collision with root package name */
    private Bitmap f3340m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f3341n;

    /* renamed from: o, reason: collision with root package name */
    private int f3342o;

    /* renamed from: p, reason: collision with root package name */
    private int f3343p;

    /* renamed from: q, reason: collision with root package name */
    private int f3344q;

    /* renamed from: r, reason: collision with root package name */
    private int f3345r;

    /* renamed from: s, reason: collision with root package name */
    private Boolean f3346s;

    /* renamed from: t, reason: collision with root package name */
    private Bitmap.Config f3347t;

    public StandardGifDecoder(GifDecoder.BitmapProvider bitmapProvider) {
        this.f3329b = new int[256];
        this.f3347t = Bitmap.Config.ARGB_8888;
        this.f3330c = bitmapProvider;
        this.f3339l = new GifHeader();
    }

    public StandardGifDecoder(GifDecoder.BitmapProvider bitmapProvider, GifHeader gifHeader, ByteBuffer byteBuffer, int i8) {
        this(bitmapProvider);
        q(gifHeader, byteBuffer, i8);
    }

    private int i(int i8, int i9, int i10) {
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        for (int i16 = i8; i16 < this.f3343p + i8; i16++) {
            byte[] bArr = this.f3336i;
            if (i16 >= bArr.length || i16 >= i9) {
                break;
            }
            int i17 = this.f3328a[bArr[i16] & 255];
            if (i17 != 0) {
                i11 += (i17 >> 24) & 255;
                i12 += (i17 >> 16) & 255;
                i13 += (i17 >> 8) & 255;
                i14 += i17 & 255;
                i15++;
            }
        }
        int i18 = i8 + i10;
        for (int i19 = i18; i19 < this.f3343p + i18; i19++) {
            byte[] bArr2 = this.f3336i;
            if (i19 >= bArr2.length || i19 >= i9) {
                break;
            }
            int i20 = this.f3328a[bArr2[i19] & 255];
            if (i20 != 0) {
                i11 += (i20 >> 24) & 255;
                i12 += (i20 >> 16) & 255;
                i13 += (i20 >> 8) & 255;
                i14 += i20 & 255;
                i15++;
            }
        }
        if (i15 == 0) {
            return 0;
        }
        return ((i11 / i15) << 24) | ((i12 / i15) << 16) | ((i13 / i15) << 8) | (i14 / i15);
    }

    private void j(a aVar) {
        Boolean bool;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int[] iArr = this.f3337j;
        int i13 = aVar.f3351d;
        int i14 = this.f3343p;
        int i15 = i13 / i14;
        int i16 = aVar.f3349b / i14;
        int i17 = aVar.f3350c / i14;
        int i18 = aVar.f3348a / i14;
        boolean z8 = this.f3338k == 0;
        int i19 = this.f3345r;
        int i20 = this.f3344q;
        byte[] bArr = this.f3336i;
        int[] iArr2 = this.f3328a;
        Boolean bool2 = this.f3346s;
        int i21 = 8;
        int i22 = 0;
        int i23 = 0;
        int i24 = 1;
        while (true) {
            bool = bool2;
            if (i22 >= i15) {
                break;
            }
            if (aVar.f3352e) {
                if (i23 >= i15) {
                    i8 = i15;
                    int i25 = i24 + 1;
                    if (i25 == 2) {
                        i24 = i25;
                        i23 = 4;
                    } else if (i25 != 3) {
                        i24 = i25;
                        if (i25 == 4) {
                            i23 = 1;
                            i21 = 2;
                        }
                    } else {
                        i24 = i25;
                        i23 = 2;
                        i21 = 4;
                    }
                } else {
                    i8 = i15;
                }
                i9 = i23 + i21;
            } else {
                i8 = i15;
                i9 = i23;
                i23 = i22;
            }
            int i26 = i23 + i16;
            boolean z9 = i14 == 1;
            if (i26 < i20) {
                int i27 = i26 * i19;
                int i28 = i27 + i18;
                int i29 = i28 + i17;
                int i30 = i27 + i19;
                if (i30 < i29) {
                    i29 = i30;
                }
                i10 = i9;
                int i31 = i22 * i14 * aVar.f3350c;
                if (z9) {
                    int i32 = i28;
                    while (true) {
                        i11 = i16;
                        if (i32 >= i29) {
                            break;
                        }
                        int i33 = iArr2[bArr[i31] & 255];
                        if (i33 != 0) {
                            iArr[i32] = i33;
                        } else if (z8 && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i31 += i14;
                        i32++;
                        i16 = i11;
                    }
                } else {
                    i11 = i16;
                    int i34 = ((i29 - i28) * i14) + i31;
                    int i35 = i28;
                    while (true) {
                        i12 = i17;
                        if (i35 < i29) {
                            int i36 = i(i31, i34, aVar.f3350c);
                            if (i36 != 0) {
                                iArr[i35] = i36;
                            } else if (z8 && bool == null) {
                                bool = Boolean.TRUE;
                            }
                            i31 += i14;
                            i35++;
                            i17 = i12;
                        }
                    }
                    bool2 = bool;
                    i22++;
                    i16 = i11;
                    i17 = i12;
                    i15 = i8;
                    i23 = i10;
                }
            } else {
                i10 = i9;
                i11 = i16;
            }
            i12 = i17;
            bool2 = bool;
            i22++;
            i16 = i11;
            i17 = i12;
            i15 = i8;
            i23 = i10;
        }
        if (this.f3346s == null) {
            this.f3346s = Boolean.valueOf(bool == null ? false : bool.booleanValue());
        }
    }

    private void k(a aVar) {
        a aVar2 = aVar;
        int[] iArr = this.f3337j;
        int i8 = aVar2.f3351d;
        int i9 = aVar2.f3349b;
        int i10 = aVar2.f3350c;
        int i11 = aVar2.f3348a;
        boolean z8 = this.f3338k == 0;
        int i12 = this.f3345r;
        byte[] bArr = this.f3336i;
        int[] iArr2 = this.f3328a;
        int i13 = 0;
        byte b8 = -1;
        while (i13 < i8) {
            int i14 = (i13 + i9) * i12;
            int i15 = i14 + i11;
            int i16 = i15 + i10;
            int i17 = i14 + i12;
            if (i17 < i16) {
                i16 = i17;
            }
            int i18 = aVar2.f3350c * i13;
            int i19 = i15;
            while (i19 < i16) {
                byte b9 = bArr[i18];
                int i20 = i8;
                int i21 = b9 & 255;
                if (i21 != b8) {
                    int i22 = iArr2[i21];
                    if (i22 != 0) {
                        iArr[i19] = i22;
                    } else {
                        b8 = b9;
                    }
                }
                i18++;
                i19++;
                i8 = i20;
            }
            i13++;
            aVar2 = aVar;
        }
        Boolean bool = this.f3346s;
        this.f3346s = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.f3346s == null && z8 && b8 != -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v15, types: [short] */
    /* JADX WARN: Type inference failed for: r7v17 */
    private void l(a aVar) {
        int i8;
        int i9;
        short s8;
        StandardGifDecoder standardGifDecoder = this;
        if (aVar != null) {
            standardGifDecoder.f3331d.position(aVar.f3357j);
        }
        if (aVar == null) {
            GifHeader gifHeader = standardGifDecoder.f3339l;
            i8 = gifHeader.f3315f;
            i9 = gifHeader.f3316g;
        } else {
            i8 = aVar.f3350c;
            i9 = aVar.f3351d;
        }
        int i10 = i8 * i9;
        byte[] bArr = standardGifDecoder.f3336i;
        if (bArr == null || bArr.length < i10) {
            standardGifDecoder.f3336i = standardGifDecoder.f3330c.e(i10);
        }
        byte[] bArr2 = standardGifDecoder.f3336i;
        if (standardGifDecoder.f3333f == null) {
            standardGifDecoder.f3333f = new short[4096];
        }
        short[] sArr = standardGifDecoder.f3333f;
        if (standardGifDecoder.f3334g == null) {
            standardGifDecoder.f3334g = new byte[4096];
        }
        byte[] bArr3 = standardGifDecoder.f3334g;
        if (standardGifDecoder.f3335h == null) {
            standardGifDecoder.f3335h = new byte[4097];
        }
        byte[] bArr4 = standardGifDecoder.f3335h;
        int iP = p();
        int i11 = 1 << iP;
        int i12 = i11 + 1;
        int i13 = i11 + 2;
        int i14 = iP + 1;
        int i15 = (1 << i14) - 1;
        int i16 = 0;
        for (int i17 = 0; i17 < i11; i17++) {
            sArr[i17] = 0;
            bArr3[i17] = (byte) i17;
        }
        byte[] bArr5 = standardGifDecoder.f3332e;
        int i18 = i14;
        int i19 = i13;
        int i20 = i15;
        int iO = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        int i25 = -1;
        int i26 = 0;
        int i27 = 0;
        while (true) {
            if (i16 >= i10) {
                break;
            }
            if (iO == 0) {
                iO = o();
                if (iO <= 0) {
                    standardGifDecoder.f3342o = 3;
                    break;
                }
                i21 = 0;
            }
            i23 += (bArr5[i21] & 255) << i22;
            i21++;
            iO--;
            int i28 = i22 + 8;
            int i29 = i19;
            int i30 = i18;
            int i31 = i25;
            int i32 = i14;
            int i33 = i26;
            while (true) {
                if (i28 < i30) {
                    i25 = i31;
                    i19 = i29;
                    i22 = i28;
                    standardGifDecoder = this;
                    i26 = i33;
                    i14 = i32;
                    i18 = i30;
                    break;
                }
                int i34 = i13;
                int i35 = i23 & i20;
                i23 >>= i30;
                i28 -= i30;
                if (i35 == i11) {
                    i20 = i15;
                    i30 = i32;
                    i29 = i34;
                    i13 = i29;
                    i31 = -1;
                } else {
                    if (i35 == i12) {
                        i22 = i28;
                        i26 = i33;
                        i19 = i29;
                        i14 = i32;
                        i13 = i34;
                        i25 = i31;
                        i18 = i30;
                        standardGifDecoder = this;
                        break;
                    }
                    if (i31 == -1) {
                        bArr2[i24] = bArr3[i35];
                        i24++;
                        i16++;
                        i31 = i35;
                        i33 = i31;
                        i13 = i34;
                        i28 = i28;
                    } else {
                        if (i35 >= i29) {
                            bArr4[i27] = (byte) i33;
                            i27++;
                            s8 = i31;
                        } else {
                            s8 = i35;
                        }
                        while (s8 >= i11) {
                            bArr4[i27] = bArr3[s8];
                            i27++;
                            s8 = sArr[s8];
                        }
                        i33 = bArr3[s8] & 255;
                        byte b8 = (byte) i33;
                        bArr2[i24] = b8;
                        while (true) {
                            i24++;
                            i16++;
                            if (i27 <= 0) {
                                break;
                            }
                            i27--;
                            bArr2[i24] = bArr4[i27];
                        }
                        byte[] bArr6 = bArr4;
                        if (i29 < 4096) {
                            sArr[i29] = (short) i31;
                            bArr3[i29] = b8;
                            i29++;
                            if ((i29 & i20) == 0 && i29 < 4096) {
                                i30++;
                                i20 += i29;
                            }
                        }
                        i31 = i35;
                        i13 = i34;
                        i28 = i28;
                        bArr4 = bArr6;
                    }
                }
            }
        }
        Arrays.fill(bArr2, i24, i10, (byte) 0);
    }

    private Bitmap n() {
        Boolean bool = this.f3346s;
        Bitmap bitmapA = this.f3330c.a(this.f3345r, this.f3344q, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f3347t);
        bitmapA.setHasAlpha(true);
        return bitmapA;
    }

    private int o() {
        int iP = p();
        if (iP <= 0) {
            return iP;
        }
        ByteBuffer byteBuffer = this.f3331d;
        byteBuffer.get(this.f3332e, 0, Math.min(iP, byteBuffer.remaining()));
        return iP;
    }

    private int p() {
        return this.f3331d.get() & 255;
    }

    private Bitmap r(a aVar, a aVar2) {
        int i8;
        int i9;
        Bitmap bitmap;
        int[] iArr = this.f3337j;
        int i10 = 0;
        if (aVar2 == null) {
            Bitmap bitmap2 = this.f3340m;
            if (bitmap2 != null) {
                this.f3330c.c(bitmap2);
            }
            this.f3340m = null;
            Arrays.fill(iArr, 0);
        }
        if (aVar2 != null && aVar2.f3354g == 3 && this.f3340m == null) {
            Arrays.fill(iArr, 0);
        }
        if (aVar2 != null && (i9 = aVar2.f3354g) > 0) {
            if (i9 == 2) {
                if (!aVar.f3353f) {
                    GifHeader gifHeader = this.f3339l;
                    int i11 = gifHeader.f3321l;
                    if (aVar.f3358k == null || gifHeader.f3319j != aVar.f3355h) {
                        i10 = i11;
                    }
                }
                int i12 = aVar2.f3351d;
                int i13 = this.f3343p;
                int i14 = i12 / i13;
                int i15 = aVar2.f3349b / i13;
                int i16 = aVar2.f3350c / i13;
                int i17 = aVar2.f3348a / i13;
                int i18 = this.f3345r;
                int i19 = (i15 * i18) + i17;
                int i20 = (i14 * i18) + i19;
                while (i19 < i20) {
                    int i21 = i19 + i16;
                    for (int i22 = i19; i22 < i21; i22++) {
                        iArr[i22] = i10;
                    }
                    i19 += this.f3345r;
                }
            } else if (i9 == 3 && (bitmap = this.f3340m) != null) {
                int i23 = this.f3345r;
                bitmap.getPixels(iArr, 0, i23, 0, 0, i23, this.f3344q);
            }
        }
        l(aVar);
        if (aVar.f3352e || this.f3343p != 1) {
            j(aVar);
        } else {
            k(aVar);
        }
        if (this.f3341n && ((i8 = aVar.f3354g) == 0 || i8 == 1)) {
            if (this.f3340m == null) {
                this.f3340m = n();
            }
            Bitmap bitmap3 = this.f3340m;
            int i24 = this.f3345r;
            bitmap3.setPixels(iArr, 0, i24, 0, 0, i24, this.f3344q);
        }
        Bitmap bitmapN = n();
        int i25 = this.f3345r;
        bitmapN.setPixels(iArr, 0, i25, 0, 0, i25, this.f3344q);
        return bitmapN;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public synchronized Bitmap a() {
        if (this.f3339l.f3312c <= 0 || this.f3338k < 0) {
            String str = f3327u;
            if (Log.isLoggable(str, 3)) {
                Log.d(str, "Unable to decode frame, frameCount=" + this.f3339l.f3312c + ", framePointer=" + this.f3338k);
            }
            this.f3342o = 1;
        }
        int i8 = this.f3342o;
        if (i8 != 1 && i8 != 2) {
            this.f3342o = 0;
            if (this.f3332e == null) {
                this.f3332e = this.f3330c.e(255);
            }
            a aVar = this.f3339l.f3314e.get(this.f3338k);
            int i9 = this.f3338k - 1;
            a aVar2 = i9 >= 0 ? this.f3339l.f3314e.get(i9) : null;
            int[] iArr = aVar.f3358k;
            if (iArr == null) {
                iArr = this.f3339l.f3310a;
            }
            this.f3328a = iArr;
            if (iArr == null) {
                String str2 = f3327u;
                if (Log.isLoggable(str2, 3)) {
                    Log.d(str2, "No valid color table found for frame #" + this.f3338k);
                }
                this.f3342o = 1;
                return null;
            }
            if (aVar.f3353f) {
                System.arraycopy(iArr, 0, this.f3329b, 0, iArr.length);
                int[] iArr2 = this.f3329b;
                this.f3328a = iArr2;
                iArr2[aVar.f3355h] = 0;
                if (aVar.f3354g == 2 && this.f3338k == 0) {
                    this.f3346s = Boolean.TRUE;
                }
            }
            return r(aVar, aVar2);
        }
        String str3 = f3327u;
        if (Log.isLoggable(str3, 3)) {
            Log.d(str3, "Unable to decode frame, status=" + this.f3342o);
        }
        return null;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public void b() {
        this.f3338k = (this.f3338k + 1) % this.f3339l.f3312c;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public int c() {
        return this.f3339l.f3312c;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public void clear() {
        this.f3339l = null;
        byte[] bArr = this.f3336i;
        if (bArr != null) {
            this.f3330c.d(bArr);
        }
        int[] iArr = this.f3337j;
        if (iArr != null) {
            this.f3330c.f(iArr);
        }
        Bitmap bitmap = this.f3340m;
        if (bitmap != null) {
            this.f3330c.c(bitmap);
        }
        this.f3340m = null;
        this.f3331d = null;
        this.f3346s = null;
        byte[] bArr2 = this.f3332e;
        if (bArr2 != null) {
            this.f3330c.d(bArr2);
        }
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public int d() {
        int i8;
        if (this.f3339l.f3312c <= 0 || (i8 = this.f3338k) < 0) {
            return 0;
        }
        return m(i8);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public void e(Bitmap.Config config) {
        if (config == Bitmap.Config.ARGB_8888 || config == Bitmap.Config.RGB_565) {
            this.f3347t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + Bitmap.Config.ARGB_8888 + " or " + Bitmap.Config.RGB_565);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public void f() {
        this.f3338k = -1;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public int g() {
        return this.f3338k;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public ByteBuffer getData() {
        return this.f3331d;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public int h() {
        return this.f3331d.limit() + this.f3336i.length + (this.f3337j.length * 4);
    }

    public int m(int i8) {
        if (i8 >= 0) {
            GifHeader gifHeader = this.f3339l;
            if (i8 < gifHeader.f3312c) {
                return gifHeader.f3314e.get(i8).f3356i;
            }
        }
        return -1;
    }

    public synchronized void q(GifHeader gifHeader, ByteBuffer byteBuffer, int i8) {
        if (i8 <= 0) {
            throw new IllegalArgumentException("Sample size must be >=0, not: " + i8);
        }
        int iHighestOneBit = Integer.highestOneBit(i8);
        this.f3342o = 0;
        this.f3339l = gifHeader;
        this.f3338k = -1;
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f3331d = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.f3331d.order(ByteOrder.LITTLE_ENDIAN);
        this.f3341n = false;
        Iterator<a> it = gifHeader.f3314e.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (it.next().f3354g == 3) {
                this.f3341n = true;
                break;
            }
        }
        this.f3343p = iHighestOneBit;
        int i9 = gifHeader.f3315f;
        this.f3345r = i9 / iHighestOneBit;
        int i10 = gifHeader.f3316g;
        this.f3344q = i10 / iHighestOneBit;
        this.f3336i = this.f3330c.e(i9 * i10);
        this.f3337j = this.f3330c.b(this.f3345r * this.f3344q);
    }
}
