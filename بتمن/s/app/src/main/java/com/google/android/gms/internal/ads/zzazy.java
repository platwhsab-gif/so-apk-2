package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzazy;
import com.google.android.gms.internal.ads.zzazz;
import java.io.IOException;

/* loaded from: classes.dex */
public abstract class zzazy<MessageType extends zzazy<MessageType, BuilderType>, BuilderType extends zzazz<MessageType, BuilderType>> implements zzbcu {
    private static boolean zzdpg = false;
    protected int zzdpf = 0;

    int a() {
        throw new UnsupportedOperationException();
    }

    void b(int i8) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.ads.zzbcu
    public final zzbah h() {
        try {
            ba baVarL = zzbah.l(c());
            d(baVarL.b());
            return baVarL.a();
        } catch (IOException e8) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(name.length() + 62 + "ByteString".length());
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a ");
            sb.append("ByteString");
            sb.append(" threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e8);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbcu
    public final byte[] i() {
        try {
            byte[] bArr = new byte[c()];
            zzbav zzbavVarV0 = zzbav.v0(bArr);
            d(zzbavVarV0);
            zzbavVarV0.o();
            return bArr;
        } catch (IOException e8) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(name.length() + 62 + "byte array".length());
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a ");
            sb.append("byte array");
            sb.append(" threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e8);
        }
    }
}
