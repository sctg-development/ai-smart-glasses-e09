package com.mylhyl.circledialog.params;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.lx1;
import defpackage.ox1;

/* JADX INFO: loaded from: classes5.dex */
public class ButtonParams implements Parcelable {
    public static final Parcelable.Creator<ButtonParams> CREATOR = new a();
    public int C;
    public int F;
    public int H;
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public String f;
    public boolean m;

    public static class a implements Parcelable.Creator<ButtonParams> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ButtonParams createFromParcel(Parcel parcel) {
            return new ButtonParams(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ButtonParams[] newArray(int i) {
            return new ButtonParams[i];
        }
    }

    public ButtonParams() {
        this.b = lx1.h;
        this.c = ox1.n;
        this.d = ox1.m;
        this.C = lx1.j;
        this.H = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeString(this.f);
        parcel.writeByte(this.m ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.C);
        parcel.writeInt(this.F);
        parcel.writeInt(this.H);
    }

    public ButtonParams(Parcel parcel) {
        this.b = lx1.h;
        this.c = ox1.n;
        this.d = ox1.m;
        this.C = lx1.j;
        this.H = 0;
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        this.c = parcel.readInt();
        this.d = parcel.readInt();
        this.e = parcel.readInt();
        this.f = parcel.readString();
        this.m = parcel.readByte() != 0;
        this.C = parcel.readInt();
        this.F = parcel.readInt();
        this.H = parcel.readInt();
    }
}
