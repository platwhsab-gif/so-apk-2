package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.k;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class d extends BaseAdapter {

    /* renamed from: g, reason: collision with root package name */
    e f984g;

    /* renamed from: h, reason: collision with root package name */
    private int f985h = -1;

    /* renamed from: i, reason: collision with root package name */
    private boolean f986i;

    /* renamed from: j, reason: collision with root package name */
    private final boolean f987j;

    /* renamed from: k, reason: collision with root package name */
    private final LayoutInflater f988k;

    /* renamed from: l, reason: collision with root package name */
    private final int f989l;

    public d(e eVar, LayoutInflater layoutInflater, boolean z8, int i8) {
        this.f987j = z8;
        this.f988k = layoutInflater;
        this.f984g = eVar;
        this.f989l = i8;
        a();
    }

    void a() {
        g gVarV = this.f984g.v();
        if (gVarV != null) {
            ArrayList<g> arrayListZ = this.f984g.z();
            int size = arrayListZ.size();
            for (int i8 = 0; i8 < size; i8++) {
                if (arrayListZ.get(i8) == gVarV) {
                    this.f985h = i8;
                    return;
                }
            }
        }
        this.f985h = -1;
    }

    public e b() {
        return this.f984g;
    }

    @Override // android.widget.Adapter
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public g getItem(int i8) {
        ArrayList<g> arrayListZ = this.f987j ? this.f984g.z() : this.f984g.E();
        int i9 = this.f985h;
        if (i9 >= 0 && i8 >= i9) {
            i8++;
        }
        return arrayListZ.get(i8);
    }

    public void d(boolean z8) {
        this.f986i = z8;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<g> arrayListZ = this.f987j ? this.f984g.z() : this.f984g.E();
        int i8 = this.f985h;
        int size = arrayListZ.size();
        return i8 < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i8) {
        return i8;
    }

    @Override // android.widget.Adapter
    public View getView(int i8, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f988k.inflate(this.f989l, viewGroup, false);
        }
        int groupId = getItem(i8).getGroupId();
        int i9 = i8 - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f984g.F() && groupId != (i9 >= 0 ? getItem(i9).getGroupId() : groupId));
        k.a aVar = (k.a) view;
        if (this.f986i) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.d(getItem(i8), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
