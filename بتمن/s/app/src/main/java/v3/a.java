package v3;

import android.content.Context;
import com.pushpole.sdk.internal.log.c;
import com.pushpole.sdk.internal.log.f;
import o3.n;
import y3.b;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private Context f17904a;

    /* renamed from: b, reason: collision with root package name */
    private w3.a f17905b;

    public a(Context context) {
        this.f17904a = context;
        this.f17905b = new w3.a(context);
    }

    public final void a() {
        try {
            f.b(this.f17904a);
            com.pushpole.sdk.internal.log.a.f(this.f17904a);
            this.f17905b.c();
        } catch (Exception e8) {
            e8.printStackTrace();
        }
    }

    public final void b(String str) {
        try {
            com.pushpole.sdk.internal.log.a.f(this.f17904a);
            f.b(this.f17904a);
            f.l("FireBase token received", new c("Token", str));
            b.e(this.f17904a).k("fcm_token", str);
            new n(this.f17904a).a();
        } catch (Exception e8) {
            e8.printStackTrace();
        }
    }

    public final void c(String str, Exception exc) {
        try {
            f.b(this.f17904a);
            com.pushpole.sdk.internal.log.a.f(this.f17904a);
            this.f17905b.g(str, exc.getMessage());
        } catch (Exception e8) {
            e8.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0037 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [g4.j, java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean d(com.google.firebase.messaging.RemoteMessage r20) {
        /*
            Method dump skipped, instructions count: 428
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v3.a.d(com.google.firebase.messaging.RemoteMessage):boolean");
    }

    public final void e(String str) {
        try {
            f.b(this.f17904a);
            com.pushpole.sdk.internal.log.a.f(this.f17904a);
            this.f17905b.e(str);
        } catch (Exception e8) {
            e8.printStackTrace();
        }
    }
}
