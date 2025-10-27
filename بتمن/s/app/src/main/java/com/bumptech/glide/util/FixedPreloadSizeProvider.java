package com.bumptech.glide.util;

import com.bumptech.glide.ListPreloader;

/* loaded from: classes.dex */
public class FixedPreloadSizeProvider<T> implements ListPreloader.PreloadSizeProvider<T> {

    /* renamed from: a, reason: collision with root package name */
    private final int[] f4262a;

    @Override // com.bumptech.glide.ListPreloader.PreloadSizeProvider
    public int[] a(T t8, int i8, int i9) {
        return this.f4262a;
    }
}
