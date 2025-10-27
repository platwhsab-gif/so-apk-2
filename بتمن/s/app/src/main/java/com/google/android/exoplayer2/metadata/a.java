package com.google.android.exoplayer2.metadata;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.exoplayer2.metadata.Metadata;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import n1.b;
import n1.c;
import n1.d;
import n1.e;
import p2.m0;
import v0.e3;
import v0.f;
import v0.r1;
import v0.s1;

/* loaded from: classes.dex */
public final class a extends f implements Handler.Callback {
    private long A;
    private long B;
    private Metadata C;

    /* renamed from: t, reason: collision with root package name */
    private final c f4544t;

    /* renamed from: u, reason: collision with root package name */
    private final e f4545u;

    /* renamed from: v, reason: collision with root package name */
    private final Handler f4546v;

    /* renamed from: w, reason: collision with root package name */
    private final d f4547w;

    /* renamed from: x, reason: collision with root package name */
    private b f4548x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f4549y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f4550z;

    public a(e eVar, Looper looper) {
        this(eVar, looper, c.f14835a);
    }

    public a(e eVar, Looper looper, c cVar) {
        super(5);
        this.f4545u = (e) p2.a.e(eVar);
        this.f4546v = looper == null ? null : m0.v(looper, this);
        this.f4544t = (c) p2.a.e(cVar);
        this.f4547w = new d();
        this.B = -9223372036854775807L;
    }

    private void S(Metadata metadata, List<Metadata.Entry> list) {
        for (int i8 = 0; i8 < metadata.d(); i8++) {
            r1 r1VarF = metadata.c(i8).f();
            if (r1VarF == null || !this.f4544t.a(r1VarF)) {
                list.add(metadata.c(i8));
            } else {
                b bVarB = this.f4544t.b(r1VarF);
                byte[] bArr = (byte[]) p2.a.e(metadata.c(i8).o());
                this.f4547w.k();
                this.f4547w.v(bArr.length);
                ((ByteBuffer) m0.j(this.f4547w.f18988i)).put(bArr);
                this.f4547w.w();
                Metadata metadataA = bVarB.a(this.f4547w);
                if (metadataA != null) {
                    S(metadataA, list);
                }
            }
        }
    }

    private void T(Metadata metadata) {
        Handler handler = this.f4546v;
        if (handler != null) {
            handler.obtainMessage(0, metadata).sendToTarget();
        } else {
            U(metadata);
        }
    }

    private void U(Metadata metadata) {
        this.f4545u.k(metadata);
    }

    private boolean V(long j8) {
        boolean z8;
        Metadata metadata = this.C;
        if (metadata == null || this.B > j8) {
            z8 = false;
        } else {
            T(metadata);
            this.C = null;
            this.B = -9223372036854775807L;
            z8 = true;
        }
        if (this.f4549y && this.C == null) {
            this.f4550z = true;
        }
        return z8;
    }

    private void W() {
        if (this.f4549y || this.C != null) {
            return;
        }
        this.f4547w.k();
        s1 s1VarC = C();
        int iP = P(s1VarC, this.f4547w, 0);
        if (iP != -4) {
            if (iP == -5) {
                this.A = ((r1) p2.a.e(s1VarC.f17629b)).f17542v;
                return;
            }
            return;
        }
        if (this.f4547w.q()) {
            this.f4549y = true;
            return;
        }
        d dVar = this.f4547w;
        dVar.f14836o = this.A;
        dVar.w();
        Metadata metadataA = ((b) m0.j(this.f4548x)).a(this.f4547w);
        if (metadataA != null) {
            ArrayList arrayList = new ArrayList(metadataA.d());
            S(metadataA, arrayList);
            if (arrayList.isEmpty()) {
                return;
            }
            this.C = new Metadata(arrayList);
            this.B = this.f4547w.f18990k;
        }
    }

    @Override // v0.d3
    public boolean F() {
        return true;
    }

    @Override // v0.f
    protected void I() {
        this.C = null;
        this.B = -9223372036854775807L;
        this.f4548x = null;
    }

    @Override // v0.f
    protected void K(long j8, boolean z8) {
        this.C = null;
        this.B = -9223372036854775807L;
        this.f4549y = false;
        this.f4550z = false;
    }

    @Override // v0.f
    protected void O(r1[] r1VarArr, long j8, long j9) {
        this.f4548x = this.f4544t.b(r1VarArr[0]);
    }

    @Override // v0.f3
    public int a(r1 r1Var) {
        if (this.f4544t.a(r1Var)) {
            return e3.a(r1Var.K == 0 ? 4 : 2);
        }
        return e3.a(0);
    }

    @Override // v0.d3
    public boolean d() {
        return this.f4550z;
    }

    @Override // v0.d3, v0.f3
    public String e() {
        return "MetadataRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 0) {
            throw new IllegalStateException();
        }
        U((Metadata) message.obj);
        return true;
    }

    @Override // v0.d3
    public void q(long j8, long j9) {
        boolean zV = true;
        while (zV) {
            W();
            zV = V(j8);
        }
    }
}
