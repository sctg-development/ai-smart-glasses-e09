package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.a4b;
import defpackage.uq0;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class ObservableInt extends uq0 implements Parcelable, Serializable {
    public static final Parcelable.Creator<ObservableInt> CREATOR = new a();
    static final long serialVersionUID = 1;
    public int b;

    public class a implements Parcelable.Creator<ObservableInt> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ObservableInt createFromParcel(Parcel parcel) {
            return new ObservableInt(parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ObservableInt[] newArray(int i) {
            return new ObservableInt[i];
        }
    }

    public ObservableInt(int i) {
        this.b = i;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int get() {
        return this.b;
    }

    public void set(int i) {
        if (i != this.b) {
            this.b = i;
            notifyChange();
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.b);
    }

    public ObservableInt() {
    }

    public ObservableInt(a4b... a4bVarArr) {
        super(a4bVarArr);
    }
}
