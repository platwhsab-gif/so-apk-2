package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import ir.tapsell.sdk.models.requestModels.userExtraInfo.AppInfo;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import n.h;
import p.a;

/* loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: k, reason: collision with root package name */
    static final PorterDuff.Mode f1745k = PorterDuff.Mode.SRC_IN;

    /* renamed from: a, reason: collision with root package name */
    public int f1746a;

    /* renamed from: b, reason: collision with root package name */
    Object f1747b;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f1748c;

    /* renamed from: d, reason: collision with root package name */
    public Parcelable f1749d;

    /* renamed from: e, reason: collision with root package name */
    public int f1750e;

    /* renamed from: f, reason: collision with root package name */
    public int f1751f;

    /* renamed from: g, reason: collision with root package name */
    public ColorStateList f1752g;

    /* renamed from: h, reason: collision with root package name */
    PorterDuff.Mode f1753h;

    /* renamed from: i, reason: collision with root package name */
    public String f1754i;

    /* renamed from: j, reason: collision with root package name */
    public String f1755j;

    public IconCompat() {
        this.f1746a = -1;
        this.f1748c = null;
        this.f1749d = null;
        this.f1750e = 0;
        this.f1751f = 0;
        this.f1752g = null;
        this.f1753h = f1745k;
        this.f1754i = null;
    }

    private IconCompat(int i8) {
        this.f1746a = -1;
        this.f1748c = null;
        this.f1749d = null;
        this.f1750e = 0;
        this.f1751f = 0;
        this.f1752g = null;
        this.f1753h = f1745k;
        this.f1754i = null;
        this.f1746a = i8;
    }

    static Bitmap f(Bitmap bitmap, boolean z8) {
        int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        float f8 = iMin;
        float f9 = 0.5f * f8;
        float f10 = 0.9166667f * f9;
        if (z8) {
            float f11 = 0.010416667f * f8;
            paint.setColor(0);
            paint.setShadowLayer(f11, 0.0f, f8 * 0.020833334f, 1023410176);
            canvas.drawCircle(f9, f9, f10, paint);
            paint.setShadowLayer(f11, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f9, f9, f10, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - iMin)) / 2, (-(bitmap.getHeight() - iMin)) / 2);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f9, f9, f10, paint);
        canvas.setBitmap(null);
        return bitmapCreateBitmap;
    }

    public static IconCompat g(Bitmap bitmap) {
        if (bitmap == null) {
            throw new IllegalArgumentException("Bitmap must not be null.");
        }
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.f1747b = bitmap;
        return iconCompat;
    }

    public static IconCompat h(Context context, int i8) {
        if (context != null) {
            return i(context.getResources(), context.getPackageName(), i8);
        }
        throw new IllegalArgumentException("Context must not be null.");
    }

    public static IconCompat i(Resources resources, String str, int i8) {
        if (str == null) {
            throw new IllegalArgumentException("Package must not be null.");
        }
        if (i8 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f1750e = i8;
        if (resources != null) {
            try {
                iconCompat.f1747b = resources.getResourceName(i8);
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else {
            iconCompat.f1747b = str;
        }
        iconCompat.f1755j = str;
        return iconCompat;
    }

    private static int l(Icon icon) {
        if (Build.VERSION.SDK_INT >= 28) {
            return icon.getResId();
        }
        try {
            return ((Integer) icon.getClass().getMethod("getResId", new Class[0]).invoke(icon, new Object[0])).intValue();
        } catch (IllegalAccessException e8) {
            Log.e("IconCompat", "Unable to get icon resource", e8);
            return 0;
        } catch (NoSuchMethodException e9) {
            Log.e("IconCompat", "Unable to get icon resource", e9);
            return 0;
        } catch (InvocationTargetException e10) {
            Log.e("IconCompat", "Unable to get icon resource", e10);
            return 0;
        }
    }

    private static String n(Icon icon) {
        if (Build.VERSION.SDK_INT >= 28) {
            return icon.getResPackage();
        }
        try {
            return (String) icon.getClass().getMethod("getResPackage", new Class[0]).invoke(icon, new Object[0]);
        } catch (IllegalAccessException e8) {
            Log.e("IconCompat", "Unable to get icon package", e8);
            return null;
        } catch (NoSuchMethodException e9) {
            Log.e("IconCompat", "Unable to get icon package", e9);
            return null;
        } catch (InvocationTargetException e10) {
            Log.e("IconCompat", "Unable to get icon package", e10);
            return null;
        }
    }

    private static Resources o(Context context, String str) {
        if ("android".equals(str)) {
            return Resources.getSystem();
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 8192);
            if (applicationInfo != null) {
                return packageManager.getResourcesForApplication(applicationInfo);
            }
            return null;
        } catch (PackageManager.NameNotFoundException e8) {
            Log.e("IconCompat", String.format("Unable to find pkg=%s for icon", str), e8);
            return null;
        }
    }

    private static int q(Icon icon) {
        StringBuilder sb;
        if (Build.VERSION.SDK_INT >= 28) {
            return icon.getType();
        }
        try {
            return ((Integer) icon.getClass().getMethod("getType", new Class[0]).invoke(icon, new Object[0])).intValue();
        } catch (IllegalAccessException e8) {
            e = e8;
            sb = new StringBuilder();
            sb.append("Unable to get icon type ");
            sb.append(icon);
            Log.e("IconCompat", sb.toString(), e);
            return -1;
        } catch (NoSuchMethodException e9) {
            e = e9;
            sb = new StringBuilder();
            sb.append("Unable to get icon type ");
            sb.append(icon);
            Log.e("IconCompat", sb.toString(), e);
            return -1;
        } catch (InvocationTargetException e10) {
            e = e10;
            sb = new StringBuilder();
            sb.append("Unable to get icon type ");
            sb.append(icon);
            Log.e("IconCompat", sb.toString(), e);
            return -1;
        }
    }

    private static Uri s(Icon icon) {
        if (Build.VERSION.SDK_INT >= 28) {
            return icon.getUri();
        }
        try {
            return (Uri) icon.getClass().getMethod("getUri", new Class[0]).invoke(icon, new Object[0]);
        } catch (IllegalAccessException e8) {
            Log.e("IconCompat", "Unable to get icon uri", e8);
            return null;
        } catch (NoSuchMethodException e9) {
            Log.e("IconCompat", "Unable to get icon uri", e9);
            return null;
        } catch (InvocationTargetException e10) {
            Log.e("IconCompat", "Unable to get icon uri", e10);
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private Drawable v(Context context) {
        switch (this.f1746a) {
            case 1:
                return new BitmapDrawable(context.getResources(), (Bitmap) this.f1747b);
            case 2:
                String strM = m();
                if (TextUtils.isEmpty(strM)) {
                    strM = context.getPackageName();
                }
                try {
                    return h.d(o(context, strM), this.f1750e, context.getTheme());
                } catch (RuntimeException e8) {
                    Log.e("IconCompat", String.format("Unable to load resource 0x%08x from pkg=%s", Integer.valueOf(this.f1750e), this.f1747b), e8);
                    break;
                }
            case 3:
                return new BitmapDrawable(context.getResources(), BitmapFactory.decodeByteArray((byte[]) this.f1747b, this.f1750e, this.f1751f));
            case 4:
                InputStream inputStreamT = t(context);
                if (inputStreamT != null) {
                    return new BitmapDrawable(context.getResources(), BitmapFactory.decodeStream(inputStreamT));
                }
                return null;
            case 5:
                return new BitmapDrawable(context.getResources(), f((Bitmap) this.f1747b, false));
            case 6:
                InputStream inputStreamT2 = t(context);
                if (inputStreamT2 != null) {
                    return Build.VERSION.SDK_INT >= 26 ? new AdaptiveIconDrawable(null, new BitmapDrawable(context.getResources(), BitmapFactory.decodeStream(inputStreamT2))) : new BitmapDrawable(context.getResources(), f(BitmapFactory.decodeStream(inputStreamT2), false));
                }
                return null;
            default:
                return null;
        }
    }

    private static String y(int i8) {
        switch (i8) {
            case 1:
                return "BITMAP";
            case 2:
                return "RESOURCE";
            case 3:
                return "DATA";
            case 4:
                return "URI";
            case 5:
                return "BITMAP_MASKABLE";
            case 6:
                return "URI_MASKABLE";
            default:
                return "UNKNOWN";
        }
    }

    @Override // androidx.versionedparcelable.CustomVersionedParcelable
    public void c() {
        Parcelable parcelable;
        this.f1753h = PorterDuff.Mode.valueOf(this.f1754i);
        switch (this.f1746a) {
            case AppInfo.STATUS_NOT_FOUND /* -1 */:
                parcelable = this.f1749d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                break;
            case 0:
            default:
                return;
            case 1:
            case 5:
                parcelable = this.f1749d;
                if (parcelable == null) {
                    byte[] bArr = this.f1748c;
                    this.f1747b = bArr;
                    this.f1746a = 3;
                    this.f1750e = 0;
                    this.f1751f = bArr.length;
                    return;
                }
                break;
            case 2:
            case 4:
            case 6:
                String str = new String(this.f1748c, Charset.forName("UTF-16"));
                this.f1747b = str;
                if (this.f1746a == 2 && this.f1755j == null) {
                    this.f1755j = str.split(":", -1)[0];
                    return;
                }
                return;
            case 3:
                this.f1747b = this.f1748c;
                return;
        }
        this.f1747b = parcelable;
    }

    @Override // androidx.versionedparcelable.CustomVersionedParcelable
    public void d(boolean z8) {
        this.f1754i = this.f1753h.name();
        switch (this.f1746a) {
            case AppInfo.STATUS_NOT_FOUND /* -1 */:
                if (z8) {
                    throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
                }
                break;
            case 0:
            default:
                return;
            case 1:
            case 5:
                if (z8) {
                    Bitmap bitmap = (Bitmap) this.f1747b;
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                    this.f1748c = byteArrayOutputStream.toByteArray();
                    return;
                }
                break;
            case 2:
                this.f1748c = ((String) this.f1747b).getBytes(Charset.forName("UTF-16"));
                return;
            case 3:
                this.f1748c = (byte[]) this.f1747b;
                return;
            case 4:
            case 6:
                this.f1748c = this.f1747b.toString().getBytes(Charset.forName("UTF-16"));
                return;
        }
        this.f1749d = (Parcelable) this.f1747b;
    }

    public void e(Context context) {
        Object obj;
        if (this.f1746a != 2 || (obj = this.f1747b) == null) {
            return;
        }
        String str = (String) obj;
        if (str.contains(":")) {
            String str2 = str.split(":", -1)[1];
            String str3 = str2.split("/", -1)[0];
            String str4 = str2.split("/", -1)[1];
            String str5 = str.split(":", -1)[0];
            if ("0_resource_name_obfuscated".equals(str4)) {
                Log.i("IconCompat", "Found obfuscated resource, not trying to update resource id for it");
                return;
            }
            String strM = m();
            int identifier = o(context, strM).getIdentifier(str4, str3, str5);
            if (this.f1750e != identifier) {
                Log.i("IconCompat", "Id has changed for " + strM + " " + str);
                this.f1750e = identifier;
            }
        }
    }

    public Bitmap j() {
        int i8 = this.f1746a;
        if (i8 == -1 && Build.VERSION.SDK_INT >= 23) {
            Object obj = this.f1747b;
            if (obj instanceof Bitmap) {
                return (Bitmap) obj;
            }
            return null;
        }
        if (i8 == 1) {
            return (Bitmap) this.f1747b;
        }
        if (i8 == 5) {
            return f((Bitmap) this.f1747b, true);
        }
        throw new IllegalStateException("called getBitmap() on " + this);
    }

    public int k() {
        int i8 = this.f1746a;
        if (i8 == -1 && Build.VERSION.SDK_INT >= 23) {
            return l((Icon) this.f1747b);
        }
        if (i8 == 2) {
            return this.f1750e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public String m() {
        int i8 = this.f1746a;
        if (i8 == -1 && Build.VERSION.SDK_INT >= 23) {
            return n((Icon) this.f1747b);
        }
        if (i8 == 2) {
            return TextUtils.isEmpty(this.f1755j) ? ((String) this.f1747b).split(":", -1)[0] : this.f1755j;
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    public int p() {
        int i8 = this.f1746a;
        return (i8 != -1 || Build.VERSION.SDK_INT < 23) ? i8 : q((Icon) this.f1747b);
    }

    public Uri r() {
        int i8 = this.f1746a;
        if (i8 == -1 && Build.VERSION.SDK_INT >= 23) {
            return s((Icon) this.f1747b);
        }
        if (i8 == 4 || i8 == 6) {
            return Uri.parse((String) this.f1747b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    public InputStream t(Context context) {
        StringBuilder sb;
        String str;
        Uri uriR = r();
        String scheme = uriR.getScheme();
        if ("content".equals(scheme) || "file".equals(scheme)) {
            try {
                return context.getContentResolver().openInputStream(uriR);
            } catch (Exception e8) {
                e = e8;
                sb = new StringBuilder();
                str = "Unable to load image from URI: ";
            }
        } else {
            try {
                return new FileInputStream(new File((String) this.f1747b));
            } catch (FileNotFoundException e9) {
                e = e9;
                sb = new StringBuilder();
                str = "Unable to load image from path: ";
            }
        }
        sb.append(str);
        sb.append(uriR);
        Log.w("IconCompat", sb.toString(), e);
        return null;
    }

    public String toString() {
        int height;
        if (this.f1746a == -1) {
            return String.valueOf(this.f1747b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        sb.append(y(this.f1746a));
        switch (this.f1746a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f1747b).getWidth());
                sb.append("x");
                height = ((Bitmap) this.f1747b).getHeight();
                sb.append(height);
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f1755j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(k())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f1750e);
                if (this.f1751f != 0) {
                    sb.append(" off=");
                    height = this.f1751f;
                    sb.append(height);
                    break;
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f1747b);
                break;
        }
        if (this.f1752g != null) {
            sb.append(" tint=");
            sb.append(this.f1752g);
        }
        if (this.f1753h != f1745k) {
            sb.append(" mode=");
            sb.append(this.f1753h);
        }
        sb.append(")");
        return sb.toString();
    }

    public Drawable u(Context context) {
        e(context);
        if (Build.VERSION.SDK_INT >= 23) {
            return x(context).loadDrawable(context);
        }
        Drawable drawableV = v(context);
        if (drawableV != null && (this.f1752g != null || this.f1753h != f1745k)) {
            drawableV.mutate();
            a.n(drawableV, this.f1752g);
            a.o(drawableV, this.f1753h);
        }
        return drawableV;
    }

    @Deprecated
    public Icon w() {
        return x(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
    
        if (r0 >= 26) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.graphics.drawable.Icon x(android.content.Context r5) {
        /*
            r4 = this;
            int r0 = r4.f1746a
            r1 = 0
            r2 = 26
            switch(r0) {
                case -1: goto Lb5;
                case 0: goto L8;
                case 1: goto L9c;
                case 2: goto L91;
                case 3: goto L84;
                case 4: goto L7b;
                case 5: goto L65;
                case 6: goto L10;
                default: goto L8;
            }
        L8:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Unknown type"
            r5.<init>(r0)
            throw r5
        L10:
            int r0 = android.os.Build.VERSION.SDK_INT
            r3 = 30
            if (r0 < r3) goto L20
            android.net.Uri r5 = r4.r()
            android.graphics.drawable.Icon r5 = android.graphics.drawable.Icon.createWithAdaptiveBitmapContentUri(r5)
            goto La4
        L20:
            if (r5 == 0) goto L4a
            java.io.InputStream r5 = r4.t(r5)
            if (r5 == 0) goto L2f
            android.graphics.Bitmap r5 = android.graphics.BitmapFactory.decodeStream(r5)
            if (r0 < r2) goto L76
            goto L6d
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Cannot load adaptive icon from uri: "
            r0.append(r1)
            android.net.Uri r1 = r4.r()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r5.<init>(r0)
            throw r5
        L4a:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Context is required to resolve the file uri of the icon: "
            r0.append(r1)
            android.net.Uri r1 = r4.r()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r5.<init>(r0)
            throw r5
        L65:
            int r5 = android.os.Build.VERSION.SDK_INT
            if (r5 < r2) goto L72
            java.lang.Object r5 = r4.f1747b
            android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
        L6d:
            android.graphics.drawable.Icon r5 = android.graphics.drawable.Icon.createWithAdaptiveBitmap(r5)
            goto La4
        L72:
            java.lang.Object r5 = r4.f1747b
            android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
        L76:
            android.graphics.Bitmap r5 = f(r5, r1)
            goto La0
        L7b:
            java.lang.Object r5 = r4.f1747b
            java.lang.String r5 = (java.lang.String) r5
            android.graphics.drawable.Icon r5 = android.graphics.drawable.Icon.createWithContentUri(r5)
            goto La4
        L84:
            java.lang.Object r5 = r4.f1747b
            byte[] r5 = (byte[]) r5
            int r0 = r4.f1750e
            int r1 = r4.f1751f
            android.graphics.drawable.Icon r5 = android.graphics.drawable.Icon.createWithData(r5, r0, r1)
            goto La4
        L91:
            java.lang.String r5 = r4.m()
            int r0 = r4.f1750e
            android.graphics.drawable.Icon r5 = android.graphics.drawable.Icon.createWithResource(r5, r0)
            goto La4
        L9c:
            java.lang.Object r5 = r4.f1747b
            android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
        La0:
            android.graphics.drawable.Icon r5 = android.graphics.drawable.Icon.createWithBitmap(r5)
        La4:
            android.content.res.ColorStateList r0 = r4.f1752g
            if (r0 == 0) goto Lab
            r5.setTintList(r0)
        Lab:
            android.graphics.PorterDuff$Mode r0 = r4.f1753h
            android.graphics.PorterDuff$Mode r1 = androidx.core.graphics.drawable.IconCompat.f1745k
            if (r0 == r1) goto Lb4
            r5.setTintMode(r0)
        Lb4:
            return r5
        Lb5:
            java.lang.Object r5 = r4.f1747b
            android.graphics.drawable.Icon r5 = (android.graphics.drawable.Icon) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.drawable.IconCompat.x(android.content.Context):android.graphics.drawable.Icon");
    }
}
