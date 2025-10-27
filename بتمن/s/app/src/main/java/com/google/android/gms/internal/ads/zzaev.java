package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.IOUtils;
import java.io.DataInputStream;
import java.io.IOException;

@SafeParcelable.Class
@SafeParcelable.Reserved
@zzadh
/* loaded from: classes.dex */
public final class zzaev extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaev> CREATOR = new zzaex();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    private ParcelFileDescriptor f7659g;

    /* renamed from: h, reason: collision with root package name */
    private Parcelable f7660h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f7661i;

    @SafeParcelable.Constructor
    public zzaev(@SafeParcelable.Param ParcelFileDescriptor parcelFileDescriptor) {
        this.f7659g = parcelFileDescriptor;
        this.f7660h = null;
        this.f7661i = true;
    }

    public zzaev(SafeParcelable safeParcelable) {
        this.f7659g = null;
        this.f7660h = safeParcelable;
        this.f7661i = false;
    }

    private final <T> ParcelFileDescriptor t(byte[] bArr) {
        ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream;
        try {
            ParcelFileDescriptor[] parcelFileDescriptorArrCreatePipe = ParcelFileDescriptor.createPipe();
            autoCloseOutputStream = new ParcelFileDescriptor.AutoCloseOutputStream(parcelFileDescriptorArrCreatePipe[1]);
            try {
                new Thread(new a1(this, autoCloseOutputStream, bArr)).start();
                return parcelFileDescriptorArrCreatePipe[0];
            } catch (IOException e8) {
                e = e8;
                zzane.d("Error transporting the ad response", e);
                zzbv.j().g(e, "LargeParcelTeleporter.pipeData.2");
                IOUtils.a(autoCloseOutputStream);
                return null;
            }
        } catch (IOException e9) {
            e = e9;
            autoCloseOutputStream = null;
        }
    }

    private final ParcelFileDescriptor u() {
        if (this.f7659g == null) {
            Parcel parcelObtain = Parcel.obtain();
            try {
                this.f7660h.writeToParcel(parcelObtain, 0);
                byte[] bArrMarshall = parcelObtain.marshall();
                parcelObtain.recycle();
                this.f7659g = t(bArrMarshall);
            } catch (Throwable th) {
                parcelObtain.recycle();
                throw th;
            }
        }
        return this.f7659g;
    }

    public final <T extends SafeParcelable> T r(Parcelable.Creator<T> creator) {
        if (this.f7661i) {
            if (this.f7659g == null) {
                zzane.a("File descriptor is empty, returning null.");
                return null;
            }
            DataInputStream dataInputStream = new DataInputStream(new ParcelFileDescriptor.AutoCloseInputStream(this.f7659g));
            try {
                try {
                    int i8 = dataInputStream.readInt();
                    byte[] bArr = new byte[i8];
                    dataInputStream.readFully(bArr, 0, i8);
                    IOUtils.a(dataInputStream);
                    Parcel parcelObtain = Parcel.obtain();
                    try {
                        parcelObtain.unmarshall(bArr, 0, i8);
                        parcelObtain.setDataPosition(0);
                        this.f7660h = creator.createFromParcel(parcelObtain);
                        parcelObtain.recycle();
                        this.f7661i = false;
                    } catch (Throwable th) {
                        parcelObtain.recycle();
                        throw th;
                    }
                } catch (IOException e8) {
                    zzane.d("Could not read from parcel file descriptor", e8);
                    IOUtils.a(dataInputStream);
                    return null;
                }
            } catch (Throwable th2) {
                IOUtils.a(dataInputStream);
                throw th2;
            }
        }
        return (T) this.f7660h;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        u();
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.n(parcel, 2, this.f7659g, i8, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
