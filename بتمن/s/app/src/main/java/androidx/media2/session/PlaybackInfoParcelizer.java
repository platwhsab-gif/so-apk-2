package androidx.media2.session;

import androidx.media.AudioAttributesCompat;

/* loaded from: classes.dex */
public final class PlaybackInfoParcelizer {
    public static MediaController$PlaybackInfo read(androidx.versionedparcelable.a aVar) {
        MediaController$PlaybackInfo mediaController$PlaybackInfo = new MediaController$PlaybackInfo();
        mediaController$PlaybackInfo.f2575a = aVar.v(mediaController$PlaybackInfo.f2575a, 1);
        mediaController$PlaybackInfo.f2576b = aVar.v(mediaController$PlaybackInfo.f2576b, 2);
        mediaController$PlaybackInfo.f2577c = aVar.v(mediaController$PlaybackInfo.f2577c, 3);
        mediaController$PlaybackInfo.f2578d = aVar.v(mediaController$PlaybackInfo.f2578d, 4);
        mediaController$PlaybackInfo.f2579e = (AudioAttributesCompat) aVar.I(mediaController$PlaybackInfo.f2579e, 5);
        return mediaController$PlaybackInfo;
    }

    public static void write(MediaController$PlaybackInfo mediaController$PlaybackInfo, androidx.versionedparcelable.a aVar) throws IllegalArgumentException {
        aVar.K(false, false);
        aVar.Y(mediaController$PlaybackInfo.f2575a, 1);
        aVar.Y(mediaController$PlaybackInfo.f2576b, 2);
        aVar.Y(mediaController$PlaybackInfo.f2577c, 3);
        aVar.Y(mediaController$PlaybackInfo.f2578d, 4);
        aVar.m0(mediaController$PlaybackInfo.f2579e, 5);
    }
}
