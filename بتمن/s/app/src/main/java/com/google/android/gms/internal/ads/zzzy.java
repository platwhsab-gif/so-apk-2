package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.provider.CalendarContract;
import android.text.TextUtils;
import com.google.android.gms.ads.impl.R;
import com.google.android.gms.ads.internal.zzbv;
import java.util.Map;

@zzadh
/* loaded from: classes.dex */
public final class zzzy extends zzaal {

    /* renamed from: c, reason: collision with root package name */
    private final Map<String, String> f10042c;

    /* renamed from: d, reason: collision with root package name */
    private final Context f10043d;

    /* renamed from: e, reason: collision with root package name */
    private String f10044e;

    /* renamed from: f, reason: collision with root package name */
    private long f10045f;

    /* renamed from: g, reason: collision with root package name */
    private long f10046g;

    /* renamed from: h, reason: collision with root package name */
    private String f10047h;

    /* renamed from: i, reason: collision with root package name */
    private String f10048i;

    public zzzy(zzaqw zzaqwVar, Map<String, String> map) {
        super(zzaqwVar, "createCalendarEvent");
        this.f10042c = map;
        this.f10043d = zzaqwVar.C();
        this.f10044e = j("description");
        this.f10047h = j("summary");
        this.f10045f = k("start_ticks");
        this.f10046g = k("end_ticks");
        this.f10048i = j("location");
    }

    private final String j(String str) {
        return TextUtils.isEmpty(this.f10042c.get(str)) ? "" : this.f10042c.get(str);
    }

    private final long k(String str) {
        String str2 = this.f10042c.get(str);
        if (str2 == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str2);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    @TargetApi(14)
    final Intent g() {
        Intent data = new Intent("android.intent.action.EDIT").setData(CalendarContract.Events.CONTENT_URI);
        data.putExtra("title", this.f10044e);
        data.putExtra("eventLocation", this.f10048i);
        data.putExtra("description", this.f10047h);
        long j8 = this.f10045f;
        if (j8 > -1) {
            data.putExtra("beginTime", j8);
        }
        long j9 = this.f10046g;
        if (j9 > -1) {
            data.putExtra("endTime", j9);
        }
        data.setFlags(268435456);
        return data;
    }

    public final void h() {
        if (this.f10043d == null) {
            c("Activity context is not available.");
            return;
        }
        zzbv.f();
        if (!zzakk.D(this.f10043d).e()) {
            c("This feature is not available on the device.");
            return;
        }
        zzbv.f();
        AlertDialog.Builder builderC = zzakk.C(this.f10043d);
        Resources resourcesC = zzbv.j().c();
        builderC.setTitle(resourcesC != null ? resourcesC.getString(R.string.f4956s5) : "Create calendar event");
        builderC.setMessage(resourcesC != null ? resourcesC.getString(R.string.f4957s6) : "Allow Ad to create a calendar event?");
        builderC.setPositiveButton(resourcesC != null ? resourcesC.getString(R.string.f4954s3) : "Accept", new nl(this));
        builderC.setNegativeButton(resourcesC != null ? resourcesC.getString(R.string.f4955s4) : "Decline", new a(this));
        builderC.create().show();
    }
}
