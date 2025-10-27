package g6;

import android.text.TextUtils;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Locale;

/* loaded from: classes.dex */
class e extends m {

    /* renamed from: i, reason: collision with root package name */
    private final h f11823i;

    /* renamed from: j, reason: collision with root package name */
    private final h6.b f11824j;

    /* renamed from: k, reason: collision with root package name */
    private b f11825k;

    public e(h hVar, h6.b bVar) {
        super(hVar, bVar);
        this.f11824j = bVar;
        this.f11823i = hVar;
    }

    private String p(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    private void s(OutputStream outputStream, long j8) throws n, IOException {
        byte[] bArr = new byte[8192];
        while (true) {
            int iA = a(bArr, j8, 8192);
            if (iA == -1) {
                outputStream.flush();
                return;
            } else {
                outputStream.write(bArr, 0, iA);
                j8 += iA;
            }
        }
    }

    private boolean t(d dVar) {
        long jA = this.f11823i.a();
        return (((jA > 0L ? 1 : (jA == 0L ? 0 : -1)) > 0) && dVar.f11822c && ((float) dVar.f11821b) > ((float) this.f11824j.b()) + (((float) jA) * 0.2f)) ? false : true;
    }

    private String u(d dVar) {
        String strI = this.f11823i.i();
        boolean z8 = !TextUtils.isEmpty(strI);
        long jB = this.f11824j.c() ? this.f11824j.b() : this.f11823i.a();
        boolean z9 = jB >= 0;
        boolean z10 = dVar.f11822c;
        long j8 = z10 ? jB - dVar.f11821b : jB;
        boolean z11 = z9 && z10;
        StringBuilder sb = new StringBuilder();
        sb.append(dVar.f11822c ? "HTTP/1.1 206 PARTIAL CONTENT\n" : "HTTP/1.1 200 OK\n");
        sb.append("Accept-Ranges: bytes\n");
        sb.append(z9 ? p("Content-Length: %d\n", Long.valueOf(j8)) : "");
        sb.append(z11 ? p("Content-Range: bytes %d-%d/%d\n", Long.valueOf(dVar.f11821b), Long.valueOf(jB - 1), Long.valueOf(jB)) : "");
        sb.append(z8 ? p("Content-Type: %s\n", strI) : "");
        sb.append("\n");
        return sb.toString();
    }

    private void v(OutputStream outputStream, long j8) {
        h hVar = new h(this.f11823i);
        try {
            hVar.b((int) j8);
            byte[] bArr = new byte[8192];
            while (true) {
                int iC = hVar.c(bArr);
                if (iC == -1) {
                    outputStream.flush();
                    return;
                }
                outputStream.write(bArr, 0, iC);
            }
        } finally {
            hVar.close();
        }
    }

    @Override // g6.m
    protected void c(int i8) {
        b bVar = this.f11825k;
        if (bVar != null) {
            bVar.a(this.f11824j.f12022b, this.f11823i.j(), i8);
        }
    }

    public void q(b bVar) {
        this.f11825k = bVar;
    }

    public void r(d dVar, Socket socket) throws n, IOException {
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(socket.getOutputStream());
        bufferedOutputStream.write(u(dVar).getBytes("UTF-8"));
        long j8 = dVar.f11821b;
        if (t(dVar)) {
            s(bufferedOutputStream, j8);
        } else {
            v(bufferedOutputStream, j8);
        }
    }
}
