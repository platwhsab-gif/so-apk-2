package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

@zzadh
/* loaded from: classes.dex */
public final class zzajm implements zzakh {

    /* renamed from: b, reason: collision with root package name */
    private zzes f7986b;

    /* renamed from: f, reason: collision with root package name */
    private Context f7990f;

    /* renamed from: g, reason: collision with root package name */
    private zzang f7991g;

    /* renamed from: l, reason: collision with root package name */
    private String f7996l;

    /* renamed from: p, reason: collision with root package name */
    private zzanz<ArrayList<String>> f8000p;

    /* renamed from: a, reason: collision with root package name */
    private final Object f7985a = new Object();

    /* renamed from: c, reason: collision with root package name */
    private final zzajt f7987c = new zzajt();

    /* renamed from: d, reason: collision with root package name */
    private final zzakd f7988d = new zzakd();

    /* renamed from: e, reason: collision with root package name */
    private boolean f7989e = false;

    /* renamed from: h, reason: collision with root package name */
    private zznn f7992h = null;

    /* renamed from: i, reason: collision with root package name */
    private zzgk f7993i = null;

    /* renamed from: j, reason: collision with root package name */
    private zzgf f7994j = null;

    /* renamed from: k, reason: collision with root package name */
    private Boolean f7995k = null;

    /* renamed from: m, reason: collision with root package name */
    private final AtomicInteger f7997m = new AtomicInteger(0);

    /* renamed from: n, reason: collision with root package name */
    private final k2 f7998n = new k2(null);

    /* renamed from: o, reason: collision with root package name */
    private final Object f7999o = new Object();

    private final zzgk e(Context context, boolean z8, boolean z9) {
        if (!((Boolean) zzkb.g().c(zznk.f9503k0)).booleanValue() || !PlatformVersion.b()) {
            return null;
        }
        if (!((Boolean) zzkb.g().c(zznk.f9551s0)).booleanValue()) {
            if (!((Boolean) zzkb.g().c(zznk.f9539q0)).booleanValue()) {
                return null;
            }
        }
        if (z8 && z9) {
            return null;
        }
        synchronized (this.f7985a) {
            if (Looper.getMainLooper() != null && context != null) {
                if (this.f7994j == null) {
                    this.f7994j = new zzgf();
                }
                if (this.f7993i == null) {
                    this.f7993i = new zzgk(this.f7994j, zzadb.e(context, this.f7991g));
                }
                this.f7993i.d();
                zzane.h("start fetching content...");
                return this.f7993i;
            }
            return null;
        }
    }

