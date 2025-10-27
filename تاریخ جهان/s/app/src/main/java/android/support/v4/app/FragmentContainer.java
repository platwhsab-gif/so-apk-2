package android.support.v4.app;

import android.support.annotation.Nullable;
import android.view.View;

/* compiled from: FragmentManager.java */
/* loaded from: classes.dex */
interface FragmentContainer {
    @Nullable
    View findViewById(int i);

    boolean hasView();
}
