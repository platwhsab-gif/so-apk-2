package p1;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import java.nio.ByteBuffer;
import java.util.Arrays;
import n1.d;
import n1.f;
import p2.a0;

/* loaded from: classes.dex */
public final class a extends f {
    @Override // n1.f
    protected Metadata b(d dVar, ByteBuffer byteBuffer) {
        return new Metadata(c(new a0(byteBuffer.array(), byteBuffer.limit())));
    }

    public EventMessage c(a0 a0Var) {
        return new EventMessage((String) p2.a.e(a0Var.w()), (String) p2.a.e(a0Var.w()), a0Var.v(), a0Var.v(), Arrays.copyOfRange(a0Var.d(), a0Var.e(), a0Var.f()));
    }
}
