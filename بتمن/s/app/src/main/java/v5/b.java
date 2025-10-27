package v5;

import android.os.Bundle;

/* loaded from: classes.dex */
public class b extends a {

    /* renamed from: g, reason: collision with root package name */
    private boolean f17907g = false;

    /* renamed from: h, reason: collision with root package name */
    private boolean f17908h = false;

    /* renamed from: i, reason: collision with root package name */
    private boolean f17909i = false;

    /* renamed from: j, reason: collision with root package name */
    private boolean f17910j = false;

    public void a(Bundle bundle) {
        if (bundle.containsKey("BANNER_IS_DISPLAYED")) {
            this.f17907g = bundle.getBoolean("BANNER_IS_DISPLAYED", false);
        }
        if (bundle.containsKey("BANNER_IS_FINISHED_LOADING")) {
            this.f17908h = bundle.getBoolean("BANNER_IS_FINISHED_LOADING", false);
        }
        if (bundle.containsKey("PLAYABLE_IS_READY")) {
            this.f17909i = bundle.getBoolean("PLAYABLE_IS_READY", false);
        }
        if (bundle.containsKey("IS_MODAL_OK")) {
            this.f17910j = bundle.getBoolean("IS_MODAL_OK", false);
        }
    }

    public void b(boolean z8) {
        this.f17907g = z8;
    }

    public boolean c() {
        return this.f17907g;
    }

    public Bundle d(Bundle bundle) {
        bundle.putBoolean("BANNER_IS_DISPLAYED", this.f17907g);
        bundle.putBoolean("BANNER_IS_FINISHED_LOADING", this.f17908h);
        bundle.putBoolean("PLAYABLE_IS_READY", this.f17909i);
        bundle.putBoolean("IS_MODAL_OK", this.f17910j);
        return bundle;
    }

    public void e(boolean z8) {
        this.f17908h = z8;
    }

    public boolean f() {
        return this.f17908h;
    }

    public void g(boolean z8) {
        this.f17910j = z8;
    }

    public boolean h() {
        return this.f17910j;
    }

    public void i(boolean z8) {
        this.f17909i = z8;
    }

    public boolean j() {
        return this.f17909i;
    }
}
