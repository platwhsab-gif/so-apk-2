package ir.Type3;

import wir.hitex.recycler.Hitex_RecyclerListView;

/* loaded from: classes.dex */
public class Hitex_ListView {
    private Hitex_RecyclerListView RecyclerListView;

    public Hitex_ListView(Hitex_RecyclerListView hitex_RecyclerListView) {
        this.RecyclerListView = hitex_RecyclerListView;
    }

    public void Build() {
        Hitex_RecyclerListView.Builded = true;
        this.RecyclerListView.InnerInitialize();
    }

    public Hitex_ListView RefreshLayout() {
        Hitex_RecyclerListView.RefreshLayout = true;
        return this;
    }

    public Hitex_ListView Horizontal() {
        Hitex_RecyclerListView.Vertical = false;
        return this;
    }

    public Hitex_ListView FastScrollType(int i) {
        int i2 = i < 3 ? i : 3;
        if (i2 <= 0) {
            i2 = 1;
        }
        Hitex_RecyclerListView.FASTSCROLLTYPE = i2;
        return this;
    }

    public Hitex_ListView RTL() {
        Hitex_RecyclerListView.RTL = true;
        return this;
    }

    public Hitex_ListView Header() {
        Hitex_RecyclerListView.Header = true;
        return this;
    }
}
