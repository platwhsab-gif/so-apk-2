package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p2.m0;

/* loaded from: classes.dex */
public final class MlltFrame extends Id3Frame {
    public static final Parcelable.Creator<MlltFrame> CREATOR = new a();

    /* renamed from: h, reason: collision with root package name */
    public final int f4607h;

    /* renamed from: i, reason: collision with root package name */
    public final int f4608i;

    /* renamed from: j, reason: collision with root package name */
    public final int f4609j;

    /* renamed from: k, reason: collision with root package name */
    public final int[] f4610k;

    /* renamed from: l, reason: collision with root package name */
    public final int[] f4611l;

    class a implements Parcelable.Creator<MlltFrame> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MlltFrame createFromParcel(Parcel parcel) {
            return new MlltFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MlltFrame[] newArray(int i8) {
            return new MlltFrame[i8];
        }
    }

    public MlltFrame(int i8, int i9, int i10, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.f4607h = i8;
        this.f4608i = i9;
        this.f4609j = i10;
        this.f4610k = iArr;
        this.f4611l = iArr2;
    }

    MlltFrame(Parcel parcel) {
        super("MLLT");
        this.f4607h = parcel.readInt();
        this.f4608i = parcel.readInt();
        this.f4609j = parcel.readInt();
        this.f4610k = (int[]) m0.j(parcel.createIntArray());
        this.f4611l = (int[]) m0.j(parcel.createIntArray());
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MlltFrame.class != obj.getClass()) {
            return false;
        }
        MlltFrame mlltFrame = (MlltFrame) obj;
        return this.f4607h == mlltFrame.f4607h && this.f4608i == mlltFrame.f4608i && this.f4609j == mlltFrame.f4609j && Arrays.equals(this.f4610k, mlltFrame.f4610k) && Arrays.equals(this.f4611l, mlltFrame.f4611l);
    }

    public int hashCode() {
        return ((((((((527 + this.f4607h) * 31) + this.f4608i) * 31) + this.f4609j) * 31) + Arrays.hashCode(this.f4610k)) * 31) + Arrays.hashCode(this.f4611l);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeInt(this.f4607h);
        parcel.writeInt(this.f4608i);
        parcel.writeInt(this.f4609j);
        parcel.writeIntArray(this.f4610k);
        parcel.writeIntArray(this.f4611l);
    }
}
