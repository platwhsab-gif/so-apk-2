package com.google.android.exoplayer2.drm;

import android.annotation.SuppressLint;
import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.media.metrics.LogSessionId;
import android.text.TextUtils;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.p;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p2.a0;
import p2.m0;
import w0.u1;
import z0.v;

/* loaded from: classes.dex */
public final class q implements p {

    /* renamed from: d, reason: collision with root package name */
    public static final p.c f4535d = new p.c() { // from class: z0.s
        @Override // com.google.android.exoplayer2.drm.p.c
        public final com.google.android.exoplayer2.drm.p a(UUID uuid) {
            return com.google.android.exoplayer2.drm.q.A(uuid);
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final UUID f4536a;

    /* renamed from: b, reason: collision with root package name */
    private final MediaDrm f4537b;

    /* renamed from: c, reason: collision with root package name */
    private int f4538c;

    private static class a {
        public static boolean a(MediaDrm mediaDrm, String str) {
            return mediaDrm.requiresSecureDecoder(str);
        }

        public static void b(MediaDrm mediaDrm, byte[] bArr, u1 u1Var) {
            LogSessionId logSessionIdA = u1Var.a();
            if (logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            ((MediaDrm.PlaybackComponent) p2.a.e(mediaDrm.getPlaybackComponent(bArr))).setLogSessionId(logSessionIdA);
        }
    }

    private q(UUID uuid) throws UnsupportedSchemeException {
        p2.a.e(uuid);
        p2.a.b(!v0.j.f17321b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f4536a = uuid;
        MediaDrm mediaDrm = new MediaDrm(u(uuid));
        this.f4537b = mediaDrm;
        this.f4538c = 1;
        if (v0.j.f17323d.equals(uuid) && B()) {
            w(mediaDrm);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ p A(UUID uuid) {
        try {
            return C(uuid);
        } catch (v unused) {
            p2.r.c("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
            return new n();
        }
    }

    private static boolean B() {
        return "ASUS_Z00AD".equals(m0.f15862d);
    }

    public static q C(UUID uuid) throws v {
        try {
            return new q(uuid);
        } catch (UnsupportedSchemeException e8) {
            throw new v(1, e8);
        } catch (Exception e9) {
            throw new v(2, e9);
        }
    }

    private static byte[] q(byte[] bArr) {
        a0 a0Var = new a0(bArr);
        int iP = a0Var.p();
        short sR = a0Var.r();
        short sR2 = a0Var.r();
        if (sR != 1 || sR2 != 1) {
            p2.r.f("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
            return bArr;
        }
        short sR3 = a0Var.r();
        Charset charset = s2.d.f16432e;
        String strA = a0Var.A(sR3, charset);
        if (strA.contains("<LA_URL>")) {
            return bArr;
        }
        int iIndexOf = strA.indexOf("</DATA>");
        if (iIndexOf == -1) {
            p2.r.i("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
        }
        String str = strA.substring(0, iIndexOf) + "<LA_URL>https://x</LA_URL>" + strA.substring(iIndexOf);
        int i8 = iP + 52;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i8);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(i8);
        byteBufferAllocate.putShort(sR);
        byteBufferAllocate.putShort(sR2);
        byteBufferAllocate.putShort((short) (str.length() * 2));
        byteBufferAllocate.put(str.getBytes(charset));
        return byteBufferAllocate.array();
    }

    private static byte[] r(UUID uuid, byte[] bArr) {
        return v0.j.f17322c.equals(uuid) ? com.google.android.exoplayer2.drm.a.a(bArr) : bArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static byte[] s(java.util.UUID r3, byte[] r4) {
        /*
            java.util.UUID r0 = v0.j.f17324e
            boolean r1 = r0.equals(r3)
            if (r1 == 0) goto L18
            byte[] r1 = i1.l.e(r4, r3)
            if (r1 != 0) goto Lf
            goto L10
        Lf:
            r4 = r1
        L10:
            byte[] r4 = q(r4)
            byte[] r4 = i1.l.a(r0, r4)
        L18:
            int r1 = p2.m0.f15859a
            r2 = 23
            if (r1 >= r2) goto L26
            java.util.UUID r1 = v0.j.f17323d
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L58
        L26:
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L5f
            java.lang.String r0 = p2.m0.f15861c
            java.lang.String r1 = "Amazon"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L5f
            java.lang.String r0 = p2.m0.f15862d
            java.lang.String r1 = "AFTB"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L58
            java.lang.String r1 = "AFTS"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L58
            java.lang.String r1 = "AFTM"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L58
            java.lang.String r1 = "AFTT"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L5f
        L58:
            byte[] r3 = i1.l.e(r4, r3)
            if (r3 == 0) goto L5f
            return r3
        L5f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.drm.q.s(java.util.UUID, byte[]):byte[]");
    }

    private static String t(UUID uuid, String str) {
        return (m0.f15859a < 26 && v0.j.f17322c.equals(uuid) && ("video/mp4".equals(str) || "audio/mp4".equals(str))) ? "cenc" : str;
    }

    private static UUID u(UUID uuid) {
        return (m0.f15859a >= 27 || !v0.j.f17322c.equals(uuid)) ? uuid : v0.j.f17321b;
    }

    private static void w(MediaDrm mediaDrm) {
        mediaDrm.setPropertyString("securityLevel", "L3");
    }

    private static DrmInitData.SchemeData y(UUID uuid, List<DrmInitData.SchemeData> list) {
        boolean z8;
        if (v0.j.f17323d.equals(uuid)) {
            if (m0.f15859a >= 28 && list.size() > 1) {
                DrmInitData.SchemeData schemeData = list.get(0);
                int length = 0;
                for (int i8 = 0; i8 < list.size(); i8++) {
                    DrmInitData.SchemeData schemeData2 = list.get(i8);
                    byte[] bArr = (byte[]) p2.a.e(schemeData2.f4435k);
                    if (!m0.c(schemeData2.f4434j, schemeData.f4434j) || !m0.c(schemeData2.f4433i, schemeData.f4433i) || !i1.l.c(bArr)) {
                        z8 = false;
                        break;
                    }
                    length += bArr.length;
                }
                z8 = true;
                if (z8) {
                    byte[] bArr2 = new byte[length];
                    int i9 = 0;
                    for (int i10 = 0; i10 < list.size(); i10++) {
                        byte[] bArr3 = (byte[]) p2.a.e(list.get(i10).f4435k);
                        int length2 = bArr3.length;
                        System.arraycopy(bArr3, 0, bArr2, i9, length2);
                        i9 += length2;
                    }
                    return schemeData.b(bArr2);
                }
            }
            for (int i11 = 0; i11 < list.size(); i11++) {
                DrmInitData.SchemeData schemeData3 = list.get(i11);
                int iG = i1.l.g((byte[]) p2.a.e(schemeData3.f4435k));
                int i12 = m0.f15859a;
                if (i12 < 23 && iG == 0) {
                    return schemeData3;
                }
                if (i12 >= 23 && iG == 1) {
                    return schemeData3;
                }
            }
        }
        return list.get(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(p.b bVar, MediaDrm mediaDrm, byte[] bArr, int i8, int i9, byte[] bArr2) {
        bVar.a(this, bArr, i8, i9, bArr2);
    }

    @Override // com.google.android.exoplayer2.drm.p
    public synchronized void a() {
        int i8 = this.f4538c - 1;
        this.f4538c = i8;
        if (i8 == 0) {
            this.f4537b.release();
        }
    }

    @Override // com.google.android.exoplayer2.drm.p
    public Map<String, String> b(byte[] bArr) {
        return this.f4537b.queryKeyStatus(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.p
    public p.d c() {
        MediaDrm.ProvisionRequest provisionRequest = this.f4537b.getProvisionRequest();
        return new p.d(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // com.google.android.exoplayer2.drm.p
    public byte[] e() throws MediaDrmException {
        return this.f4537b.openSession();
    }

    @Override // com.google.android.exoplayer2.drm.p
    public boolean f(byte[] bArr, String str) {
        if (m0.f15859a >= 31) {
            return a.a(this.f4537b, str);
        }
        try {
            MediaCrypto mediaCrypto = new MediaCrypto(this.f4536a, bArr);
            try {
                return mediaCrypto.requiresSecureDecoderComponent(str);
            } finally {
                mediaCrypto.release();
            }
        } catch (MediaCryptoException unused) {
            return true;
        }
    }

    @Override // com.google.android.exoplayer2.drm.p
    public void g(byte[] bArr, byte[] bArr2) {
        this.f4537b.restoreKeys(bArr, bArr2);
    }

    @Override // com.google.android.exoplayer2.drm.p
    public void h(byte[] bArr) {
        this.f4537b.closeSession(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.p
    public void i(final p.b bVar) {
        this.f4537b.setOnEventListener(bVar == null ? null : new MediaDrm.OnEventListener() { // from class: z0.r
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i8, int i9, byte[] bArr2) {
                this.f19210a.z(bVar, mediaDrm, bArr, i8, i9, bArr2);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.p
    public byte[] j(byte[] bArr, byte[] bArr2) throws DeniedByServerException, NotProvisionedException {
        if (v0.j.f17322c.equals(this.f4536a)) {
            bArr2 = com.google.android.exoplayer2.drm.a.b(bArr2);
        }
        return this.f4537b.provideKeyResponse(bArr, bArr2);
    }

    @Override // com.google.android.exoplayer2.drm.p
    public void k(byte[] bArr) throws DeniedByServerException {
        this.f4537b.provideProvisionResponse(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.p
    @SuppressLint({"WrongConstant"})
    public p.a l(byte[] bArr, List<DrmInitData.SchemeData> list, int i8, HashMap<String, String> map) throws NotProvisionedException {
        byte[] bArrS;
        String strT;
        DrmInitData.SchemeData schemeDataY = null;
        if (list != null) {
            schemeDataY = y(this.f4536a, list);
            bArrS = s(this.f4536a, (byte[]) p2.a.e(schemeDataY.f4435k));
            strT = t(this.f4536a, schemeDataY.f4434j);
        } else {
            bArrS = null;
            strT = null;
        }
        MediaDrm.KeyRequest keyRequest = this.f4537b.getKeyRequest(bArr, bArrS, strT, i8, map);
        byte[] bArrR = r(this.f4536a, keyRequest.getData());
        String defaultUrl = keyRequest.getDefaultUrl();
        if ("https://x".equals(defaultUrl)) {
            defaultUrl = "";
        }
        if (TextUtils.isEmpty(defaultUrl) && schemeDataY != null && !TextUtils.isEmpty(schemeDataY.f4433i)) {
            defaultUrl = schemeDataY.f4433i;
        }
        return new p.a(bArrR, defaultUrl, m0.f15859a >= 23 ? keyRequest.getRequestType() : Integer.MIN_VALUE);
    }

    @Override // com.google.android.exoplayer2.drm.p
    public int m() {
        return 2;
    }

    @Override // com.google.android.exoplayer2.drm.p
    public void n(byte[] bArr, u1 u1Var) {
        if (m0.f15859a >= 31) {
            try {
                a.b(this.f4537b, bArr, u1Var);
            } catch (UnsupportedOperationException unused) {
                p2.r.i("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    @Override // com.google.android.exoplayer2.drm.p
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public z0.q d(byte[] bArr) throws MediaCryptoException {
        return new z0.q(u(this.f4536a), bArr, m0.f15859a < 21 && v0.j.f17323d.equals(this.f4536a) && "L3".equals(x("securityLevel")));
    }

    public String x(String str) {
        return this.f4537b.getPropertyString(str);
    }
}
