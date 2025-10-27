package androidx.media2.common;

import android.graphics.Bitmap;
import androidx.media2.common.MediaMetadata;
import androidx.versionedparcelable.a;

/* loaded from: classes.dex */
public final class BitmapEntryParcelizer {
    public static MediaMetadata.BitmapEntry read(a aVar) {
        MediaMetadata.BitmapEntry bitmapEntry = new MediaMetadata.BitmapEntry();
        bitmapEntry.f2519a = aVar.E(bitmapEntry.f2519a, 1);
        bitmapEntry.f2520b = (Bitmap) aVar.A(bitmapEntry.f2520b, 2);
        return bitmapEntry;
    }

    public static void write(MediaMetadata.BitmapEntry bitmapEntry, a aVar) {
        aVar.K(false, false);
        aVar.h0(bitmapEntry.f2519a, 1);
        aVar.d0(bitmapEntry.f2520b, 2);
    }
}
