package androidx.compose.runtime;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.cb8;
import defpackage.ddf;
import defpackage.dza;
import defpackage.h7f;
import defpackage.j7f;
import defpackage.k1b;
import defpackage.nrf;
import defpackage.oo3;
import defpackage.t08;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 2)
@nrf({"BanParcelableUsage"})
public final class ParcelableSnapshotMutableState<T> extends e<T> implements Parcelable {
    public static final int C = 0;
    public static final int F = 1;
    public static final int H = 2;
    public static final int m = 0;

    @dza
    public static final b f = new b(null);

    @dza
    @cb8
    public static final Parcelable.Creator<ParcelableSnapshotMutableState<Object>> CREATOR = new a();

    public static final class a implements Parcelable.ClassLoaderCreator<ParcelableSnapshotMutableState<Object>> {
        @Override // android.os.Parcelable.Creator
        @dza
        public ParcelableSnapshotMutableState<Object>[] newArray(int i) {
            return new ParcelableSnapshotMutableState[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.ClassLoaderCreator
        @dza
        public ParcelableSnapshotMutableState<Object> createFromParcel(@dza Parcel parcel, @k1b ClassLoader classLoader) {
            h7f h7fVarNeverEqualPolicy;
            if (classLoader == null) {
                classLoader = a.class.getClassLoader();
            }
            Object value = parcel.readValue(classLoader);
            int i = parcel.readInt();
            if (i == 0) {
                h7fVarNeverEqualPolicy = j7f.neverEqualPolicy();
            } else if (i == 1) {
                h7fVarNeverEqualPolicy = j7f.structuralEqualityPolicy();
            } else if (i == 2) {
                h7fVarNeverEqualPolicy = j7f.referentialEqualityPolicy();
            } else {
                throw new IllegalStateException("Unsupported MutableState policy " + i + " was restored");
            }
            return new ParcelableSnapshotMutableState<>(value, h7fVarNeverEqualPolicy);
        }

        @Override // android.os.Parcelable.Creator
        @dza
        public ParcelableSnapshotMutableState<Object> createFromParcel(@dza Parcel parcel) {
            return createFromParcel(parcel, (ClassLoader) null);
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

    public ParcelableSnapshotMutableState(T t, @dza h7f<T> h7fVar) {
        super(t, h7fVar);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@dza Parcel parcel, int i) {
        int i2;
        parcel.writeValue(getValue());
        h7f<T> policy = getPolicy();
        if (t08.areEqual(policy, j7f.neverEqualPolicy())) {
            i2 = 0;
        } else if (t08.areEqual(policy, j7f.structuralEqualityPolicy())) {
            i2 = 1;
        } else {
            if (!t08.areEqual(policy, j7f.referentialEqualityPolicy())) {
                throw new IllegalStateException("Only known types of MutableState's SnapshotMutationPolicy are supported");
            }
            i2 = 2;
        }
        parcel.writeInt(i2);
    }
}
