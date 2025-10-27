package d2;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public abstract class g extends y0.j<l, m, j> implements i {

    /* renamed from: n, reason: collision with root package name */
    private final String f11176n;

    class a extends m {
        a() {
        }

        @Override // y0.h
        public void u() {
            g.this.s(this);
        }
    }

    protected g(String str) {
        super(new l[2], new m[2]);
        this.f11176n = str;
        v(1024);
    }

    protected abstract h A(byte[] bArr, int i8, boolean z8) throws j;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // y0.j
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public final j k(l lVar, m mVar, boolean z8) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) p2.a.e(lVar.f18988i);
            mVar.v(lVar.f18990k, A(byteBuffer.array(), byteBuffer.limit(), z8), lVar.f11179o);
            mVar.m(Integer.MIN_VALUE);
            return null;
        } catch (j e8) {
            return e8;
        }
    }

    @Override // d2.i
    public void b(long j8) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // y0.j
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public final l h() {
        return new l();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // y0.j
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final m i() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // y0.j
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public final j j(Throwable th) {
        return new j("Unexpected decode error", th);
    }
}
