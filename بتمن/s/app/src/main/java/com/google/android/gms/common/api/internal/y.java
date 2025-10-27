package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.Objects;

/* loaded from: classes.dex */
final class y {

    /* renamed from: a, reason: collision with root package name */
    private final ApiKey<?> f5742a;

    /* renamed from: b, reason: collision with root package name */
    private final Feature f5743b;

    /* synthetic */ y(ApiKey apiKey, Feature feature, zabr zabrVar) {
        this.f5742a = apiKey;
        this.f5743b = feature;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof y)) {
            y yVar = (y) obj;
            if (Objects.a(this.f5742a, yVar.f5742a) && Objects.a(this.f5743b, yVar.f5743b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.b(this.f5742a, this.f5743b);
    }

    public final String toString() {
        return Objects.c(this).a("key", this.f5742a).a("feature", this.f5743b).toString();
    }
}
