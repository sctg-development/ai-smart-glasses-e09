package com.eyevue.glassapp.bluetooth.ota.spp;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.eyevue.glassapp.bluetooth.ota.spp.SendSppDataThread;
import com.eyevue.glassapp.bluetooth.ota.spp.interfaces.OnWriteSppDataCallback;
import com.eyevue.glassapp.utils.AppUtil;
import defpackage.mj1;
import defpackage.n48;
import java.io.IOException;
import java.util.UUID;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes4.dex */
public class SendSppDataThread extends Thread {
    private static final String TAG = "SendSppDataThread";
    private final Context mContext;
    private final OnSendDataListener mListener;
    private final ISppOp mSppOp;
    private final LinkedBlockingQueue<SppSendTask> mQueue = new LinkedBlockingQueue<>();
    private volatile boolean isDataSend = false;
    private volatile boolean isQueueEmpty = false;
    private final Handler mHandler = new Handler(Looper.getMainLooper());

    public interface ISppOp {
        boolean writeDataToSppDevice(BluetoothDevice device, UUID sppUUID, byte[] data) throws IOException;
    }

    public interface OnSendDataListener {
        void onThreadStart(long threadID);

        void onThreadStop(long threadID);
    }

    public static class SppSendTask {
        public OnWriteSppDataCallback callback;
        public byte[] data;
        public BluetoothDevice device;
        public UUID sppUUID;

        public SppSendTask(BluetoothDevice device, UUID sppUUID, byte[] data, OnWriteSppDataCallback callback) {
            this.device = device;
            this.sppUUID = sppUUID;
            this.data = data;
            this.callback = callback;
        }

        public String toString() {
            return "SppSendTask{device=" + this.device + ", sppUUID=" + this.sppUUID + ", data=" + mj1.byte2HexStr(this.data) + ", callback=" + this.callback + '}';
        }
    }

    public SendSppDataThread(Context context, ISppOp op, OnSendDataListener listener) {
        this.mContext = context;
        this.mSppOp = op;
        this.mListener = listener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$run$0(long j) {
        this.mListener.onThreadStart(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$run$1(long j) {
        this.mListener.onThreadStop(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$run$2(SppSendTask sppSendTask, boolean z) {
        OnWriteSppDataCallback onWriteSppDataCallback = sppSendTask.callback;
        if (onWriteSppDataCallback != null) {
            onWriteSppDataCallback.onSppResult(sppSendTask.device, sppSendTask.sppUUID, z, sppSendTask.data);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$run$3(long j) {
        this.mListener.onThreadStop(j);
    }

    private void wakeupThread() {
        synchronized (this.mQueue) {
            try {
                if (this.isQueueEmpty) {
                    this.mQueue.notifyAll();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void addSendTask(SppSendTask task) {
        if (this.isDataSend) {
            try {
                this.mQueue.put(task);
                if (this.isQueueEmpty) {
                    this.isQueueEmpty = false;
                    synchronized (this.mQueue) {
                        this.mQueue.notifyAll();
                    }
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0078  */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        final long id = getId();
        if (this.mListener != null) {
            this.mHandler.post(new Runnable() { // from class: sfe
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$run$0(id);
                }
            });
        }
        if (this.mSppOp == null || !AppUtil.checkHasConnectPermission(this.mContext)) {
            if (this.mListener != null) {
                this.mHandler.post(new Runnable() { // from class: tfe
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$run$1(id);
                    }
                });
                return;
            }
            return;
        }
        synchronized (this.mQueue) {
            while (this.isDataSend) {
                this.isQueueEmpty = this.mQueue.isEmpty();
                if (this.isQueueEmpty) {
                    n48.d(TAG, "queue is empty, so waiting for data");
                    try {
                        this.mQueue.wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                } else {
                    final SppSendTask sppSendTaskPoll = this.mQueue.poll();
                    if (sppSendTaskPoll != null) {
                        try {
                            final boolean zWriteDataToSppDevice = this.mSppOp.writeDataToSppDevice(sppSendTaskPoll.device, sppSendTaskPoll.sppUUID, sppSendTaskPoll.data);
                            this.mHandler.post(new Runnable() { // from class: ufe
                                @Override // java.lang.Runnable
                                public final void run() {
                                    SendSppDataThread.lambda$run$2(sppSendTaskPoll, zWriteDataToSppDevice);
                                }
                            });
                        } catch (IOException e2) {
                            e2.printStackTrace();
                            this.isDataSend = false;
                            this.mQueue.clear();
                            if (this.mListener != null) {
                                this.mHandler.post(new Runnable() { // from class: vfe
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.a.lambda$run$3(id);
                                    }
                                });
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        this.mQueue.clear();
        if (this.mListener != null) {
            this.mHandler.post(new Runnable() { // from class: vfe
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$run$3(id);
                }
            });
        }
    }

    @Override // java.lang.Thread
    public synchronized void start() {
        this.isDataSend = true;
        super.start();
    }

    public synchronized void stopThread() {
        this.isDataSend = false;
        wakeupThread();
    }
}
