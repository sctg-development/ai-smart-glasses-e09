package defpackage;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes5.dex */
public class ofe extends Thread {
    public static final String H = "SendBleDataThread";
    public static final long L = 50;
    public static final int M = 26433;
    public volatile r31 C;
    public final Handler F;
    public final a a;
    public final uu2<k9g> b;
    public final LinkedBlockingQueue<r31> c;
    public volatile boolean d;
    public volatile boolean e;
    public volatile boolean f;
    public volatile boolean m;

    public interface a {
        int getBleMtu(BluetoothDevice bluetoothDevice);

        boolean writeBleData(q31 q31Var);
    }

    public ofe(@kya a aVar, @kya uu2<k9g> uu2Var) {
        super(H);
        this.c = new LinkedBlockingQueue<>();
        this.d = false;
        this.e = false;
        this.f = true;
        this.m = false;
        this.F = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: nfe
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.a.a(message);
            }
        });
        this.a = aVar;
        this.b = uu2Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(Message message) {
        if (26433 != message.what || !this.e || this.c.isEmpty()) {
            return true;
        }
        n48.d(H, "MSG_CHECK_QUEUE", "size ---> " + this.c.size());
        a();
        return true;
    }

    public boolean addSendTask(@kya r31 r31Var) {
        BluetoothDevice device;
        int bleMtu;
        if (!this.d) {
            return false;
        }
        byte[] data = r31Var.getData();
        if (data.length == 0 || (bleMtu = this.a.getBleMtu((device = r31Var.getDevice()))) <= 0) {
            return false;
        }
        int i = 0;
        while (i < data.length) {
            int iMin = Math.min(data.length - i, bleMtu);
            byte[] bArr = new byte[iMin];
            System.arraycopy(data, i, bArr, 0, iMin);
            if (!a(new r31(device, r31Var.getServiceUUID(), r31Var.getCharacteristicUUID(), r31Var.getWriteType(), bArr, r31Var.getCallback()))) {
                n48.i(H, "addSendTask", oc2.formatString("loss data, data = [ %s ]", mj1.byte2HexStr(bArr)));
                return false;
            }
            i += iMin;
        }
        return true;
    }

    public boolean isRunning() {
        return this.d;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        n48.d(H, "run", "start");
        uu2<k9g> uu2Var = this.b;
        if (uu2Var != null) {
            uu2Var.accept(new k9g(getId(), getName()).setState(1));
        }
        while (this.d) {
            this.C = null;
            this.m = false;
            this.f = this.c.isEmpty();
            if (this.f) {
                n48.d(H, "run", "queue is empty, so waiting for data");
                a(0L);
            } else {
                try {
                    if (b(this.c.peek())) {
                        this.c.poll();
                    }
                } catch (InterruptedException e) {
                    n48.w(H, "run", "exception : " + e.getMessage());
                }
            }
        }
        this.d = false;
        this.e = false;
        this.m = false;
        this.c.clear();
        this.f = true;
        this.F.removeCallbacksAndMessages(null);
        uu2<k9g> uu2Var2 = this.b;
        if (uu2Var2 != null) {
            uu2Var2.accept(new k9g(getId(), getName()).setState(0));
        }
        n48.d(H, "run", "exit");
    }

    @Override // java.lang.Thread
    public synchronized void start() {
        this.d = true;
        super.start();
    }

    public synchronized void stopThread() {
        n48.d(H, "stopThread", "");
        this.d = false;
        a();
    }

    public void wakeupSendThread(r31 r31Var) {
        r31 r31Var2;
        if (!this.d || r31Var == null || (r31Var2 = this.C) == null || !r31Var2.equals(r31Var)) {
            return;
        }
        r31Var.setCallback(r31Var2.getCallback());
        this.C = r31Var;
        a("wakeupSendThread", "status = " + r31Var.getStatus());
        a();
    }

    private boolean b() {
        synchronized (this.c) {
            a("unlock", "isLocked : " + this.e);
            if (!this.e) {
                return false;
            }
            try {
                a("unlock", "try to unlock");
                this.c.notifyAll();
                this.F.removeMessages(M);
                return true;
            } catch (Exception e) {
                n48.w(H, "unlock", "occurred exception : " + e.getMessage());
                return false;
            }
        }
    }

    private void a(final r31 r31Var, final boolean z) {
        final wkb callback;
        if (r31Var == null || r31Var.getCallback() == null || (callback = r31Var.getCallback()) == null) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: mfe
            @Override // java.lang.Runnable
            public final void run() {
                ofe.a(callback, r31Var, z);
            }
        };
        if (h71.c) {
            this.F.post(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(wkb wkbVar, r31 r31Var, boolean z) {
        wkbVar.onResult(r31Var.getDevice(), r31Var.getServiceUUID(), r31Var.getCharacteristicUUID(), z, r31Var.getData());
    }

    private boolean b(r31 r31Var) throws InterruptedException {
        if (r31Var == null) {
            return true;
        }
        this.C = r31Var;
        a("handleTask", "" + r31Var);
        this.C.setStatus(257);
        this.m = this.a.writeBleData(this.C.getSendParam());
        a("handleTask", "writeDataByBleSync : " + this.m);
        if (this.m && this.C.getStatus() == 257) {
            a(a81.z);
        }
        int status = this.C.getStatus();
        StringBuilder sb = new StringBuilder();
        sb.append("send data status : ");
        sb.append(status);
        sb.append(", ");
        sb.append(status == 0 ? FirebaseAnalytics.d.H : "fail");
        a("handleTask", sb.toString());
        if (status != 0) {
            if (this.C.isSendFailedOverLimit()) {
                a(this.C, false);
            } else {
                Thread.sleep(10L);
                return false;
            }
        } else {
            a(this.C, true);
        }
        return true;
    }

    private boolean a(@kya r31 r31Var) {
        boolean z;
        if (!this.d) {
            return false;
        }
        synchronized (this.c) {
            try {
                this.c.put(r31Var);
                z = true;
            } catch (InterruptedException e) {
                e.printStackTrace();
                z = false;
            }
            a("addTask", "result : " + z + ", " + r31Var + "\n size : " + this.c.size() + ", isQueueEmpty : " + this.f + ", isWaitingForResult : " + this.m);
            if (z && this.f && !this.m) {
                this.f = false;
                a();
            }
        }
        return z;
    }

    private void a(long j) {
        synchronized (this.c) {
            if (this.e) {
                return;
            }
            try {
                a("lock", "try to lock, timeout = " + j);
                if (j > 0) {
                    this.e = true;
                    this.c.wait(j);
                } else if (!this.c.isEmpty()) {
                    n48.d(H, "lock", "Continue working because the task queue is not empty");
                    return;
                } else {
                    this.e = true;
                    this.c.wait();
                }
            } catch (InterruptedException e) {
                n48.w(H, "lock", "occurred exception : " + e.getMessage());
            }
            this.e = false;
            a("lock", "release lock.");
        }
    }

    private void a() {
        boolean zB = b();
        a("tryToUnlock", "unlock : " + zB);
        if (zB) {
            return;
        }
        this.F.removeMessages(M);
        this.F.sendEmptyMessageDelayed(M, 50L);
    }

    private void a(String str, String str2) {
        if (h71.b) {
            n48.d(H, str, str2);
        }
    }
}
