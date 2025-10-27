package o2;

import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* loaded from: classes.dex */
public final class r0 extends g {

    /* renamed from: e, reason: collision with root package name */
    private final int f15279e;

    /* renamed from: f, reason: collision with root package name */
    private final byte[] f15280f;

    /* renamed from: g, reason: collision with root package name */
    private final DatagramPacket f15281g;

    /* renamed from: h, reason: collision with root package name */
    private Uri f15282h;

    /* renamed from: i, reason: collision with root package name */
    private DatagramSocket f15283i;

    /* renamed from: j, reason: collision with root package name */
    private MulticastSocket f15284j;

    /* renamed from: k, reason: collision with root package name */
    private InetAddress f15285k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f15286l;

    /* renamed from: m, reason: collision with root package name */
    private int f15287m;

    public static final class a extends m {
        public a(Throwable th, int i8) {
            super(th, i8);
        }
    }

    public r0() {
        this(2000);
    }

    public r0(int i8) {
        this(i8, 8000);
    }

    public r0(int i8, int i9) {
        super(true);
        this.f15279e = i9;
        byte[] bArr = new byte[i8];
        this.f15280f = bArr;
        this.f15281g = new DatagramPacket(bArr, 0, i8);
    }

    @Override // o2.l
    public Uri U0() {
        return this.f15282h;
    }

    @Override // o2.l
    public void close() {
        this.f15282h = null;
        MulticastSocket multicastSocket = this.f15284j;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup((InetAddress) p2.a.e(this.f15285k));
            } catch (IOException unused) {
            }
            this.f15284j = null;
        }
        DatagramSocket datagramSocket = this.f15283i;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f15283i = null;
        }
        this.f15285k = null;
        this.f15287m = 0;
        if (this.f15286l) {
            this.f15286l = false;
            p();
        }
    }

    @Override // o2.l
    public long j(p pVar) throws a {
        Uri uri = pVar.f15246a;
        this.f15282h = uri;
        String str = (String) p2.a.e(uri.getHost());
        int port = this.f15282h.getPort();
        q(pVar);
        try {
            this.f15285k = InetAddress.getByName(str);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f15285k, port);
            if (this.f15285k.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.f15284j = multicastSocket;
                multicastSocket.joinGroup(this.f15285k);
                this.f15283i = this.f15284j;
            } else {
                this.f15283i = new DatagramSocket(inetSocketAddress);
            }
            this.f15283i.setSoTimeout(this.f15279e);
            this.f15286l = true;
            r(pVar);
            return -1L;
        } catch (IOException e8) {
            throw new a(e8, 2001);
        } catch (SecurityException e9) {
            throw new a(e9, 2006);
        }
    }

    @Override // o2.i
    public int read(byte[] bArr, int i8, int i9) throws a {
        if (i9 == 0) {
            return 0;
        }
        if (this.f15287m == 0) {
            try {
                ((DatagramSocket) p2.a.e(this.f15283i)).receive(this.f15281g);
                int length = this.f15281g.getLength();
                this.f15287m = length;
                o(length);
            } catch (SocketTimeoutException e8) {
                throw new a(e8, 2002);
            } catch (IOException e9) {
                throw new a(e9, 2001);
            }
        }
        int length2 = this.f15281g.getLength();
        int i10 = this.f15287m;
        int iMin = Math.min(i10, i9);
        System.arraycopy(this.f15280f, length2 - i10, bArr, i8, iMin);
        this.f15287m -= iMin;
        return iMin;
    }
}
