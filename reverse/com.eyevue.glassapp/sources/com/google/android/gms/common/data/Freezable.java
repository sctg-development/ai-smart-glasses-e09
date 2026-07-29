package com.google.android.gms.common.data;

import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
public interface Freezable<T> {
    @kya
    T freeze();

    boolean isDataValid();
}
