package defpackage;

import android.content.Context;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class qma<T> implements lng<T> {
    public final Collection<? extends lng<T>> c;

    @SafeVarargs
    public qma(@kya lng<T>... lngVarArr) {
        if (lngVarArr.length == 0) {
            throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
        }
        this.c = Arrays.asList(lngVarArr);
    }

    @Override // defpackage.md8
    public boolean equals(Object obj) {
        if (obj instanceof qma) {
            return this.c.equals(((qma) obj).c);
        }
        return false;
    }

    @Override // defpackage.md8
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.lng
    @kya
    public jnd<T> transform(@kya Context context, @kya jnd<T> jndVar, int i, int i2) {
        Iterator<? extends lng<T>> it = this.c.iterator();
        jnd<T> jndVar2 = jndVar;
        while (it.hasNext()) {
            jnd<T> jndVarTransform = it.next().transform(context, jndVar2, i, i2);
            if (jndVar2 != null && !jndVar2.equals(jndVar) && !jndVar2.equals(jndVarTransform)) {
                jndVar2.recycle();
            }
            jndVar2 = jndVarTransform;
        }
        return jndVar2;
    }

    @Override // defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
        Iterator<? extends lng<T>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().updateDiskCacheKey(messageDigest);
        }
    }

    public qma(@kya Collection<? extends lng<T>> collection) {
        if (!collection.isEmpty()) {
            this.c = collection;
            return;
        }
        throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
    }
}
