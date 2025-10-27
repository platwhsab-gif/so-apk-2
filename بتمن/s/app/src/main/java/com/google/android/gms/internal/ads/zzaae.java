package com.google.android.gms.internal.ads;

import android.app.AlertDialog;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.google.android.gms.ads.impl.R;
import com.google.android.gms.ads.internal.zzbv;
import java.util.Map;

@zzadh
/* loaded from: classes.dex */
public final class zzaae extends zzaal {

    /* renamed from: c, reason: collision with root package name */
    private final Map<String, String> f7439c;

    /* renamed from: d, reason: collision with root package name */
    private final Context f7440d;

    public zzaae(zzaqw zzaqwVar, Map<String, String> map) {
        super(zzaqwVar, "storePicture");
        this.f7439c = map;
        this.f7440d = zzaqwVar.C();
    }

    public final void g() {
        if (this.f7440d == null) {
            c("Activity context is not available");
            return;
        }
        zzbv.f();
        if (!zzakk.D(this.f7440d).d()) {
            c("Feature is not supported by the device.");
            return;
        }
        String str = this.f7439c.get("iurl");
        if (TextUtils.isEmpty(str)) {
            c("Image url cannot be empty.");
            return;
        }
        if (!URLUtil.isValidUrl(str)) {
            String strValueOf = String.valueOf(str);
            c(strValueOf.length() != 0 ? "Invalid image url: ".concat(strValueOf) : new String("Invalid image url: "));
            return;
        }
        String lastPathSegment = Uri.parse(str).getLastPathSegment();
        zzbv.f();
        if (!zzakk.R(lastPathSegment)) {
            String strValueOf2 = String.valueOf(lastPathSegment);
            c(strValueOf2.length() != 0 ? "Image type not recognized: ".concat(strValueOf2) : new String("Image type not recognized: "));
            return;
        }
        Resources resourcesC = zzbv.j().c();
        zzbv.f();
        AlertDialog.Builder builderC = zzakk.C(this.f7440d);
        builderC.setTitle(resourcesC != null ? resourcesC.getString(R.string.f4952s1) : "Save image");
        builderC.setMessage(resourcesC != null ? resourcesC.getString(R.string.f4953s2) : "Allow Ad to store image in Picture gallery?");
        builderC.setPositiveButton(resourcesC != null ? resourcesC.getString(R.string.f4954s3) : "Accept", new c(this, str, lastPathSegment));
        builderC.setNegativeButton(resourcesC != null ? resourcesC.getString(R.string.f4955s4) : "Decline", new d(this));
        builderC.create().show();
    }
}
