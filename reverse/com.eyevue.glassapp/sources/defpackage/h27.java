package defpackage;

import android.os.Looper;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface h27 {

    public interface a {
        h27 getTarget();

        void sendToTarget();
    }

    Looper getLooper();

    boolean hasMessages(int i);

    a obtainMessage(int i);

    a obtainMessage(int i, int i2, int i3);

    a obtainMessage(int i, int i2, int i3, @l1b Object obj);

    a obtainMessage(int i, @l1b Object obj);

    boolean post(Runnable runnable);

    boolean postAtFrontOfQueue(Runnable runnable);

    boolean postDelayed(Runnable runnable, long j);

    void removeCallbacksAndMessages(@l1b Object obj);

    void removeMessages(int i);

    boolean sendEmptyMessage(int i);

    boolean sendEmptyMessageAtTime(int i, long j);

    boolean sendEmptyMessageDelayed(int i, int i2);

    boolean sendMessageAtFrontOfQueue(a aVar);
}
