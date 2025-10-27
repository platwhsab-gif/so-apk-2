package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import p2.m0;

/* loaded from: classes.dex */
public final class CommentFrame extends Id3Frame {
    public static final Parcelable.Creator<CommentFrame> CREATOR = new a();

    /* renamed from: h, reason: collision with root package name */
    public final String f4596h;

    /* renamed from: i, reason: collision with root package name */
    public final String f4597i;

    /* renamed from: j, reason: collision with root package name */
    public final String f4598j;

    class a implements Parcelable.Creator<CommentFrame> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CommentFrame createFromParcel(Parcel parcel) {
            return new CommentFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CommentFrame[] newArray(int i8) {
            return new CommentFrame[i8];
        }
    }

    CommentFrame(Parcel parcel) {
        super("COMM");
        this.f4596h = (String) m0.j(parcel.readString());
        this.f4597i = (String) m0.j(parcel.readString());
        this.f4598j = (String) m0.j(parcel.readString());
    }

    public CommentFrame(String str, String str2, String str3) {
        super("COMM");
        this.f4596h = str;
        this.f4597i = str2;
        this.f4598j = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || CommentFrame.class != obj.getClass()) {
            return false;
        }
        CommentFrame commentFrame = (CommentFrame) obj;
        return m0.c(this.f4597i, commentFrame.f4597i) && m0.c(this.f4596h, commentFrame.f4596h) && m0.c(this.f4598j, commentFrame.f4598j);
    }

    public int hashCode() {
        String str = this.f4596h;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f4597i;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f4598j;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f4603g + ": language=" + this.f4596h + ", description=" + this.f4597i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeString(this.f4603g);
        parcel.writeString(this.f4596h);
        parcel.writeString(this.f4598j);
    }
}
