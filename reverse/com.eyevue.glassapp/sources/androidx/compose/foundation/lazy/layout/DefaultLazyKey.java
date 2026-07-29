package androidx.compose.foundation.lazy.layout;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.cb8;
import defpackage.dza;
import defpackage.k1b;
import defpackage.nrf;
import defpackage.oo3;

/* JADX INFO: loaded from: classes.dex */
@nrf({"BanParcelableUsage"})
final class DefaultLazyKey implements Parcelable {
    public final int a;

    @dza
    public static final b b = new b(null);

    @dza
    @cb8
    public static final Parcelable.Creator<DefaultLazyKey> CREATOR = new a();

    public static final class a implements Parcelable.Creator<DefaultLazyKey> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @dza
        public DefaultLazyKey createFromParcel(@dza Parcel parcel) {
            return new DefaultLazyKey(parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @dza
        public DefaultLazyKey[] newArray(int i) {
            return new DefaultLazyKey[i];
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

    public DefaultLazyKey(int i) {
        this.a = i;
    }

    private final int component1() {
        return this.a;
    }

    public static /* synthetic */ DefaultLazyKey copy$default(DefaultLazyKey defaultLazyKey, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = defaultLazyKey.a;
        }
        return defaultLazyKey.copy(i);
    }

    @dza
    public final DefaultLazyKey copy(int i) {
        return new DefaultLazyKey(i);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DefaultLazyKey) && this.a == ((DefaultLazyKey) obj).a;
    }

    public int hashCode() {
        return Integer.hashCode(this.a);
    }

    @dza
    public String toString() {
        return "DefaultLazyKey(index=" + this.a + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@dza Parcel parcel, int i) {
        parcel.writeInt(this.a);
    }
}
