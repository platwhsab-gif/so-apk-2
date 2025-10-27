package a4;

import android.util.Log;
import com.pushpole.sdk.internal.log.b;
import com.pushpole.sdk.internal.log.c;
import com.pushpole.sdk.internal.log.d;
import com.pushpole.sdk.internal.log.e;
import g4.j;

/* loaded from: classes.dex */
public final class a implements d {

    /* renamed from: a4.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0006a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f344a;

        static {
            int[] iArr = new int[e.values().length];
            f344a = iArr;
            try {
                iArr[e.DEBUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f344a[e.INFO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f344a[e.WARN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f344a[e.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f344a[e.FATAL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private static String a(c cVar) {
        if (cVar == null) {
            return "";
        }
        j jVar = new j();
        for (String str : cVar.c().keySet()) {
            jVar.put(str, cVar.a().getString(str));
        }
        return jVar.i().toString();
    }

    @Override // com.pushpole.sdk.internal.log.d
    public final void onLog(b bVar) {
        int i8 = C0006a.f344a[bVar.a().ordinal()];
        if (i8 == 1) {
            Log.d("PushPole", bVar.e() + "\n" + a(bVar.b()));
            return;
        }
        if (i8 == 2) {
            Log.i("PushPole", bVar.e() + "\n" + a(bVar.b()));
            return;
        }
        if (i8 == 3) {
            Log.w("PushPole", bVar.e() + "\n" + a(bVar.b()));
            return;
        }
        if (i8 == 4) {
            Log.e("PushPole", bVar.e() + "\n" + a(bVar.b()));
            return;
        }
        if (i8 == 5) {
            Log.wtf("PushPole", bVar.e(), bVar.f10871f);
            return;
        }
        Log.e("PushPole", " LogcatLogHandler(): logLevel is not valid:" + bVar.a(), bVar.f10871f);
    }
}
