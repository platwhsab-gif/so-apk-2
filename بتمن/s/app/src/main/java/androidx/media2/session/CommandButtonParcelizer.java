package androidx.media2.session;

/* loaded from: classes.dex */
public final class CommandButtonParcelizer {
    public static MediaSession$CommandButton read(androidx.versionedparcelable.a aVar) {
        MediaSession$CommandButton mediaSession$CommandButton = new MediaSession$CommandButton();
        mediaSession$CommandButton.f2584a = (SessionCommand) aVar.I(mediaSession$CommandButton.f2584a, 1);
        mediaSession$CommandButton.f2585b = aVar.v(mediaSession$CommandButton.f2585b, 2);
        mediaSession$CommandButton.f2586c = aVar.o(mediaSession$CommandButton.f2586c, 3);
        mediaSession$CommandButton.f2587d = aVar.k(mediaSession$CommandButton.f2587d, 4);
        mediaSession$CommandButton.f2588e = aVar.i(mediaSession$CommandButton.f2588e, 5);
        return mediaSession$CommandButton;
    }

    public static void write(MediaSession$CommandButton mediaSession$CommandButton, androidx.versionedparcelable.a aVar) throws IllegalArgumentException {
        aVar.K(false, false);
        aVar.m0(mediaSession$CommandButton.f2584a, 1);
        aVar.Y(mediaSession$CommandButton.f2585b, 2);
        aVar.S(mediaSession$CommandButton.f2586c, 3);
        aVar.O(mediaSession$CommandButton.f2587d, 4);
        aVar.M(mediaSession$CommandButton.f2588e, 5);
    }
}
