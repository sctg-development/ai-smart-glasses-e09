package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class guf implements h27 {
    public static final int b = 50;

    @k07("messagePool")
    public static final List<b> c = new ArrayList(50);
    public final Handler a;

    public static final class b implements h27.a {

        @l1b
        public Message a;

        @l1b
        public guf b;

        private b() {
        }

        private void recycle() {
            this.a = null;
            this.b = null;
            guf.recycleMessage(this);
        }

        @Override // h27.a
        public h27 getTarget() {
            return (h27) r80.checkNotNull(this.b);
        }

        public boolean sendAtFrontOfQueue(Handler handler) {
            boolean zSendMessageAtFrontOfQueue = handler.sendMessageAtFrontOfQueue((Message) r80.checkNotNull(this.a));
            recycle();
            return zSendMessageAtFrontOfQueue;
        }

        @Override // h27.a
        public void sendToTarget() {
            ((Message) r80.checkNotNull(this.a)).sendToTarget();
            recycle();
        }

        @vn1
        public b setMessage(Message message, guf gufVar) {
            this.a = message;
            this.b = gufVar;
            return this;
        }
    }

    public guf(Handler handler) {
        this.a = handler;
    }

    private static b obtainSystemMessage() {
        b bVar;
        List<b> list = c;
        synchronized (list) {
            try {
                bVar = list.isEmpty() ? new b() : list.remove(list.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void recycleMessage(b bVar) {
        List<b> list = c;
        synchronized (list) {
            try {
                if (list.size() < 50) {
                    list.add(bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.h27
    public Looper getLooper() {
        return this.a.getLooper();
    }

    @Override // defpackage.h27
    public boolean hasMessages(int i) {
        r80.checkArgument(i != 0);
        return this.a.hasMessages(i);
    }

    @Override // defpackage.h27
    public h27.a obtainMessage(int i) {
        return obtainSystemMessage().setMessage(this.a.obtainMessage(i), this);
    }

    @Override // defpackage.h27
    public boolean post(Runnable runnable) {
        return this.a.post(runnable);
    }

    @Override // defpackage.h27
    public boolean postAtFrontOfQueue(Runnable runnable) {
        return this.a.postAtFrontOfQueue(runnable);
    }

    @Override // defpackage.h27
    public boolean postDelayed(Runnable runnable, long j) {
        return this.a.postDelayed(runnable, j);
    }

    @Override // defpackage.h27
    public void removeCallbacksAndMessages(@l1b Object obj) {
        this.a.removeCallbacksAndMessages(obj);
    }

    @Override // defpackage.h27
    public void removeMessages(int i) {
        r80.checkArgument(i != 0);
        this.a.removeMessages(i);
    }

    @Override // defpackage.h27
    public boolean sendEmptyMessage(int i) {
        return this.a.sendEmptyMessage(i);
    }

    @Override // defpackage.h27
    public boolean sendEmptyMessageAtTime(int i, long j) {
        return this.a.sendEmptyMessageAtTime(i, j);
    }

    @Override // defpackage.h27
    public boolean sendEmptyMessageDelayed(int i, int i2) {
        return this.a.sendEmptyMessageDelayed(i, i2);
    }

    @Override // defpackage.h27
    public boolean sendMessageAtFrontOfQueue(h27.a aVar) {
        return ((b) aVar).sendAtFrontOfQueue(this.a);
    }

    @Override // defpackage.h27
    public h27.a obtainMessage(int i, @l1b Object obj) {
        return obtainSystemMessage().setMessage(this.a.obtainMessage(i, obj), this);
    }

    @Override // defpackage.h27
    public h27.a obtainMessage(int i, int i2, int i3) {
        return obtainSystemMessage().setMessage(this.a.obtainMessage(i, i2, i3), this);
    }

    @Override // defpackage.h27
    public h27.a obtainMessage(int i, int i2, int i3, @l1b Object obj) {
        return obtainSystemMessage().setMessage(this.a.obtainMessage(i, i2, i3, obj), this);
    }
}
