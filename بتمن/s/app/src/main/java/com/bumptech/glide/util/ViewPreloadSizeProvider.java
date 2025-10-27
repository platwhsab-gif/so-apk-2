package com.bumptech.glide.util;

import com.bumptech.glide.ListPreloader;
import com.bumptech.glide.request.target.SizeReadyCallback;
import java.util.Arrays;

/* loaded from: classes.dex */
public class ViewPreloadSizeProvider<T> implements ListPreloader.PreloadSizeProvider<T>, SizeReadyCallback {

    /* renamed from: a, reason: collision with root package name */
    private int[] f4278a;

    @Override // com.bumptech.glide.ListPreloader.PreloadSizeProvider
    public int[] a(T t8, int i8, int i9) {
        int[] iArr = this.f4278a;
        if (iArr == null) {
            return null;
        }
        return Arrays.copyOf(iArr, iArr.length);
    }

    @Override // com.bumptech.glide.request.target.SizeReadyCallback
    public void e(int i8, int i9) {
        this.f4278a = new int[]{i8, i9};
    }
}
