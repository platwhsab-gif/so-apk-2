package androidx.media2.session;

import androidx.media2.common.MediaItem;
import androidx.media2.common.ParcelImplListSlice;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.util.List;

/* loaded from: classes.dex */
public class LibraryResult extends CustomVersionedParcelable {

    /* renamed from: a, reason: collision with root package name */
    int f2568a;

    /* renamed from: b, reason: collision with root package name */
    long f2569b;

    /* renamed from: c, reason: collision with root package name */
    MediaItem f2570c;

    /* renamed from: d, reason: collision with root package name */
    MediaItem f2571d;

    /* renamed from: e, reason: collision with root package name */
    MediaLibraryService$LibraryParams f2572e;

    /* renamed from: f, reason: collision with root package name */
    List<MediaItem> f2573f;

    /* renamed from: g, reason: collision with root package name */
    ParcelImplListSlice f2574g;

    LibraryResult() {
    }

    @Override // androidx.versionedparcelable.CustomVersionedParcelable
    public void c() {
        this.f2570c = this.f2571d;
        this.f2573f = b.b(this.f2574g);
    }

    @Override // androidx.versionedparcelable.CustomVersionedParcelable
    public void d(boolean z8) {
        MediaItem mediaItem = this.f2570c;
        if (mediaItem != null) {
            synchronized (mediaItem) {
                if (this.f2571d == null) {
                    this.f2571d = b.c(this.f2570c);
                }
            }
        }
        List<MediaItem> list = this.f2573f;
        if (list != null) {
            synchronized (list) {
                if (this.f2574g == null) {
                    this.f2574g = b.a(this.f2573f);
                }
            }
        }
    }
}
