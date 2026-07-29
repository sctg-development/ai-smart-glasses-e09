package com.google.android.gms.common.data;

import android.os.Bundle;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Releasable;
import defpackage.kya;
import defpackage.l1b;
import java.io.Closeable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public interface DataBuffer<T> extends Iterable<T>, Releasable, Closeable {
    void close();

    @kya
    T get(int i);

    int getCount();

    @KeepForSdk
    @l1b
    Bundle getMetadata();

    @Deprecated
    boolean isClosed();

    @Override // java.lang.Iterable
    @kya
    Iterator<T> iterator();

    void release();

    @kya
    Iterator<T> singleRefIterator();
}
