package k0;

import android.webkit.SafeBrowsingResponse;
import android.webkit.WebResourceError;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* loaded from: classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private final WebkitToCompatConverterBoundaryInterface f13562a;

    public h(WebkitToCompatConverterBoundaryInterface webkitToCompatConverterBoundaryInterface) {
        this.f13562a = webkitToCompatConverterBoundaryInterface;
    }

    SafeBrowsingResponse a(InvocationHandler invocationHandler) {
        return (SafeBrowsingResponse) this.f13562a.convertSafeBrowsingResponse(invocationHandler);
    }

    InvocationHandler b(SafeBrowsingResponse safeBrowsingResponse) {
        return this.f13562a.convertSafeBrowsingResponse(safeBrowsingResponse);
    }

    WebResourceError c(InvocationHandler invocationHandler) {
        return (WebResourceError) this.f13562a.convertWebResourceError(invocationHandler);
    }

    InvocationHandler d(WebResourceError webResourceError) {
        return this.f13562a.convertWebResourceError(webResourceError);
    }
}
