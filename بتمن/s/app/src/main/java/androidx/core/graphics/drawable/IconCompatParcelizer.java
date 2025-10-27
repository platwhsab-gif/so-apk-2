package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.versionedparcelable.a;

/* loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(a aVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f1746a = aVar.v(iconCompat.f1746a, 1);
        iconCompat.f1748c = aVar.m(iconCompat.f1748c, 2);
        iconCompat.f1749d = aVar.A(iconCompat.f1749d, 3);
        iconCompat.f1750e = aVar.v(iconCompat.f1750e, 4);
        iconCompat.f1751f = aVar.v(iconCompat.f1751f, 5);
        iconCompat.f1752g = (ColorStateList) aVar.A(iconCompat.f1752g, 6);
        iconCompat.f1754i = aVar.E(iconCompat.f1754i, 7);
        iconCompat.f1755j = aVar.E(iconCompat.f1755j, 8);
        iconCompat.c();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, a aVar) {
        aVar.K(true, true);
        iconCompat.d(aVar.g());
        int i8 = iconCompat.f1746a;
        if (-1 != i8) {
            aVar.Y(i8, 1);
        }
        byte[] bArr = iconCompat.f1748c;
        if (bArr != null) {
            aVar.Q(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f1749d;
        if (parcelable != null) {
            aVar.d0(parcelable, 3);
        }
        int i9 = iconCompat.f1750e;
        if (i9 != 0) {
            aVar.Y(i9, 4);
        }
        int i10 = iconCompat.f1751f;
        if (i10 != 0) {
            aVar.Y(i10, 5);
        }
        ColorStateList colorStateList = iconCompat.f1752g;
        if (colorStateList != null) {
            aVar.d0(colorStateList, 6);
        }
        String str = iconCompat.f1754i;
        if (str != null) {
            aVar.h0(str, 7);
        }
        String str2 = iconCompat.f1755j;
        if (str2 != null) {
            aVar.h0(str2, 8);
        }
    }
}
