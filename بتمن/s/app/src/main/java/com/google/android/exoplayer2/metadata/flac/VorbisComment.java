package com.google.android.exoplayer2.metadata.flac;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.Metadata;
import p2.m0;
import v0.e2;
import v0.r1;

@Deprecated
/* loaded from: classes.dex */
public class VorbisComment implements Metadata.Entry {
    public static final Parcelable.Creator<VorbisComment> CREATOR = new a();

    /* renamed from: g, reason: collision with root package name */
    public final String f4569g;

    /* renamed from: h, reason: collision with root package name */
    public final String f4570h;

    class a implements Parcelable.Creator<VorbisComment> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public VorbisComment createFromParcel(Parcel parcel) {
            return new VorbisComment(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public VorbisComment[] newArray(int i8) {
            return new VorbisComment[i8];
        }
    }

    protected VorbisComment(Parcel parcel) {
        this.f4569g = (String) m0.j(parcel.readString());
        this.f4570h = (String) m0.j(parcel.readString());
    }

    public VorbisComment(String str, String str2) {
        this.f4569g = str;
        this.f4570h = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        VorbisComment vorbisComment = (VorbisComment) obj;
        return this.f4569g.equals(vorbisComment.f4569g) && this.f4570h.equals(vorbisComment.f4570h);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public /* synthetic */ r1 f() {
        return n1.a.b(this);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public void h(e2.b bVar) {
        String str = this.f4569g;
        str.hashCode();
        switch (str) {
            case "ALBUM":
                bVar.L(this.f4570h);
                break;
            case "TITLE":
                bVar.i0(this.f4570h);
                break;
            case "DESCRIPTION":
                bVar.S(this.f4570h);
                break;
            case "ALBUMARTIST":
                bVar.K(this.f4570h);
                break;
            case "ARTIST":
                bVar.M(this.f4570h);
                break;
        }
    }

    public int hashCode() {
        return ((527 + this.f4569g.hashCode()) * 31) + this.f4570h.hashCode();
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public /* synthetic */ byte[] o() {
        return n1.a.a(this);
    }

    public String toString() {
        return "VC: " + this.f4569g + "=" + this.f4570h;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeString(this.f4569g);
        parcel.writeString(this.f4570h);
    }
}
