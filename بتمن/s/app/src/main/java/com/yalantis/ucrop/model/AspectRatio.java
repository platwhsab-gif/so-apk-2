package com.yalantis.ucrop.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class AspectRatio implements Parcelable {
    public static final Parcelable.Creator<AspectRatio> CREATOR = new a();

    /* renamed from: g, reason: collision with root package name */
    private final String f11019g;

    /* renamed from: h, reason: collision with root package name */
    private final float f11020h;

    /* renamed from: i, reason: collision with root package name */
    private final float f11021i;

    static class a implements Parcelable.Creator<AspectRatio> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AspectRatio createFromParcel(Parcel parcel) {
            return new AspectRatio(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AspectRatio[] newArray(int i8) {
            return new AspectRatio[i8];
        }
    }

    protected AspectRatio(Parcel parcel) {
        this.f11019g = parcel.readString();
        this.f11020h = parcel.readFloat();
        this.f11021i = parcel.readFloat();
    }

    public AspectRatio(String str, float f8, float f9) {
        this.f11019g = str;
        this.f11020h = f8;
        this.f11021i = f9;
    }

    public String a() {
        return this.f11019g;
    }

    public float b() {
        return this.f11020h;
    }

    public float c() {
        return this.f11021i;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeString(this.f11019g);
        parcel.writeFloat(this.f11020h);
        parcel.writeFloat(this.f11021i);
    }
}
