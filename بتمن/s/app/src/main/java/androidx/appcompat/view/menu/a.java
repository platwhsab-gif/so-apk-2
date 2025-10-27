package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.k;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class a implements j {

    /* renamed from: g, reason: collision with root package name */
    protected Context f934g;

    /* renamed from: h, reason: collision with root package name */
    protected Context f935h;

    /* renamed from: i, reason: collision with root package name */
    protected e f936i;

    /* renamed from: j, reason: collision with root package name */
    protected LayoutInflater f937j;

    /* renamed from: k, reason: collision with root package name */
    protected LayoutInflater f938k;

    /* renamed from: l, reason: collision with root package name */
    private j.a f939l;

    /* renamed from: m, reason: collision with root package name */
    private int f940m;

    /* renamed from: n, reason: collision with root package name */
    private int f941n;

    /* renamed from: o, reason: collision with root package name */
    protected k f942o;

    /* renamed from: p, reason: collision with root package name */
    private int f943p;

    public a(Context context, int i8, int i9) {
        this.f934g = context;
        this.f937j = LayoutInflater.from(context);
        this.f940m = i8;
        this.f941n = i9;
    }

    protected void a(View view, int i8) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f942o).addView(view, i8);
    }

    @Override // androidx.appcompat.view.menu.j
    public void b(e eVar, boolean z8) {
        j.a aVar = this.f939l;
        if (aVar != null) {
            aVar.b(eVar, z8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.j
    public void c(boolean z8) {
        ViewGroup viewGroup = (ViewGroup) this.f942o;
        if (viewGroup == null) {
            return;
        }
        e eVar = this.f936i;
        int i8 = 0;
        if (eVar != null) {
            eVar.r();
            ArrayList<g> arrayListE = this.f936i.E();
            int size = arrayListE.size();
            int i9 = 0;
            for (int i10 = 0; i10 < size; i10++) {
                g gVar = arrayListE.get(i10);
                if (q(i9, gVar)) {
                    View childAt = viewGroup.getChildAt(i9);
                    g itemData = childAt instanceof k.a ? ((k.a) childAt).getItemData() : null;
                    View viewN = n(gVar, childAt, viewGroup);
                    if (gVar != itemData) {
                        viewN.setPressed(false);
                        viewN.jumpDrawablesToCurrentState();
                    }
                    if (viewN != childAt) {
                        a(viewN, i9);
                    }
                    i9++;
                }
            }
            i8 = i9;
        }
        while (i8 < viewGroup.getChildCount()) {
            if (!l(viewGroup, i8)) {
                i8++;
            }
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean e(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean f(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public void g(j.a aVar) {
        this.f939l = aVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public void h(Context context, e eVar) {
        this.f935h = context;
        this.f938k = LayoutInflater.from(context);
        this.f936i = eVar;
    }

    public abstract void i(g gVar, k.a aVar);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [androidx.appcompat.view.menu.e] */
    @Override // androidx.appcompat.view.menu.j
    public boolean j(m mVar) {
        j.a aVar = this.f939l;
        m mVar2 = mVar;
        if (aVar == null) {
            return false;
        }
        if (mVar == null) {
            mVar2 = this.f936i;
        }
        return aVar.c(mVar2);
    }

    public k.a k(ViewGroup viewGroup) {
        return (k.a) this.f937j.inflate(this.f941n, viewGroup, false);
    }

    protected boolean l(ViewGroup viewGroup, int i8) {
        viewGroup.removeViewAt(i8);
        return true;
    }

    public j.a m() {
        return this.f939l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View n(g gVar, View view, ViewGroup viewGroup) {
        k.a aVarK = view instanceof k.a ? (k.a) view : k(viewGroup);
        i(gVar, aVarK);
        return (View) aVarK;
    }

    public k o(ViewGroup viewGroup) {
        if (this.f942o == null) {
            k kVar = (k) this.f937j.inflate(this.f940m, viewGroup, false);
            this.f942o = kVar;
            kVar.b(this.f936i);
            c(true);
        }
        return this.f942o;
    }

    public void p(int i8) {
        this.f943p = i8;
    }

    public abstract boolean q(int i8, g gVar);
}
