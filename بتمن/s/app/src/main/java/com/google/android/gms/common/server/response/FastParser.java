package com.google.android.gms.common.server.response;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.server.response.FastJsonResponse;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Stack;

@ShowFirstParty
@KeepForSdk
/* loaded from: classes.dex */
public class FastParser<T extends FastJsonResponse> {

    /* renamed from: g, reason: collision with root package name */
    private static final char[] f6181g = {'u', 'l', 'l'};

    /* renamed from: h, reason: collision with root package name */
    private static final char[] f6182h = {'r', 'u', 'e'};

    /* renamed from: i, reason: collision with root package name */
    private static final char[] f6183i = {'r', 'u', 'e', '\"'};

    /* renamed from: j, reason: collision with root package name */
    private static final char[] f6184j = {'a', 'l', 's', 'e'};

    /* renamed from: k, reason: collision with root package name */
    private static final char[] f6185k = {'a', 'l', 's', 'e', '\"'};

    /* renamed from: l, reason: collision with root package name */
    private static final char[] f6186l = {'\n'};

    /* renamed from: m, reason: collision with root package name */
    private static final i<Integer> f6187m = new a();

    /* renamed from: n, reason: collision with root package name */
    private static final i<Long> f6188n = new b();

    /* renamed from: o, reason: collision with root package name */
    private static final i<Float> f6189o = new c();

    /* renamed from: p, reason: collision with root package name */
    private static final i<Double> f6190p = new d();

    /* renamed from: q, reason: collision with root package name */
    private static final i<Boolean> f6191q = new e();

    /* renamed from: r, reason: collision with root package name */
    private static final i<String> f6192r = new f();

    /* renamed from: s, reason: collision with root package name */
    private static final i<BigInteger> f6193s = new g();

    /* renamed from: t, reason: collision with root package name */
    private static final i<BigDecimal> f6194t = new h();

    /* renamed from: a, reason: collision with root package name */
    private final char[] f6195a = new char[1];

    /* renamed from: b, reason: collision with root package name */
    private final char[] f6196b = new char[32];

    /* renamed from: c, reason: collision with root package name */
    private final char[] f6197c = new char[1024];

    /* renamed from: d, reason: collision with root package name */
    private final StringBuilder f6198d = new StringBuilder(32);

    /* renamed from: e, reason: collision with root package name */
    private final StringBuilder f6199e = new StringBuilder(1024);

    /* renamed from: f, reason: collision with root package name */
    private final Stack<Integer> f6200f = new Stack<>();

    @ShowFirstParty
    @KeepForSdk
    public static class ParseException extends Exception {
    }
}
