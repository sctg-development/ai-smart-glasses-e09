package androidx.activity.result;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.kya;
import defpackage.l1b;
import defpackage.nrf;

/* JADX INFO: loaded from: classes.dex */
@nrf({"BanParcelableUsage"})
public final class ActivityResult implements Parcelable {

    @kya
    public static final Parcelable.Creator<ActivityResult> CREATOR = new a();
    public final int a;

    @l1b
    public final Intent b;

    public class a implements Parcelable.Creator<ActivityResult> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ActivityResult createFromParcel(@kya Parcel parcel) {
            return new ActivityResult(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ActivityResult[] newArray(int i) {
            return new ActivityResult[i];
        }
    }

    public ActivityResult(int i, @l1b Intent intent) {
        this.a = i;
        this.b = intent;
    }

    @kya
    public static String resultCodeToString(int i) {
        if (i != -1) {
            return i != 0 ? String.valueOf(i) : "RESULT_CANCELED";
        }
        return "RESULT_OK";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @l1b
    public Intent getData() {
        return this.b;
    }

    public int getResultCode() {
        return this.a;
    }

    public String toString() {
        return "ActivityResult{resultCode=" + resultCodeToString(this.a) + ", data=" + this.b + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@kya Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b == null ? 0 : 1);
        Intent intent = this.b;
        if (intent != null) {
            intent.writeToParcel(parcel, i);
        }
    }

    public ActivityResult(Parcel parcel) {
        this.a = parcel.readInt();
        this.b = parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel);
    }
}
