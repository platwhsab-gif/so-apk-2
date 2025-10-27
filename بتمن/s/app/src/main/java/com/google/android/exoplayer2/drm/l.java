package com.google.android.exoplayer2.drm;

import android.os.Looper;
import com.google.android.exoplayer2.drm.j;
import com.google.android.exoplayer2.drm.k;
import v0.r1;
import w0.u1;
import z0.v;

/* loaded from: classes.dex */
public interface l {

    /* renamed from: a, reason: collision with root package name */
    public static final l f4526a;

    /* renamed from: b, reason: collision with root package name */
    @Deprecated
    public static final l f4527b;

    class a implements l {
        a() {
        }

        @Override // com.google.android.exoplayer2.drm.l
        public /* synthetic */ void D() {
            z0.l.b(this);
        }

        @Override // com.google.android.exoplayer2.drm.l
        public /* synthetic */ void a() {
            z0.l.c(this);
        }

        @Override // com.google.android.exoplayer2.drm.l
        public /* synthetic */ b b(k.a aVar, r1 r1Var) {
            return z0.l.a(this, aVar, r1Var);
        }

        @Override // com.google.android.exoplayer2.drm.l
        public j c(k.a aVar, r1 r1Var) {
            if (r1Var.f17541u == null) {
                return null;
            }
            return new o(new j.a(new v(1), 6001));
        }

        @Override // com.google.android.exoplayer2.drm.l
        public int d(r1 r1Var) {
            return r1Var.f17541u != null ? 1 : 0;
        }

        @Override // com.google.android.exoplayer2.drm.l
        public void e(Looper looper, u1 u1Var) {
        }
    }

    public interface b {

        /* renamed from: a, reason: collision with root package name */
        public static final b f4528a = new b() { // from class: z0.m
            @Override // com.google.android.exoplayer2.drm.l.b
            public final void a() {
                n.b();
            }
        };

        void a();
    }

    static {
        a aVar = new a();
        f4526a = aVar;
        f4527b = aVar;
    }

    void D();

    void a();

    b b(k.a aVar, r1 r1Var);

    j c(k.a aVar, r1 r1Var);

    int d(r1 r1Var);

    void e(Looper looper, u1 u1Var);
}
