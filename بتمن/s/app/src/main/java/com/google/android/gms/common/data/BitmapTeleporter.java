package com.google.android.gms.common.data;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

@ShowFirstParty
@KeepForSdk
@SafeParcelable.Class
/* loaded from: classes.dex */
public class BitmapTeleporter extends AbstractSafeParcelable implements ReflectedParcelable {

    @KeepForSdk
    public static final Parcelable.Creator<BitmapTeleporter> CREATOR = new zaa();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.VersionField
    final int f5892g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    ParcelFileDescriptor f5893h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    final int f5894i;

    /* renamed from: j, reason: collision with root package name */
    private Bitmap f5895j = null;

    /* renamed from: k, reason: collision with root package name */
    private boolean f5896k = false;

    /* renamed from: l, reason: collision with root package name */
    private File f5897l;

    @SafeParcelable.Constructor
    BitmapTeleporter(@SafeParcelable.Param int i8, @SafeParcelable.Param ParcelFileDescriptor parcelFileDescriptor, @SafeParcelable.Param int i9) {
        this.f5892g = i8;
        this.f5893h = parcelFileDescriptor;
        this.f5894i = i9;
    }

    private static final void r(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e8) {
            Log.w("BitmapTeleporter", "Could not close stream", e8);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        if (this.f5893h == null) {
            Bitmap bitmap = (Bitmap) Preconditions.k(this.f5895j);
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getRowBytes() * bitmap.getHeight());
            bitmap.copyPixelsToBuffer(byteBufferAllocate);
            byte[] bArrArray = byteBufferAllocate.array();
            File file = this.f5897l;
            if (file == null) {
                throw new IllegalStateException("setTempDir() must be called before writing this object to a parcel");
            }
            try {
                File fileCreateTempFile = File.createTempFile("teleporter", ".tmp", file);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                    this.f5893h = ParcelFileDescriptor.open(fileCreateTempFile, 268435456);
                    fileCreateTempFile.delete();
                    DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(fileOutputStream));
                    try {
                        try {
                            dataOutputStream.writeInt(bArrArray.length);
                            dataOutputStream.writeInt(bitmap.getWidth());
                            dataOutputStream.writeInt(bitmap.getHeight());
                            dataOutputStream.writeUTF(bitmap.getConfig().toString());
                            dataOutputStream.write(bArrArray);
                        } catch (IOException e8) {
                            throw new IllegalStateException("Could not write into unlinked file", e8);
                        }
                    } finally {
                        r(dataOutputStream);
                    }
                } catch (FileNotFoundException unused) {
                    throw new IllegalStateException("Temporary file is somehow already deleted");
                }
            } catch (IOException e9) {
                throw new IllegalStateException("Could not create temporary file", e9);
            }
        }
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f5892g);
        SafeParcelWriter.n(parcel, 2, this.f5893h, i8 | 1, false);
        SafeParcelWriter.i(parcel, 3, this.f5894i);
        SafeParcelWriter.b(parcel, iA);
        this.f5893h = null;
    }
}
