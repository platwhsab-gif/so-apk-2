package x;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* renamed from: g, reason: collision with root package name */
    private final int f18366g;

    /* renamed from: h, reason: collision with root package name */
    private final b f18367h;

    /* renamed from: i, reason: collision with root package name */
    private final int f18368i;

    public a(int i8, b bVar, int i9) {
        this.f18366g = i8;
        this.f18367h = bVar;
        this.f18368i = i9;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f18366g);
        this.f18367h.F(this.f18368i, bundle);
    }
}
