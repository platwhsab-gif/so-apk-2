package z1;

import android.net.Uri;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import o2.q0;

/* loaded from: classes.dex */
class a implements o2.l {

    /* renamed from: a, reason: collision with root package name */
    private final o2.l f19218a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f19219b;

    /* renamed from: c, reason: collision with root package name */
    private final byte[] f19220c;

    /* renamed from: d, reason: collision with root package name */
    private CipherInputStream f19221d;

    public a(o2.l lVar, byte[] bArr, byte[] bArr2) {
        this.f19218a = lVar;
        this.f19219b = bArr;
        this.f19220c = bArr2;
    }

    @Override // o2.l
    public final Uri U0() {
        return this.f19218a.U0();
    }

    @Override // o2.l
    public final void c(q0 q0Var) {
        p2.a.e(q0Var);
        this.f19218a.c(q0Var);
    }

    @Override // o2.l
    public void close() throws IOException {
        if (this.f19221d != null) {
            this.f19221d = null;
            this.f19218a.close();
        }
    }

    @Override // o2.l
    public final Map<String, List<String>> i() {
        return this.f19218a.i();
    }

    @Override // o2.l
    public final long j(o2.p pVar) throws IOException {
        try {
            Cipher cipherO = o();
            try {
                cipherO.init(2, new SecretKeySpec(this.f19219b, "AES"), new IvParameterSpec(this.f19220c));
                o2.n nVar = new o2.n(this.f19218a, pVar);
                this.f19221d = new CipherInputStream(nVar, cipherO);
                nVar.b();
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e8) {
                throw new RuntimeException(e8);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e9) {
            throw new RuntimeException(e9);
        }
    }

    protected Cipher o() throws NoSuchPaddingException, NoSuchAlgorithmException {
        return Cipher.getInstance("AES/CBC/PKCS7Padding");
    }

    @Override // o2.i
    public final int read(byte[] bArr, int i8, int i9) throws IOException {
        p2.a.e(this.f19221d);
        int i10 = this.f19221d.read(bArr, i8, i9);
        if (i10 < 0) {
            return -1;
        }
        return i10;
    }
}
