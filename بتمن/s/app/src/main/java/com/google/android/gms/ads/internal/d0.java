package com.google.android.gms.ads.internal;

import android.os.AsyncTask;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzci;
import com.google.android.gms.internal.ads.zzkb;
import com.google.android.gms.internal.ads.zznk;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
final class d0 extends AsyncTask<Void, Void, String> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ zzbp f4968a;

    private d0(zzbp zzbpVar) {
        this.f4968a = zzbpVar;
    }

    /* synthetic */ d0(zzbp zzbpVar, a0 a0Var) {
        this(zzbpVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String doInBackground(Void... voidArr) {
        try {
            zzbp zzbpVar = this.f4968a;
            zzbpVar.f5283n = (zzci) zzbpVar.f5278i.get(((Long) zzkb.g().c(zznk.B3)).longValue(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e8) {
            zzane.e("", e8);
        }
        return this.f4968a.v7();
    }

    @Override // android.os.AsyncTask
    protected final /* synthetic */ void onPostExecute(String str) {
        String str2 = str;
        if (this.f4968a.f5281l == null || str2 == null) {
            return;
        }
        this.f4968a.f5281l.loadUrl(str2);
    }
}
