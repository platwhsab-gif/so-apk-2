package android.support.v4.os;

import android.os.Parcelable;

/* JADX WARN: Classes with same name are omitted:
  classes.dex
 */
/* compiled from: ParcelableCompatHoneycombMR2.java */
/* loaded from: saba.hawzah.ir.apk:libs/android-support-v4.jar:android/support/v4/os/ParcelableCompatCreatorHoneycombMR2Stub.class */
class ParcelableCompatCreatorHoneycombMR2Stub {
    ParcelableCompatCreatorHoneycombMR2Stub() {
    }

    static <T> Parcelable.Creator<T> instantiate(ParcelableCompatCreatorCallbacks<T> callbacks) {
        return new ParcelableCompatCreatorHoneycombMR2(callbacks);
    }
}
