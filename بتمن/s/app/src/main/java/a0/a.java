package a0;

import android.content.res.AssetManager;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* loaded from: classes.dex */
public class a {
    private static SimpleDateFormat U;
    private static SimpleDateFormat V;
    private static final e[] Z;

    /* renamed from: a0, reason: collision with root package name */
    private static final e[] f2a0;

    /* renamed from: b0, reason: collision with root package name */
    private static final e[] f3b0;

    /* renamed from: c0, reason: collision with root package name */
    private static final e[] f4c0;

    /* renamed from: d0, reason: collision with root package name */
    private static final e[] f5d0;

    /* renamed from: e0, reason: collision with root package name */
    private static final e f6e0;

    /* renamed from: f0, reason: collision with root package name */
    private static final e[] f7f0;

    /* renamed from: g0, reason: collision with root package name */
    private static final e[] f8g0;

    /* renamed from: h0, reason: collision with root package name */
    private static final e[] f9h0;

    /* renamed from: i0, reason: collision with root package name */
    private static final e[] f10i0;

    /* renamed from: j0, reason: collision with root package name */
    static final e[][] f11j0;

    /* renamed from: k0, reason: collision with root package name */
    private static final e[] f12k0;

    /* renamed from: l0, reason: collision with root package name */
    private static final e f13l0;

    /* renamed from: m0, reason: collision with root package name */
    private static final e f14m0;

    /* renamed from: n0, reason: collision with root package name */
    private static final HashMap<Integer, e>[] f15n0;

    /* renamed from: o0, reason: collision with root package name */
    private static final HashMap<String, e>[] f16o0;

    /* renamed from: p0, reason: collision with root package name */
    private static final HashSet<String> f17p0;

    /* renamed from: q0, reason: collision with root package name */
    private static final HashMap<Integer, Integer> f18q0;

    /* renamed from: r0, reason: collision with root package name */
    static final Charset f19r0;

    /* renamed from: s0, reason: collision with root package name */
    static final byte[] f20s0;

    /* renamed from: t0, reason: collision with root package name */
    private static final byte[] f21t0;

    /* renamed from: u0, reason: collision with root package name */
    private static final Pattern f22u0;

    /* renamed from: v0, reason: collision with root package name */
    private static final Pattern f24v0;

    /* renamed from: w0, reason: collision with root package name */
    private static final Pattern f26w0;

    /* renamed from: x0, reason: collision with root package name */
    private static final Pattern f28x0;

    /* renamed from: a, reason: collision with root package name */
    private String f31a;

    /* renamed from: b, reason: collision with root package name */
    private FileDescriptor f32b;

    /* renamed from: c, reason: collision with root package name */
    private AssetManager.AssetInputStream f33c;

    /* renamed from: d, reason: collision with root package name */
    private int f34d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f35e;

    /* renamed from: f, reason: collision with root package name */
    private final HashMap<String, d>[] f36f;

    /* renamed from: g, reason: collision with root package name */
    private Set<Integer> f37g;

    /* renamed from: h, reason: collision with root package name */
    private ByteOrder f38h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f39i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f40j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f41k;

    /* renamed from: l, reason: collision with root package name */
    private int f42l;

    /* renamed from: m, reason: collision with root package name */
    private int f43m;

    /* renamed from: n, reason: collision with root package name */
    private byte[] f44n;

    /* renamed from: o, reason: collision with root package name */
    private int f45o;

    /* renamed from: p, reason: collision with root package name */
    private int f46p;

    /* renamed from: q, reason: collision with root package name */
    private int f47q;

    /* renamed from: r, reason: collision with root package name */
    private int f48r;

    /* renamed from: s, reason: collision with root package name */
    private int f49s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f50t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f51u;

    /* renamed from: v, reason: collision with root package name */
    private static final boolean f23v = Log.isLoggable("ExifInterface", 3);

    /* renamed from: w, reason: collision with root package name */
    private static final List<Integer> f25w = Arrays.asList(1, 6, 3, 8);

    /* renamed from: x, reason: collision with root package name */
    private static final List<Integer> f27x = Arrays.asList(2, 7, 4, 5);

    /* renamed from: y, reason: collision with root package name */
    public static final int[] f29y = {8, 8, 8};

    /* renamed from: z, reason: collision with root package name */
    public static final int[] f30z = {4};
    public static final int[] A = {8};
    static final byte[] B = {-1, -40, -1};
    private static final byte[] C = {102, 116, 121, 112};
    private static final byte[] D = {109, 105, 102, 49};
    private static final byte[] E = {104, 101, 105, 99};
    private static final byte[] F = {79, 76, 89, 77, 80, 0};
    private static final byte[] G = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
    private static final byte[] H = {-119, 80, 78, 71, 13, 10, 26, 10};
    private static final byte[] I = {101, 88, 73, 102};
    private static final byte[] J = {73, 72, 68, 82};
    private static final byte[] K = {73, 69, 78, 68};
    private static final byte[] L = {82, 73, 70, 70};
    private static final byte[] M = {87, 69, 66, 80};
    private static final byte[] N = {69, 88, 73, 70};
    private static final byte[] O = {-99, 1, 42};
    private static final byte[] P = "VP8X".getBytes(Charset.defaultCharset());
    private static final byte[] Q = "VP8L".getBytes(Charset.defaultCharset());
    private static final byte[] R = "VP8 ".getBytes(Charset.defaultCharset());
    private static final byte[] S = "ANIM".getBytes(Charset.defaultCharset());
    private static final byte[] T = "ANMF".getBytes(Charset.defaultCharset());
    static final String[] W = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
    static final int[] X = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
    static final byte[] Y = {65, 83, 67, 73, 73, 0, 0, 0};

    /* renamed from: a0.a$a, reason: collision with other inner class name */
    class C0002a extends MediaDataSource {

        /* renamed from: g, reason: collision with root package name */
        long f52g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ b f53h;

        C0002a(b bVar) {
            this.f53h = bVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        @Override // android.media.MediaDataSource
        public long getSize() throws IOException {
            return -1L;
        }

        @Override // android.media.MediaDataSource
        public int readAt(long j8, byte[] bArr, int i8, int i9) throws IOException {
            if (i9 == 0) {
                return 0;
            }
            if (j8 < 0) {
                return -1;
            }
            try {
                long j9 = this.f52g;
                if (j9 != j8) {
                    if (j9 >= 0 && j8 >= j9 + this.f53h.available()) {
                        return -1;
                    }
                    this.f53h.f(j8);
                    this.f52g = j8;
                }
                if (i9 > this.f53h.available()) {
                    i9 = this.f53h.available();
                }
                int i10 = this.f53h.read(bArr, i8, i9);
                if (i10 >= 0) {
                    this.f52g += i10;
                    return i10;
                }
            } catch (IOException unused) {
            }
            this.f52g = -1L;
            return -1;
        }
    }

    private static class b extends InputStream implements DataInput {

        /* renamed from: k, reason: collision with root package name */
        private static final ByteOrder f55k = ByteOrder.LITTLE_ENDIAN;

        /* renamed from: l, reason: collision with root package name */
        private static final ByteOrder f56l = ByteOrder.BIG_ENDIAN;

        /* renamed from: g, reason: collision with root package name */
        private DataInputStream f57g;

        /* renamed from: h, reason: collision with root package name */
        private ByteOrder f58h;

        /* renamed from: i, reason: collision with root package name */
        final int f59i;

        /* renamed from: j, reason: collision with root package name */
        int f60j;

        public b(InputStream inputStream) throws IOException {
            this(inputStream, ByteOrder.BIG_ENDIAN);
        }

        b(InputStream inputStream, ByteOrder byteOrder) throws IOException {
            this.f58h = ByteOrder.BIG_ENDIAN;
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.f57g = dataInputStream;
            int iAvailable = dataInputStream.available();
            this.f59i = iAvailable;
            this.f60j = 0;
            this.f57g.mark(iAvailable);
            this.f58h = byteOrder;
        }

        public b(byte[] bArr) throws IOException {
            this(new ByteArrayInputStream(bArr));
        }

        public int a() {
            return this.f59i;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return this.f57g.available();
        }

        public int b() {
            return this.f60j;
        }

        public long e() throws IOException {
            return readInt() & 4294967295L;
        }

        public void f(long j8) throws IOException {
            int i8 = this.f60j;
            if (i8 > j8) {
                this.f60j = 0;
                this.f57g.reset();
                this.f57g.mark(this.f59i);
            } else {
                j8 -= i8;
            }
            int i9 = (int) j8;
            if (skipBytes(i9) != i9) {
                throw new IOException("Couldn't seek up to the byteCount");
            }
        }

        public void h(ByteOrder byteOrder) {
            this.f58h = byteOrder;
        }

        @Override // java.io.InputStream
        public synchronized void mark(int i8) {
            this.f57g.mark(i8);
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            this.f60j++;
            return this.f57g.read();
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i8, int i9) throws IOException {
            int i10 = this.f57g.read(bArr, i8, i9);
            this.f60j += i10;
            return i10;
        }

