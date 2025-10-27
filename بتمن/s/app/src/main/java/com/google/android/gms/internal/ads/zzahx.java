package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzahx extends zzajx implements zzahw {

    /* renamed from: d, reason: collision with root package name */
    private final zzaji f7876d;

    /* renamed from: e, reason: collision with root package name */
    private final Context f7877e;

    /* renamed from: f, reason: collision with root package name */
    private final ArrayList<zzahn> f7878f;

    /* renamed from: g, reason: collision with root package name */
    private final List<zzahq> f7879g;

    /* renamed from: h, reason: collision with root package name */
    private final HashSet<String> f7880h;

    /* renamed from: i, reason: collision with root package name */
    private final Object f7881i;

    /* renamed from: j, reason: collision with root package name */
    private final zzago f7882j;

    /* renamed from: k, reason: collision with root package name */
    private final long f7883k;

    public zzahx(Context context, zzaji zzajiVar, zzago zzagoVar) {
        this(context, zzajiVar, zzagoVar, ((Long) zzkb.g().c(zznk.f9468e1)).longValue());
    }

    @VisibleForTesting
    private zzahx(Context context, zzaji zzajiVar, zzago zzagoVar, long j8) {
        this.f7878f = new ArrayList<>();
        this.f7879g = new ArrayList();
        this.f7880h = new HashSet<>();
        this.f7881i = new Object();
        this.f7877e = context;
        this.f7876d = zzajiVar;
        this.f7882j = zzagoVar;
        this.f7883k = j8;
    }

    private final zzajh j(int i8, String str, zzwx zzwxVar) {
        zzael zzaelVar;
        boolean z8;
        String str2;
        boolean z9;
        List<String> list;
        String strSubstring;
        zzaji zzajiVar = this.f7876d;
        zzaef zzaefVar = zzajiVar.f7956a;
        zzjj zzjjVar = zzaefVar.f7587i;
        zzaej zzaejVar = zzajiVar.f7957b;
        List<String> list2 = zzaejVar.f7641k;
        List<String> list3 = zzaejVar.f7643m;
        List<String> list4 = zzaejVar.f7647q;
        int i9 = zzaejVar.f7649s;
        long j8 = zzaejVar.f7648r;
        String str3 = zzaefVar.f7594o;
        boolean z10 = zzaejVar.f7645o;
        zzwy zzwyVar = zzajiVar.f7958c;
        long j9 = zzaejVar.f7646p;
        zzjn zzjnVar = zzajiVar.f7959d;
        long j10 = zzaejVar.f7644n;
        long j11 = zzajiVar.f7961f;
        long j12 = zzaejVar.f7651u;
        String str4 = zzaejVar.f7652v;
        JSONObject jSONObject = zzajiVar.f7963h;
        zzaig zzaigVar = zzaejVar.J;
        List<String> list5 = zzaejVar.K;
        List<String> list6 = zzaejVar.L;
        boolean z11 = zzaejVar.M;
        zzael zzaelVar2 = zzaejVar.N;
        StringBuilder sb = new StringBuilder("");
        List<zzahq> list7 = this.f7879g;
        if (list7 == null) {
            strSubstring = sb.toString();
            zzaelVar = zzaelVar2;
            z8 = z10;
            str2 = str4;
            z9 = z11;
            list = list5;
        } else {
            Iterator<zzahq> it = list7.iterator();
            while (true) {
                zzaelVar = zzaelVar2;
                if (!it.hasNext()) {
                    break;
                }
                zzahq next = it.next();
                if (next != null) {
                    Iterator<zzahq> it2 = it;
                    if (TextUtils.isEmpty(next.f7865b)) {
                        it = it2;
                    } else {
                        String str5 = next.f7865b;
                        String str6 = str4;
                        int i10 = next.f7866c;
                        boolean z12 = z11;
                        List<String> list8 = list5;
                        int i11 = 3;
                        if (i10 == 3) {
                            i11 = 1;
                        } else if (i10 == 4) {
                            i11 = 2;
                        } else if (i10 == 5) {
                            i11 = 4;
                        } else if (i10 == 6) {
                            i11 = 0;
                        } else if (i10 != 7) {
                            i11 = 6;
                        }
                        long j13 = next.f7867d;
                        boolean z13 = z10;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 33);
                        sb2.append(str5);
                        sb2.append(".");
                        sb2.append(i11);
                        sb2.append(".");
                        sb2.append(j13);
                        sb.append(String.valueOf(sb2.toString()).concat("_"));
                        it = it2;
                        zzaelVar2 = zzaelVar;
                        str4 = str6;
                        z11 = z12;
                        z10 = z13;
                        list5 = list8;
                    }
                }
                zzaelVar2 = zzaelVar;
            }
            z8 = z10;
            str2 = str4;
            z9 = z11;
            list = list5;
            strSubstring = sb.substring(0, Math.max(0, sb.length() - 1));
        }
        zzaji zzajiVar2 = this.f7876d;
        zzaej zzaejVar2 = zzajiVar2.f7957b;
        return new zzajh(zzjjVar, null, list2, i8, list3, list4, i9, j8, str3, z8, zzwxVar, null, str, zzwyVar, null, j9, zzjnVar, j10, j11, j12, str2, jSONObject, null, zzaigVar, list, list6, z9, zzaelVar, strSubstring, zzaejVar2.Q, zzaejVar2.U, zzajiVar2.f7964i, zzaejVar2.Y, zzajiVar2.f7965j, zzaejVar2.f7633a0, zzaejVar2.f7634b0, zzaejVar2.f7635c0, zzaejVar2.f7636d0);
    }

    @Override // com.google.android.gms.internal.ads.zzahw
    public final void a(String str) {
        synchronized (this.f7881i) {
            this.f7880h.add(str);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzahw
    public final void e(String str, int i8) {
    }

    @Override // com.google.android.gms.internal.ads.zzajx
    public final void f() {
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:113:? -> B:35:0x00b5). Please report as a decompilation issue!!! */
    @Override // com.google.android.gms.internal.ads.zzajx
    public final void h() throws Throwable {
        Object obj;
        for (zzwx zzwxVar : this.f7876d.f7958c.f9918a) {
            String str = zzwxVar.f9907k;
            for (String string : zzwxVar.f9899c) {
                if ("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(string) || "com.google.ads.mediation.customevent.CustomEventAdapter".equals(string)) {
                    try {
                        string = new JSONObject(str).getString("class_name");
                    } catch (JSONException e8) {
                        zzane.d("Unable to determine custom event class name, skipping...", e8);
                    }
                }
                String str2 = string;
                Object obj2 = this.f7881i;
                synchronized (obj2) {
                    try {
                        zzaib zzaibVarF = this.f7882j.f(str2);
                        if (zzaibVarF == null || zzaibVarF.b() == null || zzaibVarF.a() == null) {
                            obj = obj2;
                            this.f7879g.add(new zzahs().f(zzwxVar.f9900d).e(str2).h(0L).b(7).i());
                        } else {
                            obj = obj2;
                            try {
                                zzahn zzahnVar = new zzahn(this.f7877e, str2, str, zzwxVar, this.f7876d, zzaibVarF, this, this.f7883k);
                                zzahnVar.k(this.f7882j.h());
                                this.f7878f.add(zzahnVar);
                            } catch (Throwable th) {
                                th = th;
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        obj = obj2;
                        throw th;
                    }
                }
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList<zzahn> arrayList = this.f7878f;
        int size = arrayList.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            zzahn zzahnVar2 = arrayList.get(i9);
            i9++;
            zzahn zzahnVar3 = zzahnVar2;
            if (hashSet.add(zzahnVar3.f7850d)) {
                zzahnVar3.p();
            }
        }
        ArrayList<zzahn> arrayList2 = this.f7878f;
        int size2 = arrayList2.size();
        while (i8 < size2) {
            zzahn zzahnVar4 = arrayList2.get(i8);
            i8++;
            zzahn zzahnVar5 = zzahnVar4;
            try {
                try {
                    zzahnVar5.p().get();
                    synchronized (this.f7881i) {
                        if (!TextUtils.isEmpty(zzahnVar5.f7850d)) {
                            this.f7879g.add(zzahnVar5.q());
                        }
                    }
                    synchronized (this.f7881i) {
                        if (this.f7880h.contains(zzahnVar5.f7850d)) {
                            final zzajh zzajhVarJ = j(-2, zzahnVar5.f7850d, zzahnVar5.r());
                            zzamu.f8138a.post(new Runnable(this, zzajhVarJ) { // from class: com.google.android.gms.internal.ads.w1

                                /* renamed from: g, reason: collision with root package name */
                                private final zzahx f7271g;

                                /* renamed from: h, reason: collision with root package name */
                                private final zzajh f7272h;

                                {
                                    this.f7271g = this;
                                    this.f7272h = zzajhVarJ;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f7271g.l(this.f7272h);
                                }
                            });
                            return;
                        }
                    }
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    synchronized (this.f7881i) {
                        if (!TextUtils.isEmpty(zzahnVar5.f7850d)) {
                            this.f7879g.add(zzahnVar5.q());
                        }
                    }
                } catch (Exception e9) {
                    zzane.e("Unable to resolve rewarded adapter.", e9);
                    synchronized (this.f7881i) {
                        if (!TextUtils.isEmpty(zzahnVar5.f7850d)) {
                            this.f7879g.add(zzahnVar5.q());
                        }
                    }
                }
            } catch (Throwable th3) {
                synchronized (this.f7881i) {
                    if (!TextUtils.isEmpty(zzahnVar5.f7850d)) {
                        this.f7879g.add(zzahnVar5.q());
                    }
                    throw th3;
                }
            }
        }
        final zzajh zzajhVarJ2 = j(3, null, null);
        zzamu.f8138a.post(new Runnable(this, zzajhVarJ2) { // from class: com.google.android.gms.internal.ads.x1

            /* renamed from: g, reason: collision with root package name */
            private final zzahx f7306g;

            /* renamed from: h, reason: collision with root package name */
            private final zzajh f7307h;

            {
                this.f7306g = this;
                this.f7307h = zzajhVarJ2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f7306g.k(this.f7307h);
            }
        });
    }

    final /* synthetic */ void k(zzajh zzajhVar) {
        this.f7882j.i().i6(zzajhVar);
    }

    final /* synthetic */ void l(zzajh zzajhVar) {
        this.f7882j.i().i6(zzajhVar);
    }
}
