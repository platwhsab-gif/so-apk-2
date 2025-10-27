package androidx.media2.session;

import androidx.media2.common.MediaItem;
import androidx.media2.common.ParcelImplListSlice;

/* loaded from: classes.dex */
public final class LibraryResultParcelizer {
    public static LibraryResult read(androidx.versionedparcelable.a aVar) {
        LibraryResult libraryResult = new LibraryResult();
        libraryResult.f2568a = aVar.v(libraryResult.f2568a, 1);
        libraryResult.f2569b = aVar.y(libraryResult.f2569b, 2);
        libraryResult.f2571d = (MediaItem) aVar.I(libraryResult.f2571d, 3);
        libraryResult.f2572e = (MediaLibraryService$LibraryParams) aVar.I(libraryResult.f2572e, 4);
        libraryResult.f2574g = (ParcelImplListSlice) aVar.A(libraryResult.f2574g, 5);
        libraryResult.c();
        return libraryResult;
    }

    public static void write(LibraryResult libraryResult, androidx.versionedparcelable.a aVar) throws IllegalArgumentException {
        aVar.K(false, false);
        libraryResult.d(aVar.g());
        aVar.Y(libraryResult.f2568a, 1);
        aVar.b0(libraryResult.f2569b, 2);
        aVar.m0(libraryResult.f2571d, 3);
        aVar.m0(libraryResult.f2572e, 4);
        aVar.d0(libraryResult.f2574g, 5);
    }
}
