package com.google.android.exoplayer2.drm;

import android.media.MediaDrmException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.p;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import w0.u1;

/* loaded from: classes.dex */
public final class n implements p {
    @Override // com.google.android.exoplayer2.drm.p
    public void a() {
    }

    @Override // com.google.android.exoplayer2.drm.p
    public Map<String, String> b(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.drm.p
    public p.d c() {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.drm.p
    public y0.b d(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.drm.p
    public byte[] e() throws MediaDrmException {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // com.google.android.exoplayer2.drm.p
    public boolean f(byte[] bArr, String str) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.drm.p
    public void g(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.drm.p
    public void h(byte[] bArr) {
    }

    @Override // com.google.android.exoplayer2.drm.p
    public void i(p.b bVar) {
    }

    @Override // com.google.android.exoplayer2.drm.p
    public byte[] j(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.drm.p
    public void k(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.drm.p
    public p.a l(byte[] bArr, List<DrmInitData.SchemeData> list, int i8, HashMap<String, String> map) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.drm.p
    public int m() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.drm.p
    public /* synthetic */ void n(byte[] bArr, u1 u1Var) {
        z0.p.a(this, bArr, u1Var);
    }
}
