package com.google.android.exoplayer2.drm;

import android.media.DeniedByServerException;
import android.media.MediaCryptoException;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import com.google.android.exoplayer2.drm.DrmInitData;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import w0.u1;

/* loaded from: classes.dex */
public interface p {

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final byte[] f4530a;

        /* renamed from: b, reason: collision with root package name */
        private final String f4531b;

        /* renamed from: c, reason: collision with root package name */
        private final int f4532c;

        public a(byte[] bArr, String str, int i8) {
            this.f4530a = bArr;
            this.f4531b = str;
            this.f4532c = i8;
        }

        public byte[] a() {
            return this.f4530a;
        }

        public String b() {
            return this.f4531b;
        }
    }

    public interface b {
        void a(p pVar, byte[] bArr, int i8, int i9, byte[] bArr2);
    }

    public interface c {
        p a(UUID uuid);
    }

    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        private final byte[] f4533a;

        /* renamed from: b, reason: collision with root package name */
        private final String f4534b;

        public d(byte[] bArr, String str) {
            this.f4533a = bArr;
            this.f4534b = str;
        }

        public byte[] a() {
            return this.f4533a;
        }

        public String b() {
            return this.f4534b;
        }
    }

    void a();

    Map<String, String> b(byte[] bArr);

    d c();

    y0.b d(byte[] bArr) throws MediaCryptoException;

    byte[] e() throws MediaDrmException;

    boolean f(byte[] bArr, String str);

    void g(byte[] bArr, byte[] bArr2);

    void h(byte[] bArr);

    void i(b bVar);

    byte[] j(byte[] bArr, byte[] bArr2) throws DeniedByServerException, NotProvisionedException;

    void k(byte[] bArr) throws DeniedByServerException;

    a l(byte[] bArr, List<DrmInitData.SchemeData> list, int i8, HashMap<String, String> map) throws NotProvisionedException;

    int m();

    void n(byte[] bArr, u1 u1Var);
}
