package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class m3 implements zzy {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ String f6890a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ o3 f6891b;

    m3(zzalt zzaltVar, String str, o3 o3Var) {
        this.f6890a = str;
        this.f6891b = o3Var;
    }

    @Override // com.google.android.gms.internal.ads.zzy
    public final void a(zzae zzaeVar) {
        String str = this.f6890a;
        String string = zzaeVar.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 21 + String.valueOf(string).length());
        sb.append("Failed to load URL: ");
        sb.append(str);
        sb.append("\n");
        sb.append(string);
        zzane.i(sb.toString());
        this.f6891b.a(null);
    }
}
