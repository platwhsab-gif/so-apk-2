package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.j;
import androidx.core.view.v;

/* loaded from: classes.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    private final Context f1048a;

    /* renamed from: b, reason: collision with root package name */
    private final e f1049b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f1050c;

    /* renamed from: d, reason: collision with root package name */
    private final int f1051d;

    /* renamed from: e, reason: collision with root package name */
    private final int f1052e;

    /* renamed from: f, reason: collision with root package name */
    private View f1053f;

    /* renamed from: g, reason: collision with root package name */
    private int f1054g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f1055h;

    /* renamed from: i, reason: collision with root package name */
    private j.a f1056i;

    /* renamed from: j, reason: collision with root package name */
    private h f1057j;

    /* renamed from: k, reason: collision with root package name */
    private PopupWindow.OnDismissListener f1058k;

    /* renamed from: l, reason: collision with root package name */
    private final PopupWindow.OnDismissListener f1059l;

    class a implements PopupWindow.OnDismissListener {
        a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            i.this.e();
        }
    }

    public i(Context context, e eVar, View view, boolean z8, int i8) {
        this(context, eVar, view, z8, i8, 0);
    }

    public i(Context context, e eVar, View view, boolean z8, int i8, int i9) {
        this.f1054g = 8388611;
        this.f1059l = new a();
        this.f1048a = context;
        this.f1049b = eVar;
        this.f1053f = view;
        this.f1050c = z8;
        this.f1051d = i8;
        this.f1052e = i9;
    }

    private h a() {
        Display defaultDisplay = ((WindowManager) this.f1048a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        if (Build.VERSION.SDK_INT >= 17) {
            defaultDisplay.getRealSize(point);
        } else {
            defaultDisplay.getSize(point);
        }
        h bVar = Math.min(point.x, point.y) >= this.f1048a.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width) ? new b(this.f1048a, this.f1053f, this.f1051d, this.f1052e, this.f1050c) : new l(this.f1048a, this.f1049b, this.f1053f, this.f1051d, this.f1052e, this.f1050c);
        bVar.k(this.f1049b);
        bVar.t(this.f1059l);
        bVar.o(this.f1053f);
        bVar.g(this.f1056i);
        bVar.q(this.f1055h);
        bVar.r(this.f1054g);
        return bVar;
    }

    private void l(int i8, int i9, boolean z8, boolean z9) {
        h hVarC = c();
        hVarC.u(z9);
        if (z8) {
            if ((androidx.core.view.e.a(this.f1054g, v.t(this.f1053f)) & 7) == 5) {
                i8 -= this.f1053f.getWidth();
            }
            hVarC.s(i8);
            hVarC.v(i9);
            int i10 = (int) ((this.f1048a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            hVarC.p(new Rect(i8 - i10, i9 - i10, i8 + i10, i9 + i10));
        }
        hVarC.K();
    }

    public void b() {
        if (d()) {
            this.f1057j.dismiss();
        }
    }

    public h c() {
        if (this.f1057j == null) {
            this.f1057j = a();
        }
        return this.f1057j;
    }

    public boolean d() {
        h hVar = this.f1057j;
        return hVar != null && hVar.a();
    }

    protected void e() {
        this.f1057j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f1058k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public void f(View view) {
        this.f1053f = view;
    }

    public void g(boolean z8) {
        this.f1055h = z8;
        h hVar = this.f1057j;
        if (hVar != null) {
            hVar.q(z8);
        }
    }

    public void h(int i8) {
        this.f1054g = i8;
    }

    public void i(PopupWindow.OnDismissListener onDismissListener) {
        this.f1058k = onDismissListener;
    }

    public void j(j.a aVar) {
        this.f1056i = aVar;
        h hVar = this.f1057j;
        if (hVar != null) {
            hVar.g(aVar);
        }
    }

    public void k() {
        if (!m()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    public boolean m() {
        if (d()) {
            return true;
        }
        if (this.f1053f == null) {
            return false;
        }
        l(0, 0, false, false);
        return true;
    }

    public boolean n(int i8, int i9) {
        if (d()) {
            return true;
        }
        if (this.f1053f == null) {
            return false;
        }
        l(i8, i9, true, true);
        return true;
    }
}
