package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p2.a0;

/* loaded from: classes.dex */
public final class SpliceScheduleCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceScheduleCommand> CREATOR = new a();

    /* renamed from: g, reason: collision with root package name */
    public final List<c> f4653g;

    class a implements Parcelable.Creator<SpliceScheduleCommand> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SpliceScheduleCommand createFromParcel(Parcel parcel) {
            return new SpliceScheduleCommand(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SpliceScheduleCommand[] newArray(int i8) {
            return new SpliceScheduleCommand[i8];
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f4654a;

        /* renamed from: b, reason: collision with root package name */
        public final long f4655b;

        private b(int i8, long j8) {
            this.f4654a = i8;
            this.f4655b = j8;
        }

        /* synthetic */ b(int i8, long j8, a aVar) {
            this(i8, j8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b c(Parcel parcel) {
            return new b(parcel.readInt(), parcel.readLong());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d(Parcel parcel) {
            parcel.writeInt(this.f4654a);
            parcel.writeLong(this.f4655b);
        }
    }

    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public final long f4656a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f4657b;

        /* renamed from: c, reason: collision with root package name */
        public final boolean f4658c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f4659d;

        /* renamed from: e, reason: collision with root package name */
        public final long f4660e;

        /* renamed from: f, reason: collision with root package name */
        public final List<b> f4661f;

        /* renamed from: g, reason: collision with root package name */
        public final boolean f4662g;

        /* renamed from: h, reason: collision with root package name */
        public final long f4663h;

        /* renamed from: i, reason: collision with root package name */
        public final int f4664i;

        /* renamed from: j, reason: collision with root package name */
        public final int f4665j;

        /* renamed from: k, reason: collision with root package name */
        public final int f4666k;

        private c(long j8, boolean z8, boolean z9, boolean z10, List<b> list, long j9, boolean z11, long j10, int i8, int i9, int i10) {
            this.f4656a = j8;
            this.f4657b = z8;
            this.f4658c = z9;
            this.f4659d = z10;
            this.f4661f = Collections.unmodifiableList(list);
            this.f4660e = j9;
            this.f4662g = z11;
            this.f4663h = j10;
            this.f4664i = i8;
            this.f4665j = i9;
            this.f4666k = i10;
        }

        private c(Parcel parcel) {
            this.f4656a = parcel.readLong();
            this.f4657b = parcel.readByte() == 1;
            this.f4658c = parcel.readByte() == 1;
            this.f4659d = parcel.readByte() == 1;
            int i8 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i8);
            for (int i9 = 0; i9 < i8; i9++) {
                arrayList.add(b.c(parcel));
            }
            this.f4661f = Collections.unmodifiableList(arrayList);
            this.f4660e = parcel.readLong();
            this.f4662g = parcel.readByte() == 1;
            this.f4663h = parcel.readLong();
            this.f4664i = parcel.readInt();
            this.f4665j = parcel.readInt();
            this.f4666k = parcel.readInt();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static c d(Parcel parcel) {
            return new c(parcel);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static c e(a0 a0Var) {
            ArrayList arrayList;
            boolean z8;
            long j8;
            boolean z9;
            long j9;
            int i8;
            int i9;
            int iC;
            boolean z10;
            boolean z11;
            long jE;
            long jE2 = a0Var.E();
            boolean z12 = (a0Var.C() & 128) != 0;
            ArrayList arrayList2 = new ArrayList();
            if (z12) {
                arrayList = arrayList2;
                z8 = false;
                j8 = -9223372036854775807L;
                z9 = false;
                j9 = -9223372036854775807L;
                i8 = 0;
                i9 = 0;
                iC = 0;
                z10 = false;
            } else {
                int iC2 = a0Var.C();
                boolean z13 = (iC2 & 128) != 0;
                boolean z14 = (iC2 & 64) != 0;
                boolean z15 = (iC2 & 32) != 0;
                long jE3 = z14 ? a0Var.E() : -9223372036854775807L;
                if (!z14) {
                    int iC3 = a0Var.C();
                    ArrayList arrayList3 = new ArrayList(iC3);
                    for (int i10 = 0; i10 < iC3; i10++) {
                        arrayList3.add(new b(a0Var.C(), a0Var.E(), null));
                    }
                    arrayList2 = arrayList3;
                }
                if (z15) {
                    long jC = a0Var.C();
                    boolean z16 = (128 & jC) != 0;
                    jE = ((((jC & 1) << 32) | a0Var.E()) * 1000) / 90;
                    z11 = z16;
                } else {
                    z11 = false;
                    jE = -9223372036854775807L;
                }
                int I = a0Var.I();
                int iC4 = a0Var.C();
                z10 = z14;
                iC = a0Var.C();
                j9 = jE;
                arrayList = arrayList2;
                long j10 = jE3;
                i8 = I;
                i9 = iC4;
                j8 = j10;
                boolean z17 = z13;
                z9 = z11;
                z8 = z17;
            }
            return new c(jE2, z12, z8, z10, arrayList, j8, z9, j9, i8, i9, iC);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f(Parcel parcel) {
            parcel.writeLong(this.f4656a);
            parcel.writeByte(this.f4657b ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f4658c ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f4659d ? (byte) 1 : (byte) 0);
            int size = this.f4661f.size();
            parcel.writeInt(size);
            for (int i8 = 0; i8 < size; i8++) {
                this.f4661f.get(i8).d(parcel);
            }
            parcel.writeLong(this.f4660e);
            parcel.writeByte(this.f4662g ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.f4663h);
            parcel.writeInt(this.f4664i);
            parcel.writeInt(this.f4665j);
            parcel.writeInt(this.f4666k);
        }
    }

    private SpliceScheduleCommand(Parcel parcel) {
        int i8 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i8);
        for (int i9 = 0; i9 < i8; i9++) {
            arrayList.add(c.d(parcel));
        }
        this.f4653g = Collections.unmodifiableList(arrayList);
    }

    /* synthetic */ SpliceScheduleCommand(Parcel parcel, a aVar) {
        this(parcel);
    }

    private SpliceScheduleCommand(List<c> list) {
        this.f4653g = Collections.unmodifiableList(list);
    }

    static SpliceScheduleCommand a(a0 a0Var) {
        int iC = a0Var.C();
        ArrayList arrayList = new ArrayList(iC);
        for (int i8 = 0; i8 < iC; i8++) {
            arrayList.add(c.e(a0Var));
        }
        return new SpliceScheduleCommand(arrayList);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        int size = this.f4653g.size();
        parcel.writeInt(size);
        for (int i9 = 0; i9 < size; i9++) {
            this.f4653g.get(i9).f(parcel);
        }
    }
}
