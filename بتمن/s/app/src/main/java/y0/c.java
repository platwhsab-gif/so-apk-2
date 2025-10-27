package y0;

import android.media.MediaCodec;
import p2.m0;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public byte[] f18963a;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f18964b;

    /* renamed from: c, reason: collision with root package name */
    public int f18965c;

    /* renamed from: d, reason: collision with root package name */
    public int[] f18966d;

    /* renamed from: e, reason: collision with root package name */
    public int[] f18967e;

    /* renamed from: f, reason: collision with root package name */
    public int f18968f;

    /* renamed from: g, reason: collision with root package name */
    public int f18969g;

    /* renamed from: h, reason: collision with root package name */
    public int f18970h;

    /* renamed from: i, reason: collision with root package name */
    private final MediaCodec.CryptoInfo f18971i;

    /* renamed from: j, reason: collision with root package name */
    private final b f18972j;

    private static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final MediaCodec.CryptoInfo f18973a;

        /* renamed from: b, reason: collision with root package name */
        private final MediaCodec.CryptoInfo.Pattern f18974b;

        private b(MediaCodec.CryptoInfo cryptoInfo) {
            this.f18973a = cryptoInfo;
            this.f18974b = new MediaCodec.CryptoInfo.Pattern(0, 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(int i8, int i9) {
            this.f18974b.set(i8, i9);
            this.f18973a.setPattern(this.f18974b);
        }
    }

    public c() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f18971i = cryptoInfo;
        this.f18972j = m0.f15859a >= 24 ? new b(cryptoInfo) : null;
    }

    public MediaCodec.CryptoInfo a() {
        return this.f18971i;
    }

    public void b(int i8) {
        if (i8 == 0) {
            return;
        }
        if (this.f18966d == null) {
            int[] iArr = new int[1];
            this.f18966d = iArr;
            this.f18971i.numBytesOfClearData = iArr;
        }
        int[] iArr2 = this.f18966d;
        iArr2[0] = iArr2[0] + i8;
    }

    public void c(int i8, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i9, int i10, int i11) {
        this.f18968f = i8;
        this.f18966d = iArr;
        this.f18967e = iArr2;
        this.f18964b = bArr;
        this.f18963a = bArr2;
        this.f18965c = i9;
        this.f18969g = i10;
        this.f18970h = i11;
        MediaCodec.CryptoInfo cryptoInfo = this.f18971i;
        cryptoInfo.numSubSamples = i8;
        cryptoInfo.numBytesOfClearData = iArr;
        cryptoInfo.numBytesOfEncryptedData = iArr2;
        cryptoInfo.key = bArr;
        cryptoInfo.iv = bArr2;
        cryptoInfo.mode = i9;
        if (m0.f15859a >= 24) {
            ((b) p2.a.e(this.f18972j)).b(i10, i11);
        }
    }
}
