package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.AudioManager;

@TargetApi(14)
@zzadh
/* loaded from: classes.dex */
public final class zzapz implements AudioManager.OnAudioFocusChangeListener {

    /* renamed from: g, reason: collision with root package name */
    private final AudioManager f8259g;

    /* renamed from: h, reason: collision with root package name */
    private final q5 f8260h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f8261i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f8262j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f8263k;

    /* renamed from: l, reason: collision with root package name */
    private float f8264l = 1.0f;

    public zzapz(Context context, q5 q5Var) {
        this.f8259g = (AudioManager) context.getSystemService("audio");
        this.f8260h = q5Var;
    }

    private final void f() {
        boolean z8;
        boolean z9;
        boolean z10 = this.f8262j && !this.f8263k && this.f8264l > 0.0f;
        if (z10 && !(z9 = this.f8261i)) {
            AudioManager audioManager = this.f8259g;
            if (audioManager != null && !z9) {
                this.f8261i = audioManager.requestAudioFocus(this, 3, 2) == 1;
            }
            this.f8260h.a();
            return;
        }
        if (z10 || !(z8 = this.f8261i)) {
            return;
        }
        AudioManager audioManager2 = this.f8259g;
        if (audioManager2 != null && z8) {
            this.f8261i = audioManager2.abandonAudioFocus(this) == 0;
        }
        this.f8260h.a();
    }

    public final float a() {
        float f8 = this.f8263k ? 0.0f : this.f8264l;
        if (this.f8261i) {
            return f8;
        }
        return 0.0f;
    }

    public final void b(boolean z8) {
        this.f8263k = z8;
        f();
    }

    public final void c(float f8) {
        this.f8264l = f8;
        f();
    }

    public final void d() {
        this.f8262j = true;
        f();
    }

    public final void e() {
        this.f8262j = false;
        f();
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i8) {
        this.f8261i = i8 > 0;
        this.f8260h.a();
    }
}
