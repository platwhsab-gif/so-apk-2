package o2;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* loaded from: classes.dex */
public final class h extends g {

    /* renamed from: e, reason: collision with root package name */
    private final ContentResolver f15172e;

    /* renamed from: f, reason: collision with root package name */
    private Uri f15173f;

    /* renamed from: g, reason: collision with root package name */
    private AssetFileDescriptor f15174g;

    /* renamed from: h, reason: collision with root package name */
    private FileInputStream f15175h;

    /* renamed from: i, reason: collision with root package name */
    private long f15176i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f15177j;

    public static class a extends m {
        public a(IOException iOException, int i8) {
            super(iOException, i8);
        }
    }

    public h(Context context) {
        super(false);
        this.f15172e = context.getContentResolver();
    }

    @Override // o2.l
    public Uri U0() {
        return this.f15173f;
    }

    @Override // o2.l
    public void close() throws a {
        this.f15173f = null;
        try {
            try {
                FileInputStream fileInputStream = this.f15175h;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.f15175h = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f15174g;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e8) {
                        throw new a(e8, 2000);
                    }
                } finally {
                    this.f15174g = null;
                    if (this.f15177j) {
                        this.f15177j = false;
                        p();
                    }
                }
            } catch (Throwable th) {
                this.f15175h = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor2 = this.f15174g;
                        if (assetFileDescriptor2 != null) {
                            assetFileDescriptor2.close();
                        }
                        this.f15174g = null;
                        if (this.f15177j) {
                            this.f15177j = false;
                            p();
                        }
                        throw th;
                    } finally {
                        this.f15174g = null;
                        if (this.f15177j) {
                            this.f15177j = false;
                            p();
                        }
                    }
                } catch (IOException e9) {
                    throw new a(e9, 2000);
                }
            }
        } catch (IOException e10) {
            throw new a(e10, 2000);
        }
    }

    @Override // o2.l
    public long j(p pVar) throws a {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        try {
            Uri uri = pVar.f15246a;
            this.f15173f = uri;
            q(pVar);
            if ("content".equals(pVar.f15246a.getScheme())) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                assetFileDescriptorOpenAssetFileDescriptor = this.f15172e.openTypedAssetFileDescriptor(uri, "*/*", bundle);
            } else {
                assetFileDescriptorOpenAssetFileDescriptor = this.f15172e.openAssetFileDescriptor(uri, "r");
            }
            this.f15174g = assetFileDescriptorOpenAssetFileDescriptor;
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new a(new IOException("Could not open file descriptor for: " + uri), 2000);
            }
            long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
            this.f15175h = fileInputStream;
            if (length != -1 && pVar.f15252g > length) {
                throw new a(null, 2008);
            }
            long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
            long jSkip = fileInputStream.skip(pVar.f15252g + startOffset) - startOffset;
            if (jSkip != pVar.f15252g) {
                throw new a(null, 2008);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                long size = channel.size();
                if (size == 0) {
                    this.f15176i = -1L;
                } else {
                    long jPosition = size - channel.position();
                    this.f15176i = jPosition;
                    if (jPosition < 0) {
                        throw new a(null, 2008);
                    }
                }
            } else {
                long j8 = length - jSkip;
                this.f15176i = j8;
                if (j8 < 0) {
                    throw new a(null, 2008);
                }
            }
            long jMin = pVar.f15253h;
            if (jMin != -1) {
                long j9 = this.f15176i;
                if (j9 != -1) {
                    jMin = Math.min(j9, jMin);
                }
                this.f15176i = jMin;
            }
            this.f15177j = true;
            r(pVar);
            long j10 = pVar.f15253h;
            return j10 != -1 ? j10 : this.f15176i;
        } catch (a e8) {
            throw e8;
        } catch (IOException e9) {
            throw new a(e9, e9 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // o2.i
    public int read(byte[] bArr, int i8, int i9) throws a {
        if (i9 == 0) {
            return 0;
        }
        long j8 = this.f15176i;
        if (j8 == 0) {
            return -1;
        }
        if (j8 != -1) {
            try {
                i9 = (int) Math.min(j8, i9);
            } catch (IOException e8) {
                throw new a(e8, 2000);
            }
        }
        int i10 = ((FileInputStream) p2.m0.j(this.f15175h)).read(bArr, i8, i9);
        if (i10 == -1) {
            return -1;
        }
        long j9 = this.f15176i;
        if (j9 != -1) {
            this.f15176i = j9 - i10;
        }
        o(i10);
        return i10;
    }
}
