package com.mylhyl.circledialog.params;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.lx1;
import defpackage.ox1;

/* JADX INFO: loaded from: classes5.dex */
public class InputParams implements Parcelable {
    public static final Parcelable.Creator<InputParams> CREATOR = new a();
    public int C;
    public int F;
    public int H;
    public int L;
    public int M;
    public int N;
    public String Q;
    public int[] X;
    public int Y;
    public int Z;
    public int[] a;
    public int b;
    public String c;
    public int d;
    public int e;
    public int f;
    public int[] g1;
    public int h1;
    public boolean i1;
    public boolean j1;
    public boolean k1;
    public int m;

    public static class a implements Parcelable.Creator<InputParams> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public InputParams createFromParcel(Parcel parcel) {
            return new InputParams(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public InputParams[] newArray(int i) {
            return new InputParams[i];
        }
    }

    public InputParams() {
        this.a = ox1.u;
        this.b = ox1.p;
        this.d = lx1.m;
        this.f = 1;
        this.m = lx1.n;
        this.H = ox1.l;
        this.L = lx1.l;
        this.M = 0;
        this.N = 51;
        this.X = ox1.v;
        this.Y = 0;
        this.g1 = ox1.w;
        this.h1 = lx1.o;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.a);
        parcel.writeInt(this.b);
        parcel.writeString(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        parcel.writeInt(this.m);
        parcel.writeInt(this.C);
        parcel.writeInt(this.F);
        parcel.writeInt(this.H);
        parcel.writeInt(this.L);
        parcel.writeInt(this.M);
        parcel.writeInt(this.N);
        parcel.writeString(this.Q);
        parcel.writeIntArray(this.X);
        parcel.writeInt(this.Y);
        parcel.writeInt(this.Z);
        parcel.writeIntArray(this.g1);
        parcel.writeInt(this.h1);
        parcel.writeByte(this.i1 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.j1 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.k1 ? (byte) 1 : (byte) 0);
    }

    public InputParams(Parcel parcel) {
        this.a = ox1.u;
        this.b = ox1.p;
        this.d = lx1.m;
        this.f = 1;
        this.m = lx1.n;
        this.H = ox1.l;
        this.L = lx1.l;
        this.M = 0;
        this.N = 51;
        this.X = ox1.v;
        this.Y = 0;
        this.g1 = ox1.w;
        this.h1 = lx1.o;
        this.a = parcel.createIntArray();
        this.b = parcel.readInt();
        this.c = parcel.readString();
        this.d = parcel.readInt();
        this.e = parcel.readInt();
        this.f = parcel.readInt();
        this.m = parcel.readInt();
        this.C = parcel.readInt();
        this.F = parcel.readInt();
        this.H = parcel.readInt();
        this.L = parcel.readInt();
        this.M = parcel.readInt();
        this.N = parcel.readInt();
        this.Q = parcel.readString();
        this.X = parcel.createIntArray();
        this.Y = parcel.readInt();
        this.Z = parcel.readInt();
        this.g1 = parcel.createIntArray();
        this.h1 = parcel.readInt();
        this.i1 = parcel.readByte() != 0;
        this.j1 = parcel.readByte() != 0;
        this.k1 = parcel.readByte() != 0;
    }
}
