package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import p2.m0;

/* loaded from: classes.dex */
public final class UrlLinkFrame extends Id3Frame {
    public static final Parcelable.Creator<UrlLinkFrame> CREATOR = new a();

    /* renamed from: h, reason: collision with root package name */
    public final String f4616h;

    /* renamed from: i, reason: collision with root package name */
    public final String f4617i;

    class a implements Parcelable.Creator<UrlLinkFrame> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UrlLinkFrame createFromParcel(Parcel parcel) {
            return new UrlLinkFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UrlLinkFrame[] newArray(int i8) {
            return new UrlLinkFrame[i8];
        }
    }

    UrlLinkFrame(Parcel parcel) {
        super((String) m0.j(parcel.readString()));
        this.f4616h = parcel.readString();
        this.f4617i = (String) m0.j(parcel.readString());
    }

    public UrlLinkFrame(String str, String str2, String str3) {
        super(str);
        this.f4616h = str2;
        this.f4617i = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || UrlLinkFrame.class != obj.getClass()) {
            return false;
        }
        UrlLinkFrame urlLinkFrame = (UrlLinkFrame) obj;
        return this.f4603g.equals(urlLinkFrame.f4603g) && m0.c(this.f4616h, urlLinkFrame.f4616h) && m0.c(this.f4617i, urlLinkFrame.f4617i);
    }

    public int hashCode() {
        int iHashCode = (527 + this.f4603g.hashCode()) * 31;
        String str = this.f4616h;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f4617i;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f4603g + ": url=" + this.f4617i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeString(this.f4603g);
        parcel.writeString(this.f4616h);
        parcel.writeString(this.f4617i);
    }
}
