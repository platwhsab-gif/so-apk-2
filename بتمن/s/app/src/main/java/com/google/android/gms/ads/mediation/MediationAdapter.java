package com.google.android.gms.ads.mediation;

import android.os.Bundle;

/* loaded from: classes.dex */
public interface MediationAdapter {

    public static class zza {

        /* renamed from: a, reason: collision with root package name */
        private int f5351a;

        public final zza a(int i8) {
            this.f5351a = 1;
            return this;
        }

        public final Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putInt("capabilities", this.f5351a);
            return bundle;
        }
    }

    void onDestroy();

    void onPause();

    void onResume();
}
