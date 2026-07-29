package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class zzb {

    public static class a<T> implements Parcelable.ClassLoaderCreator<T> {
        public final a0c<T> a;

        public a(a0c<T> a0cVar) {
            this.a = a0cVar;
        }

        @Override // android.os.Parcelable.Creator
        public T createFromParcel(Parcel parcel) {
            return this.a.createFromParcel(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        public T[] newArray(int i) {
            return this.a.newArray(i);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        public T createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return this.a.createFromParcel(parcel, classLoader);
        }
    }

    private zzb() {
    }

    @Deprecated
    public static <T> Parcelable.Creator<T> newCreator(a0c<T> a0cVar) {
        return new a(a0cVar);
    }
}
