package i5;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public interface c {

    public interface a {
        void a(ByteBuffer byteBuffer, b bVar);
    }

    public interface b {
        void a(ByteBuffer byteBuffer);
    }

    /* renamed from: i5.c$c, reason: collision with other inner class name */
    public interface InterfaceC0131c {
    }

    public static class d {

        /* renamed from: a, reason: collision with root package name */
        private boolean f12299a = true;

        public boolean a() {
            return this.f12299a;
        }
    }

    InterfaceC0131c a(d dVar);

    void b(String str, a aVar);

    InterfaceC0131c c();

    void d(String str, ByteBuffer byteBuffer);

    void e(String str, ByteBuffer byteBuffer, b bVar);

    void f(String str, a aVar, InterfaceC0131c interfaceC0131c);
}
