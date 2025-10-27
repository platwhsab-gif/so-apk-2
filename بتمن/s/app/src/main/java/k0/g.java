package k0;

import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* loaded from: classes.dex */
public class g implements f {

    /* renamed from: a, reason: collision with root package name */
    WebViewProviderFactoryBoundaryInterface f13561a;

    public g(WebViewProviderFactoryBoundaryInterface webViewProviderFactoryBoundaryInterface) {
        this.f13561a = webViewProviderFactoryBoundaryInterface;
    }

    @Override // k0.f
    public String[] a() {
        return this.f13561a.getSupportedFeatures();
    }

    @Override // k0.f
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        return (WebkitToCompatConverterBoundaryInterface) w7.a.a(WebkitToCompatConverterBoundaryInterface.class, this.f13561a.getWebkitToCompatConverter());
    }
}
