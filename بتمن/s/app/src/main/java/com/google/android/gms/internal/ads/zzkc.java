package com.google.android.gms.internal.ads;

import java.util.Random;

@zzadh
/* loaded from: classes.dex */
public final class zzkc extends zzlh {

    /* renamed from: h, reason: collision with root package name */
    private long f9347h;

    /* renamed from: i, reason: collision with root package name */
    private Object f9348i = new Object();

    /* renamed from: g, reason: collision with root package name */
    private final Random f9346g = new Random();

    public zzkc() {
        m7();
    }

    @Override // com.google.android.gms.internal.ads.zzlg
    public final long getValue() {
        return this.f9347h;
    }

    public final void m7() {
        synchronized (this.f9348i) {
            int i8 = 3;
            long jNextInt = 0;
            while (true) {
                i8--;
                if (i8 <= 0) {
                    break;
                }
                jNextInt = this.f9346g.nextInt() + 2147483648L;
                if (jNextInt != this.f9347h && jNextInt != 0) {
                    break;
                }
            }
            this.f9347h = jNextInt;
        }
    }
}
