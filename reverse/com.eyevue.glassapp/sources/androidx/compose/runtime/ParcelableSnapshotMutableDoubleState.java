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
public final class ParcelableSnapshotMutableDoubleState extends androidx.compose.runtime.a implements Parcelable {
    public static final int f = 0;

    @dza
    public static final b e = new b(null);

    @dza
    @cb8
    public static final Parcelable.Creator<ParcelableSnapshotMutableDoubleState> CREATOR = new a();

    public static final class a implements Parcelable.Creator<ParcelableSnapshotMutableDoubleState> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @dza
        public ParcelableSnapshotMutableDoubleState createFromParcel(@dza Parcel parcel) {
            return new ParcelableSnapshotMutableDoubleState(parcel.readDouble());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @dza
        public ParcelableSnapshotMutableDoubleState[] newArray(int i) {
            return new ParcelableSnapshotMutableDoubleState[i];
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

    public ParcelableSnapshotMutableDoubleState(double d) {
        super(d);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@dza Parcel parcel, int i) {
        parcel.writeDouble(getDoubleValue());
    }
}
