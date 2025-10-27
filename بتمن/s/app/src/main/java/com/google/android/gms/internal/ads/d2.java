package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.content.Context;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.util.PlatformVersion;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@TargetApi(21)
@zzadh
/* loaded from: classes.dex */
final class d2 {

    /* renamed from: d, reason: collision with root package name */
    private static final Map<String, String> f6540d;

    /* renamed from: a, reason: collision with root package name */
    private final Context f6541a;

    /* renamed from: b, reason: collision with root package name */
    private final List<String> f6542b;

    /* renamed from: c, reason: collision with root package name */
    private final zzaii f6543c;

    static {
        HashMap map = new HashMap();
        if (PlatformVersion.i()) {
            map.put("android.webkit.resource.AUDIO_CAPTURE", "android.permission.RECORD_AUDIO");
            map.put("android.webkit.resource.VIDEO_CAPTURE", "android.permission.CAMERA");
        }
        f6540d = map;
    }

    d2(Context context, List<String> list, zzaii zzaiiVar) {
        this.f6541a = context;
        this.f6542b = list;
        this.f6543c = zzaiiVar;
    }

    final List<String> a(String[] strArr) {
        boolean z8;
        boolean z9;
        String next;
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            Iterator<String> it = this.f6542b.iterator();
            do {
                z8 = true;
                if (!it.hasNext()) {
                    z9 = false;
                    break;
                }
                next = it.next();
                if (next.equals(str)) {
                    break;
                }
            } while (!(next.length() != 0 ? "android.webkit.resource.".concat(next) : new String("android.webkit.resource.")).equals(str));
            z9 = true;
            if (z9) {
                Map<String, String> map = f6540d;
                if (map.containsKey(str)) {
                    zzbv.f();
                    if (!zzakk.d0(this.f6541a, map.get(str))) {
                        z8 = false;
                    }
                }
                if (z8) {
                    arrayList.add(str);
                } else {
                    this.f6543c.l(str);
                }
            } else {
                this.f6543c.k(str);
            }
        }
        return arrayList;
    }
}
