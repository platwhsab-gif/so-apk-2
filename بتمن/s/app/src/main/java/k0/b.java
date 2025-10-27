package k0;

import android.annotation.SuppressLint;
import android.webkit.SafeBrowsingResponse;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.SafeBrowsingResponseBoundaryInterface;

/* loaded from: classes.dex */
public class b extends j0.a {

    /* renamed from: a, reason: collision with root package name */
    private SafeBrowsingResponse f13554a;

    /* renamed from: b, reason: collision with root package name */
    private SafeBrowsingResponseBoundaryInterface f13555b;

    public b(SafeBrowsingResponse safeBrowsingResponse) {
        this.f13554a = safeBrowsingResponse;
    }

    public b(InvocationHandler invocationHandler) {
        this.f13555b = (SafeBrowsingResponseBoundaryInterface) w7.a.a(SafeBrowsingResponseBoundaryInterface.class, invocationHandler);
    }

    private SafeBrowsingResponseBoundaryInterface b() {
        if (this.f13555b == null) {
            this.f13555b = (SafeBrowsingResponseBoundaryInterface) w7.a.a(SafeBrowsingResponseBoundaryInterface.class, e.c().b(this.f13554a));
        }
        return this.f13555b;
    }

    private SafeBrowsingResponse c() {
        if (this.f13554a == null) {
            this.f13554a = e.c().a(Proxy.getInvocationHandler(this.f13555b));
        }
        return this.f13554a;
    }

    @Override // j0.a
    @SuppressLint({"NewApi"})
    public void a(boolean z8) {
        d feature = d.getFeature("SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL");
        if (feature.isSupportedByFramework()) {
            c().showInterstitial(z8);
        } else {
            if (!feature.isSupportedByWebView()) {
                throw d.getUnsupportedOperationException();
            }
            b().showInterstitial(z8);
        }
    }
}
