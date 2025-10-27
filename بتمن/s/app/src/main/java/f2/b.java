package f2;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import d2.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p2.m0;
import p2.r;
import p2.z;

/* loaded from: classes.dex */
final class b {

    /* renamed from: h, reason: collision with root package name */
    private static final byte[] f11496h = {0, 7, 8, 15};

    /* renamed from: i, reason: collision with root package name */
    private static final byte[] f11497i = {0, 119, -120, -1};

    /* renamed from: j, reason: collision with root package name */
    private static final byte[] f11498j = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* renamed from: a, reason: collision with root package name */
    private final Paint f11499a;

    /* renamed from: b, reason: collision with root package name */
    private final Paint f11500b;

    /* renamed from: c, reason: collision with root package name */
    private final Canvas f11501c;

    /* renamed from: d, reason: collision with root package name */
    private final C0114b f11502d;

    /* renamed from: e, reason: collision with root package name */
    private final a f11503e;

    /* renamed from: f, reason: collision with root package name */
    private final h f11504f;

    /* renamed from: g, reason: collision with root package name */
    private Bitmap f11505g;

    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f11506a;

        /* renamed from: b, reason: collision with root package name */
        public final int[] f11507b;

        /* renamed from: c, reason: collision with root package name */
        public final int[] f11508c;

        /* renamed from: d, reason: collision with root package name */
        public final int[] f11509d;

