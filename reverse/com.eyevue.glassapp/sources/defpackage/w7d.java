package defpackage;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class w7d implements zc7 {
    public final String a;
    public final vc7 b;
    public final llb c;
    public final ub2 d;
    public final e8d e;
    public final CopyOnWriteArrayList<qfe<?>> f;
    public final HandlerThread g;
    public final Handler h;
    public final Handler i;
    public sb2 j;

    public class a implements Runnable {
        public final qfe<?> a;

        public a(qfe<?> qfeVar) {
            this.a = qfeVar;
            qfeVar.setSendTime(System.currentTimeMillis());
        }

        @Override // java.lang.Runnable
        public void run() {
            int opCode = this.a.getOpCode();
            int sn = this.a.getSn();
            int reSendMax = this.a.getReSendMax();
            int reSendCount = this.a.getReSendCount();
            n48.w(w7d.this.a, "COMMAND TIMEOUT", oc2.formatString("Waiting for reply command timeout. opCode : %s, sn : %s, reSendMax : %d,  reSendCount : %d.", oc2.formatInt(opCode), oc2.formatInt(sn), Integer.valueOf(reSendMax), Integer.valueOf(reSendCount)));
            if (reSendCount < reSendMax) {
                this.a.setReSendCount(reSendCount + 1);
                w7d.this.addSendData(this.a);
            } else {
                w7d.this.f.remove(this.a);
                w7d.this.a(this.a.getDevice(), opCode, sn);
                w7d.this.a(this.a, q2b.buildError(pw4.o).setOpCode(opCode));
            }
        }
    }

    public w7d(vc7 vc7Var, llb llbVar) {
        String simpleName = w7d.class.getSimpleName();
        this.a = simpleName;
        this.f = new CopyOnWriteArrayList<>();
        HandlerThread handlerThread = new HandlerThread("RcspDataHandler");
        this.g = handlerThread;
        this.i = new Handler(Looper.getMainLooper());
        this.b = (vc7) oc2.checkNotNull(vc7Var, "IBtProxy can not be null.");
        this.c = llbVar;
        this.d = new ub2();
        this.e = new e8d();
        handlerThread.start();
        this.h = new Handler(handlerThread.getLooper(), new Handler.Callback() { // from class: r7d
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return w7d.a(message);
            }
        });
        n48.i(simpleName, "init", "" + this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(Message message) {
        Object obj = message.obj;
        if (!(obj instanceof Runnable)) {
            return true;
        }
        ((Runnable) obj).run();
        return true;
    }

    @Override // defpackage.zc7
    public void addRecvData(final jad jadVar) {
        this.h.post(new Runnable() { // from class: t7d
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a(jadVar);
            }
        });
    }

    @Override // defpackage.zc7
    public void addSendData(final qfe<?> qfeVar) {
        this.h.post(new Runnable() { // from class: v7d
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b(qfeVar);
            }
        });
    }

    @Override // defpackage.zc7
    public void release() {
        this.j = null;
        this.h.removeCallbacksAndMessages(null);
        this.i.removeCallbacksAndMessages(null);
        this.d.release();
        this.e.release();
        this.f.clear();
        if (!this.g.isInterrupted()) {
            this.g.quitSafely();
        }
        n48.i(this.a, "release", "" + this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(qfe qfeVar) {
        if (!c(qfeVar)) {
            a((qfe<?>) qfeVar, q2b.buildError(12290));
            return;
        }
        BluetoothDevice device = qfeVar.getDevice();
        n48.d(this.a, "TX", "device : " + device + ", " + qfeVar.getCommand());
        qfeVar.setSendTime(a());
        if (qfeVar.getBasePacket().getHasResponse() != 1) {
            qfeVar.getCommand().setStatus(0);
            a(qfeVar);
            return;
        }
        this.d.putCommandBase(device, qfeVar.getCommand());
        if (!this.f.contains(qfeVar)) {
            this.f.add(qfeVar);
        }
        int iD = d((qfe<?>) qfeVar);
        this.h.removeMessages(iD);
        Handler handler = this.h;
        handler.sendMessageDelayed(handler.obtainMessage(iD, new a(qfeVar)), qfeVar.getTimeoutMs());
    }

    private boolean c(qfe<?> qfeVar) {
        byte[] sendData = qfeVar.getSendData();
        if (sendData == null || sendData.length == 0) {
            n48.i(this.a, "sendData", "Failed to pack data.");
            return false;
        }
        int deviceReceiveMtu = qfeVar.getDeviceReceiveMtu();
        if (sendData.length > deviceReceiveMtu) {
            n48.e(this.a, "sendData", oc2.formatString("Data size(%d) exceeds communication mtu(%d).", Integer.valueOf(sendData.length), Integer.valueOf(deviceReceiveMtu)));
            return false;
        }
        boolean zWriteData = false;
        for (int i = 0; i < 3 && !(zWriteData = this.b.writeData(qfeVar.getDevice(), sendData)); i++) {
            try {
                Thread.sleep(10L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        n48.i(this.a, "sendData", "" + zWriteData);
        return zWriteData;
    }

    private int d(qfe<?> qfeVar) {
        if (qfeVar == null) {
            return Integer.MAX_VALUE;
        }
        return qfeVar.getOpCode() | (qfeVar.getSn() << 16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(jad jadVar) {
        BluetoothDevice device = jadVar.getDevice();
        byte[] data = jadVar.getData();
        ArrayList<zq0> arrayListFindPacketData = this.e.findPacketData(jadVar.getDeviceSendMtu(), data);
        if (arrayListFindPacketData != null && !arrayListFindPacketData.isEmpty()) {
            int size = arrayListFindPacketData.size();
            int i = 0;
            while (i < size) {
                zq0 zq0Var = arrayListFindPacketData.get(i);
                i++;
                zq0 zq0Var2 = zq0Var;
                if (zq0Var2.getType() == 1) {
                    a(device, u0c.convert2Command(zq0Var2, null));
                } else {
                    qfe<?> qfeVarA = a(device, zq0Var2);
                    if (qfeVarA == null) {
                        n48.w(this.a, "addRecvData", "Not found cache send data. " + zq0Var2);
                    } else {
                        sb2<?, ?> sb2VarConvert2Command = u0c.convert2Command(zq0Var2, b(device, zq0Var2));
                        if (sb2VarConvert2Command == null) {
                            a(qfeVarA, q2b.buildError(12293).setOpCode(zq0Var2.getOpCode()));
                        } else {
                            a(device, sb2VarConvert2Command);
                            qfeVarA.setCommand(sb2VarConvert2Command);
                            a(qfeVarA);
                        }
                        this.f.remove(qfeVarA);
                        this.h.removeMessages(d(qfeVarA));
                        a(device, zq0Var2.getOpCode(), zq0Var2.getOpCodeSn());
                    }
                }
            }
            return;
        }
        n48.w(this.a, "addRecvData", "Not found Command. data : " + mj1.byte2HexStr(data));
    }

    private sb2<?, ?> b(BluetoothDevice bluetoothDevice, zq0 zq0Var) {
        if (zq0Var == null) {
            return null;
        }
        return this.d.getCommand(bluetoothDevice, zq0Var.getOpCode(), zq0Var.getOpCodeSn());
    }

    private long a() {
        return System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BluetoothDevice bluetoothDevice, int i, int i2) {
        this.d.removeCommandBase(bluetoothDevice, i, i2);
    }

    private qfe<?> a(BluetoothDevice bluetoothDevice, zq0 zq0Var) {
        if (!this.f.isEmpty() && zq0Var != null) {
            for (qfe<?> qfeVar : this.f) {
                sb2 command = qfeVar.getCommand();
                if (command != null && command.getId() == zq0Var.getOpCode() && command.getOpCodeSn() == zq0Var.getOpCodeSn() && c81.deviceEquals(bluetoothDevice, qfeVar.getDevice())) {
                    return qfeVar;
                }
            }
        }
        return null;
    }

    private void a(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            this.i.post(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final qfe<?> qfeVar, final ep0 ep0Var) {
        if (qfeVar == null) {
            return;
        }
        if (ep0Var == null) {
            n48.d(this.a, "callError", "error is null");
            return;
        }
        ep0Var.setOpCode(qfeVar.getOpCode()).setCmdSn(qfeVar.getSn());
        final vb2<C> callback = qfeVar.getCallback();
        n48.w(this.a, "callError", "device : " + qfeVar.getDevice() + ", " + ep0Var);
        a(new Runnable() { // from class: u7d
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a(callback, ep0Var, qfeVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(vb2 vb2Var, ep0 ep0Var, qfe qfeVar) {
        if (vb2Var != null) {
            vb2Var.onErrCode(ep0Var);
        }
        llb llbVar = this.c;
        if (llbVar != null) {
            llbVar.onRCSPError(qfeVar.getDevice(), ep0Var);
        }
    }

    private <C extends sb2<? extends ar0, ? extends nc2>> void a(final qfe<C> qfeVar) {
        final vb2<C> callback;
        if (qfeVar == null || (callback = qfeVar.getCallback()) == null) {
            return;
        }
        a(new Runnable() { // from class: s7d
            @Override // java.lang.Runnable
            public final void run() {
                w7d.a(callback, qfeVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(vb2 vb2Var, qfe qfeVar) {
        vb2Var.onCommandResponse(qfeVar.getCommand());
    }

    private void a(BluetoothDevice bluetoothDevice, sb2<?, ?> sb2Var) {
        if (sb2Var == null) {
            return;
        }
        n48.d(this.a, "RX", "device : " + bluetoothDevice + ", " + sb2Var);
        if (!sb2Var.isResponseCmd()) {
            if (sb2Var.equals(this.j)) {
                n48.w(this.a, "RX", "Same as the previous command, skip this commands. opCode : " + oc2.formatInt(sb2Var.getId()) + ", sn : " + oc2.formatInt(sb2Var.getOpCodeSn()));
                return;
            }
            this.j = sb2Var;
        }
        llb llbVar = this.c;
        if (llbVar != null) {
            llbVar.onReceivedCmd(bluetoothDevice, sb2Var);
        }
    }
}
