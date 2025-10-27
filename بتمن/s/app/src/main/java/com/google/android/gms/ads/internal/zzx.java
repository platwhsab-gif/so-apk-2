package com.google.android.gms.ads.internal;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzael;
import com.google.android.gms.internal.ads.zzait;
import com.google.android.gms.internal.ads.zzakk;
import java.util.List;

@zzadh
/* loaded from: classes.dex */
public final class zzx {

    /* renamed from: a, reason: collision with root package name */
    private final Context f5344a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f5345b;

    /* renamed from: c, reason: collision with root package name */
    private zzait f5346c;

    /* renamed from: d, reason: collision with root package name */
    private zzael f5347d;

    public zzx(Context context, zzait zzaitVar, zzael zzaelVar) {
        this.f5344a = context;
        this.f5346c = zzaitVar;
        this.f5347d = zzaelVar;
        if (zzaelVar == null) {
            this.f5347d = new zzael();
        }
    }

    private final boolean b() {
        zzait zzaitVar = this.f5346c;
        return (zzaitVar != null && zzaitVar.h().f7911l) || this.f5347d.f7657g;
    }

    public final void a() {
        this.f5345b = true;
    }

    public final boolean c() {
        return !b() || this.f5345b;
    }

    public final void d(String str) {
        List<String> list;
        if (b()) {
            if (str == null) {
                str = "";
            }
            zzait zzaitVar = this.f5346c;
            if (zzaitVar != null) {
                zzaitVar.a(str, null, 3);
                return;
            }
            zzael zzaelVar = this.f5347d;
            if (!zzaelVar.f7657g || (list = zzaelVar.f7658h) == null) {
                return;
            }
            for (String str2 : list) {
                if (!TextUtils.isEmpty(str2)) {
                    String strReplace = str2.replace("{NAVIGATION_URL}", Uri.encode(str));
                    zzbv.f();
                    zzakk.U(this.f5344a, "", strReplace);
                }
            }
        }
    }
}
