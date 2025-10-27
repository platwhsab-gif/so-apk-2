package g4;

import android.annotation.TargetApi;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.j;
import com.pushpole.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import t3.n;

/* loaded from: classes.dex */
public final class i extends g {

    /* renamed from: a, reason: collision with root package name */
    private Context f11810a;

    /* renamed from: b, reason: collision with root package name */
    private t3.n f11811b;

    /* renamed from: c, reason: collision with root package name */
    private int f11812c;

    public i(Context context, t3.n nVar, int i8) {
        this.f11810a = context;
        this.f11811b = nVar;
        this.f11812c = i8;
    }

    private Intent c(com.pushpole.sdk.a.a aVar, j jVar) {
        j jVar2 = new j();
        if (this.f11811b.f16560j != null) {
            jVar2.put(Constants.a("tv\u0087|\u0082\u0081"), aVar.c());
        }
        jVar2.put(Constants.a("\u0081\u0082\u0087|y|vt\u0087|\u0082\u0081r|w"), String.valueOf(this.f11812c));
        jVar2.put(Constants.a("\u0082\u0085|zr\u0080\u0086zr|w"), this.f11811b.f16446a);
        jVar2.put(Constants.a("\u0085x\u0086\u0083\u0082\u0081\u0086xrtv\u0087|\u0082\u0081"), Constants.a("v\u007f|v~xw"));
        jVar2.put(Constants.a("u\u0087\u0081r|w"), jVar);
        jVar2.put("data", e());
        return b4.e.e(this.f11810a).d(f4.c.class, jVar2);
    }

    @TargetApi(15)
    private void d(j.e eVar) {
        List<n.a> list = this.f11811b.f16569s;
        if (list == null) {
            return;
        }
        for (n.a aVar : list) {
            int iA = e.a(this.f11810a, aVar.f16579c);
            if (iA == 0) {
                iA = this.f11810a.getResources().getIdentifier("ic_empty", "drawable", this.f11810a.getPackageName());
            }
            eVar.a(iA, aVar.f16578b, PendingIntent.getService(this.f11810a, b.a(), c(aVar.f16577a, aVar.a()), 0));
        }
    }

    private j e() {
        j jVar = new j();
        jVar.put("title", this.f11811b.f16555e);
        jVar.put("content", this.f11811b.f16556f);
        String str = this.f11811b.f16557g;
        if (str != null) {
            jVar.put("bigTitle", str);
        }
        String str2 = this.f11811b.f16558h;
        if (str2 != null) {
            jVar.put("bigContent", str2);
        }
        String str3 = this.f11811b.f16559i;
        if (str3 != null) {
            jVar.put("summary", str3);
        }
        j jVar2 = this.f11811b.f16573w;
        if (jVar2 != null) {
            jVar.put("json", jVar2.i().toString());
        }
        String str4 = this.f11811b.f16563m;
        if (str4 != null) {
            jVar.put("iconUrl", str4);
        }
        String str5 = this.f11811b.f16562l;
        if (str5 != null) {
            jVar.put("imageUrl", str5);
        }
        if (this.f11811b.f16569s != null) {
            d dVar = new d();
            Iterator<n.a> it = this.f11811b.f16569s.iterator();
            while (it.hasNext()) {
                dVar.add(it.next().a());
            }
            jVar.put("buttons", dVar);
        }
        return jVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0277  */
    @Override // g4.g
    @android.annotation.TargetApi(15)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.app.Notification a() throws z3.a {
        /*
            Method dump skipped, instructions count: 676
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g4.i.a():android.app.Notification");
    }
}
