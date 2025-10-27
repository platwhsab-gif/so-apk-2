package com.google.android.gms.iid;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.File;
import java.io.IOException;
import java.util.Map;

/* loaded from: classes.dex */
public final class zzak {

    /* renamed from: a, reason: collision with root package name */
    private SharedPreferences f6424a;

    /* renamed from: b, reason: collision with root package name */
    private Context f6425b;

    /* renamed from: c, reason: collision with root package name */
    private final j f6426c;

    /* renamed from: d, reason: collision with root package name */
    private final Map<String, Object> f6427d;

    public zzak(Context context) {
        this(context, new j());
    }

    @VisibleForTesting
    private zzak(Context context, j jVar) {
        this.f6427d = new m.a();
        this.f6425b = context;
        this.f6424a = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.f6426c = jVar;
        File file = new File(androidx.core.content.a.i(this.f6425b), "com.google.android.gms.appid-no-backup");
        if (file.exists()) {
            return;
        }
        try {
            if (!file.createNewFile() || a()) {
                return;
            }
            Log.i("InstanceID/Store", "App restored, clearing state");
            InstanceIDListenerService.d(this.f6425b, this);
        } catch (IOException e8) {
            if (Log.isLoggable("InstanceID/Store", 3)) {
                String strValueOf = String.valueOf(e8.getMessage());
                Log.d("InstanceID/Store", strValueOf.length() != 0 ? "Error creating file in no backup dir: ".concat(strValueOf) : new String("Error creating file in no backup dir: "));
            }
        }
    }

    public final boolean a() {
        return this.f6424a.getAll().isEmpty();
    }

    public final synchronized void b(String str) {
        SharedPreferences.Editor editorEdit = this.f6424a.edit();
        for (String str2 : this.f6424a.getAll().keySet()) {
            if (str2.startsWith(str)) {
                editorEdit.remove(str2);
            }
        }
        editorEdit.commit();
    }

    final void c(String str) {
        synchronized (this) {
            this.f6427d.remove(str);
        }
        j.a(this.f6425b, str);
        b(String.valueOf(str).concat("|"));
    }

    public final synchronized void d() {
        this.f6427d.clear();
        j.b(this.f6425b);
        this.f6424a.edit().clear().commit();
    }
}
