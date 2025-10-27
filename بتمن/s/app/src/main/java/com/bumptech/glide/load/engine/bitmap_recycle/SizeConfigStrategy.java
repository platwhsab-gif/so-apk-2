package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import android.os.Build;
import com.bumptech.glide.util.Util;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* loaded from: classes.dex */
public class SizeConfigStrategy implements e {

    /* renamed from: d, reason: collision with root package name */
    private static final Bitmap.Config[] f3510d;

    /* renamed from: e, reason: collision with root package name */
    private static final Bitmap.Config[] f3511e;

    /* renamed from: f, reason: collision with root package name */
    private static final Bitmap.Config[] f3512f;

    /* renamed from: g, reason: collision with root package name */
    private static final Bitmap.Config[] f3513g;

    /* renamed from: h, reason: collision with root package name */
    private static final Bitmap.Config[] f3514h;

    /* renamed from: a, reason: collision with root package name */
    private final c f3515a = new c();

    /* renamed from: b, reason: collision with root package name */
    private final d<b, Bitmap> f3516b = new d<>();

    /* renamed from: c, reason: collision with root package name */
    private final Map<Bitmap.Config, NavigableMap<Integer, Integer>> f3517c = new HashMap();

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3518a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f3518a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3518a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3518a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3518a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static final class b implements f {

        /* renamed from: a, reason: collision with root package name */
        private final c f3519a;

        /* renamed from: b, reason: collision with root package name */
        int f3520b;

        /* renamed from: c, reason: collision with root package name */
        private Bitmap.Config f3521c;

        public b(c cVar) {
            this.f3519a = cVar;
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.f
        public void a() {
            this.f3519a.c(this);
        }

        public void b(int i8, Bitmap.Config config) {
            this.f3520b = i8;
            this.f3521c = config;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f3520b == bVar.f3520b && Util.d(this.f3521c, bVar.f3521c);
        }

        public int hashCode() {
            int i8 = this.f3520b * 31;
            Bitmap.Config config = this.f3521c;
            return i8 + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return SizeConfigStrategy.i(this.f3520b, this.f3521c);
        }
    }

    static class c extends com.bumptech.glide.load.engine.bitmap_recycle.c<b> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.bumptech.glide.load.engine.bitmap_recycle.c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public b a() {
            return new b(this);
        }

        public b e(int i8, Bitmap.Config config) {
            b bVarB = b();
            bVarB.b(i8, config);
            return bVarB;
        }
    }

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, 3);
            configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        }
        f3510d = configArr;
        f3511e = configArr;
        f3512f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f3513g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f3514h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    private void g(Integer num, Bitmap bitmap) {
        NavigableMap<Integer, Integer> navigableMapK = k(bitmap.getConfig());
        Integer num2 = (Integer) navigableMapK.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapK.remove(num);
                return;
            } else {
                navigableMapK.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + f(bitmap) + ", this: " + this);
    }

    private b h(int i8, Bitmap.Config config) {
        b bVarE = this.f3515a.e(i8, config);
        for (Bitmap.Config config2 : j(config)) {
            Integer numCeilingKey = k(config2).ceilingKey(Integer.valueOf(i8));
            if (numCeilingKey != null && numCeilingKey.intValue() <= i8 * 8) {
                if (numCeilingKey.intValue() == i8) {
                    if (config2 == null) {
                        if (config == null) {
                            return bVarE;
                        }
                    } else if (config2.equals(config)) {
                        return bVarE;
                    }
                }
                this.f3515a.c(bVarE);
                return this.f3515a.e(numCeilingKey.intValue(), config2);
            }
        }
        return bVarE;
    }

    static String i(int i8, Bitmap.Config config) {
        return "[" + i8 + "](" + config + ")";
    }

    private static Bitmap.Config[] j(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && Bitmap.Config.RGBA_F16.equals(config)) {
            return f3511e;
        }
        int i8 = a.f3518a[config.ordinal()];
        return i8 != 1 ? i8 != 2 ? i8 != 3 ? i8 != 4 ? new Bitmap.Config[]{config} : f3514h : f3513g : f3512f : f3510d;
    }

    private NavigableMap<Integer, Integer> k(Bitmap.Config config) {
        NavigableMap<Integer, Integer> navigableMap = this.f3517c.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f3517c.put(config, treeMap);
        return treeMap;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.e
    public Bitmap a() {
        Bitmap bitmapF = this.f3516b.f();
        if (bitmapF != null) {
            g(Integer.valueOf(Util.h(bitmapF)), bitmapF);
        }
        return bitmapF;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.e
    public String b(int i8, int i9, Bitmap.Config config) {
        return i(Util.g(i8, i9, config), config);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.e
    public void c(Bitmap bitmap) {
        b bVarE = this.f3515a.e(Util.h(bitmap), bitmap.getConfig());
        this.f3516b.d(bVarE, bitmap);
        NavigableMap<Integer, Integer> navigableMapK = k(bitmap.getConfig());
        Integer num = (Integer) navigableMapK.get(Integer.valueOf(bVarE.f3520b));
        navigableMapK.put(Integer.valueOf(bVarE.f3520b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.e
    public Bitmap d(int i8, int i9, Bitmap.Config config) {
        b bVarH = h(Util.g(i8, i9, config), config);
        Bitmap bitmapA = this.f3516b.a(bVarH);
        if (bitmapA != null) {
            g(Integer.valueOf(bVarH.f3520b), bitmapA);
            bitmapA.reconfigure(i8, i9, config);
        }
        return bitmapA;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.e
    public int e(Bitmap bitmap) {
        return Util.h(bitmap);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.e
    public String f(Bitmap bitmap) {
        return i(Util.h(bitmap), bitmap.getConfig());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SizeConfigStrategy{groupedMap=");
        sb.append(this.f3516b);
        sb.append(", sortedSizes=(");
        for (Map.Entry<Bitmap.Config, NavigableMap<Integer, Integer>> entry : this.f3517c.entrySet()) {
            sb.append(entry.getKey());
            sb.append('[');
            sb.append(entry.getValue());
            sb.append("], ");
        }
        if (!this.f3517c.isEmpty()) {
            sb.replace(sb.length() - 2, sb.length(), "");
        }
        sb.append(")}");
        return sb.toString();
    }
}
