package com.google.android.gms.common.internal.safeparcel;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* loaded from: classes.dex */
public class SafeParcelWriter {
    private SafeParcelWriter() {
    }

    public static int a(Parcel parcel) {
        return u(parcel, 20293);
    }

    public static void b(Parcel parcel, int i8) {
        v(parcel, i8);
    }

    public static void c(Parcel parcel, int i8, boolean z8) {
        w(parcel, i8, 4);
        parcel.writeInt(z8 ? 1 : 0);
    }

    public static void d(Parcel parcel, int i8, Bundle bundle, boolean z8) {
        if (bundle == null) {
            if (z8) {
                w(parcel, i8, 0);
            }
        } else {
            int iU = u(parcel, i8);
            parcel.writeBundle(bundle);
            v(parcel, iU);
        }
    }

    public static void e(Parcel parcel, int i8, byte[] bArr, boolean z8) {
        if (bArr == null) {
            if (z8) {
                w(parcel, i8, 0);
            }
        } else {
            int iU = u(parcel, i8);
            parcel.writeByteArray(bArr);
            v(parcel, iU);
        }
    }

    public static void f(Parcel parcel, int i8, double d8) {
        w(parcel, i8, 8);
        parcel.writeDouble(d8);
    }

    public static void g(Parcel parcel, int i8, float f8) {
        w(parcel, i8, 4);
        parcel.writeFloat(f8);
    }

    public static void h(Parcel parcel, int i8, IBinder iBinder, boolean z8) {
        if (iBinder == null) {
            if (z8) {
                w(parcel, i8, 0);
            }
        } else {
            int iU = u(parcel, i8);
            parcel.writeStrongBinder(iBinder);
            v(parcel, iU);
        }
    }

    public static void i(Parcel parcel, int i8, int i9) {
        w(parcel, i8, 4);
        parcel.writeInt(i9);
    }

    public static void j(Parcel parcel, int i8, int[] iArr, boolean z8) {
        if (iArr == null) {
            if (z8) {
                w(parcel, i8, 0);
            }
        } else {
            int iU = u(parcel, i8);
            parcel.writeIntArray(iArr);
            v(parcel, iU);
        }
    }

    public static void k(Parcel parcel, int i8, List<Integer> list, boolean z8) {
        if (list == null) {
            if (z8) {
                w(parcel, i8, 0);
                return;
            }
            return;
        }
        int iU = u(parcel, i8);
        int size = list.size();
        parcel.writeInt(size);
        for (int i9 = 0; i9 < size; i9++) {
            parcel.writeInt(list.get(i9).intValue());
        }
        v(parcel, iU);
    }

    public static void l(Parcel parcel, int i8, long j8) {
        w(parcel, i8, 8);
        parcel.writeLong(j8);
    }

    public static void m(Parcel parcel, int i8, Parcel parcel2, boolean z8) {
        if (parcel2 == null) {
            if (z8) {
                w(parcel, i8, 0);
            }
        } else {
            int iU = u(parcel, i8);
            parcel.appendFrom(parcel2, 0, parcel2.dataSize());
            v(parcel, iU);
        }
    }

    public static void n(Parcel parcel, int i8, Parcelable parcelable, int i9, boolean z8) {
        if (parcelable == null) {
            if (z8) {
                w(parcel, i8, 0);
            }
        } else {
            int iU = u(parcel, i8);
            parcelable.writeToParcel(parcel, i9);
            v(parcel, iU);
        }
    }

    public static void o(Parcel parcel, int i8, short s8) {
        w(parcel, i8, 4);
        parcel.writeInt(s8);
    }

    public static void p(Parcel parcel, int i8, String str, boolean z8) {
        if (str == null) {
            if (z8) {
                w(parcel, i8, 0);
            }
        } else {
            int iU = u(parcel, i8);
            parcel.writeString(str);
            v(parcel, iU);
        }
    }

    public static void q(Parcel parcel, int i8, String[] strArr, boolean z8) {
        if (strArr == null) {
            if (z8) {
                w(parcel, i8, 0);
            }
        } else {
            int iU = u(parcel, i8);
            parcel.writeStringArray(strArr);
            v(parcel, iU);
        }
    }

    public static void r(Parcel parcel, int i8, List<String> list, boolean z8) {
        if (list == null) {
            if (z8) {
                w(parcel, i8, 0);
            }
        } else {
            int iU = u(parcel, i8);
            parcel.writeStringList(list);
            v(parcel, iU);
        }
    }

    public static <T extends Parcelable> void s(Parcel parcel, int i8, T[] tArr, int i9, boolean z8) {
        if (tArr == null) {
            if (z8) {
                w(parcel, i8, 0);
                return;
            }
            return;
        }
        int iU = u(parcel, i8);
        parcel.writeInt(tArr.length);
        for (T t8 : tArr) {
            if (t8 == null) {
                parcel.writeInt(0);
            } else {
                x(parcel, t8, i9);
            }
        }
        v(parcel, iU);
    }

    public static <T extends Parcelable> void t(Parcel parcel, int i8, List<T> list, boolean z8) {
        if (list == null) {
            if (z8) {
                w(parcel, i8, 0);
                return;
            }
            return;
        }
        int iU = u(parcel, i8);
        int size = list.size();
        parcel.writeInt(size);
        for (int i9 = 0; i9 < size; i9++) {
            T t8 = list.get(i9);
            if (t8 == null) {
                parcel.writeInt(0);
            } else {
                x(parcel, t8, 0);
            }
        }
        v(parcel, iU);
    }

    private static int u(Parcel parcel, int i8) {
        parcel.writeInt(i8 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    private static void v(Parcel parcel, int i8) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i8 - 4);
        parcel.writeInt(iDataPosition - i8);
        parcel.setDataPosition(iDataPosition);
    }

    private static void w(Parcel parcel, int i8, int i9) {
        parcel.writeInt(i8 | (i9 << 16));
    }

    private static <T extends Parcelable> void x(Parcel parcel, T t8, int i8) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(1);
        int iDataPosition2 = parcel.dataPosition();
        t8.writeToParcel(parcel, i8);
        int iDataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition3 - iDataPosition2);
        parcel.setDataPosition(iDataPosition3);
    }
}
