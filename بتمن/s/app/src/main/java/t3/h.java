package t3;

import com.pushpole.sdk.Constants;
import t3.a;
import t3.b;
import t3.c;
import t3.d;
import t3.e;
import t3.f;
import t3.g;
import t3.j;
import t3.k;
import t3.l;
import t3.m;
import t3.n;
import t3.p;
import t3.q;
import t3.r;
import t3.s;
import t3.t;
import t3.u;
import t3.v;
import t3.w;
import t3.x;

/* loaded from: classes.dex */
public abstract class h extends s3.a {

    /* renamed from: b, reason: collision with root package name */
    public boolean f16524b;

    public enum a {
        NOTIFICATION(1, new n.b(), new p3.l()),
        UPDATE_SUBSCRIPTIONS(12, new s.a(), new p3.o()),
        SYNC_APPS(14, new q.a(), new p3.p()),
        CONSTANT_DEVICE_DATA(3, new d.a(), new p3.d()),
        VARIABLE_DEVICE_DATA(4, new v.a(), new p3.t()),
        FLOATING_DEVICE_DATA(5, new j.a(), new p3.h()),
        MOBILE_CELL_INFO(6, new k.a(), new p3.i()),
        DETECT_USER_ACTIVITY(7, new f.a(), new p3.f()),
        NOTIF_PUBLISH_STAT(8, new m.a(), new p3.k()),
        WIFI_LIST(16, new x.a(), new p3.v()),
        DIALOG_NOT_SHOW_NOTIFICATION(31, new g.a(), new p3.g()),
        WEBVIEW_NOT_SHOW_NOTIFICATION(32, new w.a(), new p3.u()),
        CONFIG_USER_SENTRY(25, new u.a(), new p3.s()),
        DELETE_GCM_TOKEN(23, new e.a(), new p3.e()),
        USER_INPUT(22, new t.a(), new p3.r()),
        CONNECTIVITY_INFO(26, new c.a(), new p3.c()),
        ASK_IMEI_PERMISSION(27, new a.C0199a(), new p3.a()),
        SEND_PUSH_NOTIF_RECEIVERS(28, new p.a(), new p3.n()),
        CHECK_IS_HIDDEN_APP(29, new b.a(), new p3.b()),
        NOTIF_ON_OFF_CMD(33, new l.a(), new p3.j()),
        UPDATE_CONFIG(61, new r.a(), new p3.q());


        /* renamed from: v, reason: collision with root package name */
        public int f16547v;

        /* renamed from: w, reason: collision with root package name */
        public i f16548w;

        /* renamed from: x, reason: collision with root package name */
        public n3.b f16549x;

        a(int i8, i iVar, n3.b bVar) {
            this.f16547v = i8;
            this.f16548w = iVar;
            this.f16549x = bVar;
        }

        public static a a(int i8) {
            if (i8 != 1) {
                if (i8 == 12) {
                    return UPDATE_SUBSCRIPTIONS;
                }
                if (i8 == 14) {
                    return SYNC_APPS;
                }
                if (i8 == 16) {
                    return WIFI_LIST;
                }
                if (i8 == 61) {
                    return UPDATE_CONFIG;
                }
                if (i8 == 22) {
                    return USER_INPUT;
                }
                if (i8 == 23) {
                    return DELETE_GCM_TOKEN;
                }
                switch (i8) {
                    case 3:
                        return CONSTANT_DEVICE_DATA;
                    case 4:
                        return VARIABLE_DEVICE_DATA;
                    case 5:
                        return FLOATING_DEVICE_DATA;
                    case 6:
                        return MOBILE_CELL_INFO;
                    case 7:
                        return DETECT_USER_ACTIVITY;
                    case 8:
                        return NOTIF_PUBLISH_STAT;
                    default:
                        switch (i8) {
                            case 25:
                                return CONFIG_USER_SENTRY;
                            case 26:
                                return CONNECTIVITY_INFO;
                            case 27:
                                return ASK_IMEI_PERMISSION;
                            case 28:
                                return SEND_PUSH_NOTIF_RECEIVERS;
                            case 29:
                                return CHECK_IS_HIDDEN_APP;
                            case 30:
                                break;
                            case 31:
                                return DIALOG_NOT_SHOW_NOTIFICATION;
                            case 32:
                                return WEBVIEW_NOT_SHOW_NOTIFICATION;
                            case 33:
                                return NOTIF_ON_OFF_CMD;
                            default:
                                return null;
                        }
                }
            }
            return NOTIFICATION;
        }
    }

    @Override // s3.a
    public final s3.b a() {
        return s3.b.DOWNSTREAM;
    }

    @Override // s3.a
    public g4.j b() {
        g4.j jVarB = super.b();
        jVarB.put(Constants.a("\u0087\u008c\u0083x"), String.valueOf(c().f16547v));
        jVarB.p(Constants.a("\u0085x\u0084\u0088x\u0086\u0087rwx\u007f|\u0089x\u0085\u008c"), this.f16524b);
        return jVarB;
    }

    public abstract a c();
}
