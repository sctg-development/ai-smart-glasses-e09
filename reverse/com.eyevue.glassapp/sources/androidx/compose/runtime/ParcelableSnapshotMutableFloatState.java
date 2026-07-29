package androidx.compose.runtime;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.cb8;
import defpackage.ddf;
import defpackage.dza;
import defpackage.nrf;
import defpackage.oo3;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@nrf({"BanParcelableUsage"})
public final class ParcelableSnapshotMutableFloatState extends androidx.compose.runtime.b implements Parcelable {
    public static final int f = 0;

    @dza
    public static final b e = new b(null);

    @dza
    @cb8
    public static final Parcelable.Creator<ParcelableSnapshotMutableFloatState> CREATOR = new a();

    public static final class a implements Parcelable.Creator<ParcelableSnapshotMutableFloatState> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @dza
        public ParcelableSnapshotMutableFloatState createFromParcel(@dza Parcel parcel) {
            return new ParcelableSnapshotMutableFloatState(parcel.readFloat());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @dza
        public ParcelableSnapshotMutableFloatState[] newArray(int i) {
            return new ParcelableSnapshotMutableFloatState[i];
        }
    }

    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        public static /* synthetic */ void getCREATOR$annotations() {
        }

        private b() {
        }
    }

    public ParcelableSnapshotMutableFloatState(float f2) {
        super(f2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@dza Parcel parcel, int i) {
        parcel.writeFloat(getFloatValue());
    }
}
