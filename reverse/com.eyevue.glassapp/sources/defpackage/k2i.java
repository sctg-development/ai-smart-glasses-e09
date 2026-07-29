package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes5.dex */
public class k2i {
    public static final String H = "PcmPlayer";
    public static final int I = 0;
    public static final int J = 1;
    public static final int K = 2;
    public static final int L = 3;
    public static final int M = 4;
    public static final int N = 0;
    public static final int O = 1;
    public static final int P = 2;
    public static final int Q = 3;
    public static final int R = 4;
    public static final int S = 5;
    public boolean A;
    public boolean B;
    public ReentrantLock C;
    public Condition D;
    public AudioManager.OnAudioFocusChangeListener E;
    public int F;
    public Handler G;
    public AudioTrack a;
    public t1i b;
    public Context c;
    public b d;
    public q2i e;
    public volatile int f;
    public boolean g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public Object l;
    public Object m;
    public final int n;
    public final int o;
    public final int p;
    public int q;
    public final float r;
    public final float s;
    public final float t;
    public int u;
    public float v;
    public float w;
    public float x;
    public boolean y;
    public AtomicBoolean z;

    public class a implements q2i {
        public final /* synthetic */ f5c.a a;

        public a(k2i k2iVar, f5c.a aVar) {
            this.a = aVar;
        }

        @Override // defpackage.q2i
        public void onError(cbf cbfVar) {
            this.a.onError((dbf) cbfVar);
        }

        @Override // defpackage.q2i
        public void onPause() {
            this.a.onPaused();
        }

        @Override // defpackage.q2i
        public void onPercent(int i, int i2, int i3) {
            this.a.onPercent(i, i2, i3);
        }

        @Override // defpackage.q2i
        public void onResume() {
            this.a.onResume();
        }

        @Override // defpackage.q2i
        public void onStop() {
            this.a.onStoped();
        }
    }

    public class b extends Thread {
        public int a;

        public class a implements AudioTrack.OnPlaybackPositionUpdateListener {
            public a() {
            }

            @Override // android.media.AudioTrack.OnPlaybackPositionUpdateListener
            public void onMarkerReached(AudioTrack audioTrack) {
                p59.i("PcmPlayer onMarkerReached");
                k2i.this.C.lock();
                try {
                    k2i.this.D.signalAll();
                } catch (Exception unused) {
                } finally {
                    k2i.this.C.unlock();
                }
            }

            @Override // android.media.AudioTrack.OnPlaybackPositionUpdateListener
            public void onPeriodicNotification(AudioTrack audioTrack) {
            }
        }

        private b() {
            this.a = k2i.this.h;
        }

        public int a() {
            return this.a;
        }

