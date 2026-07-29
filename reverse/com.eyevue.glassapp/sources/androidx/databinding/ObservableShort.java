package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.a4b;
import defpackage.uq0;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class ObservableShort extends uq0 implements Parcelable, Serializable {
    public static final Parcelable.Creator<ObservableShort> CREATOR = new a();
    static final long serialVersionUID = 1;
    public short b;

    public class a implements Parcelable.Creator<ObservableShort> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ObservableShort createFromParcel(Parcel parcel) {
            return new ObservableShort((short) parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ObservableShort[] newArray(int i) {
            return new ObservableShort[i];
        }
    }

    public ObservableShort(short s) {
        this.b = s;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public short get() {
        return this.b;
    }

    public void set(short s) {
        if (s != this.b) {
            this.b = s;
            notifyChange();
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.b);
    }

    public ObservableShort() {
    }

    public ObservableShort(a4b... a4bVarArr) {
        super(a4bVarArr);
    }
}
