package q5;

import android.util.Log;
import i5.r;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class h {

    public interface a {
        List<String> a();

        List<String> b(c cVar);

        String d();

        String e();

        String f();

        String g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b extends r {

        /* renamed from: d, reason: collision with root package name */
        public static final b f16160d = new b();

        private b() {
        }
    }

    public enum c {
        root(0),
        music(1),
        podcasts(2),
        ringtones(3),
        alarms(4),
        notifications(5),
        pictures(6),
        movies(7),
        downloads(8),
        dcim(9),
        documents(10);

        private int index;

        c(int i8) {
            this.index = i8;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map<String, Object> b(Throwable th) {
        HashMap map = new HashMap();
        map.put("message", th.toString());
        map.put("code", th.getClass().getSimpleName());
        map.put("details", "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
        return map;
    }
}
