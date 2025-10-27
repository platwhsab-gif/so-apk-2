package com.google.android.exoplayer2.metadata.icy;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.Metadata;
import java.util.Arrays;
import v0.e2;
import v0.r1;

/* loaded from: classes.dex */
public final class IcyInfo implements Metadata.Entry {
    public static final Parcelable.Creator<IcyInfo> CREATOR = new a();

    /* renamed from: g, reason: collision with root package name */
    public final byte[] f4577g;

    /* renamed from: h, reason: collision with root package name */
    public final String f4578h;

    /* renamed from: i, reason: collision with root package name */
    public final String f4579i;

    class a implements Parcelable.Creator<IcyInfo> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public IcyInfo createFromParcel(Parcel parcel) {
            return new IcyInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public IcyInfo[] newArray(int i8) {
            return new IcyInfo[i8];
        }
    }

    IcyInfo(Parcel parcel) {
        this.f4577g = (byte[]) p2.a.e(parcel.createByteArray());
        this.f4578h = parcel.readString();
        this.f4579i = parcel.readString();
    }

    public IcyInfo(byte[] bArr, String str, String str2) {
        this.f4577g = bArr;
        this.f4578h = str;
        this.f4579i = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || IcyInfo.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f4577g, ((IcyInfo) obj).f4577g);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public /* synthetic */ r1 f() {
        return n1.a.b(this);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public void h(e2.b bVar) {
        String str = this.f4578h;
        if (str != null) {
            bVar.i0(str);
        }
    }

    public int hashCode() {
        return Arrays.hashCode(this.f4577g);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public /* synthetic */ byte[] o() {
        return n1.a.a(this);
    }

    public String toString() {
        return String.format("ICY: title=\"%s\", url=\"%s\", rawMetadata.length=\"%s\"", this.f4578h, this.f4579i, Integer.valueOf(this.f4577g.length));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeByteArray(this.f4577g);
        parcel.writeString(this.f4578h);
        parcel.writeString(this.f4579i);
    }
}
