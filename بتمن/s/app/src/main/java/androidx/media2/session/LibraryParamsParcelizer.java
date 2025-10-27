package androidx.media2.session;

/* loaded from: classes.dex */
public final class LibraryParamsParcelizer {
    public static MediaLibraryService$LibraryParams read(androidx.versionedparcelable.a aVar) {
        MediaLibraryService$LibraryParams mediaLibraryService$LibraryParams = new MediaLibraryService$LibraryParams();
        mediaLibraryService$LibraryParams.f2580a = aVar.k(mediaLibraryService$LibraryParams.f2580a, 1);
        mediaLibraryService$LibraryParams.f2581b = aVar.v(mediaLibraryService$LibraryParams.f2581b, 2);
        mediaLibraryService$LibraryParams.f2582c = aVar.v(mediaLibraryService$LibraryParams.f2582c, 3);
        mediaLibraryService$LibraryParams.f2583d = aVar.v(mediaLibraryService$LibraryParams.f2583d, 4);
        return mediaLibraryService$LibraryParams;
    }

    public static void write(MediaLibraryService$LibraryParams mediaLibraryService$LibraryParams, androidx.versionedparcelable.a aVar) {
        aVar.K(false, false);
        aVar.O(mediaLibraryService$LibraryParams.f2580a, 1);
        aVar.Y(mediaLibraryService$LibraryParams.f2581b, 2);
        aVar.Y(mediaLibraryService$LibraryParams.f2582c, 3);
        aVar.Y(mediaLibraryService$LibraryParams.f2583d, 4);
    }
}
