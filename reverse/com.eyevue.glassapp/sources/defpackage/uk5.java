package defpackage;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
@g17
@i48
@vp4
public abstract class uk5<T> extends WeakReference<T> implements rk5 {
    public uk5(@tv1 T referent, sk5 queue) {
        super(referent, queue.a);
        queue.b();
    }
}
