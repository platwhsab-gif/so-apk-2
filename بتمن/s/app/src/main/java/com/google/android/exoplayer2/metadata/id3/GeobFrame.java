package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p2.m0;

/* loaded from: classes.dex */
public final class GeobFrame extends Id3Frame {
    public static final Parcelable.Creator<GeobFrame> CREATOR = new a();

    /* renamed from: h, reason: collision with root package name */
    public final String f4599h;

    /* renamed from: i, reason: collision with root package name */
    public final String f4600i;

    /* renamed from: j, reason: collision with root package name */
    public final String f4601j;

    /* renamed from: k, reason: collision with root package name */
    public final byte[] f4602k;

    class a implements Parcelable.Creator<GeobFrame> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GeobFrame createFromParcel(Parcel parcel) {
            return new GeobFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public GeobFrame[] newArray(int i8) {
            return new GeobFrame[i8];
        }
    }

    GeobFrame(Parcel parcel) {
        super("GEOB");
        this.f4599h = (String) m0.j(parcel.readString());
        this.f4600i = (String) m0.j(parcel.readString());
        this.f4601j = (String) m0.j(parcel.readString());
        this.f4602k = (byte[]) m0.j(parcel.createByteArray());
    }

    public GeobFrame(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.f4599h = str;
        this.f4600i = str2;
        this.f4601j = str3;
        this.f4602k = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || GeobFrame.class != obj.getClass()) {
            return false;
        }
        GeobFrame geobFrame = (GeobFrame) obj;
        return m0.c(this.f4599h, geobFrame.f4599h) && m0.c(this.f4600i, geobFrame.f4600i) && m0.c(this.f4601j, geobFrame.f4601j) && Arrays.equals(this.f4602k, geobFrame.f4602k);
    }

    public int hashCode() {
        String str = this.f4599h;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f4600i;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f4601j;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Arrays.hashCode(this.f4602k);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f4603g + ": mimeType=" + this.f4599h + ", filename=" + this.f4600i + ", description=" + this.f4601j;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeString(this.f4599h);
        parcel.writeString(this.f4600i);
        parcel.writeString(this.f4601j);
        parcel.writeByteArray(this.f4602k);
    }
}
