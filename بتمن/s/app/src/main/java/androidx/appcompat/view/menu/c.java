package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.k;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class c implements j, AdapterView.OnItemClickListener {

    /* renamed from: g, reason: collision with root package name */
    Context f973g;

    /* renamed from: h, reason: collision with root package name */
    LayoutInflater f974h;

    /* renamed from: i, reason: collision with root package name */
    e f975i;

    /* renamed from: j, reason: collision with root package name */
    ExpandedMenuView f976j;

    /* renamed from: k, reason: collision with root package name */
    int f977k;

    /* renamed from: l, reason: collision with root package name */
    int f978l;

    /* renamed from: m, reason: collision with root package name */
    int f979m;

    /* renamed from: n, reason: collision with root package name */
    private j.a f980n;

    /* renamed from: o, reason: collision with root package name */
    a f981o;

    private class a extends BaseAdapter {

        /* renamed from: g, reason: collision with root package name */
        private int f982g = -1;

        public a() {
            a();
        }

        void a() {
            g gVarV = c.this.f975i.v();
            if (gVarV != null) {
                ArrayList<g> arrayListZ = c.this.f975i.z();
                int size = arrayListZ.size();
                for (int i8 = 0; i8 < size; i8++) {
                    if (arrayListZ.get(i8) == gVarV) {
                        this.f982g = i8;
                        return;
                    }
                }
            }
            this.f982g = -1;
        }

        @Override // android.widget.Adapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public g getItem(int i8) {
            ArrayList<g> arrayListZ = c.this.f975i.z();
            int i9 = i8 + c.this.f977k;
            int i10 = this.f982g;
            if (i10 >= 0 && i9 >= i10) {
                i9++;
            }
            return arrayListZ.get(i9);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = c.this.f975i.z().size() - c.this.f977k;
            return this.f982g < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i8) {
            return i8;
        }

        @Override // android.widget.Adapter
        public View getView(int i8, View view, ViewGroup viewGroup) {
            if (view == null) {
                c cVar = c.this;
                view = cVar.f974h.inflate(cVar.f979m, viewGroup, false);
            }
            ((k.a) view).d(getItem(i8), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            a();
            super.notifyDataSetChanged();
        }
    }

    public c(int i8, int i9) {
        this.f979m = i8;
        this.f978l = i9;
    }

    public c(Context context, int i8) {
        this(i8, 0);
        this.f973g = context;
        this.f974h = LayoutInflater.from(context);
    }

    public ListAdapter a() {
        if (this.f981o == null) {
            this.f981o = new a();
        }
        return this.f981o;
    }

    @Override // androidx.appcompat.view.menu.j
    public void b(e eVar, boolean z8) {
        j.a aVar = this.f980n;
        if (aVar != null) {
            aVar.b(eVar, z8);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void c(boolean z8) {
        a aVar = this.f981o;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean d() {
        return false;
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
        this.f980n = aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    @Override // androidx.appcompat.view.menu.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(android.content.Context r3, androidx.appcompat.view.menu.e r4) {
        /*
            r2 = this;
            int r0 = r2.f978l
            if (r0 == 0) goto L14
            android.view.ContextThemeWrapper r0 = new android.view.ContextThemeWrapper
            int r1 = r2.f978l
            r0.<init>(r3, r1)
            r2.f973g = r0
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r0)
        L11:
            r2.f974h = r3
            goto L23
        L14:
            android.content.Context r0 = r2.f973g
            if (r0 == 0) goto L23
            r2.f973g = r3
            android.view.LayoutInflater r0 = r2.f974h
            if (r0 != 0) goto L23
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r3)
            goto L11
        L23:
            r2.f975i = r4
            androidx.appcompat.view.menu.c$a r3 = r2.f981o
            if (r3 == 0) goto L2c
            r3.notifyDataSetChanged()
        L2c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.c.h(android.content.Context, androidx.appcompat.view.menu.e):void");
    }

    public k i(ViewGroup viewGroup) {
        if (this.f976j == null) {
            this.f976j = (ExpandedMenuView) this.f974h.inflate(R.layout.abc_expanded_menu_layout, viewGroup, false);
            if (this.f981o == null) {
                this.f981o = new a();
            }
            this.f976j.setAdapter((ListAdapter) this.f981o);
            this.f976j.setOnItemClickListener(this);
        }
        return this.f976j;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean j(m mVar) {
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        new f(mVar).d(null);
        j.a aVar = this.f980n;
        if (aVar == null) {
            return true;
        }
        aVar.c(mVar);
        return true;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i8, long j8) {
        this.f975i.M(this.f981o.getItem(i8), this, 0);
    }
}
