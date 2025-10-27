package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* renamed from: g, reason: collision with root package name */
    private TypedValue f1169g;

    /* renamed from: h, reason: collision with root package name */
    private TypedValue f1170h;

    /* renamed from: i, reason: collision with root package name */
    private TypedValue f1171i;

    /* renamed from: j, reason: collision with root package name */
    private TypedValue f1172j;

    /* renamed from: k, reason: collision with root package name */
    private TypedValue f1173k;

    /* renamed from: l, reason: collision with root package name */
    private TypedValue f1174l;

    /* renamed from: m, reason: collision with root package name */
    private final Rect f1175m;

    /* renamed from: n, reason: collision with root package name */
    private a f1176n;

    public interface a {
        void a();

        void onDetachedFromWindow();
    }

    public ContentFrameLayout(Context context) {
        this(context, null);
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f1175m = new Rect();
    }

    public void a(Rect rect) {
        fitSystemWindows(rect);
    }

    public void b(int i8, int i9, int i10, int i11) {
        this.f1175m.set(i8, i9, i10, i11);
        if (androidx.core.view.v.E(this)) {
            requestLayout();
        }
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f1173k == null) {
            this.f1173k = new TypedValue();
        }
        return this.f1173k;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f1174l == null) {
            this.f1174l = new TypedValue();
        }
        return this.f1174l;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f1171i == null) {
            this.f1171i = new TypedValue();
        }
        return this.f1171i;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f1172j == null) {
            this.f1172j = new TypedValue();
        }
        return this.f1172j;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f1169g == null) {
            this.f1169g = new TypedValue();
        }
        return this.f1169g;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f1170h == null) {
            this.f1170h = new TypedValue();
        }
        return this.f1170h;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        a aVar = this.f1176n;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a aVar = this.f1176n;
        if (aVar != null) {
            aVar.onDetachedFromWindow();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00db  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r14, int r15) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ContentFrameLayout.onMeasure(int, int):void");
    }

    public void setAttachListener(a aVar) {
        this.f1176n = aVar;
    }
}
