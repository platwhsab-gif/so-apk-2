package z2;

import android.os.Bundle;

/* loaded from: classes.dex */
final class l extends m<Void> {
    l(int i8, int i9, Bundle bundle) {
        super(i8, 2, bundle);
    }

    @Override // z2.m
    final boolean c() {
        return true;
    }

    @Override // z2.m
    final void d(Bundle bundle) {
        if (bundle.getBoolean("ack", false)) {
            a(null);
        } else {
            b(new n(4, "Invalid response to one way request"));
        }
    }
}