        @Override // java.io.DataInput
        public boolean readBoolean() throws IOException {
            this.f60j++;
            return this.f57g.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() throws IOException {
            int i8 = this.f60j + 1;
            this.f60j = i8;
            if (i8 > this.f59i) {
                throw new EOFException();
            }
            int i9 = this.f57g.read();
            if (i9 >= 0) {
                return (byte) i9;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() throws IOException {
            this.f60j += 2;
            return this.f57g.readChar();
        }

        @Override // java.io.DataInput
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public float readFloat() throws IOException {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) throws IOException {
            int length = this.f60j + bArr.length;
            this.f60j = length;
            if (length > this.f59i) {
                throw new EOFException();
            }
            if (this.f57g.read(bArr, 0, bArr.length) != bArr.length) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i8, int i9) throws IOException {
            int i10 = this.f60j + i9;
            this.f60j = i10;
            if (i10 > this.f59i) {
                throw new EOFException();
            }
            if (this.f57g.read(bArr, i8, i9) != i9) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
        }

        @Override // java.io.DataInput
        public int readInt() throws IOException {
            int i8 = this.f60j + 4;
            this.f60j = i8;
            if (i8 > this.f59i) {
                throw new EOFException();
            }
            int i9 = this.f57g.read();
            int i10 = this.f57g.read();
            int i11 = this.f57g.read();
            int i12 = this.f57g.read();
            if ((i9 | i10 | i11 | i12) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f58h;
            if (byteOrder == f55k) {
                return (i12 << 24) + (i11 << 16) + (i10 << 8) + i9;
            }
            if (byteOrder == f56l) {
                return (i9 << 24) + (i10 << 16) + (i11 << 8) + i12;
            }
            throw new IOException("Invalid byte order: " + this.f58h);
        }

        @Override // java.io.DataInput
        public String readLine() throws IOException {
            Log.d("ExifInterface", "Currently unsupported");
            return null;
        }

        @Override // java.io.DataInput
        public long readLong() throws IOException {
            int i8 = this.f60j + 8;
            this.f60j = i8;
            if (i8 > this.f59i) {
                throw new EOFException();
            }
            int i9 = this.f57g.read();
            int i10 = this.f57g.read();
            int i11 = this.f57g.read();
            int i12 = this.f57g.read();
            int i13 = this.f57g.read();
            int i14 = this.f57g.read();
            int i15 = this.f57g.read();
            int i16 = this.f57g.read();
            if ((i9 | i10 | i11 | i12 | i13 | i14 | i15 | i16) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f58h;
            if (byteOrder == f55k) {
                return (i16 << 56) + (i15 << 48) + (i14 << 40) + (i13 << 32) + (i12 << 24) + (i11 << 16) + (i10 << 8) + i9;
            }
            if (byteOrder == f56l) {
                return (i9 << 56) + (i10 << 48) + (i11 << 40) + (i12 << 32) + (i13 << 24) + (i14 << 16) + (i15 << 8) + i16;
            }
            throw new IOException("Invalid byte order: " + this.f58h);
        }

        @Override // java.io.DataInput
        public short readShort() throws IOException {
            int i8 = this.f60j + 2;
            this.f60j = i8;
            if (i8 > this.f59i) {
                throw new EOFException();
            }
            int i9 = this.f57g.read();
            int i10 = this.f57g.read();
            if ((i9 | i10) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f58h;
            if (byteOrder == f55k) {
                return (short) ((i10 << 8) + i9);
            }
            if (byteOrder == f56l) {
                return (short) ((i9 << 8) + i10);
            }
            throw new IOException("Invalid byte order: " + this.f58h);
        }

        @Override // java.io.DataInput
        public String readUTF() throws IOException {
            this.f60j += 2;
            return this.f57g.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() throws IOException {
            this.f60j++;
            return this.f57g.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() throws IOException {
            int i8 = this.f60j + 2;
            this.f60j = i8;
            if (i8 > this.f59i) {
                throw new EOFException();
            }
            int i9 = this.f57g.read();
            int i10 = this.f57g.read();
            if ((i9 | i10) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f58h;
            if (byteOrder == f55k) {
                return (i10 << 8) + i9;
            }
            if (byteOrder == f56l) {
                return (i9 << 8) + i10;
            }
            throw new IOException("Invalid byte order: " + this.f58h);
        }

        @Override // java.io.DataInput
        public int skipBytes(int i8) throws IOException {
            int iMin = Math.min(i8, this.f59i - this.f60j);
            int iSkipBytes = 0;
            while (iSkipBytes < iMin) {
                iSkipBytes += this.f57g.skipBytes(iMin - iSkipBytes);
            }
            this.f60j += iSkipBytes;
            return iSkipBytes;
        }
    }

    private static class c extends FilterOutputStream {

        /* renamed from: g, reason: collision with root package name */
        final OutputStream f61g;

        /* renamed from: h, reason: collision with root package name */
        private ByteOrder f62h;

        public c(OutputStream outputStream, ByteOrder byteOrder) {
            super(outputStream);
            this.f61g = outputStream;
            this.f62h = byteOrder;
        }

        public void a(ByteOrder byteOrder) {
            this.f62h = byteOrder;
        }

        public void b(int i8) throws IOException {
            this.f61g.write(i8);
        }

        public void e(int i8) throws IOException {
            OutputStream outputStream;
            int i9;
            ByteOrder byteOrder = this.f62h;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.f61g.write((i8 >>> 0) & 255);
                this.f61g.write((i8 >>> 8) & 255);
                this.f61g.write((i8 >>> 16) & 255);
                outputStream = this.f61g;
                i9 = i8 >>> 24;
            } else {
                if (byteOrder != ByteOrder.BIG_ENDIAN) {
                    return;
                }
                this.f61g.write((i8 >>> 24) & 255);
                this.f61g.write((i8 >>> 16) & 255);
                this.f61g.write((i8 >>> 8) & 255);
                outputStream = this.f61g;
                i9 = i8 >>> 0;
            }
            outputStream.write(i9 & 255);
        }

        public void f(short s8) throws IOException {
            OutputStream outputStream;
            int i8;
            ByteOrder byteOrder = this.f62h;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.f61g.write((s8 >>> 0) & 255);
                outputStream = this.f61g;
                i8 = s8 >>> 8;
            } else {
                if (byteOrder != ByteOrder.BIG_ENDIAN) {
                    return;
                }
                this.f61g.write((s8 >>> 8) & 255);
                outputStream = this.f61g;
                i8 = s8 >>> 0;
            }
            outputStream.write(i8 & 255);
        }

        public void h(long j8) throws IOException {
            e((int) j8);
        }

        public void l(int i8) throws IOException {
            f((short) i8);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            this.f61g.write(bArr);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i8, int i9) throws IOException {
            this.f61g.write(bArr, i8, i9);
        }
    }

    private static class d {

        /* renamed from: a, reason: collision with root package name */
        public final int f63a;

        /* renamed from: b, reason: collision with root package name */
        public final int f64b;

        /* renamed from: c, reason: collision with root package name */
        public final long f65c;

        /* renamed from: d, reason: collision with root package name */
        public final byte[] f66d;

        d(int i8, int i9, long j8, byte[] bArr) {
            this.f63a = i8;
            this.f64b = i9;
            this.f65c = j8;
            this.f66d = bArr;
        }

        d(int i8, int i9, byte[] bArr) {
            this(i8, i9, -1L, bArr);
        }

        public static d a(String str) {
            if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
                return new d(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
            }
            byte[] bytes = str.getBytes(a.f19r0);
            return new d(1, bytes.length, bytes);
        }

        public static d b(double[] dArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.X[12] * dArr.length]);
            byteBufferWrap.order(byteOrder);
            for (double d8 : dArr) {
                byteBufferWrap.putDouble(d8);
            }
            return new d(12, dArr.length, byteBufferWrap.array());
        }

        public static d c(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.X[9] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i8 : iArr) {
                byteBufferWrap.putInt(i8);
            }
            return new d(9, iArr.length, byteBufferWrap.array());
        }

        public static d d(f[] fVarArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.X[10] * fVarArr.length]);
            byteBufferWrap.order(byteOrder);
            for (f fVar : fVarArr) {
                byteBufferWrap.putInt((int) fVar.f71a);
                byteBufferWrap.putInt((int) fVar.f72b);
            }
            return new d(10, fVarArr.length, byteBufferWrap.array());
        }

        public static d e(String str) {
            byte[] bytes = (str + (char) 0).getBytes(a.f19r0);
            return new d(2, bytes.length, bytes);
        }

        public static d f(long j8, ByteOrder byteOrder) {
            return g(new long[]{j8}, byteOrder);
        }

        public static d g(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.X[4] * jArr.length]);
            byteBufferWrap.order(byteOrder);
            for (long j8 : jArr) {
                byteBufferWrap.putInt((int) j8);
            }
            return new d(4, jArr.length, byteBufferWrap.array());
        }

        public static d h(f fVar, ByteOrder byteOrder) {
            return i(new f[]{fVar}, byteOrder);
        }

        public static d i(f[] fVarArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.X[5] * fVarArr.length]);
            byteBufferWrap.order(byteOrder);
            for (f fVar : fVarArr) {
                byteBufferWrap.putInt((int) fVar.f71a);
                byteBufferWrap.putInt((int) fVar.f72b);
            }
            return new d(5, fVarArr.length, byteBufferWrap.array());
        }

        public static d j(int i8, ByteOrder byteOrder) {
            return k(new int[]{i8}, byteOrder);
        }

