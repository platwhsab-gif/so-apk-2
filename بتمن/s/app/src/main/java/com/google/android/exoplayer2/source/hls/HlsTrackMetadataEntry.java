package com.google.android.exoplayer2.source.hls;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.exoplayer2.metadata.Metadata;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import v0.e2;
import v0.r1;

/* loaded from: classes.dex */
public final class HlsTrackMetadataEntry implements Metadata.Entry {
    public static final Parcelable.Creator<HlsTrackMetadataEntry> CREATOR = new a();

    /* renamed from: g, reason: collision with root package name */
    public final String f4813g;

    /* renamed from: h, reason: collision with root package name */
    public final String f4814h;

    /* renamed from: i, reason: collision with root package name */
    public final List<VariantInfo> f4815i;

    public static final class VariantInfo implements Parcelable {
        public static final Parcelable.Creator<VariantInfo> CREATOR = new a();

        /* renamed from: g, reason: collision with root package name */
        public final int f4816g;

        /* renamed from: h, reason: collision with root package name */
        public final int f4817h;

        /* renamed from: i, reason: collision with root package name */
        public final String f4818i;

        /* renamed from: j, reason: collision with root package name */
        public final String f4819j;

        /* renamed from: k, reason: collision with root package name */
        public final String f4820k;

        /* renamed from: l, reason: collision with root package name */
        public final String f4821l;

        class a implements Parcelable.Creator<VariantInfo> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public VariantInfo createFromParcel(Parcel parcel) {
                return new VariantInfo(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public VariantInfo[] newArray(int i8) {
                return new VariantInfo[i8];
            }
        }

        public VariantInfo(int i8, int i9, String str, String str2, String str3, String str4) {
            this.f4816g = i8;
            this.f4817h = i9;
            this.f4818i = str;
            this.f4819j = str2;
            this.f4820k = str3;
            this.f4821l = str4;
        }

        VariantInfo(Parcel parcel) {
            this.f4816g = parcel.readInt();
            this.f4817h = parcel.readInt();
            this.f4818i = parcel.readString();
            this.f4819j = parcel.readString();
            this.f4820k = parcel.readString();
            this.f4821l = parcel.readString();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || VariantInfo.class != obj.getClass()) {
                return false;
            }
            VariantInfo variantInfo = (VariantInfo) obj;
            return this.f4816g == variantInfo.f4816g && this.f4817h == variantInfo.f4817h && TextUtils.equals(this.f4818i, variantInfo.f4818i) && TextUtils.equals(this.f4819j, variantInfo.f4819j) && TextUtils.equals(this.f4820k, variantInfo.f4820k) && TextUtils.equals(this.f4821l, variantInfo.f4821l);
        }

        public int hashCode() {
            int i8 = ((this.f4816g * 31) + this.f4817h) * 31;
            String str = this.f4818i;
            int iHashCode = (i8 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f4819j;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f4820k;
            int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.f4821l;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            parcel.writeInt(this.f4816g);
            parcel.writeInt(this.f4817h);
            parcel.writeString(this.f4818i);
            parcel.writeString(this.f4819j);
            parcel.writeString(this.f4820k);
            parcel.writeString(this.f4821l);
        }
    }

    class a implements Parcelable.Creator<HlsTrackMetadataEntry> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public HlsTrackMetadataEntry createFromParcel(Parcel parcel) {
            return new HlsTrackMetadataEntry(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public HlsTrackMetadataEntry[] newArray(int i8) {
            return new HlsTrackMetadataEntry[i8];
        }
    }

    HlsTrackMetadataEntry(Parcel parcel) {
        this.f4813g = parcel.readString();
        this.f4814h = parcel.readString();
        int i8 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i8);
        for (int i9 = 0; i9 < i8; i9++) {
            arrayList.add((VariantInfo) parcel.readParcelable(VariantInfo.class.getClassLoader()));
        }
        this.f4815i = Collections.unmodifiableList(arrayList);
    }

    public HlsTrackMetadataEntry(String str, String str2, List<VariantInfo> list) {
        this.f4813g = str;
        this.f4814h = str2;
        this.f4815i = Collections.unmodifiableList(new ArrayList(list));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || HlsTrackMetadataEntry.class != obj.getClass()) {
            return false;
        }
        HlsTrackMetadataEntry hlsTrackMetadataEntry = (HlsTrackMetadataEntry) obj;
        return TextUtils.equals(this.f4813g, hlsTrackMetadataEntry.f4813g) && TextUtils.equals(this.f4814h, hlsTrackMetadataEntry.f4814h) && this.f4815i.equals(hlsTrackMetadataEntry.f4815i);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public /* synthetic */ r1 f() {
        return n1.a.b(this);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public /* synthetic */ void h(e2.b bVar) {
        n1.a.c(this, bVar);
    }

    public int hashCode() {
        String str = this.f4813g;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f4814h;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f4815i.hashCode();
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public /* synthetic */ byte[] o() {
        return n1.a.a(this);
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("HlsTrackMetadataEntry");
        if (this.f4813g != null) {
            str = " [" + this.f4813g + ", " + this.f4814h + "]";
        } else {
            str = "";
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeString(this.f4813g);
        parcel.writeString(this.f4814h);
        int size = this.f4815i.size();
        parcel.writeInt(size);
        for (int i9 = 0; i9 < size; i9++) {
            parcel.writeParcelable(this.f4815i.get(i9), 0);
        }
    }
}
