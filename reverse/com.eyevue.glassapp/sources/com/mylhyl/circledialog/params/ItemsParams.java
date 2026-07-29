package com.mylhyl.circledialog.params;

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.BaseAdapter;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.lx1;
import defpackage.ox1;
import defpackage.tx1;

/* JADX INFO: loaded from: classes5.dex */
public class ItemsParams implements Parcelable {
    public static final Parcelable.Creator<ItemsParams> CREATOR = new a();
    public int C;
    public BaseAdapter F;
    public RecyclerView.Adapter H;
    public RecyclerView.LayoutManager L;
    public int M;
    public RecyclerView.ItemDecoration N;
    public int Q;
    public int X;
    public tx1 Y;
    public Object a;
    public int b;
    public int c;
    public int[] d;
    public int e;
    public int f;
    public int m;

    public static class a implements Parcelable.Creator<ItemsParams> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ItemsParams createFromParcel(Parcel parcel) {
            return new ItemsParams(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ItemsParams[] newArray(int i) {
            return new ItemsParams[i];
        }
    }

    public ItemsParams() {
        this.b = ox1.j;
        this.c = 1;
        this.f = lx1.g;
        this.m = ox1.i;
        this.M = 1;
        this.Q = ox1.o;
        this.X = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeIntArray(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        parcel.writeInt(this.m);
        parcel.writeInt(this.C);
        parcel.writeInt(this.M);
        parcel.writeInt(this.Q);
        parcel.writeInt(this.X);
    }

    public ItemsParams(Parcel parcel) {
        this.b = ox1.j;
        this.c = 1;
        this.f = lx1.g;
        this.m = ox1.i;
        this.M = 1;
        this.Q = ox1.o;
        this.X = 0;
        this.b = parcel.readInt();
        this.c = parcel.readInt();
        this.d = parcel.createIntArray();
        this.e = parcel.readInt();
        this.f = parcel.readInt();
        this.m = parcel.readInt();
        this.C = parcel.readInt();
        this.M = parcel.readInt();
        this.Q = parcel.readInt();
        this.X = parcel.readInt();
    }
}