    @TargetApi(16)
    private static ArrayList<String> j(Context context) {
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            PackageInfo packageInfoE = Wrappers.a(context).e(context.getApplicationInfo().packageName, 4096);
            if (packageInfoE.requestedPermissions != null && packageInfoE.requestedPermissionsFlags != null) {
                int i8 = 0;
                while (true) {
                    String[] strArr = packageInfoE.requestedPermissions;
                    if (i8 >= strArr.length) {
                        break;
                    }
                    if ((packageInfoE.requestedPermissionsFlags[i8] & 2) != 0) {
                        arrayList.add(strArr[i8]);
                    }
                    i8++;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return arrayList;
    }

    public final zzanz<ArrayList<String>> A() {
        if (this.f7990f != null && PlatformVersion.d()) {
            if (!((Boolean) zzkb.g().c(zznk.f9565u2)).booleanValue()) {
                synchronized (this.f7999o) {
                    zzanz<ArrayList<String>> zzanzVar = this.f8000p;
                    if (zzanzVar != null) {
                        return zzanzVar;
                    }
                    zzanz<ArrayList<String>> zzanzVarA = zzaki.a(new Callable(this) { // from class: com.google.android.gms.internal.ads.i2

                        /* renamed from: a, reason: collision with root package name */
                        private final zzajm f6719a;

                        {
                            this.f6719a = this;
                        }

                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return this.f6719a.B();
                        }
                    });
                    this.f8000p = zzanzVarA;
                    return zzanzVarA;
                }
            }
        }
        return zzano.m(new ArrayList());
    }

    final /* synthetic */ ArrayList B() throws Exception {
        return j(this.f7990f);
    }

    @Override // com.google.android.gms.internal.ads.zzakh
    public final void a(Bundle bundle) {
        if (bundle.containsKey("content_url_opted_out") && bundle.containsKey("content_vertical_opted_out")) {
            e(this.f7990f, bundle.getBoolean("content_url_opted_out"), bundle.getBoolean("content_vertical_opted_out"));
        }
    }

    public final Context b() {
        return this.f7990f;
    }

    public final Resources c() {
        if (this.f7991g.f8155j) {
            return this.f7990f.getResources();
        }
        try {
            DynamiteModule dynamiteModuleE = DynamiteModule.e(this.f7990f, DynamiteModule.f6301b, ModuleDescriptor.MODULE_ID);
            if (dynamiteModuleE != null) {
                return dynamiteModuleE.b().getResources();
            }
            return null;
        } catch (DynamiteModule.LoadingException e8) {
            zzane.e("Cannot load resource from dynamite apk or local jar", e8);
            return null;
        }
    }

    public final void f(Boolean bool) {
        synchronized (this.f7985a) {
            this.f7995k = bool;
        }
    }

    public final void g(Throwable th, String str) {
        zzadb.e(this.f7990f, this.f7991g).a(th, str);
    }

    public final void h(boolean z8) {
        this.f7998n.a(z8);
    }

    public final zzgk i(Context context) {
        return e(context, this.f7988d.e0(), this.f7988d.g0());
    }

    public final void l(Throwable th, String str) {
        zzadb.e(this.f7990f, this.f7991g).b(th, str, ((Float) zzkb.g().c(zznk.f9508l)).floatValue());
    }

    @TargetApi(23)
    public final void o(Context context, zzang zzangVar) {
        zznn zznnVar;
        synchronized (this.f7985a) {
            if (!this.f7989e) {
                this.f7990f = context.getApplicationContext();
                this.f7991g = zzangVar;
                zzbv.i().d(zzbv.k());
                this.f7988d.a(this.f7990f);
                this.f7988d.j(this);
                zzadb.e(this.f7990f, this.f7991g);
                this.f7996l = zzbv.f().e0(context, zzangVar.f8152g);
                this.f7986b = new zzes(context.getApplicationContext(), this.f7991g);
                zzbv.o();
                if (((Boolean) zzkb.g().c(zznk.f9485h0)).booleanValue()) {
                    zznnVar = new zznn();
                } else {
                    zzakb.l("CsiReporterFactory: CSI is not enabled. No CSI reporter created.");
                    zznnVar = null;
                }
                this.f7992h = zznnVar;
                zzanm.a((zzanz) new j2(this).d(), "AppState.registerCsiReporter");
                this.f7989e = true;
                A();
            }
        }
    }

    public final zzajt p() {
        return this.f7987c;
    }

    public final zznn q() {
        zznn zznnVar;
        synchronized (this.f7985a) {
            zznnVar = this.f7992h;
        }
        return zznnVar;
    }

    public final Boolean r() {
        Boolean bool;
        synchronized (this.f7985a) {
            bool = this.f7995k;
        }
        return bool;
    }

    public final boolean s() {
        return this.f7998n.c();
    }

    public final boolean t() {
        return this.f7998n.d();
    }

    public final void u() {
        this.f7998n.e();
    }

    public final zzes v() {
        return this.f7986b;
    }

    public final void w() {
        this.f7997m.incrementAndGet();
    }

    public final void x() {
        this.f7997m.decrementAndGet();
    }

    public final int y() {
        return this.f7997m.get();
    }

    public final zzakd z() {
        zzakd zzakdVar;
        synchronized (this.f7985a) {
            zzakdVar = this.f7988d;
        }
        return zzakdVar;
    }
}
