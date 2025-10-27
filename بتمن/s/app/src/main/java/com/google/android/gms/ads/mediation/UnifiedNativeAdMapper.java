package com.google.android.gms.ads.mediation;

import android.os.Bundle;
import android.view.View;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.internal.ads.zzadh;
import java.util.List;
import java.util.Map;

@zzadh
/* loaded from: classes.dex */
public class UnifiedNativeAdMapper {

    /* renamed from: a, reason: collision with root package name */
    private String f5373a;

    /* renamed from: b, reason: collision with root package name */
    private List<NativeAd.Image> f5374b;

    /* renamed from: c, reason: collision with root package name */
    private String f5375c;

    /* renamed from: d, reason: collision with root package name */
    private NativeAd.Image f5376d;

    /* renamed from: e, reason: collision with root package name */
    private String f5377e;

    /* renamed from: f, reason: collision with root package name */
    private String f5378f;

    /* renamed from: g, reason: collision with root package name */
    private Double f5379g;

    /* renamed from: h, reason: collision with root package name */
    private String f5380h;

    /* renamed from: i, reason: collision with root package name */
    private String f5381i;

    /* renamed from: j, reason: collision with root package name */
    private VideoController f5382j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f5383k;

    /* renamed from: l, reason: collision with root package name */
    private View f5384l;

    /* renamed from: m, reason: collision with root package name */
    private View f5385m;

    /* renamed from: n, reason: collision with root package name */
    private Object f5386n;

    /* renamed from: o, reason: collision with root package name */
    private Bundle f5387o = new Bundle();

    /* renamed from: p, reason: collision with root package name */
    private boolean f5388p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f5389q;

    public final void A(Double d8) {
        this.f5379g = d8;
    }

    public final void B(String str) {
        this.f5380h = str;
    }

    public void C(View view, Map<String, View> map, Map<String, View> map2) {
    }

    public void D(View view) {
    }

    public final void E(VideoController videoController) {
        this.f5382j = videoController;
    }

    public final Object F() {
        return this.f5386n;
    }

    public final void G(Object obj) {
        this.f5386n = obj;
    }

    public final View H() {
        return this.f5385m;
    }

    public View a() {
        return this.f5384l;
    }

    public final String b() {
        return this.f5378f;
    }

    public final String c() {
        return this.f5375c;
    }

    public final String d() {
        return this.f5377e;
    }

    public final Bundle e() {
        return this.f5387o;
    }

    public final String f() {
        return this.f5373a;
    }

    public final NativeAd.Image g() {
        return this.f5376d;
    }

    public final List<NativeAd.Image> h() {
        return this.f5374b;
    }

    public final boolean i() {
        return this.f5389q;
    }

    public final boolean j() {
        return this.f5388p;
    }

    public final String k() {
        return this.f5381i;
    }

    public final Double l() {
        return this.f5379g;
    }

    public final String m() {
        return this.f5380h;
    }

    public final VideoController n() {
        return this.f5382j;
    }

    public void o(View view) {
    }

    public boolean p() {
        return this.f5383k;
    }

    public void q() {
    }

    public final void r(String str) {
        this.f5378f = str;
    }

    public final void s(String str) {
        this.f5375c = str;
    }

    public final void t(String str) {
        this.f5377e = str;
    }

    public final void u(String str) {
        this.f5373a = str;
    }

    public final void v(NativeAd.Image image) {
        this.f5376d = image;
    }

    public final void w(List<NativeAd.Image> list) {
        this.f5374b = list;
    }

    public final void x(boolean z8) {
        this.f5389q = z8;
    }

    public final void y(boolean z8) {
        this.f5388p = z8;
    }

    public final void z(String str) {
        this.f5381i = str;
    }
}
