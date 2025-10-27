package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import p2.a0;
import p2.m0;

/* loaded from: classes.dex */
public final class PrivateCommand extends SpliceCommand {
    public static final Parcelable.Creator<PrivateCommand> CREATOR = new a();

    /* renamed from: g, reason: collision with root package name */
    public final long f4634g;

    /* renamed from: h, reason: collision with root package name */
    public final long f4635h;

    /* renamed from: i, reason: collision with root package name */
    public final byte[] f4636i;

    class a implements Parcelable.Creator<PrivateCommand> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PrivateCommand createFromParcel(Parcel parcel) {
            return new PrivateCommand(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PrivateCommand[] newArray(int i8) {
            return new PrivateCommand[i8];
        }
    }

    private PrivateCommand(long j8, byte[] bArr, long j9) {
        this.f4634g = j9;
        this.f4635h = j8;
        this.f4636i = bArr;
    }

    private PrivateCommand(Parcel parcel) {
        this.f4634g = parcel.readLong();
        this.f4635h = parcel.readLong();
        this.f4636i = (byte[]) m0.j(parcel.createByteArray());
    }

    /* synthetic */ PrivateCommand(Parcel parcel, a aVar) {
        this(parcel);
    }

    static PrivateCommand a(a0 a0Var, int i8, long j8) {
        long jE = a0Var.E();
        int i9 = i8 - 4;
        byte[] bArr = new byte[i9];
        a0Var.j(bArr, 0, i9);
        return new PrivateCommand(jE, bArr, j8);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeLong(this.f4634g);
        parcel.writeLong(this.f4635h);
        parcel.writeByteArray(this.f4636i);
    }
}
