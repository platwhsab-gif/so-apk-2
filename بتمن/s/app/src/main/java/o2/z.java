package o2;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes.dex */
public final class z extends g {

    /* renamed from: e, reason: collision with root package name */
    private RandomAccessFile f15359e;

    /* renamed from: f, reason: collision with root package name */
    private Uri f15360f;

    /* renamed from: g, reason: collision with root package name */
    private long f15361g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f15362h;

    private static final class a {
        /* JADX INFO: Access modifiers changed from: private */
        public static boolean b(Throwable th) {
            return (th instanceof ErrnoException) && ((ErrnoException) th).errno == OsConstants.EACCES;
        }
    }

    public static class b extends m {
        public b(String str, Throwable th, int i8) {
            super(str, th, i8);
        }

        public b(Throwable th, int i8) {
            super(th, i8);
        }
    }

    public z() {
        super(false);
    }

    private static RandomAccessFile s(Uri uri) throws b {
        try {
            return new RandomAccessFile((String) p2.a.e(uri.getPath()), "r");
        } catch (FileNotFoundException e8) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new b(e8, (p2.m0.f15859a < 21 || !a.b(e8.getCause())) ? 2005 : 2006);
            }
            throw new b(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e8, 1004);
        } catch (SecurityException e9) {
            throw new b(e9, 2006);
        } catch (RuntimeException e10) {
            throw new b(e10, 2000);
        }
    }

    @Override // o2.l
    public Uri U0() {
        return this.f15360f;
    }

    @Override // o2.l
    public void close() throws b {
        this.f15360f = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f15359e;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            } catch (IOException e8) {
                throw new b(e8, 2000);
            }
        } finally {
            this.f15359e = null;
            if (this.f15362h) {
                this.f15362h = false;
                p();
            }
        }
    }

    @Override // o2.l
    public long j(p pVar) throws b {
        Uri uri = pVar.f15246a;
        this.f15360f = uri;
        q(pVar);
        RandomAccessFile randomAccessFileS = s(uri);
        this.f15359e = randomAccessFileS;
        try {
            randomAccessFileS.seek(pVar.f15252g);
            long length = pVar.f15253h;
            if (length == -1) {
                length = this.f15359e.length() - pVar.f15252g;
            }
            this.f15361g = length;
            if (length < 0) {
                throw new b(null, null, 2008);
            }
            this.f15362h = true;
            r(pVar);
            return this.f15361g;
        } catch (IOException e8) {
            throw new b(e8, 2000);
        }
    }

    @Override // o2.i
    public int read(byte[] bArr, int i8, int i9) throws b {
        if (i9 == 0) {
            return 0;
        }
        if (this.f15361g == 0) {
            return -1;
        }
        try {
            int i10 = ((RandomAccessFile) p2.m0.j(this.f15359e)).read(bArr, i8, (int) Math.min(this.f15361g, i9));
            if (i10 > 0) {
                this.f15361g -= i10;
                o(i10);
            }
            return i10;
        } catch (IOException e8) {
            throw new b(e8, 2000);
        }
    }
}
