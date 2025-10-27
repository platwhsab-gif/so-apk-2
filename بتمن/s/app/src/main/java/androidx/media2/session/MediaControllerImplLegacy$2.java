package androidx.media2.session;

import android.os.Bundle;
import android.os.ResultReceiver;

/* loaded from: classes.dex */
class MediaControllerImplLegacy$2 extends ResultReceiver {
    @Override // android.os.ResultReceiver
    protected void onReceiveResult(int i8, Bundle bundle) {
        new SessionResult(i8, bundle);
        throw null;
    }
}
