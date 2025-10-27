package com.google.android.gms.ads.mediation;

import com.google.android.gms.ads.formats.NativeAd;
import java.util.List;

/* loaded from: classes.dex */
public class NativeContentAdMapper extends NativeAdMapper {

    /* renamed from: h, reason: collision with root package name */
    private String f5367h;

    /* renamed from: i, reason: collision with root package name */
    private List<NativeAd.Image> f5368i;

    /* renamed from: j, reason: collision with root package name */
    private String f5369j;

    /* renamed from: k, reason: collision with root package name */
    private NativeAd.Image f5370k;

    /* renamed from: l, reason: collision with root package name */
    private String f5371l;

    /* renamed from: m, reason: collision with root package name */
    private String f5372m;

    public final void A(NativeAd.Image image) {
        this.f5370k = image;
    }

    public final String p() {
        return this.f5372m;
    }

    public final String q() {
        return this.f5369j;
    }

    public final String r() {
        return this.f5371l;
    }

    public final String s() {
        return this.f5367h;
    }

    public final List<NativeAd.Image> t() {
        return this.f5368i;
    }

    public final NativeAd.Image u() {
        return this.f5370k;
    }

    public final void v(String str) {
        this.f5372m = str;
    }

    public final void w(String str) {
        this.f5369j = str;
    }

    public final void x(String str) {
        this.f5371l = str;
    }

    public final void y(String str) {
        this.f5367h = str;
    }

    public final void z(List<NativeAd.Image> list) {
        this.f5368i = list;
    }
}
