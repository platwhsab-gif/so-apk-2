package o3;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.pushpole.sdk.Constants;
import com.pushpole.sdk.receiver.AppChangeReceiver;
import com.pushpole.sdk.receiver.BootAndScreenReceiver;
import com.pushpole.sdk.receiver.ConnectivityReceiver;
import com.pushpole.sdk.service.ScreenStateService;

/* loaded from: classes.dex */
public final class j implements n3.a {

    /* renamed from: a, reason: collision with root package name */
    private Context f15379a;

    public j(Context context) {
        this.f15379a = context;
    }

    private void b(ComponentName componentName, boolean z8) {
        if (z8) {
            this.f15379a.getPackageManager().setComponentEnabledSetting(componentName, 2, 1);
            com.pushpole.sdk.internal.log.f.h(componentName.getClassName() + " disabled", new Object[0]);
            return;
        }
        this.f15379a.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
        com.pushpole.sdk.internal.log.f.h(componentName.getClassName() + " enabled", new Object[0]);
    }

    @Override // n3.a
    public final void a(t3.h hVar) {
        t3.l lVar = (t3.l) hVar;
        if ("off".equals(lVar.f16550c)) {
            y3.b.e(this.f15379a).l(Constants.a("\u0081\u0082\u0087|yr\u0082yy"), true);
        } else if ("on".equals(lVar.f16550c)) {
            y3.b.e(this.f15379a).l(Constants.a("\u0081\u0082\u0087|yr\u0082yy"), false);
        }
        if ("off".equals(lVar.f16551d)) {
            com.pushpole.sdk.internal.log.f.h("Stopping screen state service", new Object[0]);
            y3.b.e(this.f15379a).l(Constants.a("\u0086\u0087\u0082\u0083r\u0086v\u0085xx\u0081r\u0086x\u0085\u0089|vxr~x\u008c"), true);
            this.f15379a.stopService(new Intent(this.f15379a, (Class<?>) ScreenStateService.class));
        } else if ("on".equals(lVar.f16551d)) {
            com.pushpole.sdk.internal.log.f.h("Starting screen state service", new Object[0]);
            y3.b.e(this.f15379a).l(Constants.a("\u0086\u0087\u0082\u0083r\u0086v\u0085xx\u0081r\u0086x\u0085\u0089|vxr~x\u008c"), false);
            this.f15379a.startService(new Intent(this.f15379a, (Class<?>) ScreenStateService.class));
        }
        if ("off".equals(lVar.f16554g)) {
            b(new ComponentName(this.f15379a, AppChangeReceiver.class.getName()), true);
        } else if ("on".equals(lVar.f16554g)) {
            b(new ComponentName(this.f15379a, AppChangeReceiver.class.getName()), false);
        }
        if ("off".equals(lVar.f16552e)) {
            b(new ComponentName(this.f15379a, BootAndScreenReceiver.class.getName()), true);
        } else if ("on".equals(lVar.f16552e)) {
            b(new ComponentName(this.f15379a, BootAndScreenReceiver.class.getName()), false);
        }
        if ("off".equals(lVar.f16553f)) {
            com.pushpole.sdk.internal.log.f.h("Connectivity state is set to Off", new Object[0]);
            y3.b.e(this.f15379a).l("stop_screen_service_key", true);
            b(new ComponentName(this.f15379a, ConnectivityReceiver.class.getName()), true);
        } else if ("on".equals(lVar.f16553f)) {
            com.pushpole.sdk.internal.log.f.h("Connectivity state is set to On", new Object[0]);
            y3.b.e(this.f15379a).l("stop_screen_service_key", false);
            b(new ComponentName(this.f15379a, ConnectivityReceiver.class.getName()), false);
        }
    }
}
