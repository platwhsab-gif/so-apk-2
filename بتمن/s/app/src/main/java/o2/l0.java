package o2;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;

/* loaded from: classes.dex */
public final class l0 extends g {

    /* renamed from: e, reason: collision with root package name */
    private final Resources f15218e;

    /* renamed from: f, reason: collision with root package name */
    private final String f15219f;

    /* renamed from: g, reason: collision with root package name */
    private Uri f15220g;

    /* renamed from: h, reason: collision with root package name */
    private AssetFileDescriptor f15221h;

    /* renamed from: i, reason: collision with root package name */
    private InputStream f15222i;

    /* renamed from: j, reason: collision with root package name */
    private long f15223j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f15224k;

    public static class a extends m {
        public a(String str, Throwable th, int i8) {
            super(str, th, i8);
        }
    }

    public l0(Context context) {
        super(false);
        this.f15218e = context.getResources();
        this.f15219f = context.getPackageName();
    }

    public static Uri buildRawResourceUri(int i8) {
        return Uri.parse("rawresource:///" + i8);
    }

    @Override // o2.l
    public Uri U0() {
        return this.f15220g;
    }

    @Override // o2.l
    public void close() throws a {
        this.f15220g = null;
        try {
            try {
                InputStream inputStream = this.f15222i;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f15222i = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f15221h;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e8) {
                        throw new a(null, e8, 2000);
                    }
                } finally {
                    this.f15221h = null;
                    if (this.f15224k) {
                        this.f15224k = false;
                        p();
                    }
                }
            } catch (Throwable th) {
                this.f15222i = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor2 = this.f15221h;
                        if (assetFileDescriptor2 != null) {
                            assetFileDescriptor2.close();
                        }
                        this.f15221h = null;
                        if (this.f15224k) {
                            this.f15224k = false;
                            p();
                        }
                        throw th;
                    } finally {
                        this.f15221h = null;
                        if (this.f15224k) {
                            this.f15224k = false;
                            p();
                        }
                    }
                } catch (IOException e9) {
                    throw new a(null, e9, 2000);
                }
            }
        } catch (IOException e10) {
            throw new a(null, e10, 2000);
        }
    }

    @Override // o2.l
    public long j(p pVar) throws a {
        int identifier;
        String str;
        Uri uri = pVar.f15246a;
        this.f15220g = uri;
        if (TextUtils.equals("rawresource", uri.getScheme()) || (TextUtils.equals("android.resource", uri.getScheme()) && uri.getPathSegments().size() == 1 && ((String) p2.a.e(uri.getLastPathSegment())).matches("\\d+"))) {
            try {
                identifier = Integer.parseInt((String) p2.a.e(uri.getLastPathSegment()));
            } catch (NumberFormatException unused) {
                throw new a("Resource identifier must be an integer.", null, 1004);
            }
        } else {
            if (!TextUtils.equals("android.resource", uri.getScheme())) {
                throw new a("URI must either use scheme rawresource or android.resource", null, 1004);
            }
            String strSubstring = (String) p2.a.e(uri.getPath());
            if (strSubstring.startsWith("/")) {
                strSubstring = strSubstring.substring(1);
            }
            String host = uri.getHost();
            StringBuilder sb = new StringBuilder();
            if (TextUtils.isEmpty(host)) {
                str = "";
            } else {
                str = host + ":";
            }
            sb.append(str);
            sb.append(strSubstring);
            identifier = this.f15218e.getIdentifier(sb.toString(), "raw", this.f15219f);
            if (identifier == 0) {
                throw new a("Resource not found.", null, 2005);
            }
        }
        q(pVar);
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = this.f15218e.openRawResourceFd(identifier);
            this.f15221h = assetFileDescriptorOpenRawResourceFd;
            if (assetFileDescriptorOpenRawResourceFd == null) {
                throw new a("Resource is compressed: " + uri, null, 2000);
            }
            long length = assetFileDescriptorOpenRawResourceFd.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenRawResourceFd.getFileDescriptor());
            this.f15222i = fileInputStream;
            if (length != -1) {
                try {
                    if (pVar.f15252g > length) {
                        throw new a(null, null, 2008);
                    }
                } catch (a e8) {
                    throw e8;
                } catch (IOException e9) {
                    throw new a(null, e9, 2000);
                }
            }
            long startOffset = assetFileDescriptorOpenRawResourceFd.getStartOffset();
            long jSkip = fileInputStream.skip(pVar.f15252g + startOffset) - startOffset;
            if (jSkip != pVar.f15252g) {
                throw new a(null, null, 2008);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                if (channel.size() == 0) {
                    this.f15223j = -1L;
                } else {
                    long size = channel.size() - channel.position();
                    this.f15223j = size;
                    if (size < 0) {
                        throw new a(null, null, 2008);
                    }
                }
            } else {
                long j8 = length - jSkip;
                this.f15223j = j8;
                if (j8 < 0) {
                    throw new m(2008);
                }
            }
            long jMin = pVar.f15253h;
            if (jMin != -1) {
                long j9 = this.f15223j;
                if (j9 != -1) {
                    jMin = Math.min(j9, jMin);
                }
                this.f15223j = jMin;
            }
            this.f15224k = true;
            r(pVar);
            long j10 = pVar.f15253h;
            return j10 != -1 ? j10 : this.f15223j;
        } catch (Resources.NotFoundException e10) {
            throw new a(null, e10, 2005);
        }
    }

    @Override // o2.i
    public int read(byte[] bArr, int i8, int i9) throws a {
        if (i9 == 0) {
            return 0;
        }
        long j8 = this.f15223j;
        if (j8 == 0) {
            return -1;
        }
        if (j8 != -1) {
            try {
                i9 = (int) Math.min(j8, i9);
            } catch (IOException e8) {
                throw new a(null, e8, 2000);
            }
        }
        int i10 = ((InputStream) p2.m0.j(this.f15222i)).read(bArr, i8, i9);
        if (i10 == -1) {
            if (this.f15223j == -1) {
                return -1;
            }
            throw new a("End of stream reached having not read sufficient data.", new EOFException(), 2000);
        }
        long j9 = this.f15223j;
        if (j9 != -1) {
            this.f15223j = j9 - i10;
        }
        o(i10);
        return i10;
    }
}
