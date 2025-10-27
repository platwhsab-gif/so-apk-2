package ir.tapsell.sdk.f.j;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.telephony.CellLocation;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;

@SuppressLint({"ParcelCreator"})
/* loaded from: classes.dex */
public class a implements Parcelable {

    /* renamed from: g, reason: collision with root package name */
    private String f13217g;

    /* renamed from: h, reason: collision with root package name */
    private int f13218h;

    /* renamed from: i, reason: collision with root package name */
    private int f13219i;

    /* renamed from: j, reason: collision with root package name */
    private int f13220j;

    /* renamed from: k, reason: collision with root package name */
    private int f13221k;

    /* renamed from: l, reason: collision with root package name */
    private int f13222l;

    /* renamed from: m, reason: collision with root package name */
    private int f13223m;

    /* renamed from: n, reason: collision with root package name */
    private int f13224n;

    /* renamed from: o, reason: collision with root package name */
    private int f13225o;

    public a() {
        q();
    }

    static String b(int i8) {
        switch (i8) {
            case 1:
            case 2:
                return "gsm";
            case 3:
            case 8:
            case 9:
            case 10:
            case 15:
                return "wcdma";
            case 4:
            default:
                return "";
            case 5:
            case 6:
            case 7:
            case 11:
            case 12:
            case 14:
                return "cdma";
            case 13:
                return "lte";
        }
    }

    public String a() {
        return this.f13217g;
    }

    void c(int i8, int i9, int i10, int i11) {
        this.f13217g = "cdma";
        if (i10 == Integer.MAX_VALUE) {
            i10 = -1;
        }
        this.f13219i = i10;
        if (i9 == Integer.MAX_VALUE) {
            i9 = -1;
        }
        this.f13221k = i9;
        if (i8 == Integer.MAX_VALUE) {
            i8 = -1;
        }
        this.f13220j = i8;
        this.f13222l = i11;
    }

    public void d(int i8, int i9, int i10, int i11, int i12) {
        this.f13217g = "gsm";
        if (i8 == Integer.MAX_VALUE) {
            i8 = -1;
        }
        this.f13218h = i8;
        if (i9 == Integer.MAX_VALUE) {
            i9 = -1;
        }
        this.f13219i = i9;
        if (i10 == Integer.MAX_VALUE) {
            i10 = -1;
        }
        this.f13221k = i10;
        if (i11 == Integer.MAX_VALUE) {
            i11 = -1;
        }
        this.f13220j = i11;
        this.f13223m = i12;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void e(int i8, int i9, int i10, int i11, int i12, int i13) {
        this.f13217g = "wcdma";
        if (i8 == Integer.MAX_VALUE) {
            i8 = -1;
        }
        this.f13218h = i8;
        if (i9 == Integer.MAX_VALUE) {
            i9 = -1;
        }
        this.f13219i = i9;
        if (i10 == Integer.MAX_VALUE) {
            i10 = -1;
        }
        this.f13221k = i10;
        if (i11 == Integer.MAX_VALUE) {
            i11 = -1;
        }
        this.f13220j = i11;
        if (i12 == Integer.MAX_VALUE) {
            i12 = -1;
        }
        this.f13225o = i12;
        this.f13223m = i13;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f13217g.equals(aVar.f13217g) && this.f13218h == aVar.f13218h && this.f13219i == aVar.f13219i && this.f13220j == aVar.f13220j && this.f13221k == aVar.f13221k && this.f13222l == aVar.f13222l && this.f13223m == aVar.f13223m && this.f13224n == aVar.f13224n && this.f13225o == aVar.f13225o;
    }

    public void g(int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
        this.f13217g = "lte";
        if (i8 == Integer.MAX_VALUE) {
            i8 = -1;
        }
        this.f13218h = i8;
        if (i9 == Integer.MAX_VALUE) {
            i9 = -1;
        }
        this.f13219i = i9;
        if (i12 == Integer.MAX_VALUE) {
            i12 = -1;
        }
        this.f13221k = i12;
        if (i10 == Integer.MAX_VALUE) {
            i10 = -1;
        }
        this.f13220j = i10;
        if (i11 == Integer.MAX_VALUE) {
            i11 = -1;
        }
        this.f13225o = i11;
        this.f13223m = i13;
        this.f13224n = i14;
    }

    public int hashCode() {
        return ((((((((((((((((this.f13217g.hashCode() + 527) * 31) + this.f13218h) * 31) + this.f13219i) * 31) + this.f13220j) * 31) + this.f13221k) * 31) + this.f13222l) * 31) + this.f13223m) * 31) + this.f13224n) * 31) + this.f13225o;
    }

    void i(CellLocation cellLocation, int i8, String str, Integer num) {
        int psc;
        if (cellLocation instanceof GsmCellLocation) {
            GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
            q();
            this.f13217g = b(i8);
            j(str);
            int lac = gsmCellLocation.getLac();
            int cid = gsmCellLocation.getCid();
            if (lac >= 0) {
                this.f13221k = lac;
            }
            if (cid >= 0) {
                this.f13220j = cid;
            }
            if (Build.VERSION.SDK_INT >= 9 && (psc = gsmCellLocation.getPsc()) >= 0) {
                this.f13225o = psc;
            }
            if (num == null) {
                return;
            }
        } else {
            if (!(cellLocation instanceof CdmaCellLocation)) {
                throw new IllegalArgumentException("Unexpected CellLocation type: " + cellLocation.getClass().getName());
            }
            CdmaCellLocation cdmaCellLocation = (CdmaCellLocation) cellLocation;
            q();
            this.f13217g = b(i8);
            j(str);
            this.f13219i = cdmaCellLocation.getSystemId();
            this.f13221k = cdmaCellLocation.getNetworkId();
            this.f13220j = cdmaCellLocation.getBaseStationId();
            if (num == null) {
                return;
            }
        }
        this.f13222l = num.intValue();
    }

    void j(String str) {
        if (str != null && str.length() >= 5 && str.length() <= 8) {
            this.f13218h = Integer.parseInt(str.substring(0, 3));
            this.f13219i = Integer.parseInt(str.substring(3));
        } else {
            throw new IllegalArgumentException("Bad mccMnc: " + str);
        }
    }

    public int k() {
        return this.f13220j;
    }

    public int l() {
        return this.f13221k;
    }

    public int m() {
        return this.f13218h;
    }

    public int n() {
        return this.f13219i;
    }

    public int p() {
        return this.f13225o;
    }

    void q() {
        this.f13217g = "gsm";
        this.f13218h = -1;
        this.f13219i = -1;
        this.f13221k = -1;
        this.f13220j = -1;
        this.f13222l = -1000;
        this.f13223m = -1;
        this.f13224n = -1;
        this.f13225o = -1;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeString(this.f13217g);
        parcel.writeInt(this.f13218h);
        parcel.writeInt(this.f13219i);
        parcel.writeInt(this.f13220j);
        parcel.writeInt(this.f13221k);
        parcel.writeInt(this.f13222l);
        parcel.writeInt(this.f13223m);
        parcel.writeInt(this.f13224n);
        parcel.writeInt(this.f13225o);
    }
}
