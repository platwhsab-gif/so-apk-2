package q4;

import android.graphics.Bitmap;
import android.net.Uri;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private int f16138a;

    /* renamed from: b, reason: collision with root package name */
    private int f16139b;

    /* renamed from: c, reason: collision with root package name */
    private Bitmap.CompressFormat f16140c;

    /* renamed from: d, reason: collision with root package name */
    private int f16141d;

    /* renamed from: e, reason: collision with root package name */
    private String f16142e;

    /* renamed from: f, reason: collision with root package name */
    private String f16143f;

    /* renamed from: g, reason: collision with root package name */
    private b f16144g;

    /* renamed from: h, reason: collision with root package name */
    private Uri f16145h;

    /* renamed from: i, reason: collision with root package name */
    private Uri f16146i;

    public a(int i8, int i9, Bitmap.CompressFormat compressFormat, int i10, String str, String str2, b bVar) {
        this.f16138a = i8;
        this.f16139b = i9;
        this.f16140c = compressFormat;
        this.f16141d = i10;
        this.f16142e = str;
        this.f16143f = str2;
        this.f16144g = bVar;
    }

    public Bitmap.CompressFormat a() {
        return this.f16140c;
    }

    public int b() {
        return this.f16141d;
    }

    public Uri c() {
        return this.f16145h;
    }

    public Uri d() {
        return this.f16146i;
    }

    public b e() {
        return this.f16144g;
    }

    public String f() {
        return this.f16142e;
    }

    public String g() {
        return this.f16143f;
    }

    public int h() {
        return this.f16138a;
    }

    public int i() {
        return this.f16139b;
    }

    public void j(Uri uri) {
        this.f16145h = uri;
    }

    public void k(Uri uri) {
        this.f16146i = uri;
    }
}
