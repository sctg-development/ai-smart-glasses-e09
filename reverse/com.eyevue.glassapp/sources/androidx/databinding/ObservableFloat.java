package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.a4b;
import defpackage.uq0;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class ObservableFloat extends uq0 implements Parcelable, Serializable {
    public static final Parcelable.Creator<ObservableFloat> CREATOR = new a();
    static final long serialVersionUID = 1;
    public float b;

    public class a implements Parcelable.Creator<ObservableFloat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ObservableFloat createFromParcel(Parcel parcel) {
            return new ObservableFloat(parcel.readFloat());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ObservableFloat[] newArray(int i) {
            return new ObservableFloat[i];
        }
    }

    public ObservableFloat(float f) {
        this.b = f;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float get() {
        return this.b;
    }

    public void set(float f) {
        if (f != this.b) {
            this.b = f;
            notifyChange();
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.b);
    }

    public ObservableFloat() {
    }

    public ObservableFloat(a4b... a4bVarArr) {
        super(a4bVarArr);
    }
}
