package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public final class zzck {

    /* renamed from: b, reason: collision with root package name */
    private static Cipher f8860b;

    /* renamed from: c, reason: collision with root package name */
    private static final Object f8861c = new Object();

    /* renamed from: d, reason: collision with root package name */
    private static final Object f8862d = new Object();

    /* renamed from: a, reason: collision with root package name */
    private final SecureRandom f8863a = null;

    public zzck(SecureRandom secureRandom) {
    }

    private static Cipher a() throws NoSuchPaddingException, NoSuchAlgorithmException {
        Cipher cipher;
        synchronized (f8862d) {
            if (f8860b == null) {
                f8860b = Cipher.getInstance("AES/CBC/PKCS5Padding");
            }
            cipher = f8860b;
        }
        return cipher;
    }

    public final byte[] b(byte[] bArr, String str) throws zzcl {
        byte[] bArrDoFinal;
        if (bArr.length != 16) {
            throw new zzcl(this);
        }
        try {
            byte[] bArrB = zzbi.b(str, false);
            if (bArrB.length <= 16) {
                throw new zzcl(this);
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArrB.length);
            byteBufferAllocate.put(bArrB);
            byteBufferAllocate.flip();
            byte[] bArr2 = new byte[16];
            byte[] bArr3 = new byte[bArrB.length - 16];
            byteBufferAllocate.get(bArr2);
            byteBufferAllocate.get(bArr3);
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            synchronized (f8861c) {
                a().init(2, secretKeySpec, new IvParameterSpec(bArr2));
                bArrDoFinal = a().doFinal(bArr3);
            }
            return bArrDoFinal;
        } catch (IllegalArgumentException e8) {
            throw new zzcl(this, e8);
        } catch (InvalidAlgorithmParameterException e9) {
            throw new zzcl(this, e9);
        } catch (InvalidKeyException e10) {
            throw new zzcl(this, e10);
        } catch (NoSuchAlgorithmException e11) {
            throw new zzcl(this, e11);
        } catch (BadPaddingException e12) {
            throw new zzcl(this, e12);
        } catch (IllegalBlockSizeException e13) {
            throw new zzcl(this, e13);
        } catch (NoSuchPaddingException e14) {
            throw new zzcl(this, e14);
        }
    }

    public final String c(byte[] bArr, byte[] bArr2) throws zzcl {
        byte[] bArrDoFinal;
        byte[] iv;
        if (bArr.length != 16) {
            throw new zzcl(this);
        }
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            synchronized (f8861c) {
                a().init(1, secretKeySpec, (SecureRandom) null);
                bArrDoFinal = a().doFinal(bArr2);
                iv = a().getIV();
            }
            int length = bArrDoFinal.length + iv.length;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
            byteBufferAllocate.put(iv).put(bArrDoFinal);
            byteBufferAllocate.flip();
            byte[] bArr3 = new byte[length];
            byteBufferAllocate.get(bArr3);
            return zzbi.a(bArr3, false);
        } catch (InvalidKeyException e8) {
            throw new zzcl(this, e8);
        } catch (NoSuchAlgorithmException e9) {
            throw new zzcl(this, e9);
        } catch (BadPaddingException e10) {
            throw new zzcl(this, e10);
        } catch (IllegalBlockSizeException e11) {
            throw new zzcl(this, e11);
        } catch (NoSuchPaddingException e12) {
            throw new zzcl(this, e12);
        }
    }

    public final byte[] d(String str) throws zzcl {
        try {
            byte[] bArrB = zzbi.b(str, false);
            if (bArrB.length != 32) {
                throw new zzcl(this);
            }
            byte[] bArr = new byte[16];
            ByteBuffer.wrap(bArrB, 4, 16).get(bArr);
            for (int i8 = 0; i8 < 16; i8++) {
                bArr[i8] = (byte) (bArr[i8] ^ 68);
            }
            return bArr;
        } catch (IllegalArgumentException e8) {
            throw new zzcl(this, e8);
        }
    }
}
