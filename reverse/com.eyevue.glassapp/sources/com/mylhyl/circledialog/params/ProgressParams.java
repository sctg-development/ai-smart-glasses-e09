package com.mylhyl.circledialog.params;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.lx1;
import defpackage.ox1;

/* JADX INFO: loaded from: classes5.dex */
public class ProgressParams implements Parcelable {
    public static final Parcelable.Creator<ProgressParams> CREATOR = new a();
    public static final int N = 0;
    public static final int Q = 1;
    public String C;
    public int F;
    public int H;
    public int L;
    public int M;
    public int a;
    public int[] b;
    public int[] c;
    public int d;
    public int e;
    public int f;
    public int m;

    public static class a implements Parcelable.Creator<ProgressParams> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProgressParams createFromParcel(Parcel parcel) {
            return new ProgressParams(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProgressParams[] newArray(int i) {
            return new ProgressParams[i];
        }
    }

    public ProgressParams() {
        this.a = 0;
        this.b = ox1.s;
        this.c = ox1.t;
        this.C = "";
        this.H = lx1.f;
        this.L = ox1.B;
        this.M = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeIntArray(this.b);
        parcel.writeIntArray(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        parcel.writeInt(this.m);
        parcel.writeString(this.C);
        parcel.writeInt(this.F);
        parcel.writeInt(this.H);
        parcel.writeInt(this.L);
        parcel.writeInt(this.M);
    }

    public ProgressParams(Parcel parcel) {
        this.a = 0;
        this.b = ox1.s;
        this.c = ox1.t;
        this.C = "";
        this.H = lx1.f;
        this.L = ox1.B;
        this.M = 0;
        this.a = parcel.readInt();
        this.b = parcel.createIntArray();
        this.c = parcel.createIntArray();
        this.d = parcel.readInt();
        this.e = parcel.readInt();
        this.f = parcel.readInt();
        this.m = parcel.readInt();
        this.C = parcel.readString();
        this.F = parcel.readInt();
        this.H = parcel.readInt();
        this.L = parcel.readInt();
        this.M = parcel.readInt();
    }
}
