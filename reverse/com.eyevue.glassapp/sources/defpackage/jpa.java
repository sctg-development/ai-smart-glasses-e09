package defpackage;

import androidx.lifecycle.x;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class jpa<K, V> implements Map.Entry<K, V>, ic8.a {

    @dza
    public final Object[] a;

    @dza
    public final Object[] b;
    public final int c;

    public jpa(@dza Object[] objArr, @dza Object[] objArr2, int i) {
        t08.checkNotNullParameter(objArr, "keys");
        t08.checkNotNullParameter(objArr2, x.g);
        this.a = objArr;
        this.b = objArr2;
        this.c = i;
    }

    public static /* synthetic */ void getKey$annotations() {
    }

    public static /* synthetic */ void getValue$annotations() {
    }

    public final int getIndex() {
        return this.c;
    }

    @Override // java.util.Map.Entry
    public K getKey() {
        return (K) this.a[this.c];
    }

    @dza
    public final Object[] getKeys() {
        return this.a;
    }

    @Override // java.util.Map.Entry
    public V getValue() {
        return (V) this.b[this.c];
    }

    @dza
    public final Object[] getValues() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public V setValue(V v) {
        Object[] objArr = this.b;
        int i = this.c;
        V v2 = (V) objArr[i];
        objArr[i] = v;
        return v2;
    }
}
