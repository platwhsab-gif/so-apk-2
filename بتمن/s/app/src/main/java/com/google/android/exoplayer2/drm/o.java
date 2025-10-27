package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.drm.j;
import com.google.android.exoplayer2.drm.k;
import java.util.Map;
import java.util.UUID;

/* loaded from: classes.dex */
public final class o implements j {

    /* renamed from: a, reason: collision with root package name */
    private final j.a f4529a;

    public o(j.a aVar) {
        this.f4529a = (j.a) p2.a.e(aVar);
    }

    @Override // com.google.android.exoplayer2.drm.j
    public void a(k.a aVar) {
    }

    @Override // com.google.android.exoplayer2.drm.j
    public void b(k.a aVar) {
    }

    @Override // com.google.android.exoplayer2.drm.j
    public final UUID c() {
        return v0.j.f17320a;
    }

    @Override // com.google.android.exoplayer2.drm.j
    public boolean d() {
        return false;
    }

    @Override // com.google.android.exoplayer2.drm.j
    public Map<String, String> e() {
        return null;
    }

    @Override // com.google.android.exoplayer2.drm.j
    public boolean f(String str) {
        return false;
    }

    @Override // com.google.android.exoplayer2.drm.j
    public j.a g() {
        return this.f4529a;
    }

    @Override // com.google.android.exoplayer2.drm.j
    public int getState() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.drm.j
    public y0.b h() {
        return null;
    }
}
