package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p2.a0;
import p2.i0;

/* loaded from: classes.dex */
public final class SpliceInsertCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceInsertCommand> CREATOR = new a();

    /* renamed from: g, reason: collision with root package name */
    public final long f4637g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f4638h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f4639i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f4640j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f4641k;

    /* renamed from: l, reason: collision with root package name */
    public final long f4642l;

    /* renamed from: m, reason: collision with root package name */
    public final long f4643m;

    /* renamed from: n, reason: collision with root package name */
    public final List<b> f4644n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f4645o;

    /* renamed from: p, reason: collision with root package name */
    public final long f4646p;

    /* renamed from: q, reason: collision with root package name */
    public final int f4647q;

    /* renamed from: r, reason: collision with root package name */
    public final int f4648r;

    /* renamed from: s, reason: collision with root package name */
    public final int f4649s;

    class a implements Parcelable.Creator<SpliceInsertCommand> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SpliceInsertCommand createFromParcel(Parcel parcel) {
            return new SpliceInsertCommand(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SpliceInsertCommand[] newArray(int i8) {
            return new SpliceInsertCommand[i8];
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f4650a;

        /* renamed from: b, reason: collision with root package name */
        public final long f4651b;

        /* renamed from: c, reason: collision with root package name */
        public final long f4652c;

        private b(int i8, long j8, long j9) {
            this.f4650a = i8;
            this.f4651b = j8;
            this.f4652c = j9;
        }

        /* synthetic */ b(int i8, long j8, long j9, a aVar) {
            this(i8, j8, j9);
        }

        public static b a(Parcel parcel) {
            return new b(parcel.readInt(), parcel.readLong(), parcel.readLong());
        }

        public void b(Parcel parcel) {
            parcel.writeInt(this.f4650a);
            parcel.writeLong(this.f4651b);
            parcel.writeLong(this.f4652c);
        }
    }

    private SpliceInsertCommand(long j8, boolean z8, boolean z9, boolean z10, boolean z11, long j9, long j10, List<b> list, boolean z12, long j11, int i8, int i9, int i10) {
        this.f4637g = j8;
        this.f4638h = z8;
        this.f4639i = z9;
        this.f4640j = z10;
        this.f4641k = z11;
        this.f4642l = j9;
        this.f4643m = j10;
        this.f4644n = Collections.unmodifiableList(list);
        this.f4645o = z12;
        this.f4646p = j11;
        this.f4647q = i8;
        this.f4648r = i9;
        this.f4649s = i10;
    }

    private SpliceInsertCommand(Parcel parcel) {
        this.f4637g = parcel.readLong();
        this.f4638h = parcel.readByte() == 1;
        this.f4639i = parcel.readByte() == 1;
        this.f4640j = parcel.readByte() == 1;
        this.f4641k = parcel.readByte() == 1;
        this.f4642l = parcel.readLong();
        this.f4643m = parcel.readLong();
        int i8 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i8);
        for (int i9 = 0; i9 < i8; i9++) {
            arrayList.add(b.a(parcel));
        }
        this.f4644n = Collections.unmodifiableList(arrayList);
        this.f4645o = parcel.readByte() == 1;
        this.f4646p = parcel.readLong();
        this.f4647q = parcel.readInt();
        this.f4648r = parcel.readInt();
        this.f4649s = parcel.readInt();
    }

    /* synthetic */ SpliceInsertCommand(Parcel parcel, a aVar) {
        this(parcel);
    }

    static SpliceInsertCommand a(a0 a0Var, long j8, i0 i0Var) {
        List list;
        boolean z8;
        boolean z9;
        long j9;
        boolean z10;
        long j10;
        int I;
        int iC;
        int iC2;
        boolean z11;
        boolean z12;
        long jE;
        long jE2 = a0Var.E();
        boolean z13 = (a0Var.C() & 128) != 0;
        List listEmptyList = Collections.emptyList();
        if (z13) {
            list = listEmptyList;
            z8 = false;
            z9 = false;
            j9 = -9223372036854775807L;
            z10 = false;
            j10 = -9223372036854775807L;
            I = 0;
            iC = 0;
            iC2 = 0;
            z11 = false;
        } else {
            int iC3 = a0Var.C();
            boolean z14 = (iC3 & 128) != 0;
            boolean z15 = (iC3 & 64) != 0;
            boolean z16 = (iC3 & 32) != 0;
            boolean z17 = (iC3 & 16) != 0;
            long jB = (!z15 || z17) ? -9223372036854775807L : TimeSignalCommand.b(a0Var, j8);
            if (!z15) {
                int iC4 = a0Var.C();
                ArrayList arrayList = new ArrayList(iC4);
                for (int i8 = 0; i8 < iC4; i8++) {
                    int iC5 = a0Var.C();
                    long jB2 = !z17 ? TimeSignalCommand.b(a0Var, j8) : -9223372036854775807L;
                    arrayList.add(new b(iC5, jB2, i0Var.b(jB2), null));
                }
                listEmptyList = arrayList;
            }
            if (z16) {
                long jC = a0Var.C();
                boolean z18 = (128 & jC) != 0;
                jE = ((((jC & 1) << 32) | a0Var.E()) * 1000) / 90;
                z12 = z18;
            } else {
                z12 = false;
                jE = -9223372036854775807L;
            }
            I = a0Var.I();
            z11 = z15;
            iC = a0Var.C();
            iC2 = a0Var.C();
            list = listEmptyList;
            long j11 = jB;
            z10 = z12;
            j10 = jE;
            z9 = z17;
            z8 = z14;
            j9 = j11;
        }
        return new SpliceInsertCommand(jE2, z13, z8, z11, z9, j9, i0Var.b(j9), list, z10, j10, I, iC, iC2);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeLong(this.f4637g);
        parcel.writeByte(this.f4638h ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f4639i ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f4640j ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f4641k ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f4642l);
        parcel.writeLong(this.f4643m);
        int size = this.f4644n.size();
        parcel.writeInt(size);
        for (int i9 = 0; i9 < size; i9++) {
            this.f4644n.get(i9).b(parcel);
        }
        parcel.writeByte(this.f4645o ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f4646p);
        parcel.writeInt(this.f4647q);
        parcel.writeInt(this.f4648r);
        parcel.writeInt(this.f4649s);
    }
}
