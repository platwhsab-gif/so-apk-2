package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class ActivityResult implements Parcelable {
    public static final Parcelable.Creator<ActivityResult> CREATOR = new a();

    /* renamed from: g, reason: collision with root package name */
    private final int f630g;

    /* renamed from: h, reason: collision with root package name */
    private final Intent f631h;

    class a implements Parcelable.Creator<ActivityResult> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ActivityResult createFromParcel(Parcel parcel) {
            return new ActivityResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ActivityResult[] newArray(int i8) {
            return new ActivityResult[i8];
        }
    }

    public ActivityResult(int i8, Intent intent) {
        this.f630g = i8;
        this.f631h = intent;
    }

    ActivityResult(Parcel parcel) {
        this.f630g = parcel.readInt();
        this.f631h = parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel);
    }

    public static String c(int i8) {
        return i8 != -1 ? i8 != 0 ? String.valueOf(i8) : "RESULT_CANCELED" : "RESULT_OK";
    }

    public Intent a() {
        return this.f631h;
    }

    public int b() {
        return this.f630g;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "ActivityResult{resultCode=" + c(this.f630g) + ", data=" + this.f631h + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeInt(this.f630g);
        parcel.writeInt(this.f631h == null ? 0 : 1);
        Intent intent = this.f631h;
        if (intent != null) {
            intent.writeToParcel(parcel, i8);
        }
    }
}
