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
public final class ParcelableSnapshotMutableIntState extends c implements Parcelable {
    public static final int f = 0;

    @dza
    public static final b e = new b(null);

    @dza
    @cb8
    public static final Parcelable.Creator<ParcelableSnapshotMutableIntState> CREATOR = new a();

    public static final class a implements Parcelable.Creator<ParcelableSnapshotMutableIntState> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @dza
        public ParcelableSnapshotMutableIntState createFromParcel(@dza Parcel parcel) {
            return new ParcelableSnapshotMutableIntState(parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @dza
        public ParcelableSnapshotMutableIntState[] newArray(int i) {
            return new ParcelableSnapshotMutableIntState[i];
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

    public ParcelableSnapshotMutableIntState(int i) {
        super(i);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@dza Parcel parcel, int i) {
        parcel.writeInt(getIntValue());
    }
}
