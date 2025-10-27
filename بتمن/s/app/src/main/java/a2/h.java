package a2;

import android.net.Uri;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.offline.StreamKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import v0.r1;

/* loaded from: classes.dex */
public class h extends i {

    /* renamed from: n, reason: collision with root package name */
    public static final h f287n = new h("", Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), null, Collections.emptyList(), false, Collections.emptyMap(), Collections.emptyList());

    /* renamed from: d, reason: collision with root package name */
    public final List<Uri> f288d;

    /* renamed from: e, reason: collision with root package name */
    public final List<b> f289e;

    /* renamed from: f, reason: collision with root package name */
    public final List<a> f290f;

    /* renamed from: g, reason: collision with root package name */
    public final List<a> f291g;

    /* renamed from: h, reason: collision with root package name */
    public final List<a> f292h;

    /* renamed from: i, reason: collision with root package name */
    public final List<a> f293i;

    /* renamed from: j, reason: collision with root package name */
    public final r1 f294j;

    /* renamed from: k, reason: collision with root package name */
    public final List<r1> f295k;

    /* renamed from: l, reason: collision with root package name */
    public final Map<String, String> f296l;

    /* renamed from: m, reason: collision with root package name */
    public final List<DrmInitData> f297m;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final Uri f298a;

        /* renamed from: b, reason: collision with root package name */
        public final r1 f299b;

        /* renamed from: c, reason: collision with root package name */
        public final String f300c;

        /* renamed from: d, reason: collision with root package name */
        public final String f301d;

        public a(Uri uri, r1 r1Var, String str, String str2) {
            this.f298a = uri;
            this.f299b = r1Var;
            this.f300c = str;
            this.f301d = str2;
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final Uri f302a;

        /* renamed from: b, reason: collision with root package name */
        public final r1 f303b;

        /* renamed from: c, reason: collision with root package name */
        public final String f304c;

        /* renamed from: d, reason: collision with root package name */
        public final String f305d;

        /* renamed from: e, reason: collision with root package name */
        public final String f306e;

        /* renamed from: f, reason: collision with root package name */
        public final String f307f;

        public b(Uri uri, r1 r1Var, String str, String str2, String str3, String str4) {
            this.f302a = uri;
            this.f303b = r1Var;
            this.f304c = str;
            this.f305d = str2;
            this.f306e = str3;
            this.f307f = str4;
        }

        public static b b(Uri uri) {
            return new b(uri, new r1.b().S("0").K("application/x-mpegURL").E(), null, null, null, null);
        }

        public b a(r1 r1Var) {
            return new b(this.f302a, r1Var, this.f304c, this.f305d, this.f306e, this.f307f);
        }
    }

    public h(String str, List<String> list, List<b> list2, List<a> list3, List<a> list4, List<a> list5, List<a> list6, r1 r1Var, List<r1> list7, boolean z8, Map<String, String> map, List<DrmInitData> list8) {
        super(str, list, z8);
        this.f288d = Collections.unmodifiableList(f(list2, list3, list4, list5, list6));
        this.f289e = Collections.unmodifiableList(list2);
        this.f290f = Collections.unmodifiableList(list3);
        this.f291g = Collections.unmodifiableList(list4);
        this.f292h = Collections.unmodifiableList(list5);
        this.f293i = Collections.unmodifiableList(list6);
        this.f294j = r1Var;
        this.f295k = list7 != null ? Collections.unmodifiableList(list7) : null;
        this.f296l = Collections.unmodifiableMap(map);
        this.f297m = Collections.unmodifiableList(list8);
    }

    private static void b(List<a> list, List<Uri> list2) {
        for (int i8 = 0; i8 < list.size(); i8++) {
            Uri uri = list.get(i8).f298a;
            if (uri != null && !list2.contains(uri)) {
                list2.add(uri);
            }
        }
    }

    private static <T> List<T> d(List<T> list, int i8, List<StreamKey> list2) {
        ArrayList arrayList = new ArrayList(list2.size());
        for (int i9 = 0; i9 < list.size(); i9++) {
            T t8 = list.get(i9);
            int i10 = 0;
            while (true) {
                if (i10 < list2.size()) {
                    StreamKey streamKey = list2.get(i10);
                    if (streamKey.f4673h == i8 && streamKey.f4674i == i9) {
                        arrayList.add(t8);
                        break;
                    }
                    i10++;
                }
            }
        }
        return arrayList;
    }

    public static h e(String str) {
        return new h("", Collections.emptyList(), Collections.singletonList(b.b(Uri.parse(str))), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), null, null, false, Collections.emptyMap(), Collections.emptyList());
    }

    private static List<Uri> f(List<b> list, List<a> list2, List<a> list3, List<a> list4, List<a> list5) {
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < list.size(); i8++) {
            Uri uri = list.get(i8).f302a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
        b(list2, arrayList);
        b(list3, arrayList);
        b(list4, arrayList);
        b(list5, arrayList);
        return arrayList;
    }

    @Override // t1.a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public h a(List<StreamKey> list) {
        return new h(this.f308a, this.f309b, d(this.f289e, 0, list), Collections.emptyList(), d(this.f291g, 1, list), d(this.f292h, 2, list), Collections.emptyList(), this.f294j, this.f295k, this.f310c, this.f296l, this.f297m);
    }
}
