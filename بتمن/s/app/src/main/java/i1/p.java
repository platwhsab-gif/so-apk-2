package i1;

import a1.e0;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f12195a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12196b;

    /* renamed from: c, reason: collision with root package name */
    public final e0.a f12197c;

    /* renamed from: d, reason: collision with root package name */
    public final int f12198d;

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f12199e;

    public p(boolean z8, String str, int i8, byte[] bArr, int i9, int i10, byte[] bArr2) {
        p2.a.a((bArr2 == null) ^ (i8 == 0));
        this.f12195a = z8;
        this.f12196b = str;
        this.f12198d = i8;
        this.f12199e = bArr2;
        this.f12197c = new e0.a(a(str), bArr, i9, i10);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static int a(String str) {
        if (str == null) {
            return 1;
        }
        char c8 = 65535;
        switch (str.hashCode()) {
            case 3046605:
                if (str.equals("cbc1")) {
                    c8 = 0;
                    break;
                }
                break;
            case 3046671:
                if (str.equals("cbcs")) {
                    c8 = 1;
                    break;
                }
                break;
            case 3049879:
                if (str.equals("cenc")) {
                    c8 = 2;
                    break;
                }
                break;
            case 3049895:
                if (str.equals("cens")) {
                    c8 = 3;
                    break;
                }
                break;
        }
        switch (c8) {
            case 0:
            case 1:
                return 2;
            default:
                p2.r.i("TrackEncryptionBox", "Unsupported protection scheme type '" + str + "'. Assuming AES-CTR crypto mode.");
            case 2:
            case 3:
                return 1;
        }
    }
}
