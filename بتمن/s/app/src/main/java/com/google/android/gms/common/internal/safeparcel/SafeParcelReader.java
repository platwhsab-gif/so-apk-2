package com.google.android.gms.common.internal.safeparcel;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class SafeParcelReader {

    public static class ParseException extends RuntimeException {
        public ParseException(String str, Parcel parcel) {
            int iDataPosition = parcel.dataPosition();
            int iDataSize = parcel.dataSize();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 41);
            sb.append(str);
            sb.append(" Parcel: pos=");
            sb.append(iDataPosition);
            sb.append(" size=");
            sb.append(iDataSize);
            super(sb.toString());
        }
    }

    private SafeParcelReader() {
    }

    public static IBinder A(Parcel parcel, int i8) {
        int iE = E(parcel, i8);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iE);
        return strongBinder;
    }

    public static int B(Parcel parcel, int i8) {
        H(parcel, i8, 4);
        return parcel.readInt();
    }

    public static long C(Parcel parcel, int i8) {
        H(parcel, i8, 8);
        return parcel.readLong();
    }

    public static short D(Parcel parcel, int i8) {
        H(parcel, i8, 4);
        return (short) parcel.readInt();
    }

    public static int E(Parcel parcel, int i8) {
        return (i8 & (-65536)) != -65536 ? (char) (i8 >> 16) : parcel.readInt();
    }

    public static void F(Parcel parcel, int i8) {
        parcel.setDataPosition(parcel.dataPosition() + E(parcel, i8));
    }

    public static int G(Parcel parcel) {
        int iZ = z(parcel);
        int iE = E(parcel, iZ);
        int iDataPosition = parcel.dataPosition();
        if (v(iZ) != 20293) {
            String strValueOf = String.valueOf(Integer.toHexString(iZ));
            throw new ParseException(strValueOf.length() != 0 ? "Expected object header. Got 0x".concat(strValueOf) : new String("Expected object header. Got 0x"), parcel);
        }
        int i8 = iE + iDataPosition;
        if (i8 >= iDataPosition && i8 <= parcel.dataSize()) {
            return i8;
        }
        StringBuilder sb = new StringBuilder(54);
        sb.append("Size read is invalid start=");
        sb.append(iDataPosition);
        sb.append(" end=");
        sb.append(i8);
        throw new ParseException(sb.toString(), parcel);
    }

    private static void H(Parcel parcel, int i8, int i9) {
        int iE = E(parcel, i8);
        if (iE == i9) {
            return;
        }
        String hexString = Integer.toHexString(iE);
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + 46);
        sb.append("Expected size ");
        sb.append(i9);
        sb.append(" got ");
        sb.append(iE);
        sb.append(" (0x");
        sb.append(hexString);
        sb.append(")");
        throw new ParseException(sb.toString(), parcel);
    }

    public static BigDecimal a(Parcel parcel, int i8) {
        int iE = E(parcel, i8);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        int i9 = parcel.readInt();
        parcel.setDataPosition(iDataPosition + iE);
        return new BigDecimal(new BigInteger(bArrCreateByteArray), i9);
    }

    public static BigDecimal[] b(Parcel parcel, int i8) {
        int iE = E(parcel, i8);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        int i9 = parcel.readInt();
        BigDecimal[] bigDecimalArr = new BigDecimal[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            byte[] bArrCreateByteArray = parcel.createByteArray();
            bigDecimalArr[i10] = new BigDecimal(new BigInteger(bArrCreateByteArray), parcel.readInt());
        }
        parcel.setDataPosition(iDataPosition + iE);
        return bigDecimalArr;
    }

    public static BigInteger c(Parcel parcel, int i8) {
        int iE = E(parcel, i8);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iE);
        return new BigInteger(bArrCreateByteArray);
    }

    public static BigInteger[] d(Parcel parcel, int i8) {
        int iE = E(parcel, i8);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        int i9 = parcel.readInt();
        BigInteger[] bigIntegerArr = new BigInteger[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            bigIntegerArr[i10] = new BigInteger(parcel.createByteArray());
        }
        parcel.setDataPosition(iDataPosition + iE);
        return bigIntegerArr;
    }

    public static boolean[] e(Parcel parcel, int i8) {
        int iE = E(parcel, i8);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        boolean[] zArrCreateBooleanArray = parcel.createBooleanArray();
        parcel.setDataPosition(iDataPosition + iE);
        return zArrCreateBooleanArray;
    }

    public static Bundle f(Parcel parcel, int i8) {
        int iE = E(parcel, i8);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iE);
        return bundle;
    }

    public static byte[] g(Parcel parcel, int i8) {
        int iE = E(parcel, i8);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iE);
        return bArrCreateByteArray;
    }

    public static double[] h(Parcel parcel, int i8) {
        int iE = E(parcel, i8);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        double[] dArrCreateDoubleArray = parcel.createDoubleArray();
        parcel.setDataPosition(iDataPosition + iE);
        return dArrCreateDoubleArray;
    }

    public static float[] i(Parcel parcel, int i8) {
        int iE = E(parcel, i8);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        float[] fArrCreateFloatArray = parcel.createFloatArray();
        parcel.setDataPosition(iDataPosition + iE);
        return fArrCreateFloatArray;
    }

    public static int[] j(Parcel parcel, int i8) {
        int iE = E(parcel, i8);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        int[] iArrCreateIntArray = parcel.createIntArray();
        parcel.setDataPosition(iDataPosition + iE);
        return iArrCreateIntArray;
    }

    public static ArrayList<Integer> k(Parcel parcel, int i8) {
        int iE = E(parcel, i8);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i9 = parcel.readInt();
        for (int i10 = 0; i10 < i9; i10++) {
            arrayList.add(Integer.valueOf(parcel.readInt()));
        }
        parcel.setDataPosition(iDataPosition + iE);
        return arrayList;
    }

    public static long[] l(Parcel parcel, int i8) {
        int iE = E(parcel, i8);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        long[] jArrCreateLongArray = parcel.createLongArray();
        parcel.setDataPosition(iDataPosition + iE);
        return jArrCreateLongArray;
    }

    public static Parcel m(Parcel parcel, int i8) {
        int iE = E(parcel, i8);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.appendFrom(parcel, iDataPosition, iE);
        parcel.setDataPosition(iDataPosition + iE);
        return parcelObtain;
    }

    public static Parcel[] n(Parcel parcel, int i8) {
        int iE = E(parcel, i8);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        int i9 = parcel.readInt();
        Parcel[] parcelArr = new Parcel[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            int i11 = parcel.readInt();
            if (i11 != 0) {
                int iDataPosition2 = parcel.dataPosition();
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.appendFrom(parcel, iDataPosition2, i11);
                parcelArr[i10] = parcelObtain;
                parcel.setDataPosition(iDataPosition2 + i11);
            } else {
                parcelArr[i10] = null;
            }
        }
        parcel.setDataPosition(iDataPosition + iE);
        return parcelArr;
    }

    public static <T extends Parcelable> T o(Parcel parcel, int i8, Parcelable.Creator<T> creator) {
        int iE = E(parcel, i8);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        T tCreateFromParcel = creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iE);
        return tCreateFromParcel;
    }

    public static String p(Parcel parcel, int i8) {
        int iE = E(parcel, i8);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iE);
        return string;
    }

    public static String[] q(Parcel parcel, int i8) {
        int iE = E(parcel, i8);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        String[] strArrCreateStringArray = parcel.createStringArray();
        parcel.setDataPosition(iDataPosition + iE);
        return strArrCreateStringArray;
    }

    public static ArrayList<String> r(Parcel parcel, int i8) {
        int iE = E(parcel, i8);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(iDataPosition + iE);
        return arrayListCreateStringArrayList;
    }

    public static <T> T[] s(Parcel parcel, int i8, Parcelable.Creator<T> creator) {
        int iE = E(parcel, i8);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        T[] tArr = (T[]) parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iE);
        return tArr;
    }

    public static <T> ArrayList<T> t(Parcel parcel, int i8, Parcelable.Creator<T> creator) {
        int iE = E(parcel, i8);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        ArrayList<T> arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iE);
        return arrayListCreateTypedArrayList;
    }

    public static void u(Parcel parcel, int i8) {
        if (parcel.dataPosition() == i8) {
            return;
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(i8);
        throw new ParseException(sb.toString(), parcel);
    }

    public static int v(int i8) {
        return (char) i8;
    }

    public static boolean w(Parcel parcel, int i8) {
        H(parcel, i8, 4);
        return parcel.readInt() != 0;
    }

    public static double x(Parcel parcel, int i8) {
        H(parcel, i8, 8);
        return parcel.readDouble();
    }

    public static float y(Parcel parcel, int i8) {
        H(parcel, i8, 4);
        return parcel.readFloat();
    }

    public static int z(Parcel parcel) {
        return parcel.readInt();
    }
}
