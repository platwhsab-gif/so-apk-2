package ir.Type;

import wir.hitex.recycler.Hitex_LayoutView;

/* loaded from: classes.dex */
public class Hitex_ListView {
    private Hitex_LayoutView LayoutView;

    Hitex_ListView(Hitex_LayoutView hitex_LayoutView) {
        this.LayoutView = hitex_LayoutView;
    }

    public void Build() {
        Hitex_LayoutView.Builded = true;
        this.LayoutView.InnerInitialize();
    }

    public Hitex_ListView RefreshLayout() {
        Hitex_LayoutView.RefreshLayout = true;
        return this;
    }

    public Hitex_ListView Horizontal() {
        Hitex_LayoutView.Vertical = false;
        return this;
    }

    public Hitex_ListView FastScrollType(int i) {
        int i2 = i > 3 ? 1 : i;
        Hitex_LayoutView.FASTSCROLLTYPE = i2 > 0 ? i2 : 1;
        return this;
    }

    public Hitex_ListView RTL() {
        Hitex_LayoutView.RTL = true;
        return this;
    }

    public Hitex_ListView Header() {
        Hitex_LayoutView.Header = true;
        return this;
    }
}
