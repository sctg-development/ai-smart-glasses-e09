package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.a4b;
import defpackage.uq0;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class ObservableByte extends uq0 implements Parcelable, Serializable {
    public static final Parcelable.Creator<ObservableByte> CREATOR = new a();
    static final long serialVersionUID = 1;
    public byte b;

    public class a implements Parcelable.Creator<ObservableByte> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ObservableByte createFromParcel(Parcel parcel) {
            return new ObservableByte(parcel.readByte());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ObservableByte[] newArray(int i) {
            return new ObservableByte[i];
        }
    }

    public ObservableByte(byte b) {
        this.b = b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public byte get() {
        return this.b;
    }

    public void set(byte b) {
        if (b != this.b) {
            this.b = b;
            notifyChange();
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.b);
    }

    public ObservableByte() {
    }

    public ObservableByte(a4b... a4bVarArr) {
        super(a4bVarArr);
    }
}