        public static d k(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.X[3] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i8 : iArr) {
                byteBufferWrap.putShort((short) i8);
            }
            return new d(3, iArr.length, byteBufferWrap.array());
        }

        public double l(ByteOrder byteOrder) throws Throwable {
            Object objO = o(byteOrder);
            if (objO == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            }
            if (objO instanceof String) {
                return Double.parseDouble((String) objO);
            }
            if (objO instanceof long[]) {
                if (((long[]) objO).length == 1) {
                    return r5[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objO instanceof int[]) {
                if (((int[]) objO).length == 1) {
                    return r5[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objO instanceof double[]) {
                double[] dArr = (double[]) objO;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objO instanceof f[])) {
                throw new NumberFormatException("Couldn't find a double value");
            }
            f[] fVarArr = (f[]) objO;
            if (fVarArr.length == 1) {
                return fVarArr[0].a();
            }
            throw new NumberFormatException("There are more than one component");
        }

        public int m(ByteOrder byteOrder) throws Throwable {
            Object objO = o(byteOrder);
            if (objO == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            }
            if (objO instanceof String) {
                return Integer.parseInt((String) objO);
            }
            if (objO instanceof long[]) {
                long[] jArr = (long[]) objO;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objO instanceof int[])) {
                throw new NumberFormatException("Couldn't find a integer value");
            }
            int[] iArr = (int[]) objO;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }

        public String n(ByteOrder byteOrder) throws Throwable {
            Object objO = o(byteOrder);
            if (objO == null) {
                return null;
            }
            if (objO instanceof String) {
                return (String) objO;
            }
            StringBuilder sb = new StringBuilder();
            int i8 = 0;
            if (objO instanceof long[]) {
                long[] jArr = (long[]) objO;
                while (i8 < jArr.length) {
                    sb.append(jArr[i8]);
                    i8++;
                    if (i8 != jArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (objO instanceof int[]) {
                int[] iArr = (int[]) objO;
                while (i8 < iArr.length) {
                    sb.append(iArr[i8]);
                    i8++;
                    if (i8 != iArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (objO instanceof double[]) {
                double[] dArr = (double[]) objO;
                while (i8 < dArr.length) {
                    sb.append(dArr[i8]);
                    i8++;
                    if (i8 != dArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (!(objO instanceof f[])) {
                return null;
            }
            f[] fVarArr = (f[]) objO;
            while (i8 < fVarArr.length) {
                sb.append(fVarArr[i8].f71a);
                sb.append('/');
                sb.append(fVarArr[i8].f72b);
                i8++;
                if (i8 != fVarArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }

        /* JADX WARN: Not initialized variable reg: 3, insn: 0x019c: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:152:0x019c */
        /* JADX WARN: Removed duplicated region for block: B:178:0x019f A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        java.lang.Object o(java.nio.ByteOrder r11) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 454
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: a0.a.d.o(java.nio.ByteOrder):java.lang.Object");
        }

        public int p() {
            return a.X[this.f63a] * this.f64b;
        }

        public String toString() {
            return "(" + a.W[this.f63a] + ", data length:" + this.f66d.length + ")";
        }
    }

    static class e {

        /* renamed from: a, reason: collision with root package name */
        public final int f67a;

        /* renamed from: b, reason: collision with root package name */
        public final String f68b;

        /* renamed from: c, reason: collision with root package name */
        public final int f69c;

        /* renamed from: d, reason: collision with root package name */
        public final int f70d;

        e(String str, int i8, int i9) {
            this.f68b = str;
            this.f67a = i8;
            this.f69c = i9;
            this.f70d = -1;
        }

        e(String str, int i8, int i9, int i10) {
            this.f68b = str;
            this.f67a = i8;
            this.f69c = i9;
            this.f70d = i10;
        }

        boolean a(int i8) {
            int i9;
            int i10 = this.f69c;
            if (i10 == 7 || i8 == 7 || i10 == i8 || (i9 = this.f70d) == i8) {
                return true;
            }
            if ((i10 == 4 || i9 == 4) && i8 == 3) {
                return true;
            }
            if ((i10 == 9 || i9 == 9) && i8 == 8) {
                return true;
            }
            return (i10 == 12 || i9 == 12) && i8 == 11;
        }
    }

    private static class f {

        /* renamed from: a, reason: collision with root package name */
        public final long f71a;

        /* renamed from: b, reason: collision with root package name */
        public final long f72b;

        f(double d8) {
            this((long) (d8 * 10000.0d), 10000L);
        }

        f(long j8, long j9) {
            if (j9 == 0) {
                this.f71a = 0L;
                this.f72b = 1L;
            } else {
                this.f71a = j8;
                this.f72b = j9;
            }
        }

        public double a() {
            double d8 = this.f71a;
            double d9 = this.f72b;
            Double.isNaN(d8);
            Double.isNaN(d9);
            return d8 / d9;
        }

        public String toString() {
            return this.f71a + "/" + this.f72b;
        }
    }

    static {
        e[] eVarArr = {new e("NewSubfileType", 254, 4), new e("SubfileType", 255, 4), new e("ImageWidth", 256, 3, 4), new e("ImageLength", 257, 3, 4), new e("BitsPerSample", 258, 3), new e("Compression", 259, 3), new e("PhotometricInterpretation", 262, 3), new e("ImageDescription", 270, 2), new e("Make", 271, 2), new e("Model", 272, 2), new e("StripOffsets", 273, 3, 4), new e("Orientation", 274, 3), new e("SamplesPerPixel", 277, 3), new e("RowsPerStrip", 278, 3, 4), new e("StripByteCounts", ModuleDescriptor.MODULE_VERSION, 3, 4), new e("XResolution", 282, 5), new e("YResolution", 283, 5), new e("PlanarConfiguration", 284, 3), new e("ResolutionUnit", 296, 3), new e("TransferFunction", 301, 3), new e("Software", 305, 2), new e("DateTime", 306, 2), new e("Artist", 315, 2), new e("WhitePoint", 318, 5), new e("PrimaryChromaticities", 319, 5), new e("SubIFDPointer", 330, 4), new e("JPEGInterchangeFormat", 513, 4), new e("JPEGInterchangeFormatLength", 514, 4), new e("YCbCrCoefficients", 529, 5), new e("YCbCrSubSampling", 530, 3), new e("YCbCrPositioning", 531, 3), new e("ReferenceBlackWhite", 532, 5), new e("Copyright", 33432, 2), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("SensorTopBorder", 4, 4), new e("SensorLeftBorder", 5, 4), new e("SensorBottomBorder", 6, 4), new e("SensorRightBorder", 7, 4), new e("ISO", 23, 3), new e("JpgFromRaw", 46, 7), new e("Xmp", 700, 1)};
        Z = eVarArr;
        e[] eVarArr2 = {new e("ExposureTime", 33434, 5), new e("FNumber", 33437, 5), new e("ExposureProgram", 34850, 3), new e("SpectralSensitivity", 34852, 2), new e("PhotographicSensitivity", 34855, 3), new e("OECF", 34856, 7), new e("SensitivityType", 34864, 3), new e("StandardOutputSensitivity", 34865, 4), new e("RecommendedExposureIndex", 34866, 4), new e("ISOSpeed", 34867, 4), new e("ISOSpeedLatitudeyyy", 34868, 4), new e("ISOSpeedLatitudezzz", 34869, 4), new e("ExifVersion", 36864, 2), new e("DateTimeOriginal", 36867, 2), new e("DateTimeDigitized", 36868, 2), new e("OffsetTime", 36880, 2), new e("OffsetTimeOriginal", 36881, 2), new e("OffsetTimeDigitized", 36882, 2), new e("ComponentsConfiguration", 37121, 7), new e("CompressedBitsPerPixel", 37122, 5), new e("ShutterSpeedValue", 37377, 10), new e("ApertureValue", 37378, 5), new e("BrightnessValue", 37379, 10), new e("ExposureBiasValue", 37380, 10), new e("MaxApertureValue", 37381, 5), new e("SubjectDistance", 37382, 5), new e("MeteringMode", 37383, 3), new e("LightSource", 37384, 3), new e("Flash", 37385, 3), new e("FocalLength", 37386, 5), new e("SubjectArea", 37396, 3), new e("MakerNote", 37500, 7), new e("UserComment", 37510, 7), new e("SubSecTime", 37520, 2), new e("SubSecTimeOriginal", 37521, 2), new e("SubSecTimeDigitized", 37522, 2), new e("FlashpixVersion", 40960, 7), new e("ColorSpace", 40961, 3), new e("PixelXDimension", 40962, 3, 4), new e("PixelYDimension", 40963, 3, 4), new e("RelatedSoundFile", 40964, 2), new e("InteroperabilityIFDPointer", 40965, 4), new e("FlashEnergy", 41483, 5), new e("SpatialFrequencyResponse", 41484, 7), new e("FocalPlaneXResolution", 41486, 5), new e("FocalPlaneYResolution", 41487, 5), new e("FocalPlaneResolutionUnit", 41488, 3), new e("SubjectLocation", 41492, 3), new e("ExposureIndex", 41493, 5), new e("SensingMethod", 41495, 3), new e("FileSource", 41728, 7), new e("SceneType", 41729, 7), new e("CFAPattern", 41730, 7), new e("CustomRendered", 41985, 3), new e("ExposureMode", 41986, 3), new e("WhiteBalance", 41987, 3), new e("DigitalZoomRatio", 41988, 5), new e("FocalLengthIn35mmFilm", 41989, 3), new e("SceneCaptureType", 41990, 3), new e("GainControl", 41991, 3), new e("Contrast", 41992, 3), new e("Saturation", 41993, 3), new e("Sharpness", 41994, 3), new e("DeviceSettingDescription", 41995, 7), new e("SubjectDistanceRange", 41996, 3), new e("ImageUniqueID", 42016, 2), new e("CameraOwnerName", 42032, 2), new e("BodySerialNumber", 42033, 2), new e("LensSpecification", 42034, 5), new e("LensMake", 42035, 2), new e("LensModel", 42036, 2), new e("Gamma", 42240, 5), new e("DNGVersion", 50706, 1), new e("DefaultCropSize", 50720, 3, 4)};
        f2a0 = eVarArr2;
        e[] eVarArr3 = {new e("GPSVersionID", 0, 1), new e("GPSLatitudeRef", 1, 2), new e("GPSLatitude", 2, 5, 10), new e("GPSLongitudeRef", 3, 2), new e("GPSLongitude", 4, 5, 10), new e("GPSAltitudeRef", 5, 1), new e("GPSAltitude", 6, 5), new e("GPSTimeStamp", 7, 5), new e("GPSSatellites", 8, 2), new e("GPSStatus", 9, 2), new e("GPSMeasureMode", 10, 2), new e("GPSDOP", 11, 5), new e("GPSSpeedRef", 12, 2), new e("GPSSpeed", 13, 5), new e("GPSTrackRef", 14, 2), new e("GPSTrack", 15, 5), new e("GPSImgDirectionRef", 16, 2), new e("GPSImgDirection", 17, 5), new e("GPSMapDatum", 18, 2), new e("GPSDestLatitudeRef", 19, 2), new e("GPSDestLatitude", 20, 5), new e("GPSDestLongitudeRef", 21, 2), new e("GPSDestLongitude", 22, 5), new e("GPSDestBearingRef", 23, 2), new e("GPSDestBearing", 24, 5), new e("GPSDestDistanceRef", 25, 2), new e("GPSDestDistance", 26, 5), new e("GPSProcessingMethod", 27, 7), new e("GPSAreaInformation", 28, 7), new e("GPSDateStamp", 29, 2), new e("GPSDifferential", 30, 3), new e("GPSHPositioningError", 31, 5)};
        f3b0 = eVarArr3;
        e[] eVarArr4 = {new e("InteroperabilityIndex", 1, 2)};
        f4c0 = eVarArr4;
        e[] eVarArr5 = {new e("NewSubfileType", 254, 4), new e("SubfileType", 255, 4), new e("ThumbnailImageWidth", 256, 3, 4), new e("ThumbnailImageLength", 257, 3, 4), new e("BitsPerSample", 258, 3), new e("Compression", 259, 3), new e("PhotometricInterpretation", 262, 3), new e("ImageDescription", 270, 2), new e("Make", 271, 2), new e("Model", 272, 2), new e("StripOffsets", 273, 3, 4), new e("ThumbnailOrientation", 274, 3), new e("SamplesPerPixel", 277, 3), new e("RowsPerStrip", 278, 3, 4), new e("StripByteCounts", ModuleDescriptor.MODULE_VERSION, 3, 4), new e("XResolution", 282, 5), new e("YResolution", 283, 5), new e("PlanarConfiguration", 284, 3), new e("ResolutionUnit", 296, 3), new e("TransferFunction", 301, 3), new e("Software", 305, 2), new e("DateTime", 306, 2), new e("Artist", 315, 2), new e("WhitePoint", 318, 5), new e("PrimaryChromaticities", 319, 5), new e("SubIFDPointer", 330, 4), new e("JPEGInterchangeFormat", 513, 4), new e("JPEGInterchangeFormatLength", 514, 4), new e("YCbCrCoefficients", 529, 5), new e("YCbCrSubSampling", 530, 3), new e("YCbCrPositioning", 531, 3), new e("ReferenceBlackWhite", 532, 5), new e("Copyright", 33432, 2), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("DNGVersion", 50706, 1), new e("DefaultCropSize", 50720, 3, 4)};
        f5d0 = eVarArr5;
        f6e0 = new e("StripOffsets", 273, 3);
        e[] eVarArr6 = {new e("ThumbnailImage", 256, 7), new e("CameraSettingsIFDPointer", 8224, 4), new e("ImageProcessingIFDPointer", 8256, 4)};
        f7f0 = eVarArr6;
        e[] eVarArr7 = {new e("PreviewImageStart", 257, 4), new e("PreviewImageLength", 258, 4)};
        f8g0 = eVarArr7;
        e[] eVarArr8 = {new e("AspectFrame", 4371, 3)};
        f9h0 = eVarArr8;
        e[] eVarArr9 = {new e("ColorSpace", 55, 3)};
        f10i0 = eVarArr9;
        e[][] eVarArr10 = {eVarArr, eVarArr2, eVarArr3, eVarArr4, eVarArr5, eVarArr, eVarArr6, eVarArr7, eVarArr8, eVarArr9};
        f11j0 = eVarArr10;
        f12k0 = new e[]{new e("SubIFDPointer", 330, 4), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("InteroperabilityIFDPointer", 40965, 4), new e("CameraSettingsIFDPointer", 8224, 1), new e("ImageProcessingIFDPointer", 8256, 1)};
        f13l0 = new e("JPEGInterchangeFormat", 513, 4);
        f14m0 = new e("JPEGInterchangeFormatLength", 514, 4);
        f15n0 = new HashMap[eVarArr10.length];
        f16o0 = new HashMap[eVarArr10.length];
        f17p0 = new HashSet<>(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        f18q0 = new HashMap<>();
        Charset charsetForName = Charset.forName("US-ASCII");
        f19r0 = charsetForName;
        f20s0 = "Exif\u0000\u0000".getBytes(charsetForName);
        f21t0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale);
        U = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale);
        V = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("UTC"));
        int i8 = 0;
        while (true) {
            e[][] eVarArr11 = f11j0;
            if (i8 >= eVarArr11.length) {
                HashMap<Integer, Integer> map = f18q0;
                e[] eVarArr12 = f12k0;
                map.put(Integer.valueOf(eVarArr12[0].f67a), 5);
                map.put(Integer.valueOf(eVarArr12[1].f67a), 1);
                map.put(Integer.valueOf(eVarArr12[2].f67a), 2);
                map.put(Integer.valueOf(eVarArr12[3].f67a), 3);
                map.put(Integer.valueOf(eVarArr12[4].f67a), 7);
                map.put(Integer.valueOf(eVarArr12[5].f67a), 8);
                f22u0 = Pattern.compile(".*[1-9].*");
                f24v0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                f26w0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                f28x0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            f15n0[i8] = new HashMap<>();
            f16o0[i8] = new HashMap<>();
            for (e eVar : eVarArr11[i8]) {
                f15n0[i8].put(Integer.valueOf(eVar.f67a), eVar);
                f16o0[i8].put(eVar.f68b, eVar);
            }
            i8++;
        }
    }

    public a(FileDescriptor fileDescriptor) throws Throwable {
        FileInputStream fileInputStream;
        Throwable th;
        e[][] eVarArr = f11j0;
        this.f36f = new HashMap[eVarArr.length];
        this.f37g = new HashSet(eVarArr.length);
        this.f38h = ByteOrder.BIG_ENDIAN;
        if (fileDescriptor == null) {
            throw new NullPointerException("fileDescriptor cannot be null");
        }
        this.f33c = null;
        this.f31a = null;
        boolean z8 = false;
        if (Build.VERSION.SDK_INT < 21 || !J(fileDescriptor)) {
            this.f32b = null;
        } else {
            this.f32b = fileDescriptor;
            try {
                fileDescriptor = Os.dup(fileDescriptor);
                z8 = true;
            } catch (Exception e8) {
                throw new IOException("Failed to duplicate file descriptor", e8);
            }
        }
        try {
            fileInputStream = new FileInputStream(fileDescriptor);
            try {
                O(fileInputStream);
                d(fileInputStream);
                if (z8) {
                    c(fileDescriptor);
                }
            } catch (Throwable th2) {
                th = th2;
                d(fileInputStream);
                if (z8) {
                    c(fileDescriptor);
                }
                throw th;
            }
        } catch (Throwable th3) {
            fileInputStream = null;
            th = th3;
        }
    }

    public a(InputStream inputStream) throws IOException {
        this(inputStream, 0);
    }

    public a(InputStream inputStream, int i8) throws IOException {
        e[][] eVarArr = f11j0;
        this.f36f = new HashMap[eVarArr.length];
        this.f37g = new HashSet(eVarArr.length);
        this.f38h = ByteOrder.BIG_ENDIAN;
        if (inputStream == null) {
            throw new NullPointerException("inputStream cannot be null");
        }
        this.f31a = null;
        if (i8 == 1) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            if (!C(bufferedInputStream)) {
                Log.w("ExifInterface", "Given data does not follow the structure of an Exif-only data.");
                return;
            }
            this.f35e = true;
            this.f33c = null;
            this.f32b = null;
            inputStream = bufferedInputStream;
        } else {
            if (inputStream instanceof AssetManager.AssetInputStream) {
                this.f33c = (AssetManager.AssetInputStream) inputStream;
            } else {
                if (inputStream instanceof FileInputStream) {
                    FileInputStream fileInputStream = (FileInputStream) inputStream;
                    if (J(fileInputStream.getFD())) {
                        this.f33c = null;
                        this.f32b = fileInputStream.getFD();
                    }
                }
                this.f33c = null;
            }
            this.f32b = null;
        }
        O(inputStream);
    }

    public a(String str) throws Throwable {
        e[][] eVarArr = f11j0;
        this.f36f = new HashMap[eVarArr.length];
        this.f37g = new HashSet(eVarArr.length);
        this.f38h = ByteOrder.BIG_ENDIAN;
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        B(str);
    }

    private void A(b bVar, HashMap map) throws IOException {
        d dVar = (d) map.get("StripOffsets");
        d dVar2 = (d) map.get("StripByteCounts");
        if (dVar == null || dVar2 == null) {
            return;
        }
        long[] jArrE = e(dVar.o(this.f38h));
        long[] jArrE2 = e(dVar2.o(this.f38h));
        if (jArrE == null || jArrE.length == 0) {
            Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
            return;
        }
        if (jArrE2 == null || jArrE2.length == 0) {
            Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
            return;
        }
        if (jArrE.length != jArrE2.length) {
            Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
            return;
        }
        long j8 = 0;
        for (long j9 : jArrE2) {
            j8 += j9;
        }
        int i8 = (int) j8;
        byte[] bArr = new byte[i8];
        int i9 = 1;
        this.f41k = true;
        this.f40j = true;
        this.f39i = true;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < jArrE.length) {
            int i13 = (int) jArrE[i10];
            int i14 = (int) jArrE2[i10];
            if (i10 < jArrE.length - i9 && i13 + i14 != jArrE[i10 + 1]) {
                this.f41k = false;
            }
            int i15 = i13 - i11;
            if (i15 < 0) {
                Log.d("ExifInterface", "Invalid strip offset value");
                return;
            }
            long j10 = i15;
            if (bVar.skip(j10) != j10) {
                Log.d("ExifInterface", "Failed to skip " + i15 + " bytes.");
                return;
            }
            int i16 = i11 + i15;
            byte[] bArr2 = new byte[i14];
            if (bVar.read(bArr2) != i14) {
                Log.d("ExifInterface", "Failed to read " + i14 + " bytes.");
                return;
            }
            i11 = i16 + i14;
            System.arraycopy(bArr2, 0, bArr, i12, i14);
            i12 += i14;
            i10++;
            i9 = 1;
        }
        this.f44n = bArr;
        if (this.f41k) {
            this.f42l = (int) jArrE[0];
            this.f43m = i8;
        }
    }

    private void B(String str) throws Throwable {
        FileInputStream fileInputStream;
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        FileInputStream fileInputStream2 = null;
        this.f33c = null;
        this.f31a = str;
        try {
            fileInputStream = new FileInputStream(str);
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (J(fileInputStream.getFD())) {
                this.f32b = fileInputStream.getFD();
            } else {
                this.f32b = null;
            }
            O(fileInputStream);
            d(fileInputStream);
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            d(fileInputStream2);
            throw th;
        }
    }

    private static boolean C(BufferedInputStream bufferedInputStream) throws IOException {
        byte[] bArr = f20s0;
        bufferedInputStream.mark(bArr.length);
        byte[] bArr2 = new byte[bArr.length];
        bufferedInputStream.read(bArr2);
        bufferedInputStream.reset();
        int i8 = 0;
        while (true) {
            byte[] bArr3 = f20s0;
            if (i8 >= bArr3.length) {
                return true;
            }
            if (bArr2[i8] != bArr3[i8]) {
                return false;
            }
            i8++;
        }
    }

    private boolean D(byte[] bArr) throws Throwable {
        b bVar;
        long length;
        byte[] bArr2;
        b bVar2 = null;
        try {
            try {
                bVar = new b(bArr);
                try {
                    length = bVar.readInt();
                    bArr2 = new byte[4];
                    bVar.read(bArr2);
                } catch (Exception e8) {
                    e = e8;
                    bVar2 = bVar;
                    if (f23v) {
                        Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                    }
                    if (bVar2 != null) {
                        bVar2.close();
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    bVar2 = bVar;
                    if (bVar2 != null) {
                        bVar2.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e9) {
            e = e9;
        }
        if (!Arrays.equals(bArr2, C)) {
            bVar.close();
            return false;
        }
        long j8 = 16;
        if (length == 1) {
            length = bVar.readLong();
            if (length < 16) {
                bVar.close();
                return false;
            }
        } else {
            j8 = 8;
        }
        if (length > bArr.length) {
            length = bArr.length;
        }
        long j9 = length - j8;
        if (j9 < 8) {
            bVar.close();
            return false;
        }
        byte[] bArr3 = new byte[4];
        boolean z8 = false;
        boolean z9 = false;
        for (long j10 = 0; j10 < j9 / 4; j10++) {
            if (bVar.read(bArr3) != 4) {
                bVar.close();
                return false;
            }
            if (j10 != 1) {
                if (Arrays.equals(bArr3, D)) {
                    z8 = true;
                } else if (Arrays.equals(bArr3, E)) {
                    z9 = true;
                }
                if (z8 && z9) {
                    bVar.close();
                    return true;
                }
            }
        }
        bVar.close();
        return false;
    }

    private static boolean E(byte[] bArr) throws IOException {
        int i8 = 0;
        while (true) {
            byte[] bArr2 = B;
            if (i8 >= bArr2.length) {
                return true;
            }
            if (bArr[i8] != bArr2[i8]) {
                return false;
            }
            i8++;
        }
    }

    private boolean F(byte[] bArr) throws Throwable {
        b bVar;
        b bVar2 = null;
        try {
            bVar = new b(bArr);
        } catch (Exception unused) {
        } catch (Throwable th) {
            th = th;
        }
        try {
            ByteOrder byteOrderR = R(bVar);
            this.f38h = byteOrderR;
            bVar.h(byteOrderR);
            short s8 = bVar.readShort();
            boolean z8 = s8 == 20306 || s8 == 21330;
            bVar.close();
            return z8;
        } catch (Exception unused2) {
            bVar2 = bVar;
            if (bVar2 != null) {
                bVar2.close();
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
            bVar2 = bVar;
            if (bVar2 != null) {
                bVar2.close();
            }
            throw th;
        }
    }

    private boolean G(byte[] bArr) throws IOException {
        int i8 = 0;
        while (true) {
            byte[] bArr2 = H;
            if (i8 >= bArr2.length) {
                return true;
            }
            if (bArr[i8] != bArr2[i8]) {
                return false;
            }
            i8++;
        }
    }

    private boolean H(byte[] bArr) throws IOException {
        byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
        for (int i8 = 0; i8 < bytes.length; i8++) {
            if (bArr[i8] != bytes[i8]) {
                return false;
            }
        }
        return true;
    }

    private boolean I(byte[] bArr) throws Throwable {
        b bVar;
        b bVar2 = null;
        try {
            bVar = new b(bArr);
        } catch (Exception unused) {
        } catch (Throwable th) {
            th = th;
        }
        try {
            ByteOrder byteOrderR = R(bVar);
            this.f38h = byteOrderR;
            bVar.h(byteOrderR);
            boolean z8 = bVar.readShort() == 85;
            bVar.close();
            return z8;
        } catch (Exception unused2) {
            bVar2 = bVar;
            if (bVar2 != null) {
                bVar2.close();
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
            bVar2 = bVar;
            if (bVar2 != null) {
                bVar2.close();
            }
            throw th;
        }
    }

    private static boolean J(FileDescriptor fileDescriptor) {
        if (Build.VERSION.SDK_INT >= 21) {
            try {
                Os.lseek(fileDescriptor, 0L, OsConstants.SEEK_CUR);
                return true;
            } catch (Exception unused) {
                if (f23v) {
                    Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
                }
            }
        }
        return false;
    }

    private boolean K(HashMap map) throws IOException {
        d dVar;
        int iM;
        d dVar2 = (d) map.get("BitsPerSample");
        if (dVar2 != null) {
            int[] iArr = (int[]) dVar2.o(this.f38h);
            int[] iArr2 = f29y;
            if (Arrays.equals(iArr2, iArr)) {
                return true;
            }
            if (this.f34d == 3 && (dVar = (d) map.get("PhotometricInterpretation")) != null && (((iM = dVar.m(this.f38h)) == 1 && Arrays.equals(iArr, A)) || (iM == 6 && Arrays.equals(iArr, iArr2)))) {
                return true;
            }
        }
        if (!f23v) {
            return false;
        }
        Log.d("ExifInterface", "Unsupported data type value");
        return false;
    }

    private boolean L() {
        int i8 = this.f34d;
        return i8 == 4 || i8 == 13 || i8 == 14;
    }

    private boolean M(HashMap map) throws IOException {
        d dVar = (d) map.get("ImageLength");
        d dVar2 = (d) map.get("ImageWidth");
        if (dVar == null || dVar2 == null) {
            return false;
        }
        return dVar.m(this.f38h) <= 512 && dVar2.m(this.f38h) <= 512;
    }

    private boolean N(byte[] bArr) throws IOException {
        int i8 = 0;
        while (true) {
            byte[] bArr2 = L;
            if (i8 >= bArr2.length) {
                int i9 = 0;
                while (true) {
                    byte[] bArr3 = M;
                    if (i9 >= bArr3.length) {
                        return true;
                    }
                    if (bArr[L.length + i9 + 4] != bArr3[i9]) {
                        return false;
                    }
                    i9++;
                }
            } else {
                if (bArr[i8] != bArr2[i8]) {
                    return false;
                }
                i8++;
            }
        }
    }

    private void O(InputStream inputStream) {
        if (inputStream == null) {
            throw new NullPointerException("inputstream shouldn't be null");
        }
        for (int i8 = 0; i8 < f11j0.length; i8++) {
            try {
                try {
                    this.f36f[i8] = new HashMap<>();
                } catch (IOException e8) {
                    boolean z8 = f23v;
                    if (z8) {
                        Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e8);
                    }
                    a();
                    if (!z8) {
                        return;
                    }
                }
            } finally {
                a();
                if (f23v) {
                    Q();
                }
            }
        }
        if (!this.f35e) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.f34d = o(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        b bVar = new b(inputStream);
        if (this.f35e) {
            u(bVar);
        } else {
            switch (this.f34d) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 5:
                case 6:
                case 8:
                case 11:
                    s(bVar);
                    break;
                case 4:
                    n(bVar, 0, 0);
                    a();
                    if (f23v) {
                        Q();
                        return;
                    }
                    return;
                case 7:
                    p(bVar);
                    break;
                case 9:
                    r(bVar);
                    a();
                    if (f23v) {
                        Q();
                        return;
                    }
                    return;
                case 10:
                    t(bVar);
                    a();
                    if (f23v) {
                        Q();
                        return;
                    }
                    return;
                case 12:
                    m(bVar);
                    break;
                case 13:
                    q(bVar);
                    a();
                    if (f23v) {
                        Q();
                        return;
                    }
                    return;
                case 14:
                    x(bVar);
                    a();
                    if (f23v) {
                        Q();
                        return;
                    }
                    return;
            }
        }
        bVar.f(this.f46p);
        b0(bVar);
    }

    private void P(b bVar, int i8) throws IOException {
        ByteOrder byteOrderR = R(bVar);
        this.f38h = byteOrderR;
        bVar.h(byteOrderR);
        int unsignedShort = bVar.readUnsignedShort();
        int i9 = this.f34d;
        if (i9 != 7 && i9 != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i10 = bVar.readInt();
        if (i10 < 8 || i10 >= i8) {
            throw new IOException("Invalid first Ifd offset: " + i10);
        }
        int i11 = i10 - 8;
        if (i11 <= 0 || bVar.skipBytes(i11) == i11) {
            return;
        }
        throw new IOException("Couldn't jump to first Ifd: " + i11);
    }

    private void Q() {
        for (int i8 = 0; i8 < this.f36f.length; i8++) {
            Log.d("ExifInterface", "The size of tag group[" + i8 + "]: " + this.f36f[i8].size());
            for (Map.Entry<String, d> entry : this.f36f[i8].entrySet()) {
                d value = entry.getValue();
                Log.d("ExifInterface", "tagName: " + entry.getKey() + ", tagType: " + value.toString() + ", tagValue: '" + value.n(this.f38h) + "'");
            }
        }
    }

    private ByteOrder R(b bVar) throws IOException {
        short s8 = bVar.readShort();
        if (s8 == 18761) {
            if (f23v) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s8 == 19789) {
            if (f23v) {
                Log.d("ExifInterface", "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s8));
    }

    private void S(byte[] bArr, int i8) throws IOException {
        b bVar = new b(bArr);
        P(bVar, bArr.length);
        T(bVar, i8);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void T(a0.a.b r30, int r31) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 995
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a0.a.T(a0.a$b, int):void");
    }

    private void U(String str) {
        for (int i8 = 0; i8 < f11j0.length; i8++) {
            this.f36f[i8].remove(str);
        }
    }

    private void V(b bVar, int i8) throws Throwable {
        d dVar = this.f36f[i8].get("ImageLength");
        d dVar2 = this.f36f[i8].get("ImageWidth");
        if (dVar == null || dVar2 == null) {
            d dVar3 = this.f36f[i8].get("JPEGInterchangeFormat");
            d dVar4 = this.f36f[i8].get("JPEGInterchangeFormatLength");
            if (dVar3 == null || dVar4 == null) {
                return;
            }
            int iM = dVar3.m(this.f38h);
            int iM2 = dVar3.m(this.f38h);
            bVar.f(iM);
            byte[] bArr = new byte[iM2];
            bVar.read(bArr);
            n(new b(bArr), iM, i8);
        }
    }

    private void X(InputStream inputStream, OutputStream outputStream) throws IOException {
        if (f23v) {
            Log.d("ExifInterface", "saveJpegAttributes starting with (inputStream: " + inputStream + ", outputStream: " + outputStream + ")");
        }
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        c cVar = new c(outputStream, ByteOrder.BIG_ENDIAN);
        if (dataInputStream.readByte() != -1) {
            throw new IOException("Invalid marker");
        }
        cVar.b(-1);
        if (dataInputStream.readByte() != -40) {
            throw new IOException("Invalid marker");
        }
        cVar.b(-40);
        d dVarRemove = null;
        if (j("Xmp") != null && this.f51u) {
            dVarRemove = this.f36f[0].remove("Xmp");
        }
        cVar.b(-1);
        cVar.b(-31);
        g0(cVar);
        if (dVarRemove != null) {
            this.f36f[0].put("Xmp", dVarRemove);
        }
        byte[] bArr = new byte[4096];
        while (dataInputStream.readByte() == -1) {
            byte b8 = dataInputStream.readByte();
            if (b8 == -39 || b8 == -38) {
                cVar.b(-1);
                cVar.b(b8);
                f(dataInputStream, cVar);
                return;
            }
            if (b8 != -31) {
                cVar.b(-1);
                cVar.b(b8);
                int unsignedShort = dataInputStream.readUnsignedShort();
                cVar.l(unsignedShort);
                int i8 = unsignedShort - 2;
                if (i8 < 0) {
                    throw new IOException("Invalid length");
                }
                while (i8 > 0) {
                    int i9 = dataInputStream.read(bArr, 0, Math.min(i8, 4096));
                    if (i9 >= 0) {
                        cVar.write(bArr, 0, i9);
                        i8 -= i9;
                    }
                }
            } else {
                int unsignedShort2 = dataInputStream.readUnsignedShort() - 2;
                if (unsignedShort2 < 0) {
                    throw new IOException("Invalid length");
                }
                byte[] bArr2 = new byte[6];
                if (unsignedShort2 >= 6) {
                    if (dataInputStream.read(bArr2) != 6) {
                        throw new IOException("Invalid exif");
                    }
                    if (Arrays.equals(bArr2, f20s0)) {
                        int i10 = unsignedShort2 - 6;
                        if (dataInputStream.skipBytes(i10) != i10) {
                            throw new IOException("Invalid length");
                        }
                    }
                }
                cVar.b(-1);
                cVar.b(b8);
                cVar.l(unsignedShort2 + 2);
                if (unsignedShort2 >= 6) {
                    unsignedShort2 -= 6;
                    cVar.write(bArr2);
                }
                while (unsignedShort2 > 0) {
                    int i11 = dataInputStream.read(bArr, 0, Math.min(unsignedShort2, 4096));
                    if (i11 >= 0) {
                        cVar.write(bArr, 0, i11);
                        unsignedShort2 -= i11;
                    }
                }
            }
        }
        throw new IOException("Invalid marker");
    }

    private void Y(InputStream inputStream, OutputStream outputStream) throws Throwable {
        if (f23v) {
            Log.d("ExifInterface", "savePngAttributes starting with (inputStream: " + inputStream + ", outputStream: " + outputStream + ")");
        }
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        c cVar = new c(outputStream, byteOrder);
        byte[] bArr = H;
        g(dataInputStream, cVar, bArr.length);
        int i8 = this.f46p;
        if (i8 == 0) {
            int i9 = dataInputStream.readInt();
            cVar.e(i9);
            g(dataInputStream, cVar, i9 + 4 + 4);
        } else {
            g(dataInputStream, cVar, ((i8 - bArr.length) - 4) - 4);
            dataInputStream.skipBytes(dataInputStream.readInt() + 4 + 4);
        }
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                c cVar2 = new c(byteArrayOutputStream2, byteOrder);
                g0(cVar2);
                byte[] byteArray = ((ByteArrayOutputStream) cVar2.f61g).toByteArray();
                cVar.write(byteArray);
                CRC32 crc32 = new CRC32();
                crc32.update(byteArray, 4, byteArray.length - 4);
                cVar.e((int) crc32.getValue());
                d(byteArrayOutputStream2);
                f(dataInputStream, cVar);
            } catch (Throwable th) {
                th = th;
                byteArrayOutputStream = byteArrayOutputStream2;
                d(byteArrayOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x01a3 A[Catch: all -> 0x01e2, Exception -> 0x01e5, TryCatch #4 {Exception -> 0x01e5, all -> 0x01e2, blocks: (B:7:0x004d, B:9:0x0056, B:10:0x006a, B:65:0x01c2, B:11:0x006f, B:13:0x0077, B:15:0x0083, B:17:0x008b, B:19:0x008f, B:23:0x00a2, B:25:0x00ad, B:26:0x00b2, B:29:0x00c0, B:30:0x00c4, B:31:0x00cc, B:33:0x00d4, B:35:0x00dc, B:37:0x00e4, B:39:0x00e8, B:41:0x00f3, B:43:0x00fe, B:45:0x0106, B:57:0x0151, B:59:0x01a3, B:60:0x01ab, B:64:0x01bd, B:61:0x01af, B:63:0x01b7, B:46:0x0115, B:47:0x011c, B:48:0x011d, B:50:0x0125, B:52:0x012b, B:53:0x0144, B:54:0x014b, B:68:0x01da, B:69:0x01e1), top: B:85:0x004d }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01af A[Catch: all -> 0x01e2, Exception -> 0x01e5, TryCatch #4 {Exception -> 0x01e5, all -> 0x01e2, blocks: (B:7:0x004d, B:9:0x0056, B:10:0x006a, B:65:0x01c2, B:11:0x006f, B:13:0x0077, B:15:0x0083, B:17:0x008b, B:19:0x008f, B:23:0x00a2, B:25:0x00ad, B:26:0x00b2, B:29:0x00c0, B:30:0x00c4, B:31:0x00cc, B:33:0x00d4, B:35:0x00dc, B:37:0x00e4, B:39:0x00e8, B:41:0x00f3, B:43:0x00fe, B:45:0x0106, B:57:0x0151, B:59:0x01a3, B:60:0x01ab, B:64:0x01bd, B:61:0x01af, B:63:0x01b7, B:46:0x0115, B:47:0x011c, B:48:0x011d, B:50:0x0125, B:52:0x012b, B:53:0x0144, B:54:0x014b, B:68:0x01da, B:69:0x01e1), top: B:85:0x004d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void Z(java.io.InputStream r21, java.io.OutputStream r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 505
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a0.a.Z(java.io.InputStream, java.io.OutputStream):void");
    }

    private void a() {
        String strJ = j("DateTimeOriginal");
        if (strJ != null && j("DateTime") == null) {
            this.f36f[0].put("DateTime", d.e(strJ));
        }
        if (j("ImageWidth") == null) {
            this.f36f[0].put("ImageWidth", d.f(0L, this.f38h));
        }
        if (j("ImageLength") == null) {
            this.f36f[0].put("ImageLength", d.f(0L, this.f38h));
        }
        if (j("Orientation") == null) {
            this.f36f[0].put("Orientation", d.f(0L, this.f38h));
        }
        if (j("LightSource") == null) {
            this.f36f[1].put("LightSource", d.f(0L, this.f38h));
        }
    }

    private static String b(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b8 : bArr) {
            sb.append(String.format("%02x", Byte.valueOf(b8)));
        }
        return sb.toString();
    }

    private void b0(b bVar) throws Throwable {
        HashMap<String, d> map = this.f36f[4];
        d dVar = map.get("Compression");
        if (dVar != null) {
            int iM = dVar.m(this.f38h);
            this.f45o = iM;
            if (iM != 1) {
                if (iM != 6) {
                    if (iM != 7) {
                        return;
                    }
                }
            }
            if (K(map)) {
                A(bVar, map);
                return;
            }
            return;
        }
        this.f45o = 6;
        z(bVar, map);
    }

    private static void c(FileDescriptor fileDescriptor) {
        String str;
        if (Build.VERSION.SDK_INT >= 21) {
            try {
                Os.close(fileDescriptor);
                return;
            } catch (Exception unused) {
                str = "Error closing fd.";
            }
        } else {
            str = "closeFileDescriptor is called in API < 21, which must be wrong.";
        }
        Log.e("ExifInterface", str);
    }

    private static boolean c0(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null || bArr.length < bArr2.length) {
            return false;
        }
        for (int i8 = 0; i8 < bArr2.length; i8++) {
            if (bArr[i8] != bArr2[i8]) {
                return false;
            }
        }
        return true;
    }

    private static void d(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e8) {
                throw e8;
            } catch (Exception unused) {
            }
        }
    }

    private void d0(int i8, int i9) throws Throwable {
        String str;
        if (this.f36f[i8].isEmpty() || this.f36f[i9].isEmpty()) {
            if (f23v) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        d dVar = this.f36f[i8].get("ImageLength");
        d dVar2 = this.f36f[i8].get("ImageWidth");
        d dVar3 = this.f36f[i9].get("ImageLength");
        d dVar4 = this.f36f[i9].get("ImageWidth");
        if (dVar == null || dVar2 == null) {
            if (!f23v) {
                return;
            } else {
                str = "First image does not contain valid size information";
            }
        } else {
            if (dVar3 != null && dVar4 != null) {
                int iM = dVar.m(this.f38h);
                int iM2 = dVar2.m(this.f38h);
                int iM3 = dVar3.m(this.f38h);
                int iM4 = dVar4.m(this.f38h);
                if (iM >= iM3 || iM2 >= iM4) {
                    return;
                }
                HashMap<String, d>[] mapArr = this.f36f;
                HashMap<String, d> map = mapArr[i8];
                mapArr[i8] = mapArr[i9];
                mapArr[i9] = map;
                return;
            }
            if (!f23v) {
                return;
            } else {
                str = "Second image does not contain valid size information";
            }
        }
        Log.d("ExifInterface", str);
    }

    private static long[] e(Object obj) {
        if (!(obj instanceof int[])) {
            if (obj instanceof long[]) {
                return (long[]) obj;
            }
            return null;
        }
        int[] iArr = (int[]) obj;
        long[] jArr = new long[iArr.length];
        for (int i8 = 0; i8 < iArr.length; i8++) {
            jArr[i8] = iArr[i8];
        }
        return jArr;
    }

    private void e0(b bVar, int i8) throws Throwable {
        StringBuilder sb;
        String string;
        d dVarJ;
        d dVarJ2;
        d dVar = this.f36f[i8].get("DefaultCropSize");
        d dVar2 = this.f36f[i8].get("SensorTopBorder");
        d dVar3 = this.f36f[i8].get("SensorLeftBorder");
        d dVar4 = this.f36f[i8].get("SensorBottomBorder");
        d dVar5 = this.f36f[i8].get("SensorRightBorder");
        if (dVar == null) {
            if (dVar2 == null || dVar3 == null || dVar4 == null || dVar5 == null) {
                V(bVar, i8);
                return;
            }
            int iM = dVar2.m(this.f38h);
            int iM2 = dVar4.m(this.f38h);
            int iM3 = dVar5.m(this.f38h);
            int iM4 = dVar3.m(this.f38h);
            if (iM2 <= iM || iM3 <= iM4) {
                return;
            }
            d dVarJ3 = d.j(iM2 - iM, this.f38h);
            d dVarJ4 = d.j(iM3 - iM4, this.f38h);
            this.f36f[i8].put("ImageLength", dVarJ3);
            this.f36f[i8].put("ImageWidth", dVarJ4);
            return;
        }
        if (dVar.f63a == 5) {
            f[] fVarArr = (f[]) dVar.o(this.f38h);
            if (fVarArr != null && fVarArr.length == 2) {
                dVarJ = d.h(fVarArr[0], this.f38h);
                dVarJ2 = d.h(fVarArr[1], this.f38h);
                this.f36f[i8].put("ImageWidth", dVarJ);
                this.f36f[i8].put("ImageLength", dVarJ2);
                return;
            }
            sb = new StringBuilder();
            sb.append("Invalid crop size values. cropSize=");
            string = Arrays.toString(fVarArr);
            sb.append(string);
            Log.w("ExifInterface", sb.toString());
        }
        int[] iArr = (int[]) dVar.o(this.f38h);
        if (iArr != null && iArr.length == 2) {
            dVarJ = d.j(iArr[0], this.f38h);
            dVarJ2 = d.j(iArr[1], this.f38h);
            this.f36f[i8].put("ImageWidth", dVarJ);
            this.f36f[i8].put("ImageLength", dVarJ2);
            return;
        }
        sb = new StringBuilder();
        sb.append("Invalid crop size values. cropSize=");
        string = Arrays.toString(iArr);
        sb.append(string);
        Log.w("ExifInterface", sb.toString());
    }

    private static int f(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        int i8 = 0;
        while (true) {
            int i9 = inputStream.read(bArr);
            if (i9 == -1) {
                return i8;
            }
            i8 += i9;
            outputStream.write(bArr, 0, i9);
        }
    }

    private void f0() throws Throwable {
        d0(0, 5);
        d0(0, 4);
        d0(5, 4);
        d dVar = this.f36f[1].get("PixelXDimension");
        d dVar2 = this.f36f[1].get("PixelYDimension");
        if (dVar != null && dVar2 != null) {
            this.f36f[0].put("ImageWidth", dVar);
            this.f36f[0].put("ImageLength", dVar2);
        }
        if (this.f36f[4].isEmpty() && M(this.f36f[5])) {
            HashMap<String, d>[] mapArr = this.f36f;
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap<>();
        }
        if (M(this.f36f[4])) {
            return;
        }
        Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
    }

    private static void g(InputStream inputStream, OutputStream outputStream, int i8) throws IOException {
        byte[] bArr = new byte[8192];
        while (i8 > 0) {
            int iMin = Math.min(i8, 8192);
            int i9 = inputStream.read(bArr, 0, iMin);
            if (i9 != iMin) {
                throw new IOException("Failed to copy the given amount of bytes from the inputstream to the output stream.");
            }
            i8 -= i9;
            outputStream.write(bArr, 0, i9);
        }
    }

    private int g0(c cVar) throws IOException {
        e[][] eVarArr = f11j0;
        int[] iArr = new int[eVarArr.length];
        int[] iArr2 = new int[eVarArr.length];
        for (e eVar : f12k0) {
            U(eVar.f68b);
        }
        U(f13l0.f68b);
        U(f14m0.f68b);
        for (int i8 = 0; i8 < f11j0.length; i8++) {
            for (Object obj : this.f36f[i8].entrySet().toArray()) {
                Map.Entry entry = (Map.Entry) obj;
                if (entry.getValue() == null) {
                    this.f36f[i8].remove(entry.getKey());
                }
            }
        }
        if (!this.f36f[1].isEmpty()) {
            this.f36f[0].put(f12k0[1].f68b, d.f(0L, this.f38h));
        }
        if (!this.f36f[2].isEmpty()) {
            this.f36f[0].put(f12k0[2].f68b, d.f(0L, this.f38h));
        }
        if (!this.f36f[3].isEmpty()) {
            this.f36f[1].put(f12k0[3].f68b, d.f(0L, this.f38h));
        }
        if (this.f39i) {
            this.f36f[4].put(f13l0.f68b, d.f(0L, this.f38h));
            this.f36f[4].put(f14m0.f68b, d.f(this.f43m, this.f38h));
        }
        for (int i9 = 0; i9 < f11j0.length; i9++) {
            Iterator<Map.Entry<String, d>> it = this.f36f[i9].entrySet().iterator();
            int i10 = 0;
            while (it.hasNext()) {
                int iP = it.next().getValue().p();
                if (iP > 4) {
                    i10 += iP;
                }
            }
            iArr2[i9] = iArr2[i9] + i10;
        }
        int size = 8;
        for (int i11 = 0; i11 < f11j0.length; i11++) {
            if (!this.f36f[i11].isEmpty()) {
                iArr[i11] = size;
                size += (this.f36f[i11].size() * 12) + 2 + 4 + iArr2[i11];
            }
        }
        if (this.f39i) {
            this.f36f[4].put(f13l0.f68b, d.f(size, this.f38h));
            this.f42l = size;
            size += this.f43m;
        }
        if (this.f34d == 4) {
            size += 8;
        }
        if (f23v) {
            for (int i12 = 0; i12 < f11j0.length; i12++) {
                Log.d("ExifInterface", String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", Integer.valueOf(i12), Integer.valueOf(iArr[i12]), Integer.valueOf(this.f36f[i12].size()), Integer.valueOf(iArr2[i12]), Integer.valueOf(size)));
            }
        }
        if (!this.f36f[1].isEmpty()) {
            this.f36f[0].put(f12k0[1].f68b, d.f(iArr[1], this.f38h));
        }
        if (!this.f36f[2].isEmpty()) {
            this.f36f[0].put(f12k0[2].f68b, d.f(iArr[2], this.f38h));
        }
        if (!this.f36f[3].isEmpty()) {
            this.f36f[1].put(f12k0[3].f68b, d.f(iArr[3], this.f38h));
        }
        int i13 = this.f34d;
        if (i13 == 4) {
            cVar.l(size);
            cVar.write(f20s0);
        } else if (i13 == 13) {
            cVar.e(size);
            cVar.write(I);
        } else if (i13 == 14) {
            cVar.write(N);
            cVar.e(size);
        }
        cVar.f(this.f38h == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        cVar.a(this.f38h);
        cVar.l(42);
        cVar.h(8L);
        for (int i14 = 0; i14 < f11j0.length; i14++) {
            if (!this.f36f[i14].isEmpty()) {
                cVar.l(this.f36f[i14].size());
                int size2 = iArr[i14] + 2 + (this.f36f[i14].size() * 12) + 4;
                for (Map.Entry<String, d> entry2 : this.f36f[i14].entrySet()) {
                    int i15 = f16o0[i14].get(entry2.getKey()).f67a;
                    d value = entry2.getValue();
                    int iP2 = value.p();
                    cVar.l(i15);
                    cVar.l(value.f63a);
                    cVar.e(value.f64b);
                    if (iP2 > 4) {
                        cVar.h(size2);
                        size2 += iP2;
                    } else {
                        cVar.write(value.f66d);
                        if (iP2 < 4) {
                            while (iP2 < 4) {
                                cVar.b(0);
                                iP2++;
                            }
                        }
                    }
                }
                if (i14 != 0 || this.f36f[4].isEmpty()) {
                    cVar.h(0L);
                } else {
                    cVar.h(iArr[4]);
                }
                Iterator<Map.Entry<String, d>> it2 = this.f36f[i14].entrySet().iterator();
                while (it2.hasNext()) {
                    byte[] bArr = it2.next().getValue().f66d;
                    if (bArr.length > 4) {
                        cVar.write(bArr, 0, bArr.length);
                    }
                }
            }
        }
        if (this.f39i) {
            cVar.write(w());
        }
        if (this.f34d == 14 && size % 2 == 1) {
            cVar.b(0);
        }
        cVar.a(ByteOrder.BIG_ENDIAN);
        return size;
    }

    private void h(b bVar, c cVar, byte[] bArr, byte[] bArr2) throws IOException {
        String str;
        while (true) {
            byte[] bArr3 = new byte[4];
            if (bVar.read(bArr3) != 4) {
                StringBuilder sb = new StringBuilder();
                sb.append("Encountered invalid length while copying WebP chunks up tochunk type ");
                Charset charset = f19r0;
                sb.append(new String(bArr, charset));
                if (bArr2 == null) {
                    str = "";
                } else {
                    str = " or " + new String(bArr2, charset);
                }
                sb.append(str);
                throw new IOException(sb.toString());
            }
            i(bVar, cVar, bArr3);
            if (Arrays.equals(bArr3, bArr)) {
                return;
            }
            if (bArr2 != null && Arrays.equals(bArr3, bArr2)) {
                return;
            }
        }
    }

    private void i(b bVar, c cVar, byte[] bArr) throws IOException {
        int i8 = bVar.readInt();
        cVar.write(bArr);
        cVar.e(i8);
        if (i8 % 2 == 1) {
            i8++;
        }
        g(bVar, cVar, i8);
    }

    private d l(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str)) {
            if (f23v) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        for (int i8 = 0; i8 < f11j0.length; i8++) {
            d dVar = this.f36f[i8].get(str);
            if (dVar != null) {
                return dVar;
            }
        }
        return null;
    }

    private void m(b bVar) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                mediaMetadataRetriever.setDataSource(new C0002a(bVar));
            } else {
                FileDescriptor fileDescriptor = this.f32b;
                if (fileDescriptor != null) {
                    mediaMetadataRetriever.setDataSource(fileDescriptor);
                } else {
                    String str = this.f31a;
                    if (str == null) {
                        return;
                    } else {
                        mediaMetadataRetriever.setDataSource(str);
                    }
                }
            }
            String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(33);
            String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(34);
            String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(26);
            String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(17);
            String strExtractMetadata7 = null;
            if ("yes".equals(strExtractMetadata5)) {
                strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(29);
                strExtractMetadata = mediaMetadataRetriever.extractMetadata(30);
                strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(31);
            } else if ("yes".equals(strExtractMetadata6)) {
                strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(18);
                strExtractMetadata = mediaMetadataRetriever.extractMetadata(19);
                strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(24);
            } else {
                strExtractMetadata = null;
                strExtractMetadata2 = null;
            }
            if (strExtractMetadata7 != null) {
                this.f36f[0].put("ImageWidth", d.j(Integer.parseInt(strExtractMetadata7), this.f38h));
            }
            if (strExtractMetadata != null) {
                this.f36f[0].put("ImageLength", d.j(Integer.parseInt(strExtractMetadata), this.f38h));
            }
            if (strExtractMetadata2 != null) {
                int i8 = 1;
                int i9 = Integer.parseInt(strExtractMetadata2);
                if (i9 == 90) {
                    i8 = 6;
                } else if (i9 == 180) {
                    i8 = 3;
                } else if (i9 == 270) {
                    i8 = 8;
                }
                this.f36f[0].put("Orientation", d.j(i8, this.f38h));
            }
            if (strExtractMetadata3 != null && strExtractMetadata4 != null) {
                int i10 = Integer.parseInt(strExtractMetadata3);
                int i11 = Integer.parseInt(strExtractMetadata4);
                if (i11 <= 6) {
                    throw new IOException("Invalid exif length");
                }
                bVar.f(i10);
                byte[] bArr = new byte[6];
                if (bVar.read(bArr) != 6) {
                    throw new IOException("Can't read identifier");
                }
                int i12 = i10 + 6;
                int i13 = i11 - 6;
                if (!Arrays.equals(bArr, f20s0)) {
                    throw new IOException("Invalid identifier");
                }
                byte[] bArr2 = new byte[i13];
                if (bVar.read(bArr2) != i13) {
                    throw new IOException("Can't read exif");
                }
                this.f46p = i12;
                S(bArr2, 0);
            }
            if (f23v) {
                Log.d("ExifInterface", "Heif meta: " + strExtractMetadata7 + "x" + strExtractMetadata + ", rotation " + strExtractMetadata2);
            }
        } finally {
            mediaMetadataRetriever.release();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x01a8, code lost:
    
        r22.h(r21.f38h);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01ad, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bd A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x019c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void n(a0.a.b r22, int r23, int r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 558
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a0.a.n(a0.a$b, int, int):void");
    }

    private int o(BufferedInputStream bufferedInputStream) throws IOException {
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (E(bArr)) {
            return 4;
        }
        if (H(bArr)) {
            return 9;
        }
        if (D(bArr)) {
            return 12;
        }
        if (F(bArr)) {
            return 7;
        }
        if (I(bArr)) {
            return 10;
        }
        if (G(bArr)) {
            return 13;
        }
        return N(bArr) ? 14 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void p(a0.a.b r7) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a0.a.p(a0.a$b):void");
    }

    private void q(b bVar) throws Throwable {
        if (f23v) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + bVar);
        }
        bVar.mark(0);
        bVar.h(ByteOrder.BIG_ENDIAN);
        byte[] bArr = H;
        bVar.skipBytes(bArr.length);
        int length = bArr.length + 0;
        while (true) {
            try {
                int i8 = bVar.readInt();
                int i9 = length + 4;
                byte[] bArr2 = new byte[4];
                if (bVar.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing PNG chunktype");
                }
                int i10 = i9 + 4;
                if (i10 == 16 && !Arrays.equals(bArr2, J)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, K)) {
                    return;
                }
                if (Arrays.equals(bArr2, I)) {
                    byte[] bArr3 = new byte[i8];
                    if (bVar.read(bArr3) != i8) {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + b(bArr2));
                    }
                    int i11 = bVar.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == i11) {
                        this.f46p = i10;
                        S(bArr3, 0);
                        f0();
                        b0(new b(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i11 + ", calculated CRC value: " + crc32.getValue());
                }
                int i12 = i8 + 4;
                bVar.skipBytes(i12);
                length = i10 + i12;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    private void r(b bVar) throws Throwable {
        boolean z8 = f23v;
        if (z8) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + bVar);
        }
        bVar.mark(0);
        bVar.skipBytes(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        bVar.read(bArr);
        bVar.read(bArr2);
        bVar.read(bArr3);
        int i8 = ByteBuffer.wrap(bArr).getInt();
        int i9 = ByteBuffer.wrap(bArr2).getInt();
        int i10 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i9];
        bVar.f(i8);
        bVar.read(bArr4);
        n(new b(bArr4), i8, 5);
        bVar.f(i10);
        bVar.h(ByteOrder.BIG_ENDIAN);
        int i11 = bVar.readInt();
        if (z8) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + i11);
        }
        for (int i12 = 0; i12 < i11; i12++) {
            int unsignedShort = bVar.readUnsignedShort();
            int unsignedShort2 = bVar.readUnsignedShort();
            if (unsignedShort == f6e0.f67a) {
                short s8 = bVar.readShort();
                short s9 = bVar.readShort();
                d dVarJ = d.j(s8, this.f38h);
                d dVarJ2 = d.j(s9, this.f38h);
                this.f36f[0].put("ImageLength", dVarJ);
                this.f36f[0].put("ImageWidth", dVarJ2);
                if (f23v) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) s8) + ", width: " + ((int) s9));
                    return;
                }
                return;
            }
            bVar.skipBytes(unsignedShort2);
        }
    }

    private void s(b bVar) throws Throwable {
        d dVar;
        P(bVar, bVar.available());
        T(bVar, 0);
        e0(bVar, 0);
        e0(bVar, 5);
        e0(bVar, 4);
        f0();
        if (this.f34d != 8 || (dVar = this.f36f[1].get("MakerNote")) == null) {
            return;
        }
        b bVar2 = new b(dVar.f66d);
        bVar2.h(this.f38h);
        bVar2.f(6L);
        T(bVar2, 9);
        d dVar2 = this.f36f[9].get("ColorSpace");
        if (dVar2 != null) {
            this.f36f[1].put("ColorSpace", dVar2);
        }
    }

    private void t(b bVar) throws Throwable {
        if (f23v) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + bVar);
        }
        s(bVar);
        d dVar = this.f36f[0].get("JpgFromRaw");
        if (dVar != null) {
            n(new b(dVar.f66d), (int) dVar.f65c, 5);
        }
        d dVar2 = this.f36f[0].get("ISO");
        d dVar3 = this.f36f[1].get("PhotographicSensitivity");
        if (dVar2 == null || dVar3 != null) {
            return;
        }
        this.f36f[1].put("PhotographicSensitivity", dVar2);
    }

    private void u(b bVar) throws IOException {
        byte[] bArr = f20s0;
        bVar.skipBytes(bArr.length);
        byte[] bArr2 = new byte[bVar.available()];
        bVar.readFully(bArr2);
        this.f46p = bArr.length;
        S(bArr2, 0);
    }

    private void x(b bVar) throws Throwable {
        if (f23v) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + bVar);
        }
        bVar.mark(0);
        bVar.h(ByteOrder.LITTLE_ENDIAN);
        bVar.skipBytes(L.length);
        int i8 = bVar.readInt() + 8;
        int iSkipBytes = bVar.skipBytes(M.length) + 8;
        while (true) {
            try {
                byte[] bArr = new byte[4];
                if (bVar.read(bArr) != 4) {
                    throw new IOException("Encountered invalid length while parsing WebP chunktype");
                }
                int i9 = bVar.readInt();
                int i10 = iSkipBytes + 4 + 4;
                if (Arrays.equals(N, bArr)) {
                    byte[] bArr2 = new byte[i9];
                    if (bVar.read(bArr2) == i9) {
                        this.f46p = i10;
                        S(bArr2, 0);
                        b0(new b(bArr2));
                        return;
                    } else {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + b(bArr));
                    }
                }
                if (i9 % 2 == 1) {
                    i9++;
                }
                int i11 = i10 + i9;
                if (i11 == i8) {
                    return;
                }
                if (i11 > i8) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                int iSkipBytes2 = bVar.skipBytes(i9);
                if (iSkipBytes2 != i9) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                iSkipBytes = i10 + iSkipBytes2;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    private static Pair<Integer, Integer> y(String str) {
        if (str.contains(",")) {
            String[] strArrSplit = str.split(",", -1);
            Pair<Integer, Integer> pairY = y(strArrSplit[0]);
            if (((Integer) pairY.first).intValue() == 2) {
                return pairY;
            }
            for (int i8 = 1; i8 < strArrSplit.length; i8++) {
                Pair<Integer, Integer> pairY2 = y(strArrSplit[i8]);
                int iIntValue = (((Integer) pairY2.first).equals(pairY.first) || ((Integer) pairY2.second).equals(pairY.first)) ? ((Integer) pairY.first).intValue() : -1;
                int iIntValue2 = (((Integer) pairY.second).intValue() == -1 || !(((Integer) pairY2.first).equals(pairY.second) || ((Integer) pairY2.second).equals(pairY.second))) ? -1 : ((Integer) pairY.second).intValue();
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair<>(2, -1);
                }
                if (iIntValue == -1) {
                    pairY = new Pair<>(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairY = new Pair<>(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairY;
        }
        if (!str.contains("/")) {
            try {
                try {
                    Long lValueOf = Long.valueOf(Long.parseLong(str));
                    return (lValueOf.longValue() < 0 || lValueOf.longValue() > 65535) ? lValueOf.longValue() < 0 ? new Pair<>(9, -1) : new Pair<>(4, -1) : new Pair<>(3, 4);
                } catch (NumberFormatException unused) {
                    Double.parseDouble(str);
                    return new Pair<>(12, -1);
                }
            } catch (NumberFormatException unused2) {
                return new Pair<>(2, -1);
            }
        }
        String[] strArrSplit2 = str.split("/", -1);
        if (strArrSplit2.length == 2) {
            try {
                long j8 = (long) Double.parseDouble(strArrSplit2[0]);
                long j9 = (long) Double.parseDouble(strArrSplit2[1]);
                if (j8 >= 0 && j9 >= 0) {
                    if (j8 <= 2147483647L && j9 <= 2147483647L) {
                        return new Pair<>(10, 5);
                    }
                    return new Pair<>(5, -1);
                }
                return new Pair<>(10, -1);
            } catch (NumberFormatException unused3) {
            }
        }
        return new Pair<>(2, -1);
    }

    private void z(b bVar, HashMap map) throws Throwable {
        d dVar = (d) map.get("JPEGInterchangeFormat");
        d dVar2 = (d) map.get("JPEGInterchangeFormatLength");
        if (dVar == null || dVar2 == null) {
            return;
        }
        int iM = dVar.m(this.f38h);
        int iM2 = dVar2.m(this.f38h);
        if (this.f34d == 7) {
            iM += this.f47q;
        }
        int iMin = Math.min(iM2, bVar.a() - iM);
        if (iM > 0 && iMin > 0) {
            this.f39i = true;
            if (this.f31a == null && this.f33c == null && this.f32b == null) {
                byte[] bArr = new byte[iMin];
                bVar.skip(iM);
                bVar.read(bArr);
                this.f44n = bArr;
            }
            this.f42l = iM;
            this.f43m = iMin;
        }
        if (f23v) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + iM + ", length: " + iMin);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00db A[Catch: all -> 0x0107, Exception -> 0x010a, TryCatch #17 {Exception -> 0x010a, all -> 0x0107, blocks: (B:61:0x00d7, B:63:0x00db, B:65:0x00df, B:68:0x00f6, B:66:0x00ee), top: B:129:0x00d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ee A[Catch: all -> 0x0107, Exception -> 0x010a, TryCatch #17 {Exception -> 0x010a, all -> 0x0107, blocks: (B:61:0x00d7, B:63:0x00db, B:65:0x00df, B:68:0x00f6, B:66:0x00ee), top: B:129:0x00d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void W() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 366
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a0.a.W():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x00df A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a0(java.lang.String r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 856
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a0.a.a0(java.lang.String, java.lang.String):void");
    }

    public String j(String str) {
        String str2;
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        d dVarL = l(str);
        if (dVarL != null) {
            if (!f17p0.contains(str)) {
                return dVarL.n(this.f38h);
            }
            if (str.equals("GPSTimeStamp")) {
                int i8 = dVarL.f63a;
                if (i8 == 5 || i8 == 10) {
                    f[] fVarArr = (f[]) dVarL.o(this.f38h);
                    if (fVarArr != null && fVarArr.length == 3) {
                        return String.format("%02d:%02d:%02d", Integer.valueOf((int) (fVarArr[0].f71a / fVarArr[0].f72b)), Integer.valueOf((int) (fVarArr[1].f71a / fVarArr[1].f72b)), Integer.valueOf((int) (fVarArr[2].f71a / fVarArr[2].f72b)));
                    }
                    str2 = "Invalid GPS Timestamp array. array=" + Arrays.toString(fVarArr);
                } else {
                    str2 = "GPS Timestamp format is not rational. format=" + dVarL.f63a;
                }
                Log.w("ExifInterface", str2);
                return null;
            }
            try {
                return Double.toString(dVarL.l(this.f38h));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public int k(String str, int i8) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        d dVarL = l(str);
        if (dVarL == null) {
            return i8;
        }
        try {
            return dVarL.m(this.f38h);
        } catch (NumberFormatException unused) {
            return i8;
        }
    }

    public byte[] v() {
        int i8 = this.f45o;
        if (i8 == 6 || i8 == 7) {
            return w();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c0  */
    /* JADX WARN: Type inference failed for: r1v1, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.content.res.AssetManager$AssetInputStream, java.io.Closeable, java.io.InputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public byte[] w() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 198
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a0.a.w():byte[]");
    }
}
