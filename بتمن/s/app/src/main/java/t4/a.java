package t4;

import i5.r;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class a {

    /* renamed from: t4.a$a, reason: collision with other inner class name */
    public static class C0201a {

        /* renamed from: a, reason: collision with root package name */
        private Boolean f16594a;

        static C0201a a(Map<String, Object> map) {
            C0201a c0201a = new C0201a();
            c0201a.f16594a = (Boolean) map.get("enabled");
            return c0201a;
        }

        public void b(Boolean bool) {
            this.f16594a = bool;
        }

        Map<String, Object> c() {
            HashMap map = new HashMap();
            map.put("enabled", this.f16594a);
            return map;
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private Boolean f16595a;

        static b a(Map<String, Object> map) {
            b bVar = new b();
            bVar.f16595a = (Boolean) map.get("enable");
            return bVar;
        }

        public Boolean b() {
            return this.f16595a;
        }

        Map<String, Object> c() {
            HashMap map = new HashMap();
            map.put("enable", this.f16595a);
            return map;
        }
    }

    public interface c {
        void e(b bVar);

        C0201a isEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class d extends r {

        /* renamed from: d, reason: collision with root package name */
        public static final d f16596d = new d();

        private d() {
        }

        @Override // i5.r
        protected Object g(byte b8, ByteBuffer byteBuffer) {
            return b8 != -128 ? b8 != -127 ? super.g(b8, byteBuffer) : b.a((Map) f(byteBuffer)) : C0201a.a((Map) f(byteBuffer));
        }

        @Override // i5.r
        protected void p(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
            Map<String, Object> mapC;
            if (obj instanceof C0201a) {
                byteArrayOutputStream.write(128);
                mapC = ((C0201a) obj).c();
            } else if (!(obj instanceof b)) {
                super.p(byteArrayOutputStream, obj);
                return;
            } else {
                byteArrayOutputStream.write(129);
                mapC = ((b) obj).c();
            }
            p(byteArrayOutputStream, mapC);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map<String, Object> b(Throwable th) {
        HashMap map = new HashMap();
        map.put("message", th.toString());
        map.put("code", th.getClass().getSimpleName());
        map.put("details", null);
        return map;
    }
}
