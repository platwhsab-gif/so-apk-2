package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.widget.w0;

/* loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements e.b, k, AdapterView.OnItemClickListener {

    /* renamed from: i, reason: collision with root package name */
    private static final int[] f914i = {R.attr.background, R.attr.divider};

    /* renamed from: g, reason: collision with root package name */
    private e f915g;

    /* renamed from: h, reason: collision with root package name */
    private int f916h;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        w0 w0VarU = w0.u(context, attributeSet, f914i, i8, 0);
        if (w0VarU.r(0)) {
            setBackgroundDrawable(w0VarU.f(0));
        }
        if (w0VarU.r(1)) {
            setDivider(w0VarU.f(1));
        }
        w0VarU.v();
    }

    @Override // androidx.appcompat.view.menu.e.b
    public boolean a(g gVar) {
        return this.f915g.L(gVar, 0);
    }

    @Override // androidx.appcompat.view.menu.k
    public void b(e eVar) {
        this.f915g = eVar;
    }

    public int getWindowAnimations() {
        return this.f916h;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i8, long j8) {
        a((g) getAdapter().getItem(i8));
    }
}
