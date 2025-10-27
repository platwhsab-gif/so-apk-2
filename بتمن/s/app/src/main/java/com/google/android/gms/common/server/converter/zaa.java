package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;

@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zaa extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zaa> CREATOR = new zab();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.VersionField
    final int f6165g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final StringToIntConverter f6166h;

    @SafeParcelable.Constructor
    zaa(@SafeParcelable.Param int i8, @SafeParcelable.Param StringToIntConverter stringToIntConverter) {
        this.f6165g = i8;
        this.f6166h = stringToIntConverter;
    }

    private zaa(StringToIntConverter stringToIntConverter) {
        this.f6165g = 1;
        this.f6166h = stringToIntConverter;
    }

    public static zaa r(FastJsonResponse.FieldConverter<?, ?> fieldConverter) {
        if (fieldConverter instanceof StringToIntConverter) {
            return new zaa((StringToIntConverter) fieldConverter);
        }
        throw new IllegalArgumentException("Unsupported safe parcelable field converter class.");
    }

    public final FastJsonResponse.FieldConverter<?, ?> t() {
        StringToIntConverter stringToIntConverter = this.f6166h;
        if (stringToIntConverter != null) {
            return stringToIntConverter;
        }
        throw new IllegalStateException("There was no converter wrapped in this ConverterWrapper.");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f6165g);
        SafeParcelWriter.n(parcel, 2, this.f6166h, i8, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
