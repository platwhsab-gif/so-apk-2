package com.google.android.exoplayer2.offline;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class StreamKey implements Comparable<StreamKey>, Parcelable {
    public static final Parcelable.Creator<StreamKey> CREATOR = new a();

    /* renamed from: g, reason: collision with root package name */
    public final int f4672g;

    /* renamed from: h, reason: collision with root package name */
    public final int f4673h;

    /* renamed from: i, reason: collision with root package name */
    public final int f4674i;

    /* renamed from: j, reason: collision with root package name */
    @Deprecated
    public final int f4675j;

    class a implements Parcelable.Creator<StreamKey> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public StreamKey createFromParcel(Parcel parcel) {
            return new StreamKey(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public StreamKey[] newArray(int i8) {
            return new StreamKey[i8];
        }
    }

    public StreamKey(int i8, int i9, int i10) {
        this.f4672g = i8;
        this.f4673h = i9;
        this.f4674i = i10;
        this.f4675j = i10;
    }

    StreamKey(Parcel parcel) {
        this.f4672g = parcel.readInt();
        this.f4673h = parcel.readInt();
        int i8 = parcel.readInt();
        this.f4674i = i8;
        this.f4675j = i8;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(StreamKey streamKey) {
        int i8 = this.f4672g - streamKey.f4672g;
        if (i8 != 0) {
            return i8;
        }
        int i9 = this.f4673h - streamKey.f4673h;
        return i9 == 0 ? this.f4674i - streamKey.f4674i : i9;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || StreamKey.class != obj.getClass()) {
            return false;
        }
        StreamKey streamKey = (StreamKey) obj;
        return this.f4672g == streamKey.f4672g && this.f4673h == streamKey.f4673h && this.f4674i == streamKey.f4674i;
    }

    public int hashCode() {
        return (((this.f4672g * 31) + this.f4673h) * 31) + this.f4674i;
    }

    public String toString() {
        return this.f4672g + "." + this.f4673h + "." + this.f4674i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeInt(this.f4672g);
        parcel.writeInt(this.f4673h);
        parcel.writeInt(this.f4674i);
    }
}
