package com.google.android.gms.ads.mediation;

import android.os.Bundle;
import android.view.View;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.internal.ads.zzadh;
import java.util.Map;

@zzadh
/* loaded from: classes.dex */
public class NativeAdMapper {

    /* renamed from: a, reason: collision with root package name */
    protected boolean f5352a;

    /* renamed from: b, reason: collision with root package name */
    protected boolean f5353b;

    /* renamed from: c, reason: collision with root package name */
    protected Bundle f5354c = new Bundle();

    /* renamed from: d, reason: collision with root package name */
    protected View f5355d;

    /* renamed from: e, reason: collision with root package name */
    private View f5356e;

    /* renamed from: f, reason: collision with root package name */
    private VideoController f5357f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f5358g;

    public View a() {
        return this.f5355d;
    }

    public final Bundle b() {
        return this.f5354c;
    }

    public final boolean c() {
        return this.f5353b;
    }

    public final boolean d() {
        return this.f5352a;
    }

    public final VideoController e() {
        return this.f5357f;
    }

    public void f(View view) {
    }

    public boolean g() {
        return this.f5358g;
    }

    public void h() {
    }

    public final void i(boolean z8) {
        this.f5353b = z8;
    }

    public final void j(boolean z8) {
        this.f5352a = z8;
    }

    @Deprecated
    public void k(View view) {
    }

    public void l(View view, Map<String, View> map, Map<String, View> map2) {
    }

    public void m(View view) {
    }

    public final void n(VideoController videoController) {
        this.f5357f = videoController;
    }

    public final View o() {
        return this.f5356e;
    }
}