        /* JADX WARN: Code duplicated, block: B:142:0x0393  */
        /* JADX WARN: Undo finally extract visitor
        java.lang.NullPointerException: Cannot invoke "Object.hashCode()" because "this.second" is null
        	at jadx.core.utils.Pair.hashCode(Pair.java:35)
        	at java.base/java.util.HashMap.hash(HashMap.java:338)
        	at java.base/java.util.HashMap.getNode(HashMap.java:577)
        	at java.base/java.util.HashMap.containsKey(HashMap.java:603)
        	at jadx.core.dex.visitors.finaly.traverser.state.TraverserGlobalCommonState.hasBlocksBeenCached(TraverserGlobalCommonState.java:35)
        	at jadx.core.dex.visitors.finaly.traverser.handlers.MergePathActivePathTraverserHandler.handle(MergePathActivePathTraverserHandler.java:174)
        	at jadx.core.dex.visitors.finaly.traverser.handlers.AbstractActivePathTraverserHandler.process(AbstractActivePathTraverserHandler.java:19)
        	at jadx.core.dex.visitors.finaly.traverser.TraverserController.processHandlerImplementations(TraverserController.java:43)
        	at jadx.core.dex.visitors.finaly.traverser.TraverserController.advance(TraverserController.java:156)
        	at jadx.core.dex.visitors.finaly.traverser.TraverserController.process(TraverserController.java:79)
        	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.findCommonInsns(MarkFinallyVisitor.java:404)
        	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.extractFinally(MarkFinallyVisitor.java:284)
        	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.processTryBlock(MarkFinallyVisitor.java:202)
        	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.visit(MarkFinallyVisitor.java:135)
         */
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            k2i k2iVar;
            try {
                try {
                    p59.d(k2i.H, "start player");
                    p59.d(k2i.H, "mAudioFocus= " + k2i.this.g);
                    if (k2i.this.g) {
                        bm6.Lock(k2i.this.c, Boolean.valueOf(k2i.this.j), k2i.this.E);
                    } else {
                        bm6.Lock(k2i.this.c, Boolean.valueOf(k2i.this.j), null);
                    }
                    k2i.this.b.beginRead();
                    synchronized (k2i.this.m) {
                        try {
                            if (k2i.this.f != 4 && k2i.this.f != 3) {
                                k2i.this.f = 2;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    k2i.this.startFadeIn();
                    while (!k2i.this.z.get()) {
                        k2i.this.prepAudioPlayer();
                        if (k2i.this.f == 2 || k2i.this.f == 1 || k2i.this.y) {
                            if (k2i.this.b.playAble()) {
                                if (k2i.this.setState(1, 2)) {
                                    Message.obtain(k2i.this.G, 2).sendToTarget();
                                    p59.d("BUFFERING to PLAYING  fading ");
                                    k2i.this.startFadeIn();
                                }
                                int playPercent = k2i.this.b.getPlayPercent();
                                t1i.a palyAudioInfo = k2i.this.b.getPalyAudioInfo();
                                if (palyAudioInfo != null) {
                                    k2i.this.F = palyAudioInfo.a;
                                    Message.obtain(k2i.this.G, 3, playPercent, palyAudioInfo.d).sendToTarget();
                                }
                                if (k2i.this.a.getPlayState() != 3) {
                                    k2i.this.a.play();
                                }
                                if (k2i.this.A) {
                                    if (!k2i.this.b.isBufferingFinished() && !k2i.this.b.hasMoreBuffer(k2i.this.u) && Math.abs(k2i.this.w - 0.0f) >= 0.1f) {
                                        p59.d("no more size  fading ");
                                        k2i.this.startFadeOut();
                                    } else if (2 == k2i.this.f && ((k2i.this.b.isBufferingFinished() || k2i.this.b.hasMoreBuffer(k2i.this.u)) && Math.abs(k2i.this.w - 1.0f) >= 0.1f)) {
                                        p59.d("has buffer  fading ");
                                        k2i.this.startFadeIn();
                                    }
                                }
                                if (k2i.this.y) {
                                    k2i.this.fading();
                                }
                                k2i.this.b.writeTrack(k2i.this.a, k2i.this.q);
                            } else {
                                if (k2i.this.b.isOver()) {
                                    p59.d("play stoped");
                                    int playbackHeadPosition = k2i.this.a.getPlaybackHeadPosition();
                                    int totalSize = (int) (k2i.this.b.getTotalSize() / 2);
                                    if (totalSize > playbackHeadPosition && k2i.this.C.tryLock()) {
                                        k2i.this.a.setNotificationMarkerPosition(totalSize);
                                        p59.i("PcmPlayer setNotificationMarkerPosition");
                                        k2i.this.a.setPlaybackPositionUpdateListener(new a());
                                        try {
                                            try {
                                                k2i.this.D.await(1000L, TimeUnit.MILLISECONDS);
                                                k2iVar = k2i.this;
                                            } catch (InterruptedException e) {
                                                p59.i("pcmplayer interrupted");
                                                e.printStackTrace();
                                                k2iVar = k2i.this;
                                            }
                                            k2iVar.C.unlock();
                                        } catch (Throwable th2) {
                                            k2i.this.C.unlock();
                                            throw th2;
                                        }
                                    }
                                    synchronized (k2i.this.m) {
                                        try {
                                            p59.i("pcmplayer isover stop:" + k2i.this.f);
                                            if (k2i.this.f != 4) {
                                                k2i.this.f = 4;
                                                Message.obtain(k2i.this.G, 4).sendToTarget();
                                            }
                                            k2i.this.y = false;
                                        } catch (Throwable th3) {
                                            throw th3;
                                        }
                                    }
                                    break;
                                }
                                if (k2i.this.y) {
                                    k2i.this.y = false;
                                } else {
                                    if (k2i.this.setState(2, 1)) {
                                        p59.d("play onpaused!");
                                        Message.obtain(k2i.this.G, 1).sendToTarget();
                                    }
                                    Thread.sleep(5L);
                                }
                            }
                        } else if (k2i.this.f == 3) {
                            if (2 != k2i.this.a.getPlayState()) {
                                k2i.this.a.pause();
                                p59.d("pause done");
                                Message.obtain(k2i.this.G, 1).sendToTarget();
                                if (k2i.this.y) {
                                    k2i.this.setSilence();
                                }
                            }
                            Thread.sleep(5L);
                        } else if (4 == k2i.this.f) {
                            k2i.this.setSilence();
                            break;
                        }
                        k2i.this.d = null;
                        p59.d(k2i.H, "player stopped");
                    }
                    if (k2i.this.a != null) {
                        k2i.this.a.stop();
                    }
                    synchronized (k2i.this.m) {
                        try {
                            k2i.this.f = 4;
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                    if (k2i.this.a != null) {
                        k2i.this.a.release();
                        k2i.this.a = null;
                    }
                    if (k2i.this.g) {
                        bm6.UnLock(k2i.this.c, Boolean.valueOf(k2i.this.j), k2i.this.E);
                    } else {
                        bm6.UnLock(k2i.this.c, Boolean.valueOf(k2i.this.j), null);
                    }
                } catch (Throwable th5) {
                    synchronized (k2i.this.m) {
                        try {
                            k2i.this.f = 4;
                            if (k2i.this.a != null) {
                                k2i.this.a.release();
                                k2i.this.a = null;
                            }
                            if (k2i.this.g) {
                                bm6.UnLock(k2i.this.c, Boolean.valueOf(k2i.this.j), k2i.this.E);
                            } else {
                                bm6.UnLock(k2i.this.c, Boolean.valueOf(k2i.this.j), null);
                            }
                            k2i.this.d = null;
                            p59.d(k2i.H, "player stopped");
                            throw th5;
                        } catch (Throwable th6) {
                            throw th6;
                        }
                    }
                }
            } catch (Exception e2) {
                p59.e(e2);
                Message.obtain(k2i.this.G, 0, new cbf(sw4.p4)).sendToTarget();
                synchronized (k2i.this.m) {
                    try {
                        k2i.this.f = 4;
                        if (k2i.this.a != null) {
                            k2i.this.a.release();
                            k2i.this.a = null;
                        }
                        if (k2i.this.g) {
                            bm6.UnLock(k2i.this.c, Boolean.valueOf(k2i.this.j), k2i.this.E);
                        }
                    } catch (Throwable th7) {
                        throw th7;
                    }
                }
            }
            k2i.this.d = null;
            p59.d(k2i.H, "player stopped");
        }

        public /* synthetic */ b(k2i k2iVar, c cVar) {
            this();
        }

        public void a(int i) {
            this.a = i;
        }
    }

    public class c implements AudioManager.OnAudioFocusChangeListener {
        public c() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i) {
            if (i == -2 || i == -3 || i == -1) {
                p59.d(k2i.H, "pause start");
                if (k2i.this.pause()) {
                    p59.d(k2i.H, "pause success");
                    k2i.this.k = true;
                    k2i.this.onPause();
                    return;
                }
                return;
            }
            if (i == 1) {
                p59.d(k2i.H, "resume start");
                if (k2i.this.k) {
                    k2i.this.k = false;
                    if (k2i.this.resume()) {
                        p59.d(k2i.H, "resume success");
                        k2i.this.onResume();
                    }
                }
            }
        }
    }

    public class d extends Handler {
        public d(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                k2i.this.onError((cbf) message.obj);
                return;
            }
            if (i == 1) {
                k2i.this.onPause();
                return;
            }
            if (i == 2) {
                k2i.this.onResume();
            } else if (i == 3) {
                k2i.this.onPercent(message.arg1, message.arg2);
            } else {
                if (i != 4) {
                    return;
                }
                k2i.this.onStop();
            }
        }
    }

    public k2i(Context context) {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = 0;
        this.g = true;
        this.h = 3;
        this.j = false;
        this.k = false;
        this.l = new Object();
        this.m = this;
        this.n = 2;
        this.o = 500;
        this.p = 50;
        this.q = 1600;
        this.r = 1.0f;
        this.s = 0.0f;
        this.t = 0.1f;
        this.u = 16000;
        this.v = 0.0f;
        this.w = 1.0f;
        this.x = 0.1f;
        this.y = false;
        this.z = new AtomicBoolean(true);
        this.A = false;
        this.B = false;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.C = reentrantLock;
        this.D = reentrantLock.newCondition();
        this.E = new c();
        this.F = 0;
        this.G = new d(Looper.getMainLooper());
        this.c = context;
    }

    private void createAudio() throws Exception {
        p59.d(H, "createAudio start");
        int rate = this.b.getRate();
        this.i = AudioTrack.getMinBufferSize(rate, 4, 2);
        int i = rate / 1000;
        this.q = i * 100;
        this.u = i * 1000;
        if (this.a != null) {
            release();
        }
        p59.d(H, "createAudio || mStreamType = " + this.h + ", buffer size: " + this.i);
        this.a = new AudioTrack(this.h, rate, 4, 2, this.i * 2, 1);
        this.b.setAudioTrackBuffSize(this.i * 2);
        int i2 = this.i;
        if (i2 == -2 || i2 == -1) {
            throw new Exception();
        }
        p59.d(H, "createAudio end");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onError(cbf cbfVar) {
        q2i q2iVar = this.e;
        if (q2iVar != null) {
            q2iVar.onError(cbfVar);
            this.e = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onPause() {
        q2i q2iVar = this.e;
        if (q2iVar != null) {
            q2iVar.onPause();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onPercent(int i, int i2) {
        if (this.e == null || this.f == 4) {
            return;
        }
        this.e.onPercent(i, i2, this.F);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onResume() {
        q2i q2iVar = this.e;
        if (q2iVar != null) {
            q2iVar.onResume();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onStop() {
        q2i q2iVar = this.e;
        if (q2iVar != null) {
            q2iVar.onStop();
            this.e = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void prepAudioPlayer() throws Exception {
        b bVar = this.d;
        if (this.a == null || !(bVar == null || bVar.a() == this.h)) {
            p59.d(H, "prepAudioPlayer || audiotrack is null or stream type is change.");
            createAudio();
            if (bVar != null) {
                bVar.a(this.h);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean setState(int i, int i2) {
        boolean z;
        synchronized (this.m) {
            try {
                if (i == this.f) {
                    this.f = i2;
                    z = true;
                } else {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public void D(int i) {
        this.f = i;
    }

    public void fading() {
        if (!this.B) {
            this.y = false;
            return;
        }
        synchronized (this.m) {
            try {
                if (Math.abs(this.w - this.v) < 0.1f) {
                    this.v = this.w;
                    this.y = false;
                    p59.d("fading finish");
                } else {
                    this.v += this.x;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        AudioTrack audioTrack = this.a;
        float f = this.v;
        audioTrack.setStereoVolume(f, f);
    }

    public int getState() {
        return this.f;
    }

    public boolean pause() {
        if (this.f == 4 || this.f == 3) {
            return false;
        }
        p59.d("pause start fade out");
        startFadeOut();
        this.f = 3;
        return true;
    }

    public boolean play(t1i t1iVar) {
        boolean z;
        p59.d(H, "play mPlaytate= " + this.f + ",mAudioFocus= " + this.g);
        synchronized (this.m) {
            try {
                z = false;
                if (this.f == 4 || this.f == 0 || this.f == 3 || this.d == null) {
                    if (this.d == null) {
                        this.d = new b(this, null);
                        this.f = 0;
                    }
                    this.b = t1iVar;
                    this.z.set(false);
                    this.d.start();
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public boolean rePlay(t1i t1iVar) {
        D(0);
        return play(t1iVar);
    }

    public boolean reSetStatus() {
        D(0);
        return true;
    }

    public void release() {
        synchronized (this.l) {
            try {
                AudioTrack audioTrack = this.a;
                if (audioTrack != null) {
                    if (audioTrack.getPlayState() == 3) {
                        this.a.stop();
                    }
                    this.a.release();
                    this.a = null;
                }
                p59.d(H, "mAudioTrack released");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean resume() {
        boolean state = setState(3, 2);
        bm6.Lock(this.c, Boolean.valueOf(this.j), this.E);
        if (state) {
            p59.d("resume start fade in");
            Message.obtain(this.G, 2).sendToTarget();
            startFadeIn();
        }
        return state;
    }

    public void setAudioFocus(boolean z) {
        p59.d(H, "setAudioFocus " + z);
        this.g = z;
    }

    public void setListener(f5c.a aVar) {
        setListener(new a(this, aVar));
    }

    public void setSilence() {
        p59.d("fading set silence");
        synchronized (this.m) {
            try {
                if (Math.abs(0.0f - this.w) < 0.1f) {
                    this.v = 0.0f;
                    this.y = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        AudioTrack audioTrack = this.a;
        float f = this.v;
        audioTrack.setStereoVolume(f, f);
    }

    public void setStreamType(int i) {
        p59.d(H, "setmStreamType || streamType = " + i);
        this.h = i;
    }

    public void startFadeIn() {
        if (this.B) {
            synchronized (this.m) {
                p59.d("start fade in");
                this.y = true;
                this.w = 1.0f;
                this.x = 0.1f;
            }
        }
    }

    public void startFadeOut() {
        if (this.B) {
            synchronized (this.m) {
                p59.d("start fade out");
                this.y = true;
                this.w = 0.0f;
                this.x = -0.1f;
            }
        }
    }

    public boolean stop() {
        if (4 != this.f) {
            p59.d("stop start fade out");
            startFadeOut();
        }
        synchronized (this.m) {
            this.f = 4;
        }
        return true;
    }

    public k2i(Context context, int i, boolean z, boolean z2, boolean z3) {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = 0;
        this.g = true;
        this.h = 3;
        this.j = false;
        this.k = false;
        this.l = new Object();
        this.m = this;
        this.n = 2;
        this.o = 500;
        this.p = 50;
        this.q = 1600;
        this.r = 1.0f;
        this.s = 0.0f;
        this.t = 0.1f;
        this.u = 16000;
        this.v = 0.0f;
        this.w = 1.0f;
        this.x = 0.1f;
        this.y = false;
        this.z = new AtomicBoolean(true);
        this.A = false;
        this.B = false;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.C = reentrantLock;
        this.D = reentrantLock.newCondition();
        this.E = new c();
        this.F = 0;
        this.G = new d(Looper.getMainLooper());
        this.c = context;
        this.h = i;
        this.j = z;
        this.B = z2;
        this.A = z3;
    }

    public void setListener(q2i q2iVar) {
        this.e = q2iVar;
    }
}
