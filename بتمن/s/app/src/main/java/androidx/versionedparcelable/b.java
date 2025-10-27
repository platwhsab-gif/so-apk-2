package androidx.versionedparcelable;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
class b extends a {

    /* renamed from: d, reason: collision with root package name */
    private final SparseIntArray f2892d;

    /* renamed from: e, reason: collision with root package name */
    private final Parcel f2893e;

    /* renamed from: f, reason: collision with root package name */
    private final int f2894f;

    /* renamed from: g, reason: collision with root package name */
    private final int f2895g;

    /* renamed from: h, reason: collision with root package name */
    private final String f2896h;

    /* renamed from: i, reason: collision with root package name */
    private int f2897i;

    /* renamed from: j, reason: collision with root package name */
    private int f2898j;

    /* renamed from: k, reason: collision with root package name */
    private int f2899k;

    b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new m.a(), new m.a(), new m.a());
    }

    private b(Parcel parcel, int i8, int i9, String str, m.a<String, Method> aVar, m.a<String, Method> aVar2, m.a<String, Class> aVar3) {
        super(aVar, aVar2, aVar3);
        this.f2892d = new SparseIntArray();
        this.f2897i = -1;
        this.f2898j = 0;
        this.f2899k = -1;
        this.f2893e = parcel;
        this.f2894f = i8;
        this.f2895g = i9;
        this.f2898j = i8;
        this.f2896h = str;
    }

    @Override // androidx.versionedparcelable.a
    public String D() {
        return this.f2893e.readString();
    }

    @Override // androidx.versionedparcelable.a
    public IBinder F() {
        return this.f2893e.readStrongBinder();
    }

    @Override // androidx.versionedparcelable.a
    public void J(int i8) {
        a();
        this.f2897i = i8;
        this.f2892d.put(i8, this.f2893e.dataPosition());
        X(0);
        X(i8);
    }

    @Override // androidx.versionedparcelable.a
    public void L(boolean z8) {
        this.f2893e.writeInt(z8 ? 1 : 0);
    }

    @Override // androidx.versionedparcelable.a
    public void N(Bundle bundle) {
        this.f2893e.writeBundle(bundle);
    }

    @Override // androidx.versionedparcelable.a
    public void P(byte[] bArr) {
        if (bArr == null) {
            this.f2893e.writeInt(-1);
        } else {
            this.f2893e.writeInt(bArr.length);
            this.f2893e.writeByteArray(bArr);
        }
    }

    @Override // androidx.versionedparcelable.a
    protected void R(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f2893e, 0);
    }

    @Override // androidx.versionedparcelable.a
    public void V(float f8) {
        this.f2893e.writeFloat(f8);
    }

    @Override // androidx.versionedparcelable.a
    public void X(int i8) {
        this.f2893e.writeInt(i8);
    }

    @Override // androidx.versionedparcelable.a
    public void a() {
        int i8 = this.f2897i;
        if (i8 >= 0) {
            int i9 = this.f2892d.get(i8);
            int iDataPosition = this.f2893e.dataPosition();
            this.f2893e.setDataPosition(i9);
            this.f2893e.writeInt(iDataPosition - i9);
            this.f2893e.setDataPosition(iDataPosition);
        }
    }

    @Override // androidx.versionedparcelable.a
    public void a0(long j8) {
        this.f2893e.writeLong(j8);
    }

    @Override // androidx.versionedparcelable.a
    protected a b() {
        Parcel parcel = this.f2893e;
        int iDataPosition = parcel.dataPosition();
        int i8 = this.f2898j;
        if (i8 == this.f2894f) {
            i8 = this.f2895g;
        }
        return new b(parcel, iDataPosition, i8, this.f2896h + "  ", this.f2888a, this.f2889b, this.f2890c);
    }

    @Override // androidx.versionedparcelable.a
    public void c0(Parcelable parcelable) {
        this.f2893e.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.a
    public void g0(String str) {
        this.f2893e.writeString(str);
    }

    @Override // androidx.versionedparcelable.a
    public boolean h() {
        return this.f2893e.readInt() != 0;
    }

    @Override // androidx.versionedparcelable.a
    public void i0(IBinder iBinder) {
        this.f2893e.writeStrongBinder(iBinder);
    }

    @Override // androidx.versionedparcelable.a
    public Bundle j() {
        return this.f2893e.readBundle(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.a
    public byte[] l() {
        int i8 = this.f2893e.readInt();
        if (i8 < 0) {
            return null;
        }
        byte[] bArr = new byte[i8];
        this.f2893e.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.a
    protected CharSequence n() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f2893e);
    }

    @Override // androidx.versionedparcelable.a
    public boolean q(int i8) {
        while (this.f2898j < this.f2895g) {
            int i9 = this.f2899k;
            if (i9 == i8) {
                return true;
            }
            if (String.valueOf(i9).compareTo(String.valueOf(i8)) > 0) {
                return false;
            }
            this.f2893e.setDataPosition(this.f2898j);
            int i10 = this.f2893e.readInt();
            this.f2899k = this.f2893e.readInt();
            this.f2898j += i10;
        }
        return this.f2899k == i8;
    }

    @Override // androidx.versionedparcelable.a
    public float r() {
        return this.f2893e.readFloat();
    }

    @Override // androidx.versionedparcelable.a
    public int u() {
        return this.f2893e.readInt();
    }

    @Override // androidx.versionedparcelable.a
    public long x() {
        return this.f2893e.readLong();
    }

    @Override // androidx.versionedparcelable.a
    public <T extends Parcelable> T z() {
        return (T) this.f2893e.readParcelable(getClass().getClassLoader());
    }
}
