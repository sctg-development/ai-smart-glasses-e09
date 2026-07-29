package defpackage;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class tf3 implements zc7 {
    public static final String g = "DataHandler";
    public final vc7 a;
    public final llb b;
    public final ub2 c = new ub2();
    public final Handler d = new Handler(Looper.getMainLooper());
    public d e;
    public a f;

    public class a extends Thread {
        public final String a;
        public volatile boolean b;
        public volatile boolean c;
        public final LinkedBlockingQueue<vf3> d;
        public final CopyOnWriteArrayList<jad> e;
        public final CopyOnWriteArrayList<qfe<?>> f;
        public c m;

        /* JADX INFO: renamed from: tf3$a$a, reason: collision with other inner class name */
        public class C0694a implements b {
            public C0694a() {
            }

            @Override // tf3.b
            public void onFinish(long j) {
                if (a.this.m == null || a.this.m.getId() != j) {
                    return;
                }
                a.this.m = null;
            }

            @Override // tf3.b
            public void onStart(long j) {
            }
        }

        public a() {
            super("DataHandlerThread");
            this.a = a.class.getSimpleName();
            this.d = new LinkedBlockingQueue<>();
            this.e = new CopyOnWriteArrayList<>();
            this.f = new CopyOnWriteArrayList<>();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (this.d) {
                while (this.b) {
                    if (this.d.isEmpty()) {
                        this.c = true;
                        c();
                        n48.d(tf3.g, this.a, "Thread is waiting...");
                        try {
                            this.d.wait();
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    } else {
                        this.c = false;
                        b(this.d.poll());
                        c();
                    }
                }
            }
            n48.e(tf3.g, this.a, "exit...");
            this.e.clear();
            this.f.clear();
            this.d.clear();
            this.b = false;
            e();
            tf3.this.f = null;
        }

        @Override // java.lang.Thread
        public synchronized void start() {
            this.b = true;
            super.start();
            n48.i(tf3.g, this.a, "start....");
        }

        public void stopThread() {
            n48.w(tf3.g, this.a, "stopThread");
            this.b = false;
            f();
        }

        public void tryToAddRecvData(vf3 vf3Var) {
            n48.d(tf3.g, "tryToAddRecvData", a(vf3Var) + ",isWaiting = " + this.c);
        }

        public void tryToAddSendData(vf3 vf3Var) {
            n48.d(tf3.g, "tryToAddSendData", a(vf3Var) + ",isWaiting = " + this.c);
        }

        private void a(int i) {
            c cVar = this.m;
            if (cVar == null) {
                c cVar2 = tf3.this.new c(i, new C0694a());
                this.m = cVar2;
                cVar2.start();
            } else {
                if (cVar.c) {
                    return;
                }
                cVar.c = true;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(qfe qfeVar, vb2 vb2Var) {
            ep0 cmdSn = q2b.buildError(12290).setOpCode(qfeVar.getOpCode()).setCmdSn(qfeVar.getSn());
            if (vb2Var != null) {
                vb2Var.onErrCode(cmdSn);
            }
            if (tf3.this.b != null) {
                tf3.this.b.onRCSPError(qfeVar.getDevice(), cmdSn);
            }
        }

        private void c() {
            a();
            qfe<?> qfeVarD = d();
            if (qfeVarD != null) {
                d(qfeVarD);
            } else if (b().isEmpty()) {
                e();
            } else {
                a(500);
            }
        }

        private void d(qfe<?> qfeVar) {
            byte[] sendData = qfeVar.getSendData();
            if (sendData == null || sendData.length == 0) {
                n48.i(tf3.g, "sendData", "pack data error.");
                c(qfeVar);
                return;
            }
            int deviceReceiveMtu = qfeVar.getDeviceReceiveMtu();
            n48.i(tf3.g, "sendData", "data : [" + mj1.byte2HexStr(sendData) + "], sendMtu = " + deviceReceiveMtu);
            if (sendData.length > deviceReceiveMtu + 8) {
                n48.e(tf3.g, "sendData", "data over communication mtu [" + deviceReceiveMtu + "] limit.");
                c(qfeVar);
                return;
            }
            boolean zWriteData = false;
            for (int i = 0; i < 3 && !(zWriteData = tf3.this.a.writeData(qfeVar.getDevice(), sendData)); i++) {
                try {
                    Thread.sleep(10L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            n48.i(tf3.g, "sendData", "" + zWriteData);
            if (!zWriteData) {
                c(qfeVar);
                return;
            }
            if (qfeVar.getBasePacket().getHasResponse() == 1) {
                qfeVar.setSend(true);
                qfeVar.setSendTime(Calendar.getInstance().getTimeInMillis());
            } else {
                final vb2<C> callback = qfeVar.getCallback();
                if (callback != 0) {
                    tf3.this.d.post(new Runnable() { // from class: rf3
                        @Override // java.lang.Runnable
                        public final void run() {
                            callback.onCommandResponse(null);
                        }
                    });
                }
                this.f.remove(qfeVar);
            }
        }

        private void e() {
            c cVar = this.m;
            if (cVar == null || !cVar.c) {
                return;
            }
            n48.i(tf3.g, "stopTimer", "");
            cVar.a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f() {
            if (this.c) {
                synchronized (this.d) {
                    try {
                        if (this.c) {
                            n48.i(tf3.g, "wakeUpThread", "notifyAll");
                            this.d.notifyAll();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        private sb2<?, ?> a(BluetoothDevice bluetoothDevice, zq0 zq0Var) {
            if (zq0Var == null) {
                return null;
            }
            return tf3.this.c.getCommand(bluetoothDevice, zq0Var.getOpCode(), zq0Var.getOpCodeSn());
        }

        private void b(vf3 vf3Var) {
            if (vf3Var == null) {
                return;
            }
            if (vf3Var.getType() == 1) {
                this.e.add((jad) vf3Var);
                f();
            } else {
                this.f.add((qfe) vf3Var);
            }
        }

        private void a(BluetoothDevice bluetoothDevice, int i, int i2) {
            tf3.this.c.removeCommandBase(bluetoothDevice, i, i2);
        }

        private void c(final qfe<?> qfeVar) {
            if (qfeVar == null) {
                return;
            }
            this.f.remove(qfeVar);
            final vb2<C> callback = qfeVar.getCallback();
            tf3.this.d.post(new Runnable() { // from class: qf3
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b(qfeVar, callback);
                }
            });
        }

        private boolean a(vf3 vf3Var) {
            boolean zOffer;
            if (vf3Var != null) {
                try {
                    zOffer = this.d.offer(vf3Var, 3L, TimeUnit.SECONDS);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    zOffer = false;
                }
            } else {
                zOffer = false;
            }
            if (zOffer) {
                f();
            }
            return zOffer;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void b(vb2 vb2Var, qfe qfeVar) {
            if (vb2Var != null) {
                vb2Var.onErrCode(q2b.buildError(12293).setOpCode(qfeVar.getOpCode()).setCmdSn(qfeVar.getSn()));
            }
        }

        private void a() {
            ArrayList<zq0> arrayList = new ArrayList<>();
            if (!this.e.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                for (jad jadVar : this.e) {
                    BluetoothDevice device = jadVar.getDevice();
                    ArrayList<zq0> arrayListFindPacketData = u0c.findPacketData(device, jadVar.getDeviceSendMtu(), jadVar.getData());
                    if (arrayListFindPacketData != null && !arrayListFindPacketData.isEmpty()) {
                        arrayList2.add(jadVar);
                        int size = arrayListFindPacketData.size();
                        int i = 0;
                        while (i < size) {
                            zq0 zq0Var = arrayListFindPacketData.get(i);
                            i++;
                            zq0 zq0Var2 = zq0Var;
                            if (zq0Var2.getType() == 1) {
                                sb2 sb2VarConvert2Command = u0c.convert2Command(zq0Var2, a(device, zq0Var2));
                                if (sb2VarConvert2Command != null && tf3.this.b != null) {
                                    tf3.this.b.onReceivedCmd(device, sb2VarConvert2Command);
                                }
                            } else {
                                arrayList.add(zq0Var2);
                            }
                        }
                    }
                }
                if (!arrayList2.isEmpty()) {
                    this.e.removeAll(arrayList2);
                }
                a(arrayList);
                return;
            }
            a((ArrayList<zq0>) null);
        }

        private ArrayList<qfe<?>> b() {
            if (this.f.isEmpty()) {
                return new ArrayList<>();
            }
            ArrayList<qfe<?>> arrayList = new ArrayList<>();
            for (qfe<?> qfeVar : this.f) {
                if (qfeVar.isSend()) {
                    arrayList.add(qfeVar);
                }
            }
            return arrayList;
        }

        private void b(final qfe<?> qfeVar) {
            if (qfeVar == null) {
                return;
            }
            final vb2<C> callback = qfeVar.getCallback();
            a(qfeVar.getDevice(), qfeVar.getOpCode(), qfeVar.getSn());
            tf3.this.d.post(new Runnable() { // from class: pf3
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a(qfeVar, callback);
                }
            });
        }

        private qfe<?> d() {
            if (this.f.isEmpty()) {
                return null;
            }
            for (qfe<?> qfeVar : this.f) {
                if (!qfeVar.isSend()) {
                    return qfeVar;
                }
            }
            return null;
        }

        private void a(ArrayList<zq0> arrayList) {
            ArrayList<zq0> arrayList2 = arrayList;
            if (arrayList2 == null || arrayList.isEmpty()) {
                return;
            }
            ArrayList<qfe<?>> arrayListB = b();
            if (arrayListB.isEmpty()) {
                return;
            }
            n48.d(tf3.g, "checkHaveResponseList", "waitList size : " + arrayListB.size());
            ArrayList arrayList3 = new ArrayList();
            long timeInMillis = Calendar.getInstance().getTimeInMillis();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                zq0 zq0Var = arrayList2.get(i);
                i++;
                zq0 zq0Var2 = zq0Var;
                if (zq0Var2 != null) {
                    int size2 = arrayListB.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        qfe<?> qfeVar = arrayListB.get(i2);
                        i2++;
                        final qfe<?> qfeVar2 = qfeVar;
                        if (qfeVar2.getOpCode() == zq0Var2.getOpCode() && qfeVar2.getSn() == zq0Var2.getOpCodeSn()) {
                            sb2<?, ?> sb2VarConvert2Command = u0c.convert2Command(zq0Var2, a(qfeVar2.getDevice(), zq0Var2));
                            final vb2<C> callback = qfeVar2.getCallback();
                            n48.d(tf3.g, "checkHaveResponseList", "callback command -> " + sb2VarConvert2Command);
                            a(qfeVar2.getDevice(), qfeVar2.getOpCode(), qfeVar2.getSn());
                            if (sb2VarConvert2Command == null) {
                                tf3.this.d.post(new Runnable() { // from class: sf3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        tf3.a.b(callback, qfeVar2);
                                    }
                                });
                            } else {
                                qfeVar2.setCommand(sb2VarConvert2Command);
                                a((qfe) qfeVar2);
                            }
                            arrayList3.add(qfeVar2);
                            break;
                        }
                        if (qfeVar2.getTimeoutMs() < 500) {
                            qfeVar2.setTimeoutMs(500);
                        }
                        ArrayList<qfe<?>> arrayList4 = arrayListB;
                        if (timeInMillis - qfeVar2.getSendTime() > qfeVar2.getTimeoutMs()) {
                            int reSendCount = qfeVar2.getReSendCount();
                            n48.e(tf3.g, "checkHaveResponseList", "wait for response timeout !!! reSend count : " + reSendCount + ", data : " + qfeVar2);
                            if (reSendCount >= 3) {
                                n48.e(tf3.g, "checkHaveResponseList", "retry count over time, callbackTimeOutError.");
                                b(qfeVar2);
                                arrayList3.add(qfeVar2);
                            } else {
                                qfeVar2.setReSendCount(reSendCount + 1);
                                qfeVar2.setSend(false);
                            }
                        }
                        arrayListB = arrayList4;
                    }
                }
                arrayList2 = arrayList;
                arrayListB = arrayListB;
            }
            if (arrayList3.isEmpty()) {
                return;
            }
            this.f.removeAll(arrayList3);
        }

        private <C extends sb2<? extends ar0, ? extends nc2>> void a(final qfe<C> qfeVar) {
            final vb2<C> callback;
            if (qfeVar == null || (callback = qfeVar.getCallback()) == null) {
                return;
            }
            tf3.this.d.post(new Runnable() { // from class: of3
                @Override // java.lang.Runnable
                public final void run() {
                    tf3.a.a(callback, qfeVar);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a(vb2 vb2Var, qfe qfeVar) {
            vb2Var.onCommandResponse(qfeVar.getCommand());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(qfe qfeVar, vb2 vb2Var) {
            ep0 cmdSn = q2b.buildError(pw4.o).setOpCode(qfeVar.getOpCode()).setCmdSn(qfeVar.getSn());
            if (vb2Var != null) {
                vb2Var.onErrCode(cmdSn);
            }
            if (tf3.this.b != null) {
                tf3.this.b.onRCSPError(qfeVar.getDevice(), cmdSn);
            }
        }
    }

    public interface b {
        void onFinish(long j);

        void onStart(long j);
    }

    public class c extends Thread {
        public final String a;
        public final long b;
        public volatile boolean c;
        public final b d;

        public c(long j, b bVar) {
            super("TimerThread");
            this.a = "TimerThread";
            this.b = j;
            this.d = bVar;
        }

        public synchronized void a() {
            this.c = false;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (this.c) {
                try {
                    Thread.sleep(this.b);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                if (tf3.this.f == null) {
                    break;
                } else {
                    tf3.this.f.f();
                }
            }
            this.c = false;
            n48.w(tf3.g, "TimerThread", "end....id : " + getId());
            b bVar = this.d;
            if (bVar != null) {
                bVar.onFinish(getId());
            }
        }

        @Override // java.lang.Thread
        public synchronized void start() {
            this.c = true;
            super.start();
            n48.w(tf3.g, "TimerThread", " start.... id : " + getId());
            b bVar = this.d;
            if (bVar != null) {
                bVar.onStart(getId());
            }
        }
    }

    public class d extends HandlerThread implements Handler.Callback {
        public static final int c = 1;
        public static final int d = 2;
        public Handler a;

        public d(String str) {
            super(str, 10);
        }

        public Handler getWorkHandler() {
            if (this.a == null) {
                this.a = new Handler(getLooper(), this);
            }
            return this.a;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                vf3 vf3Var = (vf3) message.obj;
                if (tf3.this.f == null) {
                    return false;
                }
                tf3.this.f.tryToAddSendData(vf3Var);
                return false;
            }
            if (i != 2) {
                return false;
            }
            vf3 vf3Var2 = (vf3) message.obj;
            if (tf3.this.f == null || vf3Var2 == null) {
                return false;
            }
            tf3.this.f.tryToAddRecvData(vf3Var2);
            return false;
        }

        @Override // android.os.HandlerThread
        public void onLooperPrepared() {
            super.onLooperPrepared();
            this.a = new Handler(getLooper(), this);
        }

        public void tryToAddRecvData(vf3 vf3Var) {
            if (this.a == null) {
                this.a = new Handler(getLooper(), this);
            }
            Message messageObtainMessage = this.a.obtainMessage();
            messageObtainMessage.what = 2;
            messageObtainMessage.obj = vf3Var;
            this.a.sendMessage(messageObtainMessage);
        }

        public void tryToAddSendData(vf3 vf3Var) {
            if (this.a == null) {
                this.a = new Handler(getLooper(), this);
            }
            Message messageObtainMessage = this.a.obtainMessage();
            messageObtainMessage.what = 1;
            messageObtainMessage.obj = vf3Var;
            this.a.sendMessage(messageObtainMessage);
        }
    }

    public tf3(vc7 vc7Var, llb llbVar) {
        this.a = (vc7) oc2.checkNotNull(vc7Var, "IBtProxy can not be null.");
        this.b = llbVar;
        a();
    }

    @Override // defpackage.zc7
    public void addRecvData(jad jadVar) {
        if (this.e == null) {
            a();
        }
        this.e.tryToAddRecvData(jadVar);
    }

    @Override // defpackage.zc7
    public void addSendData(qfe<?> qfeVar) {
        if (this.e == null) {
            a();
        }
        this.e.tryToAddSendData(qfeVar);
    }

    @Override // defpackage.zc7
    public void release() {
        n48.e(g, "release", "");
        c();
    }

    private void a() {
        if (this.f == null) {
            a aVar = new a();
            this.f = aVar;
            aVar.start();
            b();
        }
    }

    private void b() {
        if (this.e == null) {
            this.e = new d("Work_Thread");
        }
        this.e.start();
    }

    private void c() {
        a aVar = this.f;
        if (aVar != null) {
            aVar.stopThread();
        }
        d();
    }

    private void d() {
        d dVar = this.e;
        if (dVar != null) {
            dVar.quitSafely();
            this.e = null;
        }
    }
}
