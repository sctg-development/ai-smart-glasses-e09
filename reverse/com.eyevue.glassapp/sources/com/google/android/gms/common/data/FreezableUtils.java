package com.google.android.gms.common.data;

import defpackage.kya;
import defpackage.s0c;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class FreezableUtils {
    @kya
    public static <T, E extends Freezable<T>> ArrayList<T> freeze(@kya ArrayList<E> arrayList) {
        s0c s0cVar = (ArrayList<T>) new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            s0cVar.add(arrayList.get(i).freeze());
        }
        return s0cVar;
    }

    @kya
    public static <T, E extends Freezable<T>> ArrayList<T> freezeIterable(@kya Iterable<E> iterable) {
        s0c s0cVar = (ArrayList<T>) new ArrayList();
        Iterator<E> it = iterable.iterator();
        while (it.hasNext()) {
            s0cVar.add(it.next().freeze());
        }
        return s0cVar;
    }

    @kya
    public static <T, E extends Freezable<T>> ArrayList<T> freeze(@kya E[] eArr) {
        s0c s0cVar = (ArrayList<T>) new ArrayList(eArr.length);
        for (E e : eArr) {
            s0cVar.add(e.freeze());
        }
        return s0cVar;
    }
}
