package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.a4b;
import defpackage.uq0;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class ObservableChar extends uq0 implements Parcelable, Serializable {
    public static final Parcelable.Creator<ObservableChar> CREATOR = new a();
    static final long serialVersionUID = 1;
    public char b;

    public class a implements Parcelable.Creator<ObservableChar> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ObservableChar createFromParcel(Parcel parcel) {
            return new ObservableChar((char) parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ObservableChar[] newArray(int i) {
            return new ObservableChar[i];
        }
    }

    public ObservableChar(char c) {
        this.b = c;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public char get() {
        return this.b;
    }

    public void set(char c) {
        if (c != this.b) {
            this.b = c;
            notifyChange();
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.b);
    }

    public ObservableChar() {
    }

    public ObservableChar(a4b... a4bVarArr) {
        super(a4bVarArr);
    }
}
