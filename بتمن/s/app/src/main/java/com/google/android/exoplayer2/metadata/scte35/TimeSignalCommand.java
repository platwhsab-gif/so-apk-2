package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import p2.a0;
import p2.i0;

/* loaded from: classes.dex */
public final class TimeSignalCommand extends SpliceCommand {
    public static final Parcelable.Creator<TimeSignalCommand> CREATOR = new a();

    /* renamed from: g, reason: collision with root package name */
    public final long f4667g;

    /* renamed from: h, reason: collision with root package name */
    public final long f4668h;

    class a implements Parcelable.Creator<TimeSignalCommand> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TimeSignalCommand createFromParcel(Parcel parcel) {
            return new TimeSignalCommand(parcel.readLong(), parcel.readLong(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TimeSignalCommand[] newArray(int i8) {
            return new TimeSignalCommand[i8];
        }
    }

    private TimeSignalCommand(long j8, long j9) {
        this.f4667g = j8;
        this.f4668h = j9;
    }

    /* synthetic */ TimeSignalCommand(long j8, long j9, a aVar) {
        this(j8, j9);
    }

    static TimeSignalCommand a(a0 a0Var, long j8, i0 i0Var) {
        long jB = b(a0Var, j8);
        return new TimeSignalCommand(jB, i0Var.b(jB));
    }

    static long b(a0 a0Var, long j8) {
        long jC = a0Var.C();
        if ((128 & jC) != 0) {
            return 8589934591L & ((((jC & 1) << 32) | a0Var.E()) + j8);
        }
        return -9223372036854775807L;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeLong(this.f4667g);
        parcel.writeLong(this.f4668h);
    }
}
