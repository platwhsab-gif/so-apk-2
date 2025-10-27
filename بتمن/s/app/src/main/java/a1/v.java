package a1;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import java.util.Collections;
import java.util.List;
import p2.m0;
import v0.r1;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final int f189a;

    /* renamed from: b, reason: collision with root package name */
    public final int f190b;

    /* renamed from: c, reason: collision with root package name */
    public final int f191c;

    /* renamed from: d, reason: collision with root package name */
    public final int f192d;

    /* renamed from: e, reason: collision with root package name */
    public final int f193e;

    /* renamed from: f, reason: collision with root package name */
    public final int f194f;

    /* renamed from: g, reason: collision with root package name */
    public final int f195g;

    /* renamed from: h, reason: collision with root package name */
    public final int f196h;

    /* renamed from: i, reason: collision with root package name */
    public final int f197i;

    /* renamed from: j, reason: collision with root package name */
    public final long f198j;

    /* renamed from: k, reason: collision with root package name */
    public final a f199k;

    /* renamed from: l, reason: collision with root package name */
    private final Metadata f200l;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final long[] f201a;

        /* renamed from: b, reason: collision with root package name */
        public final long[] f202b;

        public a(long[] jArr, long[] jArr2) {
            this.f201a = jArr;
            this.f202b = jArr2;
        }
    }

    private v(int i8, int i9, int i10, int i11, int i12, int i13, int i14, long j8, a aVar, Metadata metadata) {
        this.f189a = i8;
        this.f190b = i9;
        this.f191c = i10;
        this.f192d = i11;
        this.f193e = i12;
        this.f194f = j(i12);
        this.f195g = i13;
        this.f196h = i14;
        this.f197i = e(i14);
        this.f198j = j8;
        this.f199k = aVar;
        this.f200l = metadata;
    }

    public v(byte[] bArr, int i8) {
        p2.z zVar = new p2.z(bArr);
        zVar.p(i8 * 8);
        this.f189a = zVar.h(16);
        this.f190b = zVar.h(16);
        this.f191c = zVar.h(24);
        this.f192d = zVar.h(24);
        int iH = zVar.h(20);
        this.f193e = iH;
        this.f194f = j(iH);
        this.f195g = zVar.h(3) + 1;
        int iH2 = zVar.h(5) + 1;
        this.f196h = iH2;
        this.f197i = e(iH2);
        this.f198j = zVar.j(36);
        this.f199k = null;
        this.f200l = null;
    }

    private static int e(int i8) {
        if (i8 == 8) {
            return 1;
        }
        if (i8 == 12) {
            return 2;
        }
        if (i8 == 16) {
            return 4;
        }
        if (i8 != 20) {
            return i8 != 24 ? -1 : 6;
        }
        return 5;
    }

    private static int j(int i8) {
        switch (i8) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public v a(List<PictureFrame> list) {
        return new v(this.f189a, this.f190b, this.f191c, this.f192d, this.f193e, this.f195g, this.f196h, this.f198j, this.f199k, h(new Metadata(list)));
    }

    public v b(a aVar) {
        return new v(this.f189a, this.f190b, this.f191c, this.f192d, this.f193e, this.f195g, this.f196h, this.f198j, aVar, this.f200l);
    }

    public v c(List<String> list) {
        return new v(this.f189a, this.f190b, this.f191c, this.f192d, this.f193e, this.f195g, this.f196h, this.f198j, this.f199k, h(h0.c(list)));
    }

    public long d() {
        long j8;
        long j9;
        int i8 = this.f192d;
        if (i8 > 0) {
            j8 = (i8 + this.f191c) / 2;
            j9 = 1;
        } else {
            int i9 = this.f189a;
            j8 = ((((i9 != this.f190b || i9 <= 0) ? 4096L : i9) * this.f195g) * this.f196h) / 8;
            j9 = 64;
        }
        return j8 + j9;
    }

    public long f() {
        long j8 = this.f198j;
        if (j8 == 0) {
            return -9223372036854775807L;
        }
        return (j8 * 1000000) / this.f193e;
    }

    public r1 g(byte[] bArr, Metadata metadata) {
        bArr[4] = -128;
        int i8 = this.f192d;
        if (i8 <= 0) {
            i8 = -1;
        }
        return new r1.b().e0("audio/flac").W(i8).H(this.f195g).f0(this.f193e).T(Collections.singletonList(bArr)).X(h(metadata)).E();
    }

    public Metadata h(Metadata metadata) {
        Metadata metadata2 = this.f200l;
        return metadata2 == null ? metadata : metadata2.b(metadata);
    }

    public long i(long j8) {
        return m0.r((j8 * this.f193e) / 1000000, 0L, this.f198j - 1);
    }
}
