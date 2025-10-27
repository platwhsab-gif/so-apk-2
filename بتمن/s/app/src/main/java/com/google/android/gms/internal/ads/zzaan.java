package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import android.webkit.WebView;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

@zzadh
/* loaded from: classes.dex */
public final class zzaan {

    /* renamed from: b, reason: collision with root package name */
    private static final Object f7466b = new Object();

    /* renamed from: c, reason: collision with root package name */
    @VisibleForTesting
    private static boolean f7467c = false;

    /* renamed from: d, reason: collision with root package name */
    @VisibleForTesting
    private static boolean f7468d = false;

    /* renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    private zzatn f7469a;

    @VisibleForTesting
    private final void e(Context context) {
        synchronized (f7466b) {
            if (((Boolean) zzkb.g().c(zznk.f9561t4)).booleanValue() && !f7468d) {
                try {
                    f7468d = true;
                    this.f7469a = zzato.m7(DynamiteModule.e(context, DynamiteModule.f6301b, ModuleDescriptor.MODULE_ID).d("com.google.android.gms.ads.omid.DynamiteOmid"));
                } catch (DynamiteModule.LoadingException e8) {
                    zzane.g("#007 Could not call remote method.", e8);
                }
            }
        }
    }

    public final String a(Context context) {
        if (!((Boolean) zzkb.g().c(zznk.f9561t4)).booleanValue()) {
            return null;
        }
        try {
            e(context);
            String strValueOf = String.valueOf(this.f7469a.T0());
            return strValueOf.length() != 0 ? "a.".concat(strValueOf) : new String("a.");
        } catch (RemoteException | NullPointerException e8) {
            zzane.g("#007 Could not call remote method.", e8);
            return null;
        }
    }

    public final IObjectWrapper b(String str, WebView webView, String str2, String str3, String str4) {
        synchronized (f7466b) {
            if (((Boolean) zzkb.g().c(zznk.f9561t4)).booleanValue() && f7467c) {
                try {
                    return this.f7469a.L3(str, ObjectWrapper.Z(webView), str2, str3, str4);
                } catch (RemoteException | NullPointerException e8) {
                    zzane.g("#007 Could not call remote method.", e8);
                    return null;
                }
            }
            return null;
        }
    }

    public final void c(IObjectWrapper iObjectWrapper, View view) {
        synchronized (f7466b) {
            if (((Boolean) zzkb.g().c(zznk.f9561t4)).booleanValue() && f7467c) {
                try {
                    this.f7469a.n4(iObjectWrapper, ObjectWrapper.Z(view));
                } catch (RemoteException | NullPointerException e8) {
                    zzane.g("#007 Could not call remote method.", e8);
                }
            }
        }
    }

    public final boolean d(Context context) {
        synchronized (f7466b) {
            if (!((Boolean) zzkb.g().c(zznk.f9561t4)).booleanValue()) {
                return false;
            }
            if (f7467c) {
                return true;
            }
            try {
                e(context);
                boolean zC3 = this.f7469a.c3(ObjectWrapper.Z(context));
                f7467c = zC3;
                return zC3;
            } catch (RemoteException e8) {
                e = e8;
                zzane.g("#007 Could not call remote method.", e);
                return false;
            } catch (NullPointerException e9) {
                e = e9;
                zzane.g("#007 Could not call remote method.", e);
                return false;
            }
        }
    }

    public final void f(IObjectWrapper iObjectWrapper) {
        synchronized (f7466b) {
            if (((Boolean) zzkb.g().c(zznk.f9561t4)).booleanValue() && f7467c) {
                try {
                    this.f7469a.l6(iObjectWrapper);
                } catch (RemoteException | NullPointerException e8) {
                    zzane.g("#007 Could not call remote method.", e8);
                }
            }
        }
    }

    public final void g(IObjectWrapper iObjectWrapper) {
        synchronized (f7466b) {
            if (((Boolean) zzkb.g().c(zznk.f9561t4)).booleanValue() && f7467c) {
                try {
                    this.f7469a.O2(iObjectWrapper);
                } catch (RemoteException | NullPointerException e8) {
                    zzane.g("#007 Could not call remote method.", e8);
                }
            }
        }
    }
}
