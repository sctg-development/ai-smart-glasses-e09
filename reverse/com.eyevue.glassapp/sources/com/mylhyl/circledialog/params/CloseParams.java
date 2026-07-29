package com.mylhyl.circledialog.params;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes5.dex */
public class CloseParams implements Parcelable {
    public static final int C = 351;
    public static final Parcelable.Creator<CloseParams> CREATOR = new a();
    public static final int F = 353;
    public static final int H = 349;
    public static final int L = 783;
    public static final int M = 785;
    public static final int N = 781;
    public int a;
    public int b;
    public int[] c;
    public int d;
    public int e;
    public int f;
    public int m;

    public static class a implements Parcelable.Creator<CloseParams> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CloseParams createFromParcel(Parcel parcel) {
            return new CloseParams(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CloseParams[] newArray(int i) {
            return new CloseParams[i];
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public CloseParams() {
        this.d = 353;
        this.m = -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeIntArray(this.c);
        parcel.writeInt(this.d);
    }

    public CloseParams(Parcel parcel) {
        this.d = 353;
        this.m = -1;
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        this.c = parcel.createIntArray();
        this.d = parcel.readInt();
    }
}
