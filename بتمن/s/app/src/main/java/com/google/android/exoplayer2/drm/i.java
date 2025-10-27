package com.google.android.exoplayer2.drm;

import android.net.Uri;
import com.google.android.exoplayer2.drm.e;
import com.google.common.collect.s0;
import java.util.Map;
import o2.l;
import o2.v;
import p2.m0;
import v0.z1;

/* loaded from: classes.dex */
public final class i implements z0.o {

    /* renamed from: a, reason: collision with root package name */
    private final Object f4515a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private z1.f f4516b;

    /* renamed from: c, reason: collision with root package name */
    private l f4517c;

    /* renamed from: d, reason: collision with root package name */
    private l.a f4518d;

    /* renamed from: e, reason: collision with root package name */
    private String f4519e;

    private l b(z1.f fVar) {
        l.a aVarE = this.f4518d;
        if (aVarE == null) {
            aVarE = new v.b().e(this.f4519e);
        }
        Uri uri = fVar.f17779c;
        r rVar = new r(uri == null ? null : uri.toString(), fVar.f17784h, aVarE);
        s0<Map.Entry<String, String>> it = fVar.f17781e.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> next = it.next();
            rVar.e(next.getKey(), next.getValue());
        }
        e eVarA = new e.b().e(fVar.f17777a, q.f4535d).b(fVar.f17782f).c(fVar.f17783g).d(u2.d.k(fVar.f17786j)).a(rVar);
        eVarA.G(0, fVar.c());
        return eVarA;
    }

    @Override // z0.o
    public l a(z1 z1Var) {
        l lVar;
        p2.a.e(z1Var.f17744h);
        z1.f fVar = z1Var.f17744h.f17810c;
        if (fVar == null || m0.f15859a < 18) {
            return l.f4526a;
        }
        synchronized (this.f4515a) {
            if (!m0.c(fVar, this.f4516b)) {
                this.f4516b = fVar;
                this.f4517c = b(fVar);
            }
            lVar = (l) p2.a.e(this.f4517c);
        }
        return lVar;
    }
}
