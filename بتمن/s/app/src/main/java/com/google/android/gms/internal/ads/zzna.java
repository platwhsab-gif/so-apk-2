package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public abstract class zzna<T> {

    /* renamed from: a, reason: collision with root package name */
    private final int f9431a;

    /* renamed from: b, reason: collision with root package name */
    private final String f9432b;

    /* renamed from: c, reason: collision with root package name */
    private final T f9433c;

    private zzna(int i8, String str, T t8) {
        this.f9431a = i8;
        this.f9432b = str;
        this.f9433c = t8;
        zzkb.f().b(this);
    }

    /* synthetic */ zzna(int i8, String str, Object obj, vg vgVar) {
        this(i8, str, obj);
    }

    public static zzna<String> c(int i8, String str) {
        zzna<String> zznaVarH = h(i8, str, null);
        zzkb.f().c(zznaVarH);
        return zznaVarH;
    }

    public static zzna<Float> d(int i8, String str, float f8) {
        return new yg(i8, str, Float.valueOf(f8));
    }

    public static zzna<Integer> e(int i8, String str, int i9) {
        return new wg(i8, str, Integer.valueOf(i9));
    }

    public static zzna<Long> f(int i8, String str, long j8) {
        return new xg(i8, str, Long.valueOf(j8));
    }

    public static zzna<Boolean> g(int i8, String str, Boolean bool) {
        return new vg(i8, str, bool);
    }

    public static zzna<String> h(int i8, String str, String str2) {
        return new zg(i8, str, str2);
    }

    public static zzna<String> k(int i8, String str) {
        zzna<String> zznaVarH = h(i8, str, null);
        zzkb.f().d(zznaVarH);
        return zznaVarH;
    }

    public final String a() {
        return this.f9432b;
    }

    public final int b() {
        return this.f9431a;
    }

    protected abstract T i(SharedPreferences sharedPreferences);

    public abstract void j(SharedPreferences.Editor editor, T t8);

    protected abstract T l(JSONObject jSONObject);

    public final T m() {
        return this.f9433c;
    }
}
