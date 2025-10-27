package me.appeditor.libs.webview;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import i5.r;
import java.util.HashMap;
import l5.e;

/* loaded from: classes.dex */
public class c extends e {

    /* renamed from: b, reason: collision with root package name */
    private final View f14770b;

    /* renamed from: c, reason: collision with root package name */
    private final i5.c f14771c;

    /* renamed from: d, reason: collision with root package name */
    private b f14772d;

    /* renamed from: e, reason: collision with root package name */
    private final h7.a f14773e;

    public c(i5.c cVar, View view, h7.a aVar) {
        super(r.f12325a);
        this.f14770b = view;
        this.f14771c = cVar;
        this.f14773e = aVar;
    }

    @Override // l5.e
    public l5.d a(Context context, int i8, Object obj) {
        b bVar = new b(this.f14771c, context, i8, (HashMap) obj, this.f14770b, this.f14773e);
        this.f14772d = bVar;
        return bVar;
    }

    public void c() {
        b bVar = this.f14772d;
        if (bVar != null) {
            bVar.i();
        }
    }

    public void d(int i8, int i9, Intent intent) {
        b bVar = this.f14772d;
        if (bVar != null) {
            bVar.j(i8, i9, intent);
        }
    }
}
