package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;

/* loaded from: classes.dex */
public class ActivityChooserView$InnerLayout extends LinearLayout {

    /* renamed from: g, reason: collision with root package name */
    private static final int[] f1141g = {R.attr.background};

    public ActivityChooserView$InnerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        w0 w0VarT = w0.t(context, attributeSet, f1141g);
        setBackgroundDrawable(w0VarT.f(0));
        w0VarT.v();
    }
}
