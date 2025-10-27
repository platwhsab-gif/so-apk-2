package com.google.firebase.iid;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.Map;

/* loaded from: classes.dex */
final class j {

    /* renamed from: a, reason: collision with root package name */
    private final SharedPreferences f10528a;

    /* renamed from: b, reason: collision with root package name */
    private final Context f10529b;

    /* renamed from: c, reason: collision with root package name */
    private final e0 f10530c;

    /* renamed from: d, reason: collision with root package name */
    private final Map<String, f0> f10531d;

    public j(Context context) {
        this(context, new e0());
    }

    private j(Context context, e0 e0Var) {
        this.f10531d = new m.a();
        this.f10529b = context;
        this.f10528a = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.f10530c = e0Var;
        File file = new File(androidx.core.content.a.i(context), "com.google.android.gms.appid-no-backup");
        if (file.exists()) {
            return;
        }
        try {
            if (!file.createNewFile() || a()) {
                return;
            }
            Log.i("FirebaseInstanceId", "App restored, clearing state");
            e();
            FirebaseInstanceId.a().A();
        } catch (IOException e8) {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                String strValueOf = String.valueOf(e8.getMessage());
                Log.d("FirebaseInstanceId", strValueOf.length() != 0 ? "Error creating file in no backup dir: ".concat(strValueOf) : new String("Error creating file in no backup dir: "));
            }
        }
    }

    private final synchronized boolean a() {
        return this.f10528a.getAll().isEmpty();
    }

    private static String b(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 4 + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb.append(str);
        sb.append("|T|");
        sb.append(str2);
        sb.append("|");
        sb.append(str3);
        return sb.toString();
    }

    static String g(String str, String str2) {
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 3 + String.valueOf(str2).length());
        sb.append(str);
        sb.append("|S|");
        sb.append(str2);
        return sb.toString();
    }

    public final synchronized void c(String str, String str2, String str3, String str4, String str5) {
        String strA = k.a(str4, str5, System.currentTimeMillis());
        if (strA == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.f10528a.edit();
        editorEdit.putString(b(str, str2, str3), strA);
        editorEdit.commit();
    }

    public final synchronized String d() {
        return this.f10528a.getString("topic_operaion_queue", "");
    }

    public final synchronized void e() {
        this.f10531d.clear();
        e0.e(this.f10529b);
        this.f10528a.edit().clear().commit();
    }

    public final synchronized k f(String str, String str2, String str3) {
        return k.c(this.f10528a.getString(b(str, str2, str3), null));
    }

    public final synchronized void h(String str) {
        this.f10528a.edit().putString("topic_operaion_queue", str).apply();
    }

    public final synchronized f0 i(String str) {
        f0 f0VarM;
        f0 f0Var = this.f10531d.get(str);
        if (f0Var != null) {
            return f0Var;
        }
        try {
            f0VarM = this.f10530c.k(this.f10529b, str);
        } catch (a unused) {
            Log.w("FirebaseInstanceId", "Stored data is corrupt, generating new identity");
            FirebaseInstanceId.a().A();
            f0VarM = this.f10530c.m(this.f10529b, str);
        }
        this.f10531d.put(str, f0VarM);
        return f0VarM;
    }

    public final synchronized void j(String str) {
        String strConcat = String.valueOf(str).concat("|T|");
        SharedPreferences.Editor editorEdit = this.f10528a.edit();
        for (String str2 : this.f10528a.getAll().keySet()) {
            if (str2.startsWith(strConcat)) {
                editorEdit.remove(str2);
            }
        }
        editorEdit.commit();
    }
}
