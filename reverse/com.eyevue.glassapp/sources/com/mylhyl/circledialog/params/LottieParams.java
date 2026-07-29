package com.mylhyl.circledialog.params;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.lx1;
import defpackage.ox1;

/* JADX INFO: loaded from: classes5.dex */
public class LottieParams implements Parcelable {
    public static final Parcelable.Creator<LottieParams> CREATOR = new a();
    public boolean C;
    public boolean F;
    public String H;
    public int L;
    public int M;
    public int N;
    public int Q;
    public int[] a;
    public int[] b;
    public int[] c;
    public int d;
    public int e;
    public int f;
    public String m;

    public static class a implements Parcelable.Creator<LottieParams> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LottieParams createFromParcel(Parcel parcel) {
            return new LottieParams(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LottieParams[] newArray(int i) {
            return new LottieParams[i];
        }
    }

    public LottieParams() {
        this.c = ox1.y;
        this.d = ox1.z;
        this.e = ox1.A;
        this.H = "";
        this.M = lx1.f;
        this.N = ox1.B;
        this.Q = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.a);
        parcel.writeIntArray(this.b);
        parcel.writeIntArray(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        parcel.writeString(this.m);
        parcel.writeByte(this.C ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.F ? (byte) 1 : (byte) 0);
        parcel.writeString(this.H);
        parcel.writeInt(this.L);
        parcel.writeInt(this.M);
        parcel.writeInt(this.N);
        parcel.writeInt(this.Q);
    }

    public LottieParams(Parcel parcel) {
        this.c = ox1.y;
        this.d = ox1.z;
        this.e = ox1.A;
        this.H = "";
        this.M = lx1.f;
        this.N = ox1.B;
        this.Q = 0;
        this.a = parcel.createIntArray();
        this.b = parcel.createIntArray();
        this.c = parcel.createIntArray();
        this.d = parcel.readInt();
        this.e = parcel.readInt();
        this.f = parcel.readInt();
        this.m = parcel.readString();
        this.C = parcel.readByte() != 0;
        this.F = parcel.readByte() != 0;
        this.H = parcel.readString();
        this.L = parcel.readInt();
        this.M = parcel.readInt();
        this.N = parcel.readInt();
        this.Q = parcel.readInt();
    }
}
