package com.google.android.gms.ads.internal.gmsg;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.google.android.gms.ads.internal.overlay.zzn;
import com.google.android.gms.ads.internal.overlay.zzt;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.ads.internal.zzx;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.ads.zzaab;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzajb;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzang;
import com.google.android.gms.internal.ads.zzaqw;
import com.google.android.gms.internal.ads.zzarr;
import com.google.android.gms.internal.ads.zzars;
import com.google.android.gms.internal.ads.zzarw;
import com.google.android.gms.internal.ads.zzarz;
import com.google.android.gms.internal.ads.zzasb;
import com.google.android.gms.internal.ads.zzci;
import com.google.android.gms.internal.ads.zzcj;
import com.google.android.gms.internal.ads.zzjd;
import java.net.URISyntaxException;
import java.util.Map;

@zzadh
/* loaded from: classes.dex */
public final class zzad<T extends zzarr & zzars & zzarw & zzarz & zzasb> implements zzv<T> {

    /* renamed from: a, reason: collision with root package name */
    private final Context f5011a;

    /* renamed from: b, reason: collision with root package name */
    private final zzci f5012b;

    /* renamed from: c, reason: collision with root package name */
    private final zzang f5013c;

    /* renamed from: d, reason: collision with root package name */
    private final zzt f5014d;

    /* renamed from: e, reason: collision with root package name */
    private final zzjd f5015e;

    /* renamed from: f, reason: collision with root package name */
    private final zzn f5016f;

    /* renamed from: g, reason: collision with root package name */
    private final zzb f5017g;

    /* renamed from: h, reason: collision with root package name */
    private final zzd f5018h;

    /* renamed from: i, reason: collision with root package name */
    private final zzx f5019i;

    /* renamed from: j, reason: collision with root package name */
    private final zzaab f5020j;

    /* renamed from: k, reason: collision with root package name */
    private final zzaqw f5021k = null;

    public zzad(Context context, zzang zzangVar, zzci zzciVar, zzt zztVar, zzjd zzjdVar, zzb zzbVar, zzd zzdVar, zzn zznVar, zzx zzxVar, zzaab zzaabVar) {
        this.f5011a = context;
        this.f5013c = zzangVar;
        this.f5012b = zzciVar;
        this.f5014d = zztVar;
        this.f5015e = zzjdVar;
        this.f5017g = zzbVar;
        this.f5018h = zzdVar;
        this.f5019i = zzxVar;
        this.f5020j = zzaabVar;
        this.f5016f = zznVar;
    }

    @VisibleForTesting
    static String a(Context context, zzci zzciVar, String str, View view, Activity activity) {
        if (zzciVar == null) {
            return str;
        }
        try {
            Uri uriB = Uri.parse(str);
            if (zzciVar.h(uriB)) {
                uriB = zzciVar.b(uriB, context, view, activity);
            }
            return uriB.toString();
        } catch (zzcj unused) {
            return str;
        } catch (Exception e8) {
            zzbv.j().g(e8, "OpenGmsgHandler.maybeAddClickSignalsToUrl");
            return str;
        }
    }

    private static boolean b(Map<String, String> map) {
        return "1".equals(map.get("custom_close"));
    }

    private static int c(Map<String, String> map) {
        String str = map.get("o");
        if (str == null) {
            return -1;
        }
        if ("p".equalsIgnoreCase(str)) {
            return zzbv.h().r();
        }
        if ("l".equalsIgnoreCase(str)) {
            return zzbv.h().q();
        }
        if ("c".equalsIgnoreCase(str)) {
            return zzbv.h().s();
        }
        return -1;
    }

    private final void d(boolean z8) {
        zzaab zzaabVar = this.f5020j;
        if (zzaabVar != null) {
            zzaabVar.k(z8);
        }
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final /* synthetic */ void zza(Object obj, Map map) {
        zzarr zzarrVar = (zzarr) obj;
        String strC = zzajb.c((String) map.get("u"), zzarrVar.getContext());
        String str = (String) map.get("a");
        if (str == null) {
            zzane.i("Action missing from an open GMSG.");
            return;
        }
        zzx zzxVar = this.f5019i;
        if (zzxVar != null && !zzxVar.c()) {
            this.f5019i.d(strC);
            return;
        }
        if ("expand".equalsIgnoreCase(str)) {
            if (((zzars) zzarrVar).g0()) {
                zzane.i("Cannot expand WebView that is already expanded.");
                return;
            } else {
                d(false);
                ((zzarw) zzarrVar).g(b(map), c(map));
                return;
            }
        }
        if ("webapp".equalsIgnoreCase(str)) {
            d(false);
            zzarw zzarwVar = (zzarw) zzarrVar;
            boolean zB = b(map);
            if (strC != null) {
                zzarwVar.h(zB, c(map), strC);
                return;
            } else {
                zzarwVar.i(zB, c(map), (String) map.get("html"), (String) map.get("baseurl"));
                return;
            }
        }
        if ("app".equalsIgnoreCase(str) && "true".equalsIgnoreCase((String) map.get("system_browser"))) {
            d(true);
            zzarrVar.getContext();
            if (TextUtils.isEmpty(strC)) {
                zzane.i("Destination url cannot be empty.");
                return;
            }
            try {
                ((zzarw) zzarrVar).f(new com.google.android.gms.ads.internal.overlay.zzc(new zzae(zzarrVar.getContext(), ((zzarz) zzarrVar).k0(), ((zzasb) zzarrVar).getView()).e(map)));
                return;
            } catch (ActivityNotFoundException e8) {
                zzane.i(e8.getMessage());
                return;
            }
        }
        d(true);
        String str2 = (String) map.get("intent_url");
        Intent uri = null;
        if (!TextUtils.isEmpty(str2)) {
            try {
                uri = Intent.parseUri(str2, 0);
            } catch (URISyntaxException e9) {
                String strValueOf = String.valueOf(str2);
                zzane.d(strValueOf.length() != 0 ? "Error parsing the url: ".concat(strValueOf) : new String("Error parsing the url: "), e9);
            }
        }
        if (uri != null && uri.getData() != null) {
            Uri data = uri.getData();
            String string = data.toString();
            if (!TextUtils.isEmpty(string)) {
                try {
                    string = a(zzarrVar.getContext(), ((zzarz) zzarrVar).k0(), string, ((zzasb) zzarrVar).getView(), zzarrVar.C());
                } catch (Exception e10) {
                    zzane.d("Error occurred while adding signals.", e10);
                    zzbv.j().g(e10, "OpenGmsgHandler.onGmsg");
                }
                try {
                    data = Uri.parse(string);
                } catch (Exception e11) {
                    String strValueOf2 = String.valueOf(string);
                    zzane.d(strValueOf2.length() != 0 ? "Error parsing the uri: ".concat(strValueOf2) : new String("Error parsing the uri: "), e11);
                    zzbv.j().g(e11, "OpenGmsgHandler.onGmsg");
                }
            }
            uri.setData(data);
        }
        if (uri != null) {
            ((zzarw) zzarrVar).f(new com.google.android.gms.ads.internal.overlay.zzc(uri));
            return;
        }
        if (!TextUtils.isEmpty(strC)) {
            strC = a(zzarrVar.getContext(), ((zzarz) zzarrVar).k0(), strC, ((zzasb) zzarrVar).getView(), zzarrVar.C());
        }
        ((zzarw) zzarrVar).f(new com.google.android.gms.ads.internal.overlay.zzc((String) map.get("i"), strC, (String) map.get("m"), (String) map.get("p"), (String) map.get("c"), (String) map.get("f"), (String) map.get("e")));
    }
}
