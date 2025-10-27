package l3;

import android.content.Context;

/* loaded from: classes.dex */
public final class b extends g {
    @Override // l3.g, com.pushpole.sdk.a.a
    public final com.pushpole.sdk.a.c a() {
        return com.pushpole.sdk.a.c.CAFE_BAZAAR_RATE;
    }

    @Override // l3.g, com.pushpole.sdk.a.a
    public final void b(Context context) {
        com.pushpole.sdk.internal.log.f.m("Starting " + context.getPackageName() + " page in market...", new Object[0]);
        StringBuilder sb = new StringBuilder("bazaar://details?id=");
        sb.append(context.getPackageName());
        this.f14273a = sb.toString();
        super.b(context);
    }
}
