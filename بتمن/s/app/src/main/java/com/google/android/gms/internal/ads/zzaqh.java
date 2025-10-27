package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.api.Releasable;
import com.google.android.gms.common.util.VisibleForTesting;
import java.lang.ref.WeakReference;
import java.util.Map;

@zzadh
/* loaded from: classes.dex */
public abstract class zzaqh implements Releasable {

    /* renamed from: g, reason: collision with root package name */
    protected Context f8274g;

    /* renamed from: h, reason: collision with root package name */
    private String f8275h;

    /* renamed from: i, reason: collision with root package name */
    private WeakReference<zzapw> f8276i;

    public zzaqh(zzapw zzapwVar) {
        this.f8274g = zzapwVar.getContext();
        this.f8275h = zzbv.f().e0(this.f8274g, zzapwVar.Z().f8152g);
        this.f8276i = new WeakReference<>(zzapwVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(String str, Map<String, String> map) {
        zzapw zzapwVar = this.f8276i.get();
        if (zzapwVar != null) {
            zzapwVar.d(str, map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String i(String str) {
        str.hashCode();
        char c8 = 65535;
        switch (str.hashCode()) {
            case -1947652542:
                if (str.equals("interrupted")) {
                    c8 = 0;
                    break;
                }
                break;
            case -1396664534:
                if (str.equals("badUrl")) {
                    c8 = 1;
                    break;
                }
                break;
            case -1347010958:
                if (str.equals("inProgress")) {
                    c8 = 2;
                    break;
                }
                break;
            case -918817863:
                if (str.equals("downloadTimeout")) {
                    c8 = 3;
                    break;
                }
                break;
            case -659376217:
                if (str.equals("contentLengthMissing")) {
                    c8 = 4;
                    break;
                }
                break;
            case -642208130:
                if (str.equals("playerFailed")) {
                    c8 = 5;
                    break;
                }
                break;
            case -354048396:
                if (str.equals("sizeExceeded")) {
                    c8 = 6;
                    break;
                }
                break;
            case -32082395:
                if (str.equals("externalAbort")) {
                    c8 = 7;
                    break;
                }
                break;
            case 3387234:
                if (str.equals("noop")) {
                    c8 = '\b';
                    break;
                }
                break;
            case 96784904:
                if (str.equals("error")) {
                    c8 = '\t';
                    break;
                }
                break;
            case 580119100:
                if (str.equals("expireFailed")) {
                    c8 = '\n';
                    break;
                }
                break;
            case 725497484:
                if (str.equals("noCacheDir")) {
                    c8 = 11;
                    break;
                }
                break;
        }
        switch (c8) {
            case 0:
            case 2:
            case 4:
            case 5:
            case '\b':
            case '\t':
            default:
                return "internal";
            case 1:
            case 3:
                return "network";
            case 6:
            case 7:
                return "policy";
            case '\n':
            case 11:
                return "io";
        }
    }

    @Override // com.google.android.gms.common.api.Releasable
    public void a() {
    }

    public abstract void b();

    protected final void e(String str, String str2, int i8) {
        zzamu.f8138a.post(new t5(this, str, str2, i8));
    }

    @VisibleForTesting
    public final void f(String str, String str2, String str3, String str4) {
        zzamu.f8138a.post(new u5(this, str, str2, str3, str4));
    }

    public abstract boolean h(String str);
}
