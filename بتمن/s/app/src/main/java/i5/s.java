package i5;

import i5.r;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
public final class s implements l {

    /* renamed from: b, reason: collision with root package name */
    public static final s f12328b = new s(r.f12325a);

    /* renamed from: a, reason: collision with root package name */
    private final r f12329a;

    public s(r rVar) {
        this.f12329a = rVar;
    }

    private static String g(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    @Override // i5.l
    public ByteBuffer a(j jVar) {
        r.a aVar = new r.a();
        this.f12329a.p(aVar, jVar.f12313a);
        this.f12329a.p(aVar, jVar.f12314b);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(aVar.size());
        byteBufferAllocateDirect.put(aVar.a(), 0, aVar.size());
        return byteBufferAllocateDirect;
    }

    @Override // i5.l
    public j b(ByteBuffer byteBuffer) {
        byteBuffer.order(ByteOrder.nativeOrder());
        Object objF = this.f12329a.f(byteBuffer);
        Object objF2 = this.f12329a.f(byteBuffer);
        if (!(objF instanceof String) || byteBuffer.hasRemaining()) {
            throw new IllegalArgumentException("Method call corrupted");
        }
        return new j((String) objF, objF2);
    }

    @Override // i5.l
    public ByteBuffer c(Object obj) {
        r.a aVar = new r.a();
        aVar.write(0);
        this.f12329a.p(aVar, obj);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(aVar.size());
        byteBufferAllocateDirect.put(aVar.a(), 0, aVar.size());
        return byteBufferAllocateDirect;
    }

    @Override // i5.l
    public ByteBuffer d(String str, String str2, Object obj, String str3) {
        r.a aVar = new r.a();
        aVar.write(1);
        this.f12329a.p(aVar, str);
        this.f12329a.p(aVar, str2);
        if (obj instanceof Throwable) {
            this.f12329a.p(aVar, g((Throwable) obj));
        } else {
            this.f12329a.p(aVar, obj);
        }
        this.f12329a.p(aVar, str3);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(aVar.size());
        byteBufferAllocateDirect.put(aVar.a(), 0, aVar.size());
        return byteBufferAllocateDirect;
    }

    @Override // i5.l
    public ByteBuffer e(String str, String str2, Object obj) {
        r.a aVar = new r.a();
        aVar.write(1);
        this.f12329a.p(aVar, str);
        this.f12329a.p(aVar, str2);
        if (obj instanceof Throwable) {
            this.f12329a.p(aVar, g((Throwable) obj));
        } else {
            this.f12329a.p(aVar, obj);
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(aVar.size());
        byteBufferAllocateDirect.put(aVar.a(), 0, aVar.size());
        return byteBufferAllocateDirect;
    }

    @Override // i5.l
    public Object f(ByteBuffer byteBuffer) {
        byteBuffer.order(ByteOrder.nativeOrder());
        byte b8 = byteBuffer.get();
        if (b8 != 0) {
            if (b8 == 1) {
            }
            throw new IllegalArgumentException("Envelope corrupted");
        }
        Object objF = this.f12329a.f(byteBuffer);
        if (!byteBuffer.hasRemaining()) {
            return objF;
        }
        Object objF2 = this.f12329a.f(byteBuffer);
        Object objF3 = this.f12329a.f(byteBuffer);
        Object objF4 = this.f12329a.f(byteBuffer);
        if ((objF2 instanceof String) && ((objF3 == null || (objF3 instanceof String)) && !byteBuffer.hasRemaining())) {
            throw new e((String) objF2, (String) objF3, objF4);
        }
        throw new IllegalArgumentException("Envelope corrupted");
    }
}
