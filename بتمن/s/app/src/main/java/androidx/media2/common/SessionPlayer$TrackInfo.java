package androidx.media2.common;

import android.media.MediaFormat;
import android.os.Bundle;
import androidx.versionedparcelable.CustomVersionedParcelable;

/* loaded from: classes.dex */
public class SessionPlayer$TrackInfo extends CustomVersionedParcelable {

    /* renamed from: a, reason: collision with root package name */
    int f2525a;

    /* renamed from: b, reason: collision with root package name */
    int f2526b;

    /* renamed from: c, reason: collision with root package name */
    MediaFormat f2527c;

    /* renamed from: d, reason: collision with root package name */
    boolean f2528d;

    /* renamed from: e, reason: collision with root package name */
    Bundle f2529e;

    /* renamed from: f, reason: collision with root package name */
    private final Object f2530f = new Object();

    SessionPlayer$TrackInfo() {
    }

    private static void e(String str, MediaFormat mediaFormat, Bundle bundle) {
        if (mediaFormat.containsKey(str)) {
            bundle.putInt(str, mediaFormat.getInteger(str));
        }
    }

    private static void f(String str, MediaFormat mediaFormat, Bundle bundle) {
        if (mediaFormat.containsKey(str)) {
            bundle.putString(str, mediaFormat.getString(str));
        }
    }

    private static void g(String str, MediaFormat mediaFormat, Bundle bundle) {
        if (bundle.containsKey(str)) {
            mediaFormat.setInteger(str, bundle.getInt(str));
        }
    }

    private static void h(String str, MediaFormat mediaFormat, Bundle bundle) {
        if (bundle.containsKey(str)) {
            mediaFormat.setString(str, bundle.getString(str));
        }
    }

    @Override // androidx.versionedparcelable.CustomVersionedParcelable
    public void c() {
        Bundle bundle = this.f2529e;
        if (bundle != null && !bundle.getBoolean("androidx.media2.common.SessionPlayer.TrackInfo.KEY_IS_FORMAT_NULL")) {
            MediaFormat mediaFormat = new MediaFormat();
            this.f2527c = mediaFormat;
            h("language", mediaFormat, this.f2529e);
            h("mime", this.f2527c, this.f2529e);
            g("is-forced-subtitle", this.f2527c, this.f2529e);
            g("is-autoselect", this.f2527c, this.f2529e);
            g("is-default", this.f2527c, this.f2529e);
        }
        Bundle bundle2 = this.f2529e;
        if (bundle2 == null || !bundle2.containsKey("androidx.media2.common.SessionPlayer.TrackInfo.KEY_IS_SELECTABLE")) {
            this.f2528d = this.f2526b != 1;
        } else {
            this.f2528d = this.f2529e.getBoolean("androidx.media2.common.SessionPlayer.TrackInfo.KEY_IS_SELECTABLE");
        }
    }

    @Override // androidx.versionedparcelable.CustomVersionedParcelable
    public void d(boolean z8) {
        synchronized (this.f2530f) {
            Bundle bundle = new Bundle();
            this.f2529e = bundle;
            bundle.putBoolean("androidx.media2.common.SessionPlayer.TrackInfo.KEY_IS_FORMAT_NULL", this.f2527c == null);
            MediaFormat mediaFormat = this.f2527c;
            if (mediaFormat != null) {
                f("language", mediaFormat, this.f2529e);
                f("mime", this.f2527c, this.f2529e);
                e("is-forced-subtitle", this.f2527c, this.f2529e);
                e("is-autoselect", this.f2527c, this.f2529e);
                e("is-default", this.f2527c, this.f2529e);
            }
            this.f2529e.putBoolean("androidx.media2.common.SessionPlayer.TrackInfo.KEY_IS_SELECTABLE", this.f2528d);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SessionPlayer$TrackInfo) && this.f2525a == ((SessionPlayer$TrackInfo) obj).f2525a;
    }

    public int hashCode() {
        return this.f2525a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getName());
        sb.append('#');
        sb.append(this.f2525a);
        sb.append('{');
        int i8 = this.f2526b;
        sb.append(i8 != 1 ? i8 != 2 ? i8 != 4 ? i8 != 5 ? "UNKNOWN" : "METADATA" : "SUBTITLE" : "AUDIO" : "VIDEO");
        sb.append(", ");
        sb.append(this.f2527c);
        sb.append(", isSelectable=");
        sb.append(this.f2528d);
        sb.append("}");
        return sb.toString();
    }
}
