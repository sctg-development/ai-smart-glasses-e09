package com.mylhyl.circledialog.params;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ui4;

/* JADX INFO: loaded from: classes5.dex */
public class AdParams implements Parcelable {
    public static final Parcelable.Creator<AdParams> CREATOR = new a();
    public int[] a;
    public String[] b;
    public boolean c;

    @ui4
    public int d;
    public int e = 2;

    public static class a implements Parcelable.Creator<AdParams> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdParams createFromParcel(Parcel parcel) {
            return new AdParams(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdParams[] newArray(int i) {
            return new AdParams[i];
        }
    }

    public AdParams() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.a);
        parcel.writeStringArray(this.b);
        parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
    }

    public AdParams(Parcel parcel) {
        this.a = parcel.createIntArray();
        this.b = parcel.createStringArray();
        this.c = parcel.readByte() != 0;
    }
}
