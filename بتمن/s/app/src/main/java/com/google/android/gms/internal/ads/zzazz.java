package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzazy;
import com.google.android.gms.internal.ads.zzazz;

/* loaded from: classes.dex */
public abstract class zzazz<MessageType extends zzazy<MessageType, BuilderType>, BuilderType extends zzazz<MessageType, BuilderType>> implements zzbcv {
    @Override // com.google.android.gms.internal.ads.zzbcv
    public final /* synthetic */ zzbcv L(zzbcu zzbcuVar) {
        if (j().getClass().isInstance(zzbcuVar)) {
            return k((zzazy) zzbcuVar);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }

    protected abstract BuilderType k(MessageType messagetype);

    @Override // 
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public abstract BuilderType clone();
}
