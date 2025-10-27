package com.google.android.gms.common;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import android.widget.ProgressBar;
import androidx.core.app.j;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.internal.LifecycleFragment;
import com.google.android.gms.common.api.internal.zabw;
import com.google.android.gms.common.api.internal.zabx;
import com.google.android.gms.common.internal.HideFirstParty;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.zac;
import com.google.android.gms.common.internal.zag;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.wrappers.InstantApps;
import com.google.android.gms.internal.base.zal;

/* loaded from: classes.dex */
public class GoogleApiAvailability extends GoogleApiAvailabilityLight {

    /* renamed from: c, reason: collision with root package name */
    private String f5486c;

    /* renamed from: e, reason: collision with root package name */
    private static final Object f5484e = new Object();

    /* renamed from: f, reason: collision with root package name */
    private static final GoogleApiAvailability f5485f = new GoogleApiAvailability();

    /* renamed from: d, reason: collision with root package name */
    public static final int f5483d = GoogleApiAvailabilityLight.f5487a;

    public static GoogleApiAvailability p() {
        return f5485f;
    }

    @Override // com.google.android.gms.common.GoogleApiAvailabilityLight
    @ShowFirstParty
    @KeepForSdk
    public Intent d(Context context, int i8, String str) {
        return super.d(context, i8, str);
    }

    @Override // com.google.android.gms.common.GoogleApiAvailabilityLight
    public PendingIntent e(Context context, int i8, int i9) {
        return super.e(context, i8, i9);
    }

    @Override // com.google.android.gms.common.GoogleApiAvailabilityLight
    public final String g(int i8) {
        return super.g(i8);
    }

    @Override // com.google.android.gms.common.GoogleApiAvailabilityLight
    @HideFirstParty
    public int i(Context context) {
        return super.i(context);
    }

    @Override // com.google.android.gms.common.GoogleApiAvailabilityLight
    @ShowFirstParty
    @KeepForSdk
    public int j(Context context, int i8) {
        return super.j(context, i8);
    }

    @Override // com.google.android.gms.common.GoogleApiAvailabilityLight
    public final boolean m(int i8) {
        return super.m(i8);
    }

    public Dialog n(Activity activity, int i8, int i9, DialogInterface.OnCancelListener onCancelListener) {
        return s(activity, i8, zag.b(activity, d(activity, i8, "d"), i9), onCancelListener);
    }

    public PendingIntent o(Context context, ConnectionResult connectionResult) {
        return connectionResult.y() ? connectionResult.u() : e(context, connectionResult.r(), 0);
    }

