package com.mylhyl.circledialog.params;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.lx1;
import defpackage.ox1;

/* JADX INFO: loaded from: classes5.dex */
public class DialogParams implements Parcelable {
    public static final Parcelable.Creator<DialogParams> CREATOR = new a();
    public int C;
    public boolean F;
    public int H;
    public int L;
    public int M;
    public int N;
    public int Q;
    public float X;
    public int Y;
    public int Z;
    public int a;
    public boolean b;
    public boolean c;
    public float d;
    public float e;
    public int[] f;
    public int m;

    public static class a implements Parcelable.Creator<DialogParams> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DialogParams createFromParcel(Parcel parcel) {
            return new DialogParams(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DialogParams[] newArray(int i) {
            return new DialogParams[i];
        }
    }

    public DialogParams() {
        this.a = 0;
        this.b = true;
        this.c = true;
        this.d = ox1.C;
        this.e = ox1.D;
        this.F = true;
        this.H = lx1.a;
        this.L = ox1.a;
        this.N = -1;
        this.Q = lx1.b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeByte(this.b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
        parcel.writeFloat(this.d);
        parcel.writeFloat(this.e);
        parcel.writeIntArray(this.f);
        parcel.writeInt(this.m);
        parcel.writeInt(this.C);
        parcel.writeByte(this.F ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.H);
        parcel.writeInt(this.L);
        parcel.writeInt(this.M);
        parcel.writeInt(this.N);
        parcel.writeInt(this.Q);
        parcel.writeFloat(this.X);
        parcel.writeInt(this.Y);
        parcel.writeInt(this.Z);
    }

    public DialogParams(Parcel parcel) {
        this.a = 0;
        this.b = true;
        this.c = true;
        this.d = ox1.C;
        this.e = ox1.D;
        this.F = true;
        this.H = lx1.a;
        this.L = ox1.a;
        this.N = -1;
        this.Q = lx1.b;
        this.a = parcel.readInt();
        this.b = parcel.readByte() != 0;
        this.c = parcel.readByte() != 0;
        this.d = parcel.readFloat();
        this.e = parcel.readFloat();
        this.f = parcel.createIntArray();
        this.m = parcel.readInt();
        this.C = parcel.readInt();
        this.F = parcel.readByte() != 0;
        this.H = parcel.readInt();
        this.L = parcel.readInt();
        this.M = parcel.readInt();
        this.N = parcel.readInt();
        this.Q = parcel.readInt();
        this.X = parcel.readFloat();
        this.Y = parcel.readInt();
        this.Z = parcel.readInt();
    }
}
