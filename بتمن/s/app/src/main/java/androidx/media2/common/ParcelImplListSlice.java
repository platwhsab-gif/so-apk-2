package androidx.media2.common;

import android.annotation.SuppressLint;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import androidx.versionedparcelable.ParcelImpl;
import java.util.ArrayList;
import java.util.List;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public class ParcelImplListSlice implements Parcelable {
    public static final Parcelable.Creator<ParcelImplListSlice> CREATOR = new b();

    /* renamed from: g, reason: collision with root package name */
    final List<ParcelImpl> f2522g;

    class a extends Binder {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f2523g;

        a(int i8) {
            this.f2523g = i8;
        }

        @Override // android.os.Binder
        protected boolean onTransact(int i8, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
            if (i8 != 1) {
                return super.onTransact(i8, parcel, parcel2, i9);
            }
            int i10 = parcel.readInt();
            while (i10 < this.f2523g && parcel2.dataSize() < 65536) {
                parcel2.writeInt(1);
                parcel2.writeParcelable(ParcelImplListSlice.this.f2522g.get(i10), i9);
                i10++;
            }
            if (i10 < this.f2523g) {
                parcel2.writeInt(0);
            }
            return true;
        }
    }

    class b implements Parcelable.Creator<ParcelImplListSlice> {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParcelImplListSlice createFromParcel(Parcel parcel) {
            return new ParcelImplListSlice(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ParcelImplListSlice[] newArray(int i8) {
            return new ParcelImplListSlice[i8];
        }
    }

    ParcelImplListSlice(Parcel parcel) {
        int i8 = parcel.readInt();
        this.f2522g = new ArrayList(i8);
        if (i8 <= 0) {
            return;
        }
        int i9 = 0;
        while (i9 < i8 && parcel.readInt() != 0) {
            this.f2522g.add((ParcelImpl) parcel.readParcelable(ParcelImpl.class.getClassLoader()));
            i9++;
        }
        if (i9 >= i8) {
            return;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        while (i9 < i8) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInt(i9);
                strongBinder.transact(1, parcelObtain, parcelObtain2, 0);
                while (i9 < i8 && parcelObtain2.readInt() != 0) {
                    this.f2522g.add((ParcelImpl) parcelObtain2.readParcelable(ParcelImpl.class.getClassLoader()));
                    i9++;
                }
            } catch (RemoteException e8) {
                Log.w("ParcelImplListSlice", "Failure retrieving array; only received " + i9 + " of " + i8, e8);
                return;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }

    public ParcelImplListSlice(List<ParcelImpl> list) {
        if (list == null) {
            throw new NullPointerException("list shouldn't be null");
        }
        this.f2522g = list;
    }

    public List<ParcelImpl> a() {
        return this.f2522g;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        int size = this.f2522g.size();
        parcel.writeInt(size);
        if (size > 0) {
            int i9 = 0;
            while (i9 < size && i9 < 1 && parcel.dataSize() < 65536) {
                parcel.writeInt(1);
                parcel.writeParcelable(this.f2522g.get(i9), i8);
                i9++;
            }
            if (i9 < size) {
                parcel.writeInt(0);
                parcel.writeStrongBinder(new a(size));
            }
        }
    }
}
