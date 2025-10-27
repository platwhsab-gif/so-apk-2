package com.google.android.gms.internal.ads;

import android.app.DownloadManager;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Environment;
import com.google.android.gms.ads.internal.zzbv;

/* loaded from: classes.dex */
final class c implements DialogInterface.OnClickListener {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ String f6503g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ String f6504h;

    /* renamed from: i, reason: collision with root package name */
    private final /* synthetic */ zzaae f6505i;

    c(zzaae zzaaeVar, String str, String str2) {
        this.f6505i = zzaaeVar;
        this.f6503g = str;
        this.f6504h = str2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i8) {
        DownloadManager downloadManager = (DownloadManager) this.f6505i.f7440d.getSystemService("download");
        try {
            String str = this.f6503g;
            String str2 = this.f6504h;
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_PICTURES, str2);
            zzbv.h().i(request);
            downloadManager.enqueue(request);
        } catch (IllegalStateException unused) {
            this.f6505i.c("Could not store picture.");
        }
    }
}
