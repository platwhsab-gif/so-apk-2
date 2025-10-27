package io.flutter.view;

import android.annotation.TargetApi;
import android.hardware.display.DisplayManager;
import android.view.Choreographer;
import io.flutter.embedding.engine.FlutterJNI;

/* loaded from: classes.dex */
public class e {

    /* renamed from: d, reason: collision with root package name */
    private static e f13007d;

    /* renamed from: e, reason: collision with root package name */
    private static b f13008e;

    /* renamed from: b, reason: collision with root package name */
    private FlutterJNI f13010b;

    /* renamed from: a, reason: collision with root package name */
    private long f13009a = -1;

    /* renamed from: c, reason: collision with root package name */
    private final FlutterJNI.b f13011c = new a();

    class a implements FlutterJNI.b {

        /* renamed from: io.flutter.view.e$a$a, reason: collision with other inner class name */
        class ChoreographerFrameCallbackC0143a implements Choreographer.FrameCallback {

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ long f13013g;

            ChoreographerFrameCallbackC0143a(long j8) {
                this.f13013g = j8;
            }

            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j8) {
                long jNanoTime = System.nanoTime() - j8;
                e.this.f13010b.onVsync(jNanoTime < 0 ? 0L : jNanoTime, e.this.f13009a, this.f13013g);
            }
        }

        a() {
        }

        @Override // io.flutter.embedding.engine.FlutterJNI.b
        public void a(long j8) {
            Choreographer.getInstance().postFrameCallback(new ChoreographerFrameCallbackC0143a(j8));
        }
    }

    @TargetApi(17)
    class b implements DisplayManager.DisplayListener {

        /* renamed from: a, reason: collision with root package name */
        private DisplayManager f13015a;

        b(DisplayManager displayManager) {
            this.f13015a = displayManager;
        }

        void a() {
            this.f13015a.registerDisplayListener(this, null);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i8) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i8) {
            if (i8 == 0) {
                float refreshRate = this.f13015a.getDisplay(0).getRefreshRate();
                e eVar = e.this;
                double d8 = refreshRate;
                Double.isNaN(d8);
                eVar.f13009a = (long) (1.0E9d / d8);
                e.this.f13010b.setRefreshRateFPS(refreshRate);
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i8) {
        }
    }

    private e(FlutterJNI flutterJNI) {
        this.f13010b = flutterJNI;
    }

    public static e d(float f8, FlutterJNI flutterJNI) {
        if (f13007d == null) {
            f13007d = new e(flutterJNI);
        }
        flutterJNI.setRefreshRateFPS(f8);
        e eVar = f13007d;
        double d8 = f8;
        Double.isNaN(d8);
        eVar.f13009a = (long) (1.0E9d / d8);
        return eVar;
    }

    @TargetApi(17)
    public static e e(DisplayManager displayManager, FlutterJNI flutterJNI) {
        if (f13007d == null) {
            f13007d = new e(flutterJNI);
        }
        if (f13008e == null) {
            e eVar = f13007d;
            eVar.getClass();
            b bVar = eVar.new b(displayManager);
            f13008e = bVar;
            bVar.a();
        }
        if (f13007d.f13009a == -1) {
            float refreshRate = displayManager.getDisplay(0).getRefreshRate();
            e eVar2 = f13007d;
            double d8 = refreshRate;
            Double.isNaN(d8);
            eVar2.f13009a = (long) (1.0E9d / d8);
            flutterJNI.setRefreshRateFPS(refreshRate);
        }
        return f13007d;
    }

    public void f() {
        this.f13010b.setAsyncWaitForVsyncDelegate(this.f13011c);
    }
}
