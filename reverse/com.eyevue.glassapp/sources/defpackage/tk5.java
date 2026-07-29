package defpackage;

import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes3.dex */
@g17
@i48
@vp4
public abstract class tk5<T> extends SoftReference<T> implements rk5 {
    public tk5(@tv1 T referent, sk5 queue) {
        super(referent, queue.a);
        queue.b();
    }
}
