package androidx.appcompat.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.appcompat.R;

/* loaded from: classes.dex */
class a1 {

    /* renamed from: a, reason: collision with root package name */
    private final Context f1291a;

    /* renamed from: b, reason: collision with root package name */
    private final View f1292b;

    /* renamed from: c, reason: collision with root package name */
    private final TextView f1293c;

    /* renamed from: d, reason: collision with root package name */
    private final WindowManager.LayoutParams f1294d;

    /* renamed from: e, reason: collision with root package name */
    private final Rect f1295e;

    /* renamed from: f, reason: collision with root package name */
    private final int[] f1296f;

    /* renamed from: g, reason: collision with root package name */
    private final int[] f1297g;

    a1(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f1294d = layoutParams;
        this.f1295e = new Rect();
        this.f1296f = new int[2];
        this.f1297g = new int[2];
        this.f1291a = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.abc_tooltip, (ViewGroup) null);
        this.f1292b = viewInflate;
        this.f1293c = (TextView) viewInflate.findViewById(R.id.message);
        layoutParams.setTitle(getClass().getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = R.style.Animation_AppCompat_Tooltip;
        layoutParams.flags = 24;
    }

    private void a(View view, int i8, int i9, boolean z8, WindowManager.LayoutParams layoutParams) throws Resources.NotFoundException {
        int height;
        int i10;
        layoutParams.token = view.getApplicationWindowToken();
        int dimensionPixelOffset = this.f1291a.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_threshold);
        if (view.getWidth() < dimensionPixelOffset) {
            i8 = view.getWidth() / 2;
        }
        if (view.getHeight() >= dimensionPixelOffset) {
            int dimensionPixelOffset2 = this.f1291a.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_extra_offset);
            height = i9 + dimensionPixelOffset2;
            i10 = i9 - dimensionPixelOffset2;
        } else {
            height = view.getHeight();
            i10 = 0;
        }
        layoutParams.gravity = 49;
        int dimensionPixelOffset3 = this.f1291a.getResources().getDimensionPixelOffset(z8 ? R.dimen.tooltip_y_offset_touch : R.dimen.tooltip_y_offset_non_touch);
        View viewB = b(view);
        if (viewB == null) {
            Log.e("TooltipPopup", "Cannot find app view");
            return;
        }
        viewB.getWindowVisibleDisplayFrame(this.f1295e);
        Rect rect = this.f1295e;
        if (rect.left < 0 && rect.top < 0) {
            Resources resources = this.f1291a.getResources();
            int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            this.f1295e.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        viewB.getLocationOnScreen(this.f1297g);
        view.getLocationOnScreen(this.f1296f);
        int[] iArr = this.f1296f;
        int i11 = iArr[0];
        int[] iArr2 = this.f1297g;
        iArr[0] = i11 - iArr2[0];
        iArr[1] = iArr[1] - iArr2[1];
        layoutParams.x = (iArr[0] + i8) - (viewB.getWidth() / 2);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f1292b.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        int measuredHeight = this.f1292b.getMeasuredHeight();
        int[] iArr3 = this.f1296f;
        int i12 = ((iArr3[1] + i10) - dimensionPixelOffset3) - measuredHeight;
        int i13 = iArr3[1] + height + dimensionPixelOffset3;
        if (!z8 ? measuredHeight + i13 <= this.f1295e.height() : i12 < 0) {
            layoutParams.y = i12;
        } else {
            layoutParams.y = i13;
        }
    }

    private static View b(View view) {
        View rootView = view.getRootView();
        ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
        if ((layoutParams instanceof WindowManager.LayoutParams) && ((WindowManager.LayoutParams) layoutParams).type == 2) {
            return rootView;
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return ((Activity) context).getWindow().getDecorView();
            }
        }
        return rootView;
    }

    void c() {
        if (d()) {
            ((WindowManager) this.f1291a.getSystemService("window")).removeView(this.f1292b);
        }
    }

    boolean d() {
        return this.f1292b.getParent() != null;
    }

    void e(View view, int i8, int i9, boolean z8, CharSequence charSequence) throws Resources.NotFoundException {
        if (d()) {
            c();
        }
        this.f1293c.setText(charSequence);
        a(view, i8, i9, z8, this.f1294d);
        ((WindowManager) this.f1291a.getSystemService("window")).addView(this.f1292b, this.f1294d);
    }
}
