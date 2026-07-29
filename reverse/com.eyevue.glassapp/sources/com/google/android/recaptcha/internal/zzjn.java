package com.google.android.recaptcha.internal;

import defpackage.tv1;
import java.util.Collection;
import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzjn extends zzjl implements Queue {
    @Override // java.util.Queue
    public final Object element() {
        return zzd().element();
    }

    public boolean offer(Object obj) {
        return zzd().offer(obj);
    }

    @Override // java.util.Queue
    @tv1
    public final Object peek() {
        return zzd().peek();
    }

    @Override // java.util.Queue
    @tv1
    public final Object poll() {
        return zzd().poll();
    }

    @Override // java.util.Queue
    public final Object remove() {
        return zzd().remove();
    }

    @Override // com.google.android.recaptcha.internal.zzjl
    public /* bridge */ /* synthetic */ Collection zzc() {
        throw null;
    }

    public abstract Queue zzd();
}
