package u3;

import g4.j;
import p3.m;
import u3.a;
import u3.b;
import u3.c;
import u3.d;
import u3.e;
import u3.f;
import u3.i;

/* loaded from: classes.dex */
public abstract class g extends s3.a {

    public enum a {
        NOTIFICATION(1, new c.a(), null),
        DELIVERY(2, new a.C0207a(), null),
        REGISTER(10, new e.a(), new m()),
        SYNC_APPS(14, new f.a(), null),
        OPEN_APP(11, new b.a(), null),
        WIFI_LIST(16, new i.a(), null),
        CONSTANT_DEVICE_DATA(3, new d.a(), null),
        VARIABLE_DEVICE_DATA(4, new d.a(), null),
        FLOATING_DEVICE_DATA(5, new d.a(), null),
        REFACTORED_UPSTREAM(500, new d.a(), null);


        /* renamed from: k, reason: collision with root package name */
        public int f17074k;

        /* renamed from: l, reason: collision with root package name */
        public h f17075l;

        /* renamed from: m, reason: collision with root package name */
        public n3.d f17076m;

        a(int i8, h hVar, n3.d dVar) {
            this.f17074k = i8;
            this.f17075l = hVar;
            this.f17076m = dVar;
        }

        public static a a(int i8) {
            if (i8 == 1) {
                return NOTIFICATION;
            }
            if (i8 == 2) {
                return DELIVERY;
            }
            if (i8 == 3) {
                return CONSTANT_DEVICE_DATA;
            }
            if (i8 == 4) {
                return VARIABLE_DEVICE_DATA;
            }
            if (i8 == 5) {
                return FLOATING_DEVICE_DATA;
            }
            if (i8 == 10) {
                return REGISTER;
            }
            if (i8 == 11) {
                return OPEN_APP;
            }
            if (i8 == 14) {
                return SYNC_APPS;
            }
            if (i8 != 16) {
                return null;
            }
            return WIFI_LIST;
        }
    }

    @Override // s3.a
    public final s3.b a() {
        return s3.b.UPSTREAM;
    }

    @Override // s3.a
    public j b() {
        return super.b();
    }

    public abstract a c();
}