        public a(int i8, int[] iArr, int[] iArr2, int[] iArr3) {
            this.f11506a = i8;
            this.f11507b = iArr;
            this.f11508c = iArr2;
            this.f11509d = iArr3;
        }
    }

    /* renamed from: f2.b$b, reason: collision with other inner class name */
    private static final class C0114b {

        /* renamed from: a, reason: collision with root package name */
        public final int f11510a;

        /* renamed from: b, reason: collision with root package name */
        public final int f11511b;

        /* renamed from: c, reason: collision with root package name */
        public final int f11512c;

        /* renamed from: d, reason: collision with root package name */
        public final int f11513d;

        /* renamed from: e, reason: collision with root package name */
        public final int f11514e;

        /* renamed from: f, reason: collision with root package name */
        public final int f11515f;

        public C0114b(int i8, int i9, int i10, int i11, int i12, int i13) {
            this.f11510a = i8;
            this.f11511b = i9;
            this.f11512c = i10;
            this.f11513d = i11;
            this.f11514e = i12;
            this.f11515f = i13;
        }
    }

    private static final class c {

        /* renamed from: a, reason: collision with root package name */
        public final int f11516a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f11517b;

        /* renamed from: c, reason: collision with root package name */
        public final byte[] f11518c;

        /* renamed from: d, reason: collision with root package name */
        public final byte[] f11519d;

        public c(int i8, boolean z8, byte[] bArr, byte[] bArr2) {
            this.f11516a = i8;
            this.f11517b = z8;
            this.f11518c = bArr;
            this.f11519d = bArr2;
        }
    }

    private static final class d {

        /* renamed from: a, reason: collision with root package name */
        public final int f11520a;

        /* renamed from: b, reason: collision with root package name */
        public final int f11521b;

        /* renamed from: c, reason: collision with root package name */
        public final int f11522c;

        /* renamed from: d, reason: collision with root package name */
        public final SparseArray<e> f11523d;

        public d(int i8, int i9, int i10, SparseArray<e> sparseArray) {
            this.f11520a = i8;
            this.f11521b = i9;
            this.f11522c = i10;
            this.f11523d = sparseArray;
        }
    }

    private static final class e {

        /* renamed from: a, reason: collision with root package name */
        public final int f11524a;

        /* renamed from: b, reason: collision with root package name */
        public final int f11525b;

        public e(int i8, int i9) {
            this.f11524a = i8;
            this.f11525b = i9;
        }
    }

    private static final class f {

        /* renamed from: a, reason: collision with root package name */
        public final int f11526a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f11527b;

        /* renamed from: c, reason: collision with root package name */
        public final int f11528c;

        /* renamed from: d, reason: collision with root package name */
        public final int f11529d;

        /* renamed from: e, reason: collision with root package name */
        public final int f11530e;

        /* renamed from: f, reason: collision with root package name */
        public final int f11531f;

        /* renamed from: g, reason: collision with root package name */
        public final int f11532g;

        /* renamed from: h, reason: collision with root package name */
        public final int f11533h;

        /* renamed from: i, reason: collision with root package name */
        public final int f11534i;

        /* renamed from: j, reason: collision with root package name */
        public final int f11535j;

        /* renamed from: k, reason: collision with root package name */
        public final SparseArray<g> f11536k;

        public f(int i8, boolean z8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, SparseArray<g> sparseArray) {
            this.f11526a = i8;
            this.f11527b = z8;
            this.f11528c = i9;
            this.f11529d = i10;
            this.f11530e = i11;
            this.f11531f = i12;
            this.f11532g = i13;
            this.f11533h = i14;
            this.f11534i = i15;
            this.f11535j = i16;
            this.f11536k = sparseArray;
        }

        public void a(f fVar) {
            SparseArray<g> sparseArray = fVar.f11536k;
            for (int i8 = 0; i8 < sparseArray.size(); i8++) {
                this.f11536k.put(sparseArray.keyAt(i8), sparseArray.valueAt(i8));
            }
        }
    }

    private static final class g {

        /* renamed from: a, reason: collision with root package name */
        public final int f11537a;

        /* renamed from: b, reason: collision with root package name */
        public final int f11538b;

        /* renamed from: c, reason: collision with root package name */
        public final int f11539c;

        /* renamed from: d, reason: collision with root package name */
        public final int f11540d;

        /* renamed from: e, reason: collision with root package name */
        public final int f11541e;

        /* renamed from: f, reason: collision with root package name */
        public final int f11542f;

        public g(int i8, int i9, int i10, int i11, int i12, int i13) {
            this.f11537a = i8;
            this.f11538b = i9;
            this.f11539c = i10;
            this.f11540d = i11;
            this.f11541e = i12;
            this.f11542f = i13;
        }
    }

    private static final class h {

        /* renamed from: a, reason: collision with root package name */
        public final int f11543a;

        /* renamed from: b, reason: collision with root package name */
        public final int f11544b;

        /* renamed from: c, reason: collision with root package name */
        public final SparseArray<f> f11545c = new SparseArray<>();

        /* renamed from: d, reason: collision with root package name */
        public final SparseArray<a> f11546d = new SparseArray<>();

        /* renamed from: e, reason: collision with root package name */
        public final SparseArray<c> f11547e = new SparseArray<>();

        /* renamed from: f, reason: collision with root package name */
        public final SparseArray<a> f11548f = new SparseArray<>();

        /* renamed from: g, reason: collision with root package name */
        public final SparseArray<c> f11549g = new SparseArray<>();

        /* renamed from: h, reason: collision with root package name */
        public C0114b f11550h;

        /* renamed from: i, reason: collision with root package name */
        public d f11551i;

        public h(int i8, int i9) {
            this.f11543a = i8;
            this.f11544b = i9;
        }

        public void a() {
            this.f11545c.clear();
            this.f11546d.clear();
            this.f11547e.clear();
            this.f11548f.clear();
            this.f11549g.clear();
            this.f11550h = null;
            this.f11551i = null;
        }
    }

    public b(int i8, int i9) {
        Paint paint = new Paint();
        this.f11499a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f11500b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f11501c = new Canvas();
        this.f11502d = new C0114b(719, 575, 0, 719, 0, 575);
        this.f11503e = new a(0, c(), d(), e());
        this.f11504f = new h(i8, i9);
    }

    private static byte[] a(int i8, int i9, z zVar) {
        byte[] bArr = new byte[i8];
        for (int i10 = 0; i10 < i8; i10++) {
            bArr[i10] = (byte) zVar.h(i9);
        }
        return bArr;
    }

    private static int[] c() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    private static int[] d() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i8 = 1; i8 < 16; i8++) {
            if (i8 < 8) {
                iArr[i8] = f(255, (i8 & 1) != 0 ? 255 : 0, (i8 & 2) != 0 ? 255 : 0, (i8 & 4) != 0 ? 255 : 0);
            } else {
                iArr[i8] = f(255, (i8 & 1) != 0 ? 127 : 0, (i8 & 2) != 0 ? 127 : 0, (i8 & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    private static int[] e() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i8 = 0; i8 < 256; i8++) {
            if (i8 < 8) {
                iArr[i8] = f(63, (i8 & 1) != 0 ? 255 : 0, (i8 & 2) != 0 ? 255 : 0, (i8 & 4) == 0 ? 0 : 255);
            } else {
                int i9 = i8 & 136;
                if (i9 == 0) {
                    iArr[i8] = f(255, ((i8 & 1) != 0 ? 85 : 0) + ((i8 & 16) != 0 ? 170 : 0), ((i8 & 2) != 0 ? 85 : 0) + ((i8 & 32) != 0 ? 170 : 0), ((i8 & 4) == 0 ? 0 : 85) + ((i8 & 64) == 0 ? 0 : 170));
                } else if (i9 == 8) {
                    iArr[i8] = f(127, ((i8 & 1) != 0 ? 85 : 0) + ((i8 & 16) != 0 ? 170 : 0), ((i8 & 2) != 0 ? 85 : 0) + ((i8 & 32) != 0 ? 170 : 0), ((i8 & 4) == 0 ? 0 : 85) + ((i8 & 64) == 0 ? 0 : 170));
                } else if (i9 == 128) {
                    iArr[i8] = f(255, ((i8 & 1) != 0 ? 43 : 0) + 127 + ((i8 & 16) != 0 ? 85 : 0), ((i8 & 2) != 0 ? 43 : 0) + 127 + ((i8 & 32) != 0 ? 85 : 0), ((i8 & 4) == 0 ? 0 : 43) + 127 + ((i8 & 64) == 0 ? 0 : 85));
                } else if (i9 == 136) {
                    iArr[i8] = f(255, ((i8 & 1) != 0 ? 43 : 0) + ((i8 & 16) != 0 ? 85 : 0), ((i8 & 2) != 0 ? 43 : 0) + ((i8 & 32) != 0 ? 85 : 0), ((i8 & 4) == 0 ? 0 : 43) + ((i8 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    private static int f(int i8, int i9, int i10, int i11) {
        return (i8 << 24) | (i9 << 16) | (i10 << 8) | i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007b A[LOOP:0: B:3:0x0009->B:33:0x007b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int g(p2.z r13, int[] r14, byte[] r15, int r16, int r17, android.graphics.Paint r18, android.graphics.Canvas r19) {
        /*
            r0 = r13
            r1 = r17
            r8 = r18
            r9 = 0
            r10 = r16
            r2 = 0
        L9:
            r3 = 2
            int r4 = r13.h(r3)
            r5 = 1
            if (r4 == 0) goto L14
            r11 = r2
        L12:
            r12 = 1
            goto L59
        L14:
            boolean r4 = r13.g()
            r6 = 3
            if (r4 == 0) goto L28
            int r4 = r13.h(r6)
            int r4 = r4 + r6
        L20:
            int r3 = r13.h(r3)
            r11 = r2
            r12 = r4
            r4 = r3
            goto L59
        L28:
            boolean r4 = r13.g()
            if (r4 == 0) goto L31
            r11 = r2
            r4 = 0
            goto L12
        L31:
            int r4 = r13.h(r3)
            if (r4 == 0) goto L56
            if (r4 == r5) goto L52
            if (r4 == r3) goto L4a
            if (r4 == r6) goto L41
            r11 = r2
            r4 = 0
        L3f:
            r12 = 0
            goto L59
        L41:
            r4 = 8
            int r4 = r13.h(r4)
            int r4 = r4 + 29
            goto L20
        L4a:
            r4 = 4
            int r4 = r13.h(r4)
            int r4 = r4 + 12
            goto L20
        L52:
            r11 = r2
            r4 = 0
            r12 = 2
            goto L59
        L56:
            r4 = 0
            r11 = 1
            goto L3f
        L59:
            if (r12 == 0) goto L77
            if (r8 == 0) goto L77
            if (r15 == 0) goto L61
            r4 = r15[r4]
        L61:
            r2 = r14[r4]
            r8.setColor(r2)
            float r3 = (float) r10
            float r4 = (float) r1
            int r2 = r10 + r12
            float r6 = (float) r2
            int r2 = r1 + 1
            float r7 = (float) r2
            r2 = r19
            r5 = r6
            r6 = r7
            r7 = r18
            r2.drawRect(r3, r4, r5, r6, r7)
        L77:
            int r10 = r10 + r12
            if (r11 == 0) goto L7b
            return r10
        L7b:
            r2 = r11
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: f2.b.g(p2.z, int[], byte[], int, int, android.graphics.Paint, android.graphics.Canvas):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0085 A[LOOP:0: B:3:0x0009->B:36:0x0085, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0084 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int h(p2.z r13, int[] r14, byte[] r15, int r16, int r17, android.graphics.Paint r18, android.graphics.Canvas r19) {
        /*
            r0 = r13
            r1 = r17
            r8 = r18
            r9 = 0
            r10 = r16
            r2 = 0
        L9:
            r3 = 4
            int r4 = r13.h(r3)
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L15
            r11 = r2
        L13:
            r12 = 1
            goto L65
        L15:
            boolean r4 = r13.g()
            r7 = 3
            if (r4 != 0) goto L2b
            int r3 = r13.h(r7)
            if (r3 == 0) goto L28
            int r5 = r3 + 2
            r11 = r2
            r12 = r5
            r4 = 0
            goto L65
        L28:
            r4 = 0
            r11 = 1
            goto L4c
        L2b:
            boolean r4 = r13.g()
            if (r4 != 0) goto L3e
            int r4 = r13.h(r5)
            int r5 = r4 + 4
        L37:
            int r4 = r13.h(r3)
            r11 = r2
            r12 = r5
            goto L65
        L3e:
            int r4 = r13.h(r5)
            if (r4 == 0) goto L62
            if (r4 == r6) goto L5e
            if (r4 == r5) goto L57
            if (r4 == r7) goto L4e
            r11 = r2
            r4 = 0
        L4c:
            r12 = 0
            goto L65
        L4e:
            r4 = 8
            int r4 = r13.h(r4)
            int r5 = r4 + 25
            goto L37
        L57:
            int r4 = r13.h(r3)
            int r5 = r4 + 9
            goto L37
        L5e:
            r11 = r2
            r4 = 0
            r12 = 2
            goto L65
        L62:
            r11 = r2
            r4 = 0
            goto L13
        L65:
            if (r12 == 0) goto L81
            if (r8 == 0) goto L81
            if (r15 == 0) goto L6d
            r4 = r15[r4]
        L6d:
            r2 = r14[r4]
            r8.setColor(r2)
            float r3 = (float) r10
            float r4 = (float) r1
            int r2 = r10 + r12
            float r5 = (float) r2
            int r2 = r1 + 1
            float r6 = (float) r2
            r2 = r19
            r7 = r18
            r2.drawRect(r3, r4, r5, r6, r7)
        L81:
            int r10 = r10 + r12
            if (r11 == 0) goto L85
            return r10
        L85:
            r2 = r11
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: f2.b.h(p2.z, int[], byte[], int, int, android.graphics.Paint, android.graphics.Canvas):int");
    }

    private static int i(z zVar, int[] iArr, byte[] bArr, int i8, int i9, Paint paint, Canvas canvas) {
        boolean z8;
        int iH;
        int i10 = i8;
        boolean z9 = false;
        while (true) {
            int iH2 = zVar.h(8);
            if (iH2 != 0) {
                z8 = z9;
                iH = 1;
            } else if (zVar.g()) {
                z8 = z9;
                iH = zVar.h(7);
                iH2 = zVar.h(8);
            } else {
                int iH3 = zVar.h(7);
                if (iH3 != 0) {
                    z8 = z9;
                    iH = iH3;
                    iH2 = 0;
                } else {
                    iH2 = 0;
                    z8 = true;
                    iH = 0;
                }
            }
            if (iH != 0 && paint != null) {
                if (bArr != null) {
                    iH2 = bArr[iH2];
                }
                paint.setColor(iArr[iH2]);
                canvas.drawRect(i10, i9, i10 + iH, i9 + 1, paint);
            }
            i10 += iH;
            if (z8) {
                return i10;
            }
            z9 = z8;
        }
    }

    private static void j(byte[] bArr, int[] iArr, int i8, int i9, int i10, Paint paint, Canvas canvas) {
        byte[] bArr2;
        byte[] bArr3;
        byte[] bArr4;
        z zVar = new z(bArr);
        int iG = i9;
        int i11 = i10;
        byte[] bArrA = null;
        byte[] bArrA2 = null;
        byte[] bArrA3 = null;
        while (zVar.b() != 0) {
            int iH = zVar.h(8);
            if (iH != 240) {
                switch (iH) {
                    case 16:
                        if (i8 != 3) {
                            if (i8 != 2) {
                                bArr2 = null;
                                iG = g(zVar, iArr, bArr2, iG, i11, paint, canvas);
                                break;
                            } else {
                                bArr3 = bArrA3 == null ? f11496h : bArrA3;
                            }
                        } else {
                            bArr3 = bArrA == null ? f11497i : bArrA;
                        }
                        bArr2 = bArr3;
                        iG = g(zVar, iArr, bArr2, iG, i11, paint, canvas);
                    case 17:
                        if (i8 == 3) {
                            bArr4 = bArrA2 == null ? f11498j : bArrA2;
                        } else {
                            bArr4 = null;
                        }
                        iG = h(zVar, iArr, bArr4, iG, i11, paint, canvas);
                        break;
                    case 18:
                        iG = i(zVar, iArr, null, iG, i11, paint, canvas);
                        continue;
                    default:
                        switch (iH) {
                            case 32:
                                bArrA3 = a(4, 4, zVar);
                                break;
                            case 33:
                                bArrA = a(4, 8, zVar);
                                break;
                            case 34:
                                bArrA2 = a(16, 8, zVar);
                                break;
                            default:
                                continue;
                        }
                }
                zVar.c();
            } else {
                i11 += 2;
                iG = i9;
            }
        }
    }

    private static void k(c cVar, a aVar, int i8, int i9, int i10, Paint paint, Canvas canvas) {
        int[] iArr = i8 == 3 ? aVar.f11509d : i8 == 2 ? aVar.f11508c : aVar.f11507b;
        j(cVar.f11518c, iArr, i8, i9, i10, paint, canvas);
        j(cVar.f11519d, iArr, i8, i9, i10 + 1, paint, canvas);
    }

    private static a l(z zVar, int i8) {
        int iH;
        int i9;
        int iH2;
        int iH3;
        int iH4;
        int i10 = 8;
        int iH5 = zVar.h(8);
        zVar.r(8);
        int i11 = 2;
        int i12 = i8 - 2;
        int[] iArrC = c();
        int[] iArrD = d();
        int[] iArrE = e();
        while (i12 > 0) {
            int iH6 = zVar.h(i10);
            int iH7 = zVar.h(i10);
            int i13 = i12 - 2;
            int[] iArr = (iH7 & 128) != 0 ? iArrC : (iH7 & 64) != 0 ? iArrD : iArrE;
            if ((iH7 & 1) != 0) {
                iH3 = zVar.h(i10);
                iH4 = zVar.h(i10);
                iH = zVar.h(i10);
                iH2 = zVar.h(i10);
                i9 = i13 - 4;
            } else {
                int iH8 = zVar.h(6) << i11;
                int iH9 = zVar.h(4) << 4;
                iH = zVar.h(4) << 4;
                i9 = i13 - 2;
                iH2 = zVar.h(i11) << 6;
                iH3 = iH8;
                iH4 = iH9;
            }
            if (iH3 == 0) {
                iH4 = 0;
                iH = 0;
                iH2 = 255;
            }
            double d8 = iH3;
            double d9 = iH4 - 128;
            Double.isNaN(d9);
            Double.isNaN(d8);
            double d10 = iH - 128;
            Double.isNaN(d10);
            Double.isNaN(d8);
            Double.isNaN(d9);
            Double.isNaN(d10);
            Double.isNaN(d8);
            iArr[iH6] = f((byte) (255 - (iH2 & 255)), m0.q((int) (d8 + (1.402d * d9)), 0, 255), m0.q((int) ((d8 - (0.34414d * d10)) - (d9 * 0.71414d)), 0, 255), m0.q((int) (d8 + (d10 * 1.772d)), 0, 255));
            i12 = i9;
            iH5 = iH5;
            i10 = 8;
            i11 = 2;
        }
        return new a(iH5, iArrC, iArrD, iArrE);
    }

    private static C0114b m(z zVar) {
        int i8;
        int iH;
        int i9;
        int i10;
        zVar.r(4);
        boolean zG = zVar.g();
        zVar.r(3);
        int iH2 = zVar.h(16);
        int iH3 = zVar.h(16);
        if (zG) {
            int iH4 = zVar.h(16);
            int iH5 = zVar.h(16);
            int iH6 = zVar.h(16);
            iH = zVar.h(16);
            i8 = iH5;
            i10 = iH6;
            i9 = iH4;
        } else {
            i8 = iH2;
            iH = iH3;
            i9 = 0;
            i10 = 0;
        }
        return new C0114b(iH2, iH3, i9, i8, i10, iH);
    }

    private static c n(z zVar) {
        byte[] bArr;
        int iH = zVar.h(16);
        zVar.r(4);
        int iH2 = zVar.h(2);
        boolean zG = zVar.g();
        zVar.r(1);
        byte[] bArr2 = m0.f15864f;
        if (iH2 != 1) {
            if (iH2 == 0) {
                int iH3 = zVar.h(16);
                int iH4 = zVar.h(16);
                if (iH3 > 0) {
                    bArr2 = new byte[iH3];
                    zVar.k(bArr2, 0, iH3);
                }
                if (iH4 > 0) {
                    bArr = new byte[iH4];
                    zVar.k(bArr, 0, iH4);
                }
            }
            return new c(iH, zG, bArr2, bArr);
        }
        zVar.r(zVar.h(8) * 16);
        bArr = bArr2;
        return new c(iH, zG, bArr2, bArr);
    }

    private static d o(z zVar, int i8) {
        int iH = zVar.h(8);
        int iH2 = zVar.h(4);
        int iH3 = zVar.h(2);
        zVar.r(2);
        int i9 = i8 - 2;
        SparseArray sparseArray = new SparseArray();
        while (i9 > 0) {
            int iH4 = zVar.h(8);
            zVar.r(8);
            i9 -= 6;
            sparseArray.put(iH4, new e(zVar.h(16), zVar.h(16)));
        }
        return new d(iH, iH2, iH3, sparseArray);
    }

    private static f p(z zVar, int i8) {
        int iH;
        int iH2;
        int iH3 = zVar.h(8);
        zVar.r(4);
        boolean zG = zVar.g();
        zVar.r(3);
        int i9 = 16;
        int iH4 = zVar.h(16);
        int iH5 = zVar.h(16);
        int iH6 = zVar.h(3);
        int iH7 = zVar.h(3);
        int i10 = 2;
        zVar.r(2);
        int iH8 = zVar.h(8);
        int iH9 = zVar.h(8);
        int iH10 = zVar.h(4);
        int iH11 = zVar.h(2);
        zVar.r(2);
        int i11 = i8 - 10;
        SparseArray sparseArray = new SparseArray();
        while (i11 > 0) {
            int iH12 = zVar.h(i9);
            int iH13 = zVar.h(i10);
            int iH14 = zVar.h(i10);
            int iH15 = zVar.h(12);
            int i12 = iH11;
            zVar.r(4);
            int iH16 = zVar.h(12);
            i11 -= 6;
            if (iH13 == 1 || iH13 == 2) {
                i11 -= 2;
                iH = zVar.h(8);
                iH2 = zVar.h(8);
            } else {
                iH = 0;
                iH2 = 0;
            }
            sparseArray.put(iH12, new g(iH13, iH14, iH15, iH16, iH, iH2));
            iH11 = i12;
            i10 = 2;
            i9 = 16;
        }
        return new f(iH3, zG, iH4, iH5, iH6, iH7, iH8, iH9, iH10, iH11, sparseArray);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void q(z zVar, h hVar) {
        f fVar;
        SparseArray sparseArray;
        a aVar;
        int i8;
        a aVar2;
        c cVar;
        int iH = zVar.h(8);
        int iH2 = zVar.h(16);
        int iH3 = zVar.h(16);
        int iD = zVar.d() + iH3;
        if (iH3 * 8 > zVar.b()) {
            r.i("DvbParser", "Data field length exceeds limit");
            zVar.r(zVar.b());
            return;
        }
        switch (iH) {
            case 16:
                if (iH2 == hVar.f11543a) {
                    d dVar = hVar.f11551i;
                    d dVarO = o(zVar, iH3);
                    if (dVarO.f11522c == 0) {
                        if (dVar != null && dVar.f11521b != dVarO.f11521b) {
                            hVar.f11551i = dVarO;
                            break;
                        }
                    } else {
                        hVar.f11551i = dVarO;
                        hVar.f11545c.clear();
                        hVar.f11546d.clear();
                        hVar.f11547e.clear();
                        break;
                    }
                }
                break;
            case 17:
                d dVar2 = hVar.f11551i;
                if (iH2 == hVar.f11543a && dVar2 != null) {
                    f fVarP = p(zVar, iH3);
                    if (dVar2.f11522c == 0 && (fVar = hVar.f11545c.get(fVarP.f11526a)) != null) {
                        fVarP.a(fVar);
                    }
                    hVar.f11545c.put(fVarP.f11526a, fVarP);
                    break;
                }
                break;
            case 18:
                if (iH2 == hVar.f11543a) {
                    a aVarL = l(zVar, iH3);
                    sparseArray = hVar.f11546d;
                    aVar = aVarL;
                } else if (iH2 == hVar.f11544b) {
                    a aVarL2 = l(zVar, iH3);
                    sparseArray = hVar.f11548f;
                    aVar = aVarL2;
                }
                i8 = aVar.f11506a;
                aVar2 = aVar;
                sparseArray.put(i8, aVar2);
                break;
            case 19:
                if (iH2 == hVar.f11543a) {
                    c cVarN = n(zVar);
                    sparseArray = hVar.f11547e;
                    cVar = cVarN;
                } else if (iH2 == hVar.f11544b) {
                    c cVarN2 = n(zVar);
                    sparseArray = hVar.f11549g;
                    cVar = cVarN2;
                }
                i8 = cVar.f11516a;
                aVar2 = cVar;
                sparseArray.put(i8, aVar2);
                break;
            case 20:
                if (iH2 == hVar.f11543a) {
                    hVar.f11550h = m(zVar);
                    break;
                }
                break;
        }
        zVar.s(iD - zVar.d());
    }

    public List<d2.b> b(byte[] bArr, int i8) {
        int i9;
        SparseArray<g> sparseArray;
        z zVar = new z(bArr, i8);
        while (zVar.b() >= 48 && zVar.h(8) == 15) {
            q(zVar, this.f11504f);
        }
        h hVar = this.f11504f;
        d dVar = hVar.f11551i;
        if (dVar == null) {
            return Collections.emptyList();
        }
        C0114b c0114b = hVar.f11550h;
        if (c0114b == null) {
            c0114b = this.f11502d;
        }
        Bitmap bitmap = this.f11505g;
        if (bitmap == null || c0114b.f11510a + 1 != bitmap.getWidth() || c0114b.f11511b + 1 != this.f11505g.getHeight()) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(c0114b.f11510a + 1, c0114b.f11511b + 1, Bitmap.Config.ARGB_8888);
            this.f11505g = bitmapCreateBitmap;
            this.f11501c.setBitmap(bitmapCreateBitmap);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray<e> sparseArray2 = dVar.f11523d;
        for (int i10 = 0; i10 < sparseArray2.size(); i10++) {
            this.f11501c.save();
            e eVarValueAt = sparseArray2.valueAt(i10);
            f fVar = this.f11504f.f11545c.get(sparseArray2.keyAt(i10));
            int i11 = eVarValueAt.f11524a + c0114b.f11512c;
            int i12 = eVarValueAt.f11525b + c0114b.f11514e;
            this.f11501c.clipRect(i11, i12, Math.min(fVar.f11528c + i11, c0114b.f11513d), Math.min(fVar.f11529d + i12, c0114b.f11515f));
            a aVar = this.f11504f.f11546d.get(fVar.f11532g);
            if (aVar == null && (aVar = this.f11504f.f11548f.get(fVar.f11532g)) == null) {
                aVar = this.f11503e;
            }
            SparseArray<g> sparseArray3 = fVar.f11536k;
            int i13 = 0;
            while (i13 < sparseArray3.size()) {
                int iKeyAt = sparseArray3.keyAt(i13);
                g gVarValueAt = sparseArray3.valueAt(i13);
                c cVar = this.f11504f.f11547e.get(iKeyAt);
                c cVar2 = cVar == null ? this.f11504f.f11549g.get(iKeyAt) : cVar;
                if (cVar2 != null) {
                    i9 = i13;
                    sparseArray = sparseArray3;
                    k(cVar2, aVar, fVar.f11531f, gVarValueAt.f11539c + i11, i12 + gVarValueAt.f11540d, cVar2.f11517b ? null : this.f11499a, this.f11501c);
                } else {
                    i9 = i13;
                    sparseArray = sparseArray3;
                }
                i13 = i9 + 1;
                sparseArray3 = sparseArray;
            }
            if (fVar.f11527b) {
                int i14 = fVar.f11531f;
                this.f11500b.setColor(i14 == 3 ? aVar.f11509d[fVar.f11533h] : i14 == 2 ? aVar.f11508c[fVar.f11534i] : aVar.f11507b[fVar.f11535j]);
                this.f11501c.drawRect(i11, i12, fVar.f11528c + i11, fVar.f11529d + i12, this.f11500b);
            }
            arrayList.add(new b.C0099b().f(Bitmap.createBitmap(this.f11505g, i11, i12, fVar.f11528c, fVar.f11529d)).k(i11 / c0114b.f11510a).l(0).h(i12 / c0114b.f11511b, 0).i(0).n(fVar.f11528c / c0114b.f11510a).g(fVar.f11529d / c0114b.f11511b).a());
            this.f11501c.drawColor(0, PorterDuff.Mode.CLEAR);
            this.f11501c.restore();
        }
        return Collections.unmodifiableList(arrayList);
    }

    public void r() {
        this.f11504f.a();
    }
}
