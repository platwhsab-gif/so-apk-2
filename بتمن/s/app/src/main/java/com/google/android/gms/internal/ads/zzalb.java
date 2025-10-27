package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioManager;

@zzadh
/* loaded from: classes.dex */
public final class zzalb {

    /* renamed from: a, reason: collision with root package name */
    private boolean f8060a = false;

    /* renamed from: b, reason: collision with root package name */
    private float f8061b = 1.0f;

    public static float c(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager == null) {
            return 0.0f;
        }
        int streamMaxVolume = audioManager.getStreamMaxVolume(3);
        int streamVolume = audioManager.getStreamVolume(3);
        if (streamMaxVolume == 0) {
            return 0.0f;
        }
        return streamVolume / streamMaxVolume;
    }

    private final synchronized boolean f() {
        return this.f8061b >= 0.0f;
    }

    public final synchronized void a(boolean z8) {
        this.f8060a = z8;
    }

    public final synchronized void b(float f8) {
        this.f8061b = f8;
    }

    public final synchronized float d() {
        if (!f()) {
            return 1.0f;
        }
        return this.f8061b;
    }

    public final synchronized boolean e() {
        return this.f8060a;
    }
}
