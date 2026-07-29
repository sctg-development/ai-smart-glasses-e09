package defpackage;

import java.lang.ref.PhantomReference;

/* JADX INFO: loaded from: classes3.dex */
@g17
@i48
@vp4
public abstract class qk5<T> extends PhantomReference<T> implements rk5 {
    public qk5(@tv1 T referent, sk5 queue) {
        super(referent, queue.a);
        queue.b();
    }
}
