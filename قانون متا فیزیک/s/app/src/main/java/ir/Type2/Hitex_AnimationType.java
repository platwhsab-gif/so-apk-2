package ir.Type2;

import wir.hitex.recycler.Hitex_LayoutView;

/* loaded from: classes.dex */
public class Hitex_AnimationType {
    private Hitex_LayoutView LayoutView;

    Hitex_AnimationType(Hitex_LayoutView hitex_LayoutView) {
        this.LayoutView = hitex_LayoutView;
    }

    public Hitex_AnimationProperties ALPHA_IN() {
        Hitex_LayoutView.Animation_Type = 1;
        return new Hitex_AnimationProperties(this.LayoutView);
    }

    public Hitex_AnimationProperties SLIDE_IN_BOTTOM() {
        Hitex_LayoutView.Animation_Type = 2;
        return new Hitex_AnimationProperties(this.LayoutView);
    }

    public Hitex_AnimationProperties SLIDE_IN_LEFT() {
        Hitex_LayoutView.Animation_Type = 3;
        return new Hitex_AnimationProperties(this.LayoutView);
    }

    public Hitex_AnimationProperties SCALE_IN() {
        Hitex_LayoutView.Animation_Type = 4;
        return new Hitex_AnimationProperties(this.LayoutView);
    }

    public Hitex_AnimationProperties SLIDE_IN_RIGHT() {
        Hitex_LayoutView.Animation_Type = 5;
        return new Hitex_AnimationProperties(this.LayoutView);
    }
}
