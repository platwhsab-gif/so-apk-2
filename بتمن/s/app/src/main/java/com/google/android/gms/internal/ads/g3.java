package com.google.android.gms.internal.ads;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;

/* loaded from: classes.dex */
final class g3 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ Context f6638g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ String f6639h;

    /* renamed from: i, reason: collision with root package name */
    private final /* synthetic */ boolean f6640i;

    /* renamed from: j, reason: collision with root package name */
    private final /* synthetic */ boolean f6641j;

    g3(zzalk zzalkVar, Context context, String str, boolean z8, boolean z9) {
        this.f6638g = context;
        this.f6639h = str;
        this.f6640i = z8;
        this.f6641j = z9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f6638g);
        builder.setMessage(this.f6639h);
        builder.setTitle(this.f6640i ? "Error" : "Info");
        if (this.f6641j) {
            builder.setNeutralButton("Dismiss", (DialogInterface.OnClickListener) null);
        } else {
            builder.setPositiveButton("Learn More", new h3(this));
            builder.setNegativeButton("Dismiss", (DialogInterface.OnClickListener) null);
        }
        builder.create().show();
    }
}
