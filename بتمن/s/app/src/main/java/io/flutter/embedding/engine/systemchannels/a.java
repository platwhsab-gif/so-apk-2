package io.flutter.embedding.engine.systemchannels;

import i5.a;
import i5.r;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.c;
import java.util.HashMap;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final i5.a<Object> f12494a;

    /* renamed from: b, reason: collision with root package name */
    public final FlutterJNI f12495b;

    /* renamed from: c, reason: collision with root package name */
    private b f12496c;

    /* renamed from: d, reason: collision with root package name */
    final a.d<Object> f12497d;

    /* renamed from: io.flutter.embedding.engine.systemchannels.a$a, reason: collision with other inner class name */
    class C0137a implements a.d<Object> {
        C0137a() {
        }

        @Override // i5.a.d
        public void a(Object obj, a.e<Object> eVar) {
            HashMap map;
            HashMap map2;
            if (a.this.f12496c == null) {
                eVar.a(null);
                return;
            }
            map = (HashMap) obj;
            String str = (String) map.get("type");
            map2 = (HashMap) map.get("data");
            u4.b.e("AccessibilityChannel", "Received " + str + " message.");
            str.hashCode();
            switch (str) {
                case "tooltip":
                    String str2 = (String) map2.get("message");
                    if (str2 != null) {
                        a.this.f12496c.e(str2);
                        break;
                    }
                    break;
                case "announce":
                    String str3 = (String) map2.get("message");
                    if (str3 != null) {
                        a.this.f12496c.d(str3);
                        break;
                    }
                    break;
                case "tap":
                    Integer num = (Integer) map.get("nodeId");
                    if (num != null) {
                        a.this.f12496c.c(num.intValue());
                        break;
                    }
                    break;
                case "longPress":
                    Integer num2 = (Integer) map.get("nodeId");
                    if (num2 != null) {
                        a.this.f12496c.f(num2.intValue());
                        break;
                    }
                    break;
            }
            eVar.a(null);
        }
    }

    public interface b extends FlutterJNI.a {
        void c(int i8);

        void d(String str);

        void e(String str);

        void f(int i8);
    }

    public a(w4.a aVar, FlutterJNI flutterJNI) {
        C0137a c0137a = new C0137a();
        this.f12497d = c0137a;
        i5.a<Object> aVar2 = new i5.a<>(aVar, "flutter/accessibility", r.f12325a);
        this.f12494a = aVar2;
        aVar2.e(c0137a);
        this.f12495b = flutterJNI;
    }

    public void b(int i8, c.g gVar) {
        this.f12495b.dispatchSemanticsAction(i8, gVar);
    }

    public void c(int i8, c.g gVar, Object obj) {
        this.f12495b.dispatchSemanticsAction(i8, gVar, obj);
    }

    public void d() {
        this.f12495b.setSemanticsEnabled(false);
    }

    public void e() {
        this.f12495b.setSemanticsEnabled(true);
    }

    public void f(int i8) {
        this.f12495b.setAccessibilityFeatures(i8);
    }

    public void g(b bVar) {
        this.f12496c = bVar;
        this.f12495b.setAccessibilityDelegate(bVar);
    }
}
