package z2;

import android.os.Bundle;

/* loaded from: classes.dex */
final class o extends m<Bundle> {
    o(int i8, int i9, Bundle bundle) {
        super(i8, 1, bundle);
    }

    @Override // z2.m
    final boolean c() {
        return false;
    }

    @Override // z2.m
    final void d(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("data");
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        a(bundle2);
    }
}
