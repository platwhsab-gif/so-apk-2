package com.google.android.gms.common.images;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Locale;

@SafeParcelable.Class
/* loaded from: classes.dex */
public final class WebImage extends AbstractSafeParcelable {
    public static final Parcelable.Creator<WebImage> CREATOR = new zah();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.VersionField
    final int f5932g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final Uri f5933h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private final int f5934i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    private final int f5935j;

    @SafeParcelable.Constructor
    WebImage(@SafeParcelable.Param int i8, @SafeParcelable.Param Uri uri, @SafeParcelable.Param int i9, @SafeParcelable.Param int i10) {
        this.f5932g = i8;
        this.f5933h = uri;
        this.f5934i = i9;
        this.f5935j = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof WebImage)) {
            WebImage webImage = (WebImage) obj;
            if (Objects.a(this.f5933h, webImage.f5933h) && this.f5934i == webImage.f5934i && this.f5935j == webImage.f5935j) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.b(this.f5933h, Integer.valueOf(this.f5934i), Integer.valueOf(this.f5935j));
    }

    public int r() {
        return this.f5935j;
    }

    public Uri t() {
        return this.f5933h;
    }

    public String toString() {
        return String.format(Locale.US, "Image %dx%d %s", Integer.valueOf(this.f5934i), Integer.valueOf(this.f5935j), this.f5933h.toString());
    }

    public int u() {
        return this.f5934i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f5932g);
        SafeParcelWriter.n(parcel, 2, t(), i8, false);
        SafeParcelWriter.i(parcel, 3, u());
        SafeParcelWriter.i(parcel, 4, r());
        SafeParcelWriter.b(parcel, iA);
    }
}
