package androidx.media2.common;

import androidx.versionedparcelable.a;

/* loaded from: classes.dex */
public final class MediaItemParcelizer {
    public static MediaItem read(a aVar) {
        MediaItem mediaItem = new MediaItem();
        mediaItem.f2508b = (MediaMetadata) aVar.I(mediaItem.f2508b, 1);
        mediaItem.f2509c = aVar.y(mediaItem.f2509c, 2);
        mediaItem.f2510d = aVar.y(mediaItem.f2510d, 3);
        mediaItem.c();
        return mediaItem;
    }

    public static void write(MediaItem mediaItem, a aVar) throws IllegalArgumentException {
        aVar.K(false, false);
        mediaItem.d(aVar.g());
        aVar.m0(mediaItem.f2508b, 1);
        aVar.b0(mediaItem.f2509c, 2);
        aVar.b0(mediaItem.f2510d, 3);
    }
}
