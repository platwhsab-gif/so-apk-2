package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzabr extends zzabh {

    /* renamed from: j, reason: collision with root package name */
    private zzxn f7491j;

    /* renamed from: k, reason: collision with root package name */
    @VisibleForTesting
    private zzww f7492k;

    /* renamed from: l, reason: collision with root package name */
    private zzwy f7493l;

    /* renamed from: m, reason: collision with root package name */
    protected zzxe f7494m;

    /* renamed from: n, reason: collision with root package name */
    private final zznx f7495n;

    /* renamed from: o, reason: collision with root package name */
    private final zzaqw f7496o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f7497p;

    zzabr(Context context, zzaji zzajiVar, zzxn zzxnVar, zzabm zzabmVar, zznx zznxVar, zzaqw zzaqwVar) {
        super(context, zzajiVar, zzabmVar);
        this.f7491j = zzxnVar;
        this.f7493l = zzajiVar.f7958c;
        this.f7495n = zznxVar;
        this.f7496o = zzaqwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzabh, com.google.android.gms.internal.ads.zzajx
    public final void f() {
        synchronized (this.f7481g) {
            super.f();
            zzww zzwwVar = this.f7492k;
            if (zzwwVar != null) {
                zzwwVar.cancel();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzabh
    protected final zzajh j(int i8) {
        zzwy zzwyVar;
        zzael zzaelVar;
        String str;
        boolean z8;
        JSONObject jSONObject;
        List<String> list;
        String strSubstring;
        zzwy zzwyVar2;
        Iterator<zzxe> it;
        String str2;
        boolean z9;
        JSONObject jSONObject2;
        List<String> list2;
        int i9;
        String str3;
        zzaef zzaefVar = this.f7482h.f7956a;
        zzjj zzjjVar = zzaefVar.f7587i;
        zzaqw zzaqwVar = this.f7496o;
        zzaej zzaejVar = this.f7483i;
        List<String> list3 = zzaejVar.f7641k;
        List<String> list4 = zzaejVar.f7643m;
        List<String> list5 = zzaejVar.f7647q;
        int i10 = zzaejVar.f7649s;
        long j8 = zzaejVar.f7648r;
        String str4 = zzaefVar.f7594o;
        boolean z10 = zzaejVar.f7645o;
        zzxe zzxeVar = this.f7494m;
        zzwx zzwxVar = zzxeVar != null ? zzxeVar.f9966b : null;
        zzxq zzxqVar = zzxeVar != null ? zzxeVar.f9967c : null;
        String name = zzxeVar != null ? zzxeVar.f9968d : AdMobAdapter.class.getName();
        zzwy zzwyVar3 = this.f7493l;
        zzxe zzxeVar2 = this.f7494m;
        zzxa zzxaVar = zzxeVar2 != null ? zzxeVar2.f9969e : null;
        zzaej zzaejVar2 = this.f7483i;
        zzwx zzwxVar2 = zzwxVar;
        zzxq zzxqVar2 = zzxqVar;
        long j9 = zzaejVar2.f7646p;
        zzaji zzajiVar = this.f7482h;
        zzjn zzjnVar = zzajiVar.f7959d;
        long j10 = zzaejVar2.f7644n;
        long j11 = zzajiVar.f7961f;
        long j12 = zzaejVar2.f7651u;
        String str5 = zzaejVar2.f7652v;
        JSONObject jSONObject3 = zzajiVar.f7963h;
        zzaig zzaigVar = zzaejVar2.J;
        List<String> list6 = zzaejVar2.K;
        List<String> list7 = zzaejVar2.L;
        boolean z11 = zzwyVar3 != null ? zzwyVar3.f9932o : false;
        zzael zzaelVar2 = zzaejVar2.N;
        zzww zzwwVar = this.f7492k;
        if (zzwwVar != null) {
            List<zzxe> listB = zzwwVar.b();
            if (listB == null) {
                zzwyVar = zzwyVar3;
                zzaelVar = zzaelVar2;
                str = str4;
                z8 = z10;
                jSONObject = jSONObject3;
                list = list7;
                strSubstring = "";
            } else {
                Iterator<zzxe> it2 = listB.iterator();
                String string = "";
                while (true) {
                    zzaelVar = zzaelVar2;
                    if (!it2.hasNext()) {
                        break;
                    }
                    zzxe next = it2.next();
                    if (next != null) {
                        it = it2;
                        zzwx zzwxVar3 = next.f9966b;
                        if (zzwxVar3 == null || TextUtils.isEmpty(zzwxVar3.f9900d)) {
                            zzwyVar2 = zzwyVar3;
                        } else {
                            String strValueOf = String.valueOf(string);
                            jSONObject2 = jSONObject3;
                            String str6 = next.f9966b.f9900d;
                            list2 = list7;
                            int i11 = next.f9965a;
                            zzwyVar2 = zzwyVar3;
                            if (i11 != -1) {
                                if (i11 == 0) {
                                    str3 = str4;
                                    z9 = z10;
                                    i9 = 0;
                                } else if (i11 == 1) {
                                    str3 = str4;
                                    z9 = z10;
                                    i9 = 1;
                                } else if (i11 == 3) {
                                    i9 = 2;
                                } else if (i11 != 4) {
                                    i9 = 5;
                                    if (i11 != 5) {
                                        i9 = 6;
                                    }
                                } else {
                                    str3 = str4;
                                    z9 = z10;
                                    i9 = 3;
                                }
                                long j13 = next.f9971g;
                                str2 = str3;
                                StringBuilder sb = new StringBuilder(String.valueOf(str6).length() + 33);
                                sb.append(str6);
                                sb.append(".");
                                sb.append(i9);
                                sb.append(".");
                                sb.append(j13);
                                String string2 = sb.toString();
                                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 1 + String.valueOf(string2).length());
                                sb2.append(strValueOf);
                                sb2.append(string2);
                                sb2.append("_");
                                string = sb2.toString();
                                it2 = it;
                                zzaelVar2 = zzaelVar;
                                jSONObject3 = jSONObject2;
                                list7 = list2;
                                zzwyVar3 = zzwyVar2;
                                z10 = z9;
                                str4 = str2;
                            } else {
                                i9 = 4;
                            }
                            str3 = str4;
                            z9 = z10;
                            long j132 = next.f9971g;
                            str2 = str3;
                            StringBuilder sb3 = new StringBuilder(String.valueOf(str6).length() + 33);
                            sb3.append(str6);
                            sb3.append(".");
                            sb3.append(i9);
                            sb3.append(".");
                            sb3.append(j132);
                            String string22 = sb3.toString();
                            StringBuilder sb22 = new StringBuilder(strValueOf.length() + 1 + String.valueOf(string22).length());
                            sb22.append(strValueOf);
                            sb22.append(string22);
                            sb22.append("_");
                            string = sb22.toString();
                            it2 = it;
                            zzaelVar2 = zzaelVar;
                            jSONObject3 = jSONObject2;
                            list7 = list2;
                            zzwyVar3 = zzwyVar2;
                            z10 = z9;
                            str4 = str2;
                        }
                    } else {
                        zzwyVar2 = zzwyVar3;
                        it = it2;
                    }
                    str2 = str4;
                    z9 = z10;
                    jSONObject2 = jSONObject3;
                    list2 = list7;
                    it2 = it;
                    zzaelVar2 = zzaelVar;
                    jSONObject3 = jSONObject2;
                    list7 = list2;
                    zzwyVar3 = zzwyVar2;
                    z10 = z9;
                    str4 = str2;
                }
                zzwyVar = zzwyVar3;
                str = str4;
                z8 = z10;
                jSONObject = jSONObject3;
                list = list7;
                strSubstring = string.substring(0, Math.max(0, string.length() - 1));
            }
        } else {
            zzwyVar = zzwyVar3;
            zzaelVar = zzaelVar2;
            str = str4;
            z8 = z10;
            jSONObject = jSONObject3;
            list = list7;
            strSubstring = null;
        }
        zzaej zzaejVar3 = this.f7483i;
        List<String> list8 = zzaejVar3.Q;
        String str7 = zzaejVar3.U;
        zzaji zzajiVar2 = this.f7482h;
        return new zzajh(zzjjVar, zzaqwVar, list3, i8, list4, list5, i10, j8, str, z8, zzwxVar2, zzxqVar2, name, zzwyVar, zzxaVar, j9, zzjnVar, j10, j11, j12, str5, jSONObject, null, zzaigVar, list6, list, z11, zzaelVar, strSubstring, list8, str7, zzajiVar2.f7964i, zzaejVar3.Y, zzajiVar2.f7965j, zzaejVar3.f7633a0, zzaejVar3.f7634b0, zzaejVar3.f7635c0, zzaejVar3.f7636d0);
    }

    @Override // com.google.android.gms.internal.ads.zzabh
    protected final void k(long j8) throws zzabk {
        zzww zzxkVar;
        Bundle bundle;
        synchronized (this.f7481g) {
            zzwy zzwyVar = this.f7493l;
            if (zzwyVar.f9930m != -1) {
                Context context = this.f7479e;
                zzaef zzaefVar = this.f7482h.f7956a;
                zzxn zzxnVar = this.f7491j;
                zzaej zzaejVar = this.f7483i;
                zzxkVar = new zzxh(context, zzaefVar, zzxnVar, zzwyVar, zzaejVar.A, zzaejVar.I, zzaejVar.S, j8, ((Long) zzkb.g().c(zznk.f9529o2)).longValue(), 2, this.f7482h.f7965j);
            } else {
                Context context2 = this.f7479e;
                zzaef zzaefVar2 = this.f7482h.f7956a;
                zzxn zzxnVar2 = this.f7491j;
                zzaej zzaejVar2 = this.f7483i;
                zzxkVar = new zzxk(context2, zzaefVar2, zzxnVar2, zzwyVar, zzaejVar2.A, zzaejVar2.I, zzaejVar2.S, j8, ((Long) zzkb.g().c(zznk.f9529o2)).longValue(), this.f7495n, this.f7482h.f7965j);
            }
            this.f7492k = zzxkVar;
        }
        ArrayList arrayList = new ArrayList(this.f7493l.f9918a);
        Bundle bundle2 = this.f7482h.f7956a.f7587i.f9291s;
        if ((bundle2 == null || (bundle = bundle2.getBundle("com.google.ads.mediation.admob.AdMobAdapter")) == null) ? false : bundle.getBoolean("_skipMediation")) {
            ListIterator listIterator = arrayList.listIterator();
            while (listIterator.hasNext()) {
                if (!((zzwx) listIterator.next()).f9899c.contains("com.google.ads.mediation.admob.AdMobAdapter")) {
                    listIterator.remove();
                }
            }
        }
        zzxe zzxeVarA = this.f7492k.a(arrayList);
        this.f7494m = zzxeVarA;
        int i8 = zzxeVarA.f9965a;
        if (i8 != 0) {
            if (i8 == 1) {
                throw new zzabk("No fill from any mediation ad networks.", 3);
            }
            int i9 = this.f7494m.f9965a;
            StringBuilder sb = new StringBuilder(40);
            sb.append("Unexpected mediation result: ");
            sb.append(i9);
            throw new zzabk(sb.toString(), 0);
        }
        zzwx zzwxVar = zzxeVarA.f9966b;
        if (zzwxVar == null || zzwxVar.f9911o == null) {
            return;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        zzakk.f8052h.post(new j(this, countDownLatch));
        try {
            countDownLatch.await(10L, TimeUnit.SECONDS);
            synchronized (this.f7481g) {
                if (!this.f7497p) {
                    throw new zzabk("View could not be prepared", 0);
                }
                if (this.f7496o.q5()) {
                    throw new zzabk("Assets not loaded, web view is destroyed", 0);
                }
            }
        } catch (InterruptedException e8) {
            String strValueOf = String.valueOf(e8);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 38);
            sb2.append("Interrupted while waiting for latch : ");
            sb2.append(strValueOf);
            throw new zzabk(sb2.toString(), 0);
        }
    }
}
