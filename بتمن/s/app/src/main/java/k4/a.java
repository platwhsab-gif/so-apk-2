package k4;

import a5.a;
import android.app.Activity;
import android.provider.Settings;
import android.view.Window;
import android.view.WindowManager;
import b5.c;
import i5.j;
import i5.k;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.i;

/* loaded from: classes.dex */
public final class a implements a5.a, b5.a, k.c {

    /* renamed from: i, reason: collision with root package name */
    public static final C0163a f14018i = new C0163a(null);

    /* renamed from: g, reason: collision with root package name */
    private k f14019g;

    /* renamed from: h, reason: collision with root package name */
    private Activity f14020h;

    /* renamed from: k4.a$a, reason: collision with other inner class name */
    public static final class C0163a {
        private C0163a() {
        }

        public /* synthetic */ C0163a(e eVar) {
            this();
        }
    }

    private final float e() {
        WindowManager.LayoutParams attributes;
        Activity activity = this.f14020h;
        float f8 = 0.0f;
        if (activity == null) {
            return 0.0f;
        }
        Window window = activity.getWindow();
        float f9 = (window == null || (attributes = window.getAttributes()) == null) ? 0.0f : attributes.screenBrightness;
        if (f9 >= 0.0f) {
            return f9;
        }
        try {
            f8 = Settings.System.getInt(activity.getContentResolver(), "screen_brightness") / 255.0f;
        } catch (Exception unused) {
        }
        return f8;
    }

    private final boolean g() {
        Window window;
        WindowManager.LayoutParams attributes;
        Activity activity = this.f14020h;
        Integer numValueOf = null;
        if (activity != null && (window = activity.getWindow()) != null && (attributes = window.getAttributes()) != null) {
            numValueOf = Integer.valueOf(attributes.flags);
        }
        return (numValueOf == null || (numValueOf.intValue() & 128) == 0) ? false : true;
    }

    private final void h(boolean z8) {
        Window window;
        Window window2;
        if (z8) {
            Activity activity = this.f14020h;
            if (activity == null || (window2 = activity.getWindow()) == null) {
                return;
            }
            window2.addFlags(128);
            return;
        }
        Activity activity2 = this.f14020h;
        if (activity2 == null || (window = activity2.getWindow()) == null) {
            return;
        }
        window.clearFlags(128);
    }

    private final void i() {
        Activity activity = this.f14020h;
        if (activity == null) {
            return;
        }
        i.c(activity);
        if (activity.getWindow() == null) {
            return;
        }
        Activity activity2 = this.f14020h;
        i.c(activity2);
        Window window = activity2.getWindow();
        i.c(window);
        WindowManager.LayoutParams attributes = window.getAttributes();
        i.d(attributes, "activity!!.window!!.attributes");
        attributes.screenBrightness = -1.0f;
        Activity activity3 = this.f14020h;
        Window window2 = activity3 == null ? null : activity3.getWindow();
        if (window2 == null) {
            return;
        }
        window2.setAttributes(attributes);
    }

    private final void k(double d8) {
        Activity activity = this.f14020h;
        if (activity == null) {
            return;
        }
        i.c(activity);
        if (activity.getWindow() == null) {
            return;
        }
        Activity activity2 = this.f14020h;
        i.c(activity2);
        Window window = activity2.getWindow();
        i.c(window);
        WindowManager.LayoutParams attributes = window.getAttributes();
        i.d(attributes, "activity!!.window!!.attributes");
        attributes.screenBrightness = (float) d8;
        Activity activity3 = this.f14020h;
        Window window2 = activity3 == null ? null : activity3.getWindow();
        if (window2 == null) {
            return;
        }
        window2.setAttributes(attributes);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // i5.k.c
    public void F(j call, k.d result) {
        Object objValueOf;
        i.e(call, "call");
        i.e(result, "result");
        String str = call.f12313a;
        if (str != null) {
            switch (str.hashCode()) {
                case -1135253436:
                    if (str.equals("keepOn")) {
                        Object objA = call.a("enabled");
                        i.c(objA);
                        i.d(objA, "call.argument(\"enabled\")!!");
                        h(((Boolean) objA).booleanValue());
                        result.a(null);
                        break;
                    }
                    break;
                case -460887769:
                    if (str.equals("isKeptOn")) {
                        objValueOf = Boolean.valueOf(g());
                        result.a(objValueOf);
                        break;
                    }
                    break;
                case 350413895:
                    if (str.equals("getBrightness")) {
                        objValueOf = Float.valueOf(e());
                        result.a(objValueOf);
                        break;
                    }
                    break;
                case 1124545107:
                    if (str.equals("setBrightness")) {
                        Object objA2 = call.a("brightness");
                        i.c(objA2);
                        i.d(objA2, "call.argument(\"brightness\")!!");
                        k(((Number) objA2).doubleValue());
                        result.a(null);
                        break;
                    }
                    break;
                case 1664945920:
                    if (str.equals("resetBrightness")) {
                        i();
                        result.a(null);
                        break;
                    }
                    break;
            }
        }
        result.c();
    }

    @Override // b5.a
    public void a() {
    }

    @Override // b5.a
    public void b() {
        this.f14020h = null;
    }

    @Override // a5.a
    public void c(a.b flutterPluginBinding) {
        i.e(flutterPluginBinding, "flutterPluginBinding");
        k kVar = new k(flutterPluginBinding.b(), "github.com/SVD13/device_display_brightness");
        this.f14019g = kVar;
        kVar.e(this);
    }

    @Override // b5.a
    public void d(c binding) {
        i.e(binding, "binding");
        this.f14020h = binding.e();
    }

    @Override // b5.a
    public void f(c binding) {
        i.e(binding, "binding");
    }

    @Override // a5.a
    public void j(a.b binding) {
        i.e(binding, "binding");
        k kVar = this.f14019g;
        if (kVar == null) {
            i.q("channel");
            kVar = null;
        }
        kVar.e(null);
    }
}
