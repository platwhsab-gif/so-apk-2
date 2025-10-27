package com.google.android.gms.ads.mediation;

import com.google.android.gms.ads.formats.NativeAd;
import java.util.List;

/* loaded from: classes.dex */
public class NativeAppInstallAdMapper extends NativeAdMapper {

    /* renamed from: h, reason: collision with root package name */
    private String f5359h;

    /* renamed from: i, reason: collision with root package name */
    private List<NativeAd.Image> f5360i;

    /* renamed from: j, reason: collision with root package name */
    private String f5361j;

    /* renamed from: k, reason: collision with root package name */
    private NativeAd.Image f5362k;

    /* renamed from: l, reason: collision with root package name */
    private String f5363l;

    /* renamed from: m, reason: collision with root package name */
    private double f5364m;

    /* renamed from: n, reason: collision with root package name */
    private String f5365n;

    /* renamed from: o, reason: collision with root package name */
    private String f5366o;

    public final void A(NativeAd.Image image) {
        this.f5362k = image;
    }

    public final void B(List<NativeAd.Image> list) {
        this.f5360i = list;
    }

    public final void C(String str) {
        this.f5366o = str;
    }

    public final void D(double d8) {
        this.f5364m = d8;
    }

    public final void E(String str) {
        this.f5365n = str;
    }

    public final String p() {
        return this.f5361j;
    }

    public final String q() {
        return this.f5363l;
    }

    public final String r() {
        return this.f5359h;
    }

    public final NativeAd.Image s() {
        return this.f5362k;
    }

    public final List<NativeAd.Image> t() {
        return this.f5360i;
    }

    public final String u() {
        return this.f5366o;
    }

    public final double v() {
        return this.f5364m;
    }

    public final String w() {
        return this.f5365n;
    }

    public final void x(String str) {
        this.f5361j = str;
    }

    public final void y(String str) {
        this.f5363l = str;
    }

    public final void z(String str) {
        this.f5359h = str;
    }
}
