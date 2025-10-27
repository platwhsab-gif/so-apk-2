package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;

/* loaded from: classes.dex */
public final class zzazj implements zzauk {

    /* renamed from: a, reason: collision with root package name */
    private Mac f8465a;

    /* renamed from: b, reason: collision with root package name */
    private final int f8466b;

    /* renamed from: c, reason: collision with root package name */
    private final String f8467c;

    /* renamed from: d, reason: collision with root package name */
    private final Key f8468d;

    public zzazj(String str, Key key, int i8) throws GeneralSecurityException {
        if (i8 < 10) {
            throw new InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
        }
        str.hashCode();
        switch (str) {
            case "HMACSHA1":
                if (i8 > 20) {
                    throw new InvalidAlgorithmParameterException("tag size too big");
                }
                break;
            case "HMACSHA256":
                if (i8 > 32) {
                    throw new InvalidAlgorithmParameterException("tag size too big");
                }
                break;
            case "HMACSHA512":
                if (i8 > 64) {
                    throw new InvalidAlgorithmParameterException("tag size too big");
                }
                break;
            default:
                throw new NoSuchAlgorithmException(str.length() != 0 ? "unknown Hmac algorithm: ".concat(str) : new String("unknown Hmac algorithm: "));
        }
        this.f8467c = str;
        this.f8466b = i8;
        this.f8468d = key;
        Mac macB = zzayy.f8455g.b(str);
        this.f8465a = macB;
        macB.init(key);
    }

    @Override // com.google.android.gms.internal.ads.zzauk
    public final byte[] a(byte[] bArr) throws IllegalStateException, GeneralSecurityException {
        Mac macB;
        try {
            macB = (Mac) this.f8465a.clone();
        } catch (CloneNotSupportedException unused) {
            macB = zzayy.f8455g.b(this.f8467c);
            macB.init(this.f8468d);
        }
        macB.update(bArr);
        byte[] bArr2 = new byte[this.f8466b];
        System.arraycopy(macB.doFinal(), 0, bArr2, 0, this.f8466b);
        return bArr2;
    }
}
