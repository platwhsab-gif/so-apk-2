package androidx.fragment.app;

import android.util.Log;
import java.io.Writer;

/* loaded from: classes.dex */
final class x extends Writer {

    /* renamed from: g, reason: collision with root package name */
    private final String f2319g;

    /* renamed from: h, reason: collision with root package name */
    private StringBuilder f2320h = new StringBuilder(128);

    x(String str) {
        this.f2319g = str;
    }

    private void a() {
        if (this.f2320h.length() > 0) {
            Log.d(this.f2319g, this.f2320h.toString());
            StringBuilder sb = this.f2320h;
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        a();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i8, int i9) {
        for (int i10 = 0; i10 < i9; i10++) {
            char c8 = cArr[i8 + i10];
            if (c8 == '\n') {
                a();
            } else {
                this.f2320h.append(c8);
            }
        }
    }
}
