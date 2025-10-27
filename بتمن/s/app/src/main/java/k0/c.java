package k0;

import android.annotation.SuppressLint;
import android.webkit.WebResourceError;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.WebResourceErrorBoundaryInterface;

/* loaded from: classes.dex */
public class c extends j0.b {

    /* renamed from: a, reason: collision with root package name */
    private WebResourceError f13556a;

    /* renamed from: b, reason: collision with root package name */
    private WebResourceErrorBoundaryInterface f13557b;

    public c(WebResourceError webResourceError) {
        this.f13556a = webResourceError;
    }

    public c(InvocationHandler invocationHandler) {
        this.f13557b = (WebResourceErrorBoundaryInterface) w7.a.a(WebResourceErrorBoundaryInterface.class, invocationHandler);
    }

    private WebResourceErrorBoundaryInterface c() {
        if (this.f13557b == null) {
            this.f13557b = (WebResourceErrorBoundaryInterface) w7.a.a(WebResourceErrorBoundaryInterface.class, e.c().d(this.f13556a));
        }
        return this.f13557b;
    }

    private WebResourceError d() {
        if (this.f13556a == null) {
            this.f13556a = e.c().c(Proxy.getInvocationHandler(this.f13557b));
        }
        return this.f13556a;
    }

    @Override // j0.b
    @SuppressLint({"NewApi"})
    public CharSequence a() {
        d feature = d.getFeature("WEB_RESOURCE_ERROR_GET_DESCRIPTION");
        if (feature.isSupportedByFramework()) {
            return d().getDescription();
        }
        if (feature.isSupportedByWebView()) {
            return c().getDescription();
        }
        throw d.getUnsupportedOperationException();
    }

    @Override // j0.b
    @SuppressLint({"NewApi"})
    public int b() {
        d feature = d.getFeature("WEB_RESOURCE_ERROR_GET_CODE");
        if (feature.isSupportedByFramework()) {
            return d().getErrorCode();
        }
        if (feature.isSupportedByWebView()) {
            return c().getErrorCode();
        }
        throw d.getUnsupportedOperationException();
    }
}
