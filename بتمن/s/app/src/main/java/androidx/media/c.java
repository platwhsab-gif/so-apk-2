package androidx.media;

import android.os.Bundle;

/* loaded from: classes.dex */
public class c {
    public static boolean a(Bundle bundle, Bundle bundle2) {
        if (bundle == bundle2) {
            return true;
        }
        return bundle == null ? bundle2.getInt("android.media.browse.extra.PAGE", -1) == -1 && bundle2.getInt("android.media.browse.extra.PAGE_SIZE", -1) == -1 : bundle2 == null ? bundle.getInt("android.media.browse.extra.PAGE", -1) == -1 && bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1) == -1 : bundle.getInt("android.media.browse.extra.PAGE", -1) == bundle2.getInt("android.media.browse.extra.PAGE", -1) && bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1) == bundle2.getInt("android.media.browse.extra.PAGE_SIZE", -1);
    }

    public static boolean b(Bundle bundle, Bundle bundle2) {
        int i8;
        int i9;
        int i10;
        int i11 = bundle == null ? -1 : bundle.getInt("android.media.browse.extra.PAGE", -1);
        int i12 = bundle2 == null ? -1 : bundle2.getInt("android.media.browse.extra.PAGE", -1);
        int i13 = bundle == null ? -1 : bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1);
        int i14 = bundle2 == null ? -1 : bundle2.getInt("android.media.browse.extra.PAGE_SIZE", -1);
        int i15 = Integer.MAX_VALUE;
        if (i11 == -1 || i13 == -1) {
            i8 = Integer.MAX_VALUE;
            i9 = 0;
        } else {
            i9 = i11 * i13;
            i8 = (i13 + i9) - 1;
        }
        if (i12 == -1 || i14 == -1) {
            i10 = 0;
        } else {
            i10 = i12 * i14;
            i15 = (i14 + i10) - 1;
        }
        return i8 >= i10 && i15 >= i9;
    }
}
