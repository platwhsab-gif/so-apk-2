package com.google.android.exoplayer2.drm;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import p2.m0;

/* loaded from: classes.dex */
public final class DrmInitData implements Comparator<SchemeData>, Parcelable {
    public static final Parcelable.Creator<DrmInitData> CREATOR = new a();

    /* renamed from: g, reason: collision with root package name */
    private final SchemeData[] f4427g;

    /* renamed from: h, reason: collision with root package name */
    private int f4428h;

    /* renamed from: i, reason: collision with root package name */
    public final String f4429i;

    /* renamed from: j, reason: collision with root package name */
    public final int f4430j;

    public static final class SchemeData implements Parcelable {
        public static final Parcelable.Creator<SchemeData> CREATOR = new a();

        /* renamed from: g, reason: collision with root package name */
        private int f4431g;

        /* renamed from: h, reason: collision with root package name */
        public final UUID f4432h;

        /* renamed from: i, reason: collision with root package name */
        public final String f4433i;

        /* renamed from: j, reason: collision with root package name */
        public final String f4434j;

        /* renamed from: k, reason: collision with root package name */
        public final byte[] f4435k;

        class a implements Parcelable.Creator<SchemeData> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SchemeData createFromParcel(Parcel parcel) {
                return new SchemeData(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SchemeData[] newArray(int i8) {
                return new SchemeData[i8];
            }
        }

        SchemeData(Parcel parcel) {
            this.f4432h = new UUID(parcel.readLong(), parcel.readLong());
            this.f4433i = parcel.readString();
            this.f4434j = (String) m0.j(parcel.readString());
            this.f4435k = parcel.createByteArray();
        }

        public SchemeData(UUID uuid, String str, String str2, byte[] bArr) {
            this.f4432h = (UUID) p2.a.e(uuid);
            this.f4433i = str;
            this.f4434j = (String) p2.a.e(str2);
            this.f4435k = bArr;
        }

        public SchemeData(UUID uuid, String str, byte[] bArr) {
            this(uuid, null, str, bArr);
        }

        public boolean a(SchemeData schemeData) {
            return c() && !schemeData.c() && d(schemeData.f4432h);
        }

        public SchemeData b(byte[] bArr) {
            return new SchemeData(this.f4432h, this.f4433i, this.f4434j, bArr);
        }

        public boolean c() {
            return this.f4435k != null;
        }

        public boolean d(UUID uuid) {
            return v0.j.f17320a.equals(this.f4432h) || uuid.equals(this.f4432h);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof SchemeData)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            SchemeData schemeData = (SchemeData) obj;
            return m0.c(this.f4433i, schemeData.f4433i) && m0.c(this.f4434j, schemeData.f4434j) && m0.c(this.f4432h, schemeData.f4432h) && Arrays.equals(this.f4435k, schemeData.f4435k);
        }

        public int hashCode() {
            if (this.f4431g == 0) {
                int iHashCode = this.f4432h.hashCode() * 31;
                String str = this.f4433i;
                this.f4431g = ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f4434j.hashCode()) * 31) + Arrays.hashCode(this.f4435k);
            }
            return this.f4431g;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            parcel.writeLong(this.f4432h.getMostSignificantBits());
            parcel.writeLong(this.f4432h.getLeastSignificantBits());
            parcel.writeString(this.f4433i);
            parcel.writeString(this.f4434j);
            parcel.writeByteArray(this.f4435k);
        }
    }

    class a implements Parcelable.Creator<DrmInitData> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DrmInitData createFromParcel(Parcel parcel) {
            return new DrmInitData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DrmInitData[] newArray(int i8) {
            return new DrmInitData[i8];
        }
    }

    DrmInitData(Parcel parcel) {
        this.f4429i = parcel.readString();
        SchemeData[] schemeDataArr = (SchemeData[]) m0.j((SchemeData[]) parcel.createTypedArray(SchemeData.CREATOR));
        this.f4427g = schemeDataArr;
        this.f4430j = schemeDataArr.length;
    }

    public DrmInitData(String str, List<SchemeData> list) {
        this(str, false, (SchemeData[]) list.toArray(new SchemeData[0]));
    }

    private DrmInitData(String str, boolean z8, SchemeData... schemeDataArr) {
        this.f4429i = str;
        schemeDataArr = z8 ? (SchemeData[]) schemeDataArr.clone() : schemeDataArr;
        this.f4427g = schemeDataArr;
        this.f4430j = schemeDataArr.length;
        Arrays.sort(schemeDataArr, this);
    }

    public DrmInitData(String str, SchemeData... schemeDataArr) {
        this(str, true, schemeDataArr);
    }

    public DrmInitData(List<SchemeData> list) {
        this(null, false, (SchemeData[]) list.toArray(new SchemeData[0]));
    }

    public DrmInitData(SchemeData... schemeDataArr) {
        this((String) null, schemeDataArr);
    }

    private static boolean b(ArrayList<SchemeData> arrayList, int i8, UUID uuid) {
        for (int i9 = 0; i9 < i8; i9++) {
            if (arrayList.get(i9).f4432h.equals(uuid)) {
                return true;
            }
        }
        return false;
    }

    public static DrmInitData d(DrmInitData drmInitData, DrmInitData drmInitData2) {
        String str;
        ArrayList arrayList = new ArrayList();
        if (drmInitData != null) {
            str = drmInitData.f4429i;
            for (SchemeData schemeData : drmInitData.f4427g) {
                if (schemeData.c()) {
                    arrayList.add(schemeData);
                }
            }
        } else {
            str = null;
        }
        if (drmInitData2 != null) {
            if (str == null) {
                str = drmInitData2.f4429i;
            }
            int size = arrayList.size();
            for (SchemeData schemeData2 : drmInitData2.f4427g) {
                if (schemeData2.c() && !b(arrayList, size, schemeData2.f4432h)) {
                    arrayList.add(schemeData2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new DrmInitData(str, arrayList);
    }

    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(SchemeData schemeData, SchemeData schemeData2) {
        UUID uuid = v0.j.f17320a;
        return uuid.equals(schemeData.f4432h) ? uuid.equals(schemeData2.f4432h) ? 0 : 1 : schemeData.f4432h.compareTo(schemeData2.f4432h);
    }

    public DrmInitData c(String str) {
        return m0.c(this.f4429i, str) ? this : new DrmInitData(str, false, this.f4427g);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SchemeData e(int i8) {
        return this.f4427g[i8];
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DrmInitData.class != obj.getClass()) {
            return false;
        }
        DrmInitData drmInitData = (DrmInitData) obj;
        return m0.c(this.f4429i, drmInitData.f4429i) && Arrays.equals(this.f4427g, drmInitData.f4427g);
    }

    public DrmInitData g(DrmInitData drmInitData) {
        String str;
        String str2 = this.f4429i;
        p2.a.f(str2 == null || (str = drmInitData.f4429i) == null || TextUtils.equals(str2, str));
        String str3 = this.f4429i;
        if (str3 == null) {
            str3 = drmInitData.f4429i;
        }
        return new DrmInitData(str3, (SchemeData[]) m0.F0(this.f4427g, drmInitData.f4427g));
    }

    public int hashCode() {
        if (this.f4428h == 0) {
            String str = this.f4429i;
            this.f4428h = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f4427g);
        }
        return this.f4428h;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeString(this.f4429i);
        parcel.writeTypedArray(this.f4427g, 0);
    }
}
