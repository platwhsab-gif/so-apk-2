package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzaxr;
import java.security.GeneralSecurityException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class zzauo {

    /* renamed from: a, reason: collision with root package name */
    private static final Logger f8393a = Logger.getLogger(zzauo.class.getName());

    /* renamed from: b, reason: collision with root package name */
    private static final ConcurrentMap<String, zzaug> f8394b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    private static final ConcurrentMap<String, Boolean> f8395c = new ConcurrentHashMap();

    /* renamed from: d, reason: collision with root package name */
    private static final ConcurrentMap<String, zzaua> f8396d = new ConcurrentHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public static <P> zzaum<P> a(zzauh zzauhVar, zzaug<P> zzaugVar) throws GeneralSecurityException {
        c7.b(zzauhVar.b());
        zzaum<P> zzaumVar = (zzaum<P>) new zzaum();
        for (zzaxr.zzb zzbVar : zzauhVar.b().y()) {
            if (zzbVar.y() == zzaxl.ENABLED) {
                zzaun zzaunVarA = zzaumVar.a(d(zzbVar.x().C(), zzbVar.x().D()), zzbVar);
                if (zzbVar.z() == zzauhVar.b().x()) {
                    zzaumVar.b(zzaunVarA);
                }
            }
        }
        return zzaumVar;
    }

    public static <P> zzaxi b(zzaxn zzaxnVar) throws GeneralSecurityException {
        zzaug zzaugVarL = l(zzaxnVar.w());
        if (f8395c.get(zzaxnVar.w()).booleanValue()) {
            return zzaugVarL.c(zzaxnVar.x());
        }
        String strValueOf = String.valueOf(zzaxnVar.w());
        throw new GeneralSecurityException(strValueOf.length() != 0 ? "newKey-operation not permitted for key type ".concat(strValueOf) : new String("newKey-operation not permitted for key type "));
    }

    public static <P> zzbcu c(String str, zzbcu zzbcuVar) throws GeneralSecurityException {
        zzaug zzaugVarL = l(str);
        if (f8395c.get(str).booleanValue()) {
            return zzaugVarL.a(zzbcuVar);
        }
        String strValueOf = String.valueOf(str);
        throw new GeneralSecurityException(strValueOf.length() != 0 ? "newKey-operation not permitted for key type ".concat(strValueOf) : new String("newKey-operation not permitted for key type "));
    }

    private static <P> P d(String str, zzbah zzbahVar) throws GeneralSecurityException {
        return (P) l(str).e(zzbahVar);
    }

    public static <P> P e(String str, byte[] bArr) throws GeneralSecurityException {
        return (P) d(str, zzbah.r(bArr));
    }

    public static synchronized <P> void f(String str, zzaua<P> zzauaVar) throws GeneralSecurityException {
        ConcurrentMap<String, zzaua> concurrentMap = f8396d;
        if (concurrentMap.containsKey(str.toLowerCase())) {
            if (!zzauaVar.getClass().equals(concurrentMap.get(str.toLowerCase()).getClass())) {
                f8393a.logp(Level.WARNING, "com.google.crypto.tink.Registry", "addCatalogue", str.length() != 0 ? "Attempted overwrite of a catalogueName catalogue for name ".concat(str) : new String("Attempted overwrite of a catalogueName catalogue for name "));
                StringBuilder sb = new StringBuilder(str.length() + 47);
                sb.append("catalogue for name ");
                sb.append(str);
                sb.append(" has been already registered");
                throw new GeneralSecurityException(sb.toString());
            }
        }
        concurrentMap.put(str.toLowerCase(), zzauaVar);
    }

    public static <P> void g(String str, zzaug<P> zzaugVar) throws GeneralSecurityException {
        h(str, zzaugVar, true);
    }

    public static synchronized <P> void h(String str, zzaug<P> zzaugVar, boolean z8) throws GeneralSecurityException {
        if (zzaugVar == null) {
            throw new IllegalArgumentException("key manager must be non-null.");
        }
        ConcurrentMap<String, zzaug> concurrentMap = f8394b;
        if (concurrentMap.containsKey(str)) {
            zzaug zzaugVarL = l(str);
            boolean zBooleanValue = f8395c.get(str).booleanValue();
            if (!zzaugVar.getClass().equals(zzaugVarL.getClass()) || (!zBooleanValue && z8)) {
                Logger logger = f8393a;
                Level level = Level.WARNING;
                String strValueOf = String.valueOf(str);
                logger.logp(level, "com.google.crypto.tink.Registry", "registerKeyManager", strValueOf.length() != 0 ? "Attempted overwrite of a registered key manager for key type ".concat(strValueOf) : new String("Attempted overwrite of a registered key manager for key type "));
                throw new GeneralSecurityException(String.format("typeUrl (%s) is already registered with %s, cannot be re-registered with %s", str, zzaugVarL.getClass().getName(), zzaugVar.getClass().getName()));
            }
        }
        concurrentMap.put(str, zzaugVar);
        f8395c.put(str, Boolean.valueOf(z8));
    }

    public static <P> zzbcu i(zzaxn zzaxnVar) throws GeneralSecurityException {
        zzaug zzaugVarL = l(zzaxnVar.w());
        if (f8395c.get(zzaxnVar.w()).booleanValue()) {
            return zzaugVarL.d(zzaxnVar.x());
        }
        String strValueOf = String.valueOf(zzaxnVar.w());
        throw new GeneralSecurityException(strValueOf.length() != 0 ? "newKey-operation not permitted for key type ".concat(strValueOf) : new String("newKey-operation not permitted for key type "));
    }

    public static <P> P j(String str, zzbcu zzbcuVar) throws GeneralSecurityException {
        return (P) l(str).b(zzbcuVar);
    }

    public static <P> zzaua<P> k(String str) throws GeneralSecurityException {
        String strValueOf;
        String str2;
        if (str == null) {
            throw new IllegalArgumentException("catalogueName must be non-null.");
        }
        zzaua<P> zzauaVar = f8396d.get(str.toLowerCase());
        if (zzauaVar != null) {
            return zzauaVar;
        }
        String strConcat = String.format("no catalogue found for %s. ", str);
        if (str.toLowerCase().startsWith("tinkaead")) {
            strConcat = String.valueOf(strConcat).concat("Maybe call AeadConfig.init().");
        }
        if (str.toLowerCase().startsWith("tinkdeterministicaead")) {
            strValueOf = String.valueOf(strConcat);
            str2 = "Maybe call DeterministicAeadConfig.init().";
        } else if (str.toLowerCase().startsWith("tinkstreamingaead")) {
            strValueOf = String.valueOf(strConcat);
            str2 = "Maybe call StreamingAeadConfig.init().";
        } else if (str.toLowerCase().startsWith("tinkhybriddecrypt") || str.toLowerCase().startsWith("tinkhybridencrypt")) {
            strValueOf = String.valueOf(strConcat);
            str2 = "Maybe call HybridConfig.init().";
        } else if (str.toLowerCase().startsWith("tinkmac")) {
            strValueOf = String.valueOf(strConcat);
            str2 = "Maybe call MacConfig.init().";
        } else {
            if (!str.toLowerCase().startsWith("tinkpublickeysign") && !str.toLowerCase().startsWith("tinkpublickeyverify")) {
                if (str.toLowerCase().startsWith("tink")) {
                    strValueOf = String.valueOf(strConcat);
                    str2 = "Maybe call TinkConfig.init().";
                }
                throw new GeneralSecurityException(strConcat);
            }
            strValueOf = String.valueOf(strConcat);
            str2 = "Maybe call SignatureConfig.init().";
        }
        strConcat = strValueOf.concat(str2);
        throw new GeneralSecurityException(strConcat);
    }

    private static <P> zzaug<P> l(String str) throws GeneralSecurityException {
        zzaug<P> zzaugVar = f8394b.get(str);
        if (zzaugVar != null) {
            return zzaugVar;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 78);
        sb.append("No key manager found for key type: ");
        sb.append(str);
        sb.append(".  Check the configuration of the registry.");
        throw new GeneralSecurityException(sb.toString());
    }
}
