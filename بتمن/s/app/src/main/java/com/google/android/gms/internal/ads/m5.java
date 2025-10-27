package com.google.android.gms.internal.ads;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Display;
import android.view.WindowManager;

@zzadh
/* loaded from: classes.dex */
final class m5 implements SensorEventListener {

    /* renamed from: a, reason: collision with root package name */
    private final SensorManager f6894a;

    /* renamed from: c, reason: collision with root package name */
    private final Display f6896c;

    /* renamed from: f, reason: collision with root package name */
    private float[] f6899f;

    /* renamed from: g, reason: collision with root package name */
    private Handler f6900g;

    /* renamed from: h, reason: collision with root package name */
    private o5 f6901h;

    /* renamed from: d, reason: collision with root package name */
    private final float[] f6897d = new float[9];

    /* renamed from: e, reason: collision with root package name */
    private final float[] f6898e = new float[9];

    /* renamed from: b, reason: collision with root package name */
    private final Object f6895b = new Object();

    m5(Context context) {
        this.f6894a = (SensorManager) context.getSystemService("sensor");
        this.f6896c = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
    }

    private final void e(int i8, int i9) {
        float[] fArr = this.f6898e;
        float f8 = fArr[i8];
        fArr[i8] = fArr[i9];
        fArr[i9] = f8;
    }

    final void a() {
        if (this.f6900g != null) {
            return;
        }
        Sensor defaultSensor = this.f6894a.getDefaultSensor(11);
        if (defaultSensor == null) {
            zzane.a("No Sensor of TYPE_ROTATION_VECTOR");
            return;
        }
        HandlerThread handlerThread = new HandlerThread("OrientationMonitor");
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f6900g = handler;
        if (this.f6894a.registerListener(this, defaultSensor, 0, handler)) {
            return;
        }
        zzane.a("SensorManager.registerListener failed.");
        b();
    }

    final void b() {
        if (this.f6900g == null) {
            return;
        }
        this.f6894a.unregisterListener(this);
        this.f6900g.post(new n5(this));
        this.f6900g = null;
    }

    final void c(o5 o5Var) {
        this.f6901h = o5Var;
    }

    final boolean d(float[] fArr) {
        synchronized (this.f6895b) {
            float[] fArr2 = this.f6899f;
            if (fArr2 == null) {
                return false;
            }
            System.arraycopy(fArr2, 0, fArr, 0, fArr2.length);
            return true;
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i8) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        if (fArr[0] == 0.0f && fArr[1] == 0.0f && fArr[2] == 0.0f) {
            return;
        }
        synchronized (this.f6895b) {
            if (this.f6899f == null) {
                this.f6899f = new float[9];
            }
        }
        SensorManager.getRotationMatrixFromVector(this.f6897d, fArr);
        int rotation = this.f6896c.getRotation();
        if (rotation == 1) {
            SensorManager.remapCoordinateSystem(this.f6897d, 2, 129, this.f6898e);
        } else if (rotation == 2) {
            SensorManager.remapCoordinateSystem(this.f6897d, 129, 130, this.f6898e);
        } else if (rotation != 3) {
            System.arraycopy(this.f6897d, 0, this.f6898e, 0, 9);
        } else {
            SensorManager.remapCoordinateSystem(this.f6897d, 130, 1, this.f6898e);
        }
        e(1, 3);
        e(2, 6);
        e(5, 7);
        synchronized (this.f6895b) {
            System.arraycopy(this.f6898e, 0, this.f6899f, 0, 9);
        }
        o5 o5Var = this.f6901h;
        if (o5Var != null) {
            o5Var.a();
        }
    }
}
