package com.mylhyl.circledialog.params;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import defpackage.ox1;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes5.dex */
public class PopupParams extends ItemsParams {
    public static final Parcelable.Creator<PopupParams> CREATOR = new a();
    public static final int k1 = 151;
    public static final int l1 = 183;
    public static final int m1 = 119;
    public static final int n1 = 351;
    public static final int o1 = 353;
    public static final int p1 = 349;
    public static final int q1 = 553;
    public static final int r1 = 585;
    public static final int s1 = 521;
    public static final int t1 = 783;
    public static final int u1 = 785;
    public static final int v1 = 781;
    public int Z;
    public int g1;
    public int[] h1;
    public boolean i1;
    public View j1;

    public static class a implements Parcelable.Creator<PopupParams> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PopupParams createFromParcel(Parcel parcel) {
            return new PopupParams(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PopupParams[] newArray(int i) {
            return new PopupParams[i];
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public PopupParams() {
        this.i1 = true;
        this.d = ox1.k;
    }

    @Override // com.mylhyl.circledialog.params.ItemsParams, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.mylhyl.circledialog.params.ItemsParams, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.Z);
        parcel.writeInt(this.g1);
        parcel.writeIntArray(this.h1);
    }

    public PopupParams(Parcel parcel) {
        super(parcel);
        this.i1 = true;
        this.Z = parcel.readInt();
        this.g1 = parcel.readInt();
        this.h1 = parcel.createIntArray();
    }
}
