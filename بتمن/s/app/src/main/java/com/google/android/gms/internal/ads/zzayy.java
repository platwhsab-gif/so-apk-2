package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzayz;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.Provider;
import java.security.Security;
import java.security.Signature;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;

/* loaded from: classes.dex */
public final class zzayy<T_WRAPPER extends zzayz<T_ENGINE>, T_ENGINE> {

    /* renamed from: d, reason: collision with root package name */
    private static final Logger f8452d = Logger.getLogger(zzayy.class.getName());

    /* renamed from: e, reason: collision with root package name */
    private static final List<Provider> f8453e;

    /* renamed from: f, reason: collision with root package name */
    public static final zzayy<zzaza, Cipher> f8454f;

    /* renamed from: g, reason: collision with root package name */
    public static final zzayy<zzaze, Mac> f8455g;

    /* renamed from: h, reason: collision with root package name */
    private static final zzayy<zzazg, Signature> f8456h;

    /* renamed from: i, reason: collision with root package name */
    private static final zzayy<zzazf, MessageDigest> f8457i;

    /* renamed from: j, reason: collision with root package name */
    public static final zzayy<zzazb, KeyAgreement> f8458j;

    /* renamed from: k, reason: collision with root package name */
    public static final zzayy<zzazd, KeyPairGenerator> f8459k;

    /* renamed from: l, reason: collision with root package name */
    public static final zzayy<zzazc, KeyFactory> f8460l;

    /* renamed from: a, reason: collision with root package name */
    private T_WRAPPER f8461a;

    /* renamed from: b, reason: collision with root package name */
    private List<Provider> f8462b = f8453e;

    /* renamed from: c, reason: collision with root package name */
    private boolean f8463c = true;

    static {
        if (m9.a()) {
            String[] strArr = {"GmsCore_OpenSSL", "AndroidOpenSSL"};
            ArrayList arrayList = new ArrayList();
            for (int i8 = 0; i8 < 2; i8++) {
                String str = strArr[i8];
                Provider provider = Security.getProvider(str);
                if (provider != null) {
                    arrayList.add(provider);
                } else {
                    f8452d.logp(Level.INFO, "com.google.crypto.tink.subtle.EngineFactory", "toProviderList", String.format("Provider %s not available", str));
                }
            }
            f8453e = arrayList;
        } else {
            f8453e = new ArrayList();
        }
        f8454f = new zzayy<>(new zzaza());
        f8455g = new zzayy<>(new zzaze());
        f8456h = new zzayy<>(new zzazg());
        f8457i = new zzayy<>(new zzazf());
        f8458j = new zzayy<>(new zzazb());
        f8459k = new zzayy<>(new zzazd());
        f8460l = new zzayy<>(new zzazc());
    }

    private zzayy(T_WRAPPER t_wrapper) {
        this.f8461a = t_wrapper;
    }

    private final boolean a(String str, Provider provider) {
        try {
            this.f8461a.a(str, provider);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final T_ENGINE b(String str) throws GeneralSecurityException {
        T_WRAPPER t_wrapper;
        Provider next;
        Iterator<Provider> it = this.f8462b.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (a(str, next)) {
                    t_wrapper = this.f8461a;
                    break;
                }
            } else {
                if (!this.f8463c) {
                    throw new GeneralSecurityException("No good Provider found.");
                }
                t_wrapper = this.f8461a;
                next = null;
            }
        }
        return (T_ENGINE) t_wrapper.a(str, next);
    }
}
