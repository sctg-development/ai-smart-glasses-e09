package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class g5c implements s4a, h5c {
    public Context c;
    public k2i a = null;
    public t1i b = null;
    public AtomicBoolean d = new AtomicBoolean(false);
    public AtomicInteger e = new AtomicInteger(100);

    public static class a {
        public static g5c a = new g5c();

        private a() {
        }
    }

    private void doInitPlayer(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.c = applicationContext;
        if (this.a == null) {
            this.a = new k2i(applicationContext, 3, true, false, false);
        }
        this.d.set(true);
    }

    public static g5c getInst() {
        return a.a;
    }

    @Override // defpackage.s4a
    public void init(Context context, q2i q2iVar) {
        doInitPlayer(context);
        this.a.setListener(q2iVar);
    }

    public void initPlayer(Context context) {
        doInitPlayer(context);
    }

    public boolean isInit() {
        return this.d.get();
    }

    @Override // defpackage.s4a
    public boolean isPlaying() {
        k2i k2iVar = this.a;
        return k2iVar != null && k2iVar.getState() == 2;
    }

    @Override // defpackage.s4a
    public void pause() {
        k2i k2iVar = this.a;
        if (k2iVar != null) {
            k2iVar.pause();
        }
    }

    @Override // defpackage.s4a
    public void play() {
        k2i k2iVar = this.a;
        if (k2iVar == null) {
            return;
        }
        if (k2iVar.getState() == 2 || this.a.getState() == 3) {
            this.a.stop();
            SystemClock.sleep(200L);
        }
        try {
            this.a.play(this.b);
        } catch (IllegalThreadStateException e) {
            q1i.e("PcmPlayerHelper", "play:" + e.toString());
        }
    }

    @Override // defpackage.s4a
    public void release() {
        this.c = null;
        k2i k2iVar = this.a;
        if (k2iVar != null) {
            k2iVar.stop();
            this.a.release();
        }
        this.a = null;
        this.b = null;
        this.d.set(false);
    }

    public void resetBuffer(int i) {
        if (this.a == null) {
            return;
        }
        t1i t1iVar = this.b;
        if (t1iVar == null) {
            this.b = new t1i(this.c, 16000, i <= 0 ? 1 : i, null, 100);
        } else {
            t1iVar.reset(this.c, 16000, i <= 0 ? 1 : i, null, 100);
            this.b.deleteFile();
        }
    }

    public void resetPercent(int i) {
        if (this.d.get()) {
            this.e.set(i);
        }
    }

    @Override // defpackage.s4a
    public void resume() {
        k2i k2iVar = this.a;
        if (k2iVar != null) {
            k2iVar.resume();
        }
    }

    public void setLocalDataSize(int i) {
        resetBuffer(1);
        this.b.setMaxFileSize(i);
    }

    public synchronized int startPlay(f5c.a aVar) {
        k2i k2iVar = this.a;
        if (k2iVar == null) {
            return -1;
        }
        k2iVar.setListener(aVar);
        play();
        return 0;
    }

    @Override // defpackage.s4a
    public void stop() {
        k2i k2iVar = this.a;
        if (k2iVar != null) {
            k2iVar.stop();
        }
        resetBuffer(0);
    }

    public boolean write(ArrayList<byte[]> arrayList, int i, int i2) {
        t1i t1iVar = this.b;
        if (t1iVar == null) {
            return false;
        }
        return t1iVar.writeStream(arrayList, this.e.get(), i, i2);
    }

    @Override // defpackage.h5c
    public boolean write(byte[] bArr, int i, int i2) {
        if (this.b == null) {
            return false;
        }
        ArrayList<byte[]> arrayList = new ArrayList<>();
        arrayList.add(bArr);
        return this.b.writeStream(arrayList, this.e.get(), i, i2);
    }
}
