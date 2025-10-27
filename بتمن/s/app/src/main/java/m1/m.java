package m1;

import android.media.MediaCodec;
import p2.m0;

/* loaded from: classes.dex */
public class m extends y0.f {

    /* renamed from: g, reason: collision with root package name */
    public final n f14548g;

    /* renamed from: h, reason: collision with root package name */
    public final String f14549h;

    public m(Throwable th, n nVar) {
        StringBuilder sb = new StringBuilder();
        sb.append("Decoder failed: ");
        sb.append(nVar == null ? null : nVar.f14550a);
        super(sb.toString(), th);
        this.f14548g = nVar;
        this.f14549h = m0.f15859a >= 21 ? a(th) : null;
    }

    private static String a(Throwable th) {
        if (th instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) th).getDiagnosticInfo();
        }
        return null;
    }
}
