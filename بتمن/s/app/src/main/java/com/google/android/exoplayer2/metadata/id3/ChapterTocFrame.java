package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p2.m0;

/* loaded from: classes.dex */
public final class ChapterTocFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterTocFrame> CREATOR = new a();

    /* renamed from: h, reason: collision with root package name */
    public final String f4591h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f4592i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f4593j;

    /* renamed from: k, reason: collision with root package name */
    public final String[] f4594k;

    /* renamed from: l, reason: collision with root package name */
    private final Id3Frame[] f4595l;

    class a implements Parcelable.Creator<ChapterTocFrame> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChapterTocFrame createFromParcel(Parcel parcel) {
            return new ChapterTocFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChapterTocFrame[] newArray(int i8) {
            return new ChapterTocFrame[i8];
        }
    }

    ChapterTocFrame(Parcel parcel) {
        super("CTOC");
        this.f4591h = (String) m0.j(parcel.readString());
        this.f4592i = parcel.readByte() != 0;
        this.f4593j = parcel.readByte() != 0;
        this.f4594k = (String[]) m0.j(parcel.createStringArray());
        int i8 = parcel.readInt();
        this.f4595l = new Id3Frame[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            this.f4595l[i9] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }

    public ChapterTocFrame(String str, boolean z8, boolean z9, String[] strArr, Id3Frame[] id3FrameArr) {
        super("CTOC");
        this.f4591h = str;
        this.f4592i = z8;
        this.f4593j = z9;
        this.f4594k = strArr;
        this.f4595l = id3FrameArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ChapterTocFrame.class != obj.getClass()) {
            return false;
        }
        ChapterTocFrame chapterTocFrame = (ChapterTocFrame) obj;
        return this.f4592i == chapterTocFrame.f4592i && this.f4593j == chapterTocFrame.f4593j && m0.c(this.f4591h, chapterTocFrame.f4591h) && Arrays.equals(this.f4594k, chapterTocFrame.f4594k) && Arrays.equals(this.f4595l, chapterTocFrame.f4595l);
    }

    public int hashCode() {
        int i8 = (((527 + (this.f4592i ? 1 : 0)) * 31) + (this.f4593j ? 1 : 0)) * 31;
        String str = this.f4591h;
        return i8 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeString(this.f4591h);
        parcel.writeByte(this.f4592i ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f4593j ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f4594k);
        parcel.writeInt(this.f4595l.length);
        for (Id3Frame id3Frame : this.f4595l) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }
}
