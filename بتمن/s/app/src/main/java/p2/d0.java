package p2;

import android.os.SystemClock;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import o2.i0;

/* loaded from: classes.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    private static final Object f15807a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private static final Object f15808b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private static boolean f15809c = false;

    /* renamed from: d, reason: collision with root package name */
    private static long f15810d = 0;

    /* renamed from: e, reason: collision with root package name */
    private static String f15811e = "time.android.com";

    public interface b {
        void a(IOException iOException);

        void b();
    }

    private static final class c implements i0.b<i0.e> {

        /* renamed from: g, reason: collision with root package name */
        private final b f15812g;

        public c(b bVar) {
            this.f15812g = bVar;
        }

        @Override // o2.i0.b
        public void m(i0.e eVar, long j8, long j9) {
            if (this.f15812g != null) {
                if (d0.k()) {
                    this.f15812g.b();
                } else {
                    this.f15812g.a(new IOException(new ConcurrentModificationException()));
                }
            }
        }

        @Override // o2.i0.b
        public void r(i0.e eVar, long j8, long j9, boolean z8) {
        }

        @Override // o2.i0.b
        public i0.c t(i0.e eVar, long j8, long j9, IOException iOException, int i8) {
            b bVar = this.f15812g;
            if (bVar != null) {
                bVar.a(iOException);
            }
            return o2.i0.f15190f;
        }
    }

    private static final class d implements i0.e {
        private d() {
        }

        @Override // o2.i0.e
        public void a() throws IOException {
            synchronized (d0.f15807a) {
                synchronized (d0.f15808b) {
                    if (d0.f15809c) {
                        return;
                    }
                    long jL = d0.l();
                    synchronized (d0.f15808b) {
                        long unused = d0.f15810d = jL;
                        boolean unused2 = d0.f15809c = true;
                    }
                }
            }
        }

        @Override // o2.i0.e
        public void c() {
        }
    }

    private static void g(byte b8, byte b9, int i8, long j8) throws IOException {
        if (b8 == 3) {
            throw new IOException("SNTP: Unsynchronized server");
        }
        if (b9 != 4 && b9 != 5) {
            throw new IOException("SNTP: Untrusted mode: " + ((int) b9));
        }
        if (i8 != 0 && i8 <= 15) {
            if (j8 == 0) {
                throw new IOException("SNTP: Zero transmitTime");
            }
        } else {
            throw new IOException("SNTP: Untrusted stratum: " + i8);
        }
    }

    public static long h() {
        long j8;
        synchronized (f15808b) {
            j8 = f15809c ? f15810d : -9223372036854775807L;
        }
        return j8;
    }

    public static String i() {
        String str;
        synchronized (f15808b) {
            str = f15811e;
        }
        return str;
    }

    public static void j(o2.i0 i0Var, b bVar) {
        if (k()) {
            if (bVar != null) {
                bVar.b();
            }
        } else {
            if (i0Var == null) {
                i0Var = new o2.i0("SntpClient");
            }
            i0Var.n(new d(), new c(bVar), 1);
        }
    }

    public static boolean k() {
        boolean z8;
        synchronized (f15808b) {
            z8 = f15809c;
        }
        return z8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long l() throws IOException {
        InetAddress byName = InetAddress.getByName(i());
        DatagramSocket datagramSocket = new DatagramSocket();
        try {
            datagramSocket.setSoTimeout(10000);
            byte[] bArr = new byte[48];
            DatagramPacket datagramPacket = new DatagramPacket(bArr, 48, byName, 123);
            bArr[0] = 27;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            o(bArr, 40, jCurrentTimeMillis);
            datagramSocket.send(datagramPacket);
            datagramSocket.receive(new DatagramPacket(bArr, 48));
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            long j8 = jCurrentTimeMillis + (jElapsedRealtime2 - jElapsedRealtime);
            byte b8 = (byte) ((bArr[0] >> 6) & 3);
            byte b9 = (byte) (bArr[0] & 7);
            int i8 = bArr[1] & 255;
            long jN = n(bArr, 24);
            long jN2 = n(bArr, 32);
            long jN3 = n(bArr, 40);
            g(b8, b9, i8, jN3);
            long j9 = (j8 + (((jN2 - jN) + (jN3 - j8)) / 2)) - jElapsedRealtime2;
            datagramSocket.close();
            return j9;
        } catch (Throwable th) {
            try {
                datagramSocket.close();
            } catch (Throwable unused) {
            }
            throw th;
        }
    }

    private static long m(byte[] bArr, int i8) {
        int i9 = bArr[i8];
        int i10 = bArr[i8 + 1];
        int i11 = bArr[i8 + 2];
        int i12 = bArr[i8 + 3];
        if ((i9 & 128) == 128) {
            i9 = (i9 & 127) + 128;
        }
        if ((i10 & 128) == 128) {
            i10 = (i10 & 127) + 128;
        }
        if ((i11 & 128) == 128) {
            i11 = (i11 & 127) + 128;
        }
        if ((i12 & 128) == 128) {
            i12 = (i12 & 127) + 128;
        }
        return (i9 << 24) + (i10 << 16) + (i11 << 8) + i12;
    }

    private static long n(byte[] bArr, int i8) {
        long jM = m(bArr, i8);
        long jM2 = m(bArr, i8 + 4);
        if (jM == 0 && jM2 == 0) {
            return 0L;
        }
        return ((jM - 2208988800L) * 1000) + ((jM2 * 1000) / 4294967296L);
    }

    private static void o(byte[] bArr, int i8, long j8) {
        if (j8 == 0) {
            Arrays.fill(bArr, i8, i8 + 8, (byte) 0);
            return;
        }
        long j9 = j8 / 1000;
        long j10 = j8 - (j9 * 1000);
        long j11 = j9 + 2208988800L;
        int i9 = i8 + 1;
        bArr[i8] = (byte) (j11 >> 24);
        int i10 = i9 + 1;
        bArr[i9] = (byte) (j11 >> 16);
        int i11 = i10 + 1;
        bArr[i10] = (byte) (j11 >> 8);
        int i12 = i11 + 1;
        bArr[i11] = (byte) (j11 >> 0);
        long j12 = (j10 * 4294967296L) / 1000;
        int i13 = i12 + 1;
        bArr[i12] = (byte) (j12 >> 24);
        int i14 = i13 + 1;
        bArr[i13] = (byte) (j12 >> 16);
        bArr[i14] = (byte) (j12 >> 8);
        bArr[i14 + 1] = (byte) (Math.random() * 255.0d);
    }
}
