package me.appeditor.libs.tapsell;

import android.content.Context;
import android.view.View;
import i5.c;
import i5.r;
import java.util.HashMap;
import l5.d;
import l5.e;

/* loaded from: classes.dex */
public class b extends e {

    /* renamed from: b, reason: collision with root package name */
    private final View f14727b;

    /* renamed from: c, reason: collision with root package name */
    private final c f14728c;

    /* renamed from: d, reason: collision with root package name */
    private TapsellView f14729d;

    /* renamed from: e, reason: collision with root package name */
    private final h7.a f14730e;

    public b(c cVar, View view, h7.a aVar) {
        super(r.f12325a);
        this.f14727b = view;
        this.f14728c = cVar;
        this.f14730e = aVar;
    }

    @Override // l5.e
    public d a(Context context, int i8, Object obj) {
        TapsellView tapsellView = new TapsellView(this.f14728c, context, i8, (HashMap) obj, this.f14727b, this.f14730e);
        this.f14729d = tapsellView;
        return tapsellView;
    }

    public void c() {
        TapsellView tapsellView = this.f14729d;
        if (tapsellView != null) {
            tapsellView.c();
        }
    }
}