    public boolean q(Activity activity, int i8, int i9, DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogN = n(activity, i8, i9, onCancelListener);
        if (dialogN == null) {
            return false;
        }
        v(activity, dialogN, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    public void r(Context context, int i8) {
        w(context, i8, null, f(context, i8, 0, "n"));
    }

    final Dialog s(Context context, int i8, zag zagVar, DialogInterface.OnCancelListener onCancelListener) {
        if (i8 == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(android.R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(context.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(context, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(context);
        }
        builder.setMessage(zac.d(context, i8));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        String strC = zac.c(context, i8);
        if (strC != null) {
            builder.setPositiveButton(strC, zagVar);
        }
        String strG = zac.g(context, i8);
        if (strG != null) {
            builder.setTitle(strG);
        }
        Log.w("GoogleApiAvailability", String.format("Creating dialog for Google Play services availability issue. ConnectionResult=%s", Integer.valueOf(i8)), new IllegalArgumentException());
        return builder.create();
    }

    public final Dialog t(Activity activity, DialogInterface.OnCancelListener onCancelListener) {
        ProgressBar progressBar = new ProgressBar(activity, null, android.R.attr.progressBarStyleLarge);
        progressBar.setIndeterminate(true);
        progressBar.setVisibility(0);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setView(progressBar);
        builder.setMessage(zac.d(activity, 18));
        builder.setPositiveButton("", (DialogInterface.OnClickListener) null);
        AlertDialog alertDialogCreate = builder.create();
        v(activity, alertDialogCreate, "GooglePlayServicesUpdatingDialog", onCancelListener);
        return alertDialogCreate;
    }

    public final zabx u(Context context, zabw zabwVar) {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme("package");
        zabx zabxVar = new zabx(zabwVar);
        context.registerReceiver(zabxVar, intentFilter);
        zabxVar.a(context);
        if (l(context, "com.google.android.gms")) {
            return zabxVar;
        }
        zabwVar.a();
        zabxVar.b();
        return null;
    }

    final void v(Activity activity, Dialog dialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof androidx.fragment.app.d) {
                SupportErrorDialogFragment.i2(dialog, onCancelListener).h2(((androidx.fragment.app.d) activity).o(), str);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        ErrorDialogFragment.a(dialog, onCancelListener).show(activity.getFragmentManager(), str);
    }

    @TargetApi(20)
    final void w(Context context, int i8, String str, PendingIntent pendingIntent) {
        int i9;
        String str2;
        Log.w("GoogleApiAvailability", String.format("GMS core API Availability. ConnectionResult=%s, tag=%s", Integer.valueOf(i8), null), new IllegalArgumentException());
        if (i8 == 18) {
            x(context);
            return;
        }
        if (pendingIntent == null) {
            if (i8 == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strF = zac.f(context, i8);
        String strE = zac.e(context, i8);
        Resources resources = context.getResources();
        NotificationManager notificationManager = (NotificationManager) Preconditions.k(context.getSystemService("notification"));
        j.e eVarC = new j.e(context).v(true).k(true).q(strF).C(new j.c().m(strE));
        if (DeviceProperties.c(context)) {
            Preconditions.m(PlatformVersion.h());
            eVarC.A(context.getApplicationInfo().icon).x(2);
            if (DeviceProperties.d(context)) {
                eVarC.a(com.google.android.gms.base.R.drawable.common_full_open_on_phone, resources.getString(com.google.android.gms.base.R.string.common_open_on_phone), pendingIntent);
            } else {
                eVarC.o(pendingIntent);
            }
        } else {
            eVarC.A(android.R.drawable.stat_sys_warning).E(resources.getString(com.google.android.gms.base.R.string.common_google_play_services_notification_ticker)).G(System.currentTimeMillis()).o(pendingIntent).p(strE);
        }
        if (PlatformVersion.l()) {
            Preconditions.m(PlatformVersion.l());
            synchronized (f5484e) {
                str2 = this.f5486c;
            }
            if (str2 == null) {
                str2 = "com.google.android.gms.availability";
                NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
                String strB = zac.b(context);
                if (notificationChannel == null) {
                    notificationChannel = new NotificationChannel("com.google.android.gms.availability", strB, 4);
                } else if (!strB.contentEquals(notificationChannel.getName())) {
                    notificationChannel.setName(strB);
                }
                notificationManager.createNotificationChannel(notificationChannel);
            }
            eVarC.l(str2);
        }
        Notification notificationC = eVarC.c();
        if (i8 == 1 || i8 == 2 || i8 == 3) {
            GooglePlayServicesUtilLight.f5493b.set(false);
            i9 = 10436;
        } else {
            i9 = 39789;
        }
        notificationManager.notify(i9, notificationC);
    }

    final void x(Context context) {
        new a(this, context).sendEmptyMessageDelayed(1, 120000L);
    }

    public final boolean y(Activity activity, LifecycleFragment lifecycleFragment, int i8, int i9, DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogS = s(activity, i8, zag.c(lifecycleFragment, d(activity, i8, "d"), 2), onCancelListener);
        if (dialogS == null) {
            return false;
        }
        v(activity, dialogS, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    public final boolean z(Context context, ConnectionResult connectionResult, int i8) {
        PendingIntent pendingIntentO;
        if (InstantApps.a(context) || (pendingIntentO = o(context, connectionResult)) == null) {
            return false;
        }
        w(context, connectionResult.r(), null, zal.a(context, 0, GoogleApiActivity.a(context, pendingIntentO, i8, true), zal.f10092a | 134217728));
        return true;
    }
}
