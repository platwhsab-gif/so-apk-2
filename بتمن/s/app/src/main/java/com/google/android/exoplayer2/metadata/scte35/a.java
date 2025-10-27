package com.google.android.exoplayer2.metadata.scte35;

import com.google.android.exoplayer2.metadata.Metadata;
import java.nio.ByteBuffer;
import n1.d;
import n1.f;
import p2.a0;
import p2.i0;
import p2.z;

/* loaded from: classes.dex */
public final class a extends f {

    /* renamed from: a, reason: collision with root package name */
    private final a0 f4669a = new a0();

    /* renamed from: b, reason: collision with root package name */
    private final z f4670b = new z();

    /* renamed from: c, reason: collision with root package name */
    private i0 f4671c;

    @Override // n1.f
    protected Metadata b(d dVar, ByteBuffer byteBuffer) {
        i0 i0Var = this.f4671c;
        if (i0Var == null || dVar.f14836o != i0Var.e()) {
            i0 i0Var2 = new i0(dVar.f18990k);
            this.f4671c = i0Var2;
            i0Var2.a(dVar.f18990k - dVar.f14836o);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        this.f4669a.M(bArrArray, iLimit);
        this.f4670b.o(bArrArray, iLimit);
        this.f4670b.r(39);
        long jH = (this.f4670b.h(1) << 32) | this.f4670b.h(32);
        this.f4670b.r(20);
        int iH = this.f4670b.h(12);
        int iH2 = this.f4670b.h(8);
        Metadata.Entry spliceNullCommand = null;
        this.f4669a.P(14);
        if (iH2 == 0) {
            spliceNullCommand = new SpliceNullCommand();
        } else if (iH2 == 255) {
            spliceNullCommand = PrivateCommand.a(this.f4669a, iH, jH);
        } else if (iH2 == 4) {
            spliceNullCommand = SpliceScheduleCommand.a(this.f4669a);
        } else if (iH2 == 5) {
            spliceNullCommand = SpliceInsertCommand.a(this.f4669a, jH, this.f4671c);
        } else if (iH2 == 6) {
            spliceNullCommand = TimeSignalCommand.a(this.f4669a, jH, this.f4671c);
        }
        return spliceNullCommand == null ? new Metadata(new Metadata.Entry[0]) : new Metadata(spliceNullCommand);
    }
}
