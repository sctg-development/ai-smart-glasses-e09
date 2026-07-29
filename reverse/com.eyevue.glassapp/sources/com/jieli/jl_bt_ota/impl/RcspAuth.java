package com.jieli.jl_bt_ota.impl;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.Keep;
import defpackage.h71;
import defpackage.kya;
import defpackage.mj1;
import defpackage.n48;
import defpackage.oc2;
import defpackage.q68;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.tensorflow.lite.schema.BuiltinOptions;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class RcspAuth {
    public static int AUTH_RETRY_COUNT = 2;
    private static final long DEFAULT_AUTH_TIMEOUT = 3000;
    private static long DELAY_AUTH_WAITING_TIME = 3000;
    public static final int ERR_AUTH_DATA_CHECK = 40980;
    public static final int ERR_AUTH_DATA_SEND = 40979;
    public static final int ERR_AUTH_DEVICE_TIMEOUT = 40977;
    public static final int ERR_AUTH_USER_STOP = 40978;
    public static final int ERR_NONE = 0;
    private static final long MIN_AUTH_INTERVAL = 500;
    private static final int MSG_AUTH_DEVICE_TIMEOUT = 18;
    private static final int MSG_SEND_AUTH_DATA_TIMEOUT = 17;
    private static final long OP_DELAY = 50;
    private static final String TAG = "RcspAuth";
    private static volatile boolean mIsLibLoaded = false;
    public static final q68 sLocalLibLoader = new q68() { // from class: o7d
        @Override // defpackage.q68
        public final void loadLibrary(String str) {
            System.loadLibrary(str);
        }
    };
    private boolean isLibInit;
    private final Map<String, b> mAuthTaskMap = Collections.synchronizedMap(new HashMap());
    private final Handler mHandler = new Handler(Looper.getMainLooper(), new a());
    private final d mListener;
    private final c mRcspAuthOp;

    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(@kya Message message) {
            int i = message.what;
            if (i == 17) {
                BluetoothDevice bluetoothDevice = (BluetoothDevice) message.obj;
                b bVar = (b) RcspAuth.this.mAuthTaskMap.get(bluetoothDevice.getAddress());
                if (bVar == null) {
                    return false;
                }
                if (bVar.getRetryNum() < RcspAuth.AUTH_RETRY_COUNT) {
                    bVar.setRetryNum(bVar.getRetryNum() + 1);
                    RcspAuth.this.sendAuthDataToDevice(bVar.getDevice(), bVar.getRandomData());
                    RcspAuth.this.mHandler.removeMessages(18);
                    RcspAuth.this.mHandler.sendMessageDelayed(RcspAuth.this.mHandler.obtainMessage(17, bluetoothDevice), RcspAuth.DELAY_AUTH_WAITING_TIME);
                } else {
                    RcspAuth.this.onAuthFailed(bluetoothDevice, RcspAuth.ERR_AUTH_DEVICE_TIMEOUT);
                }
            } else if (i == 18) {
                BluetoothDevice bluetoothDevice2 = (BluetoothDevice) message.obj;
                b bVar2 = (b) RcspAuth.this.mAuthTaskMap.get(bluetoothDevice2.getAddress());
                if (bVar2 != null && !bVar2.isAuthDevice()) {
                    RcspAuth.this.onAuthFailed(bluetoothDevice2, RcspAuth.ERR_AUTH_DEVICE_TIMEOUT);
                }
            }
            return true;
        }
    }

    public static class b {
        public BluetoothDevice a;
        public boolean b;
        public boolean c;
        public byte[] d;
        public int e;

        private b() {
        }

        public BluetoothDevice getDevice() {
            return this.a;
        }

        public byte[] getRandomData() {
            return this.d;
        }

        public int getRetryNum() {
            return this.e;
        }

        public boolean isAuthDevice() {
            return this.c;
        }

        public boolean isAuthProgressResult() {
            return this.b;
        }

        public void setAuthDevice(boolean z) {
            this.c = z;
        }

        public void setAuthProgressResult(boolean z) {
            this.b = z;
        }

        public b setDevice(BluetoothDevice bluetoothDevice) {
            this.a = bluetoothDevice;
            return this;
        }

        public b setRandomData(byte[] bArr) {
            this.d = bArr;
            return this;
        }

        public void setRetryNum(int i) {
            this.e = i;
        }

        public String toString() {
            return "AuthTask{device=" + this.a + ", isAuthProgressResult=" + this.b + ", isAuthDevice=" + this.c + ", randomData=" + mj1.byte2HexStr(this.d) + ", retryNum=" + this.e + '}';
        }

        public /* synthetic */ b(a aVar) {
            this();
        }
    }

    public interface c {
        boolean sendAuthDataToDevice(BluetoothDevice bluetoothDevice, byte[] bArr);
    }

    public interface d {
        void onAuthFailed(BluetoothDevice bluetoothDevice, int i, String str);

        void onAuthSuccess(BluetoothDevice bluetoothDevice);

        void onInitResult(boolean z);
    }

    public RcspAuth(Context context, c cVar, d dVar) {
        if (cVar == null) {
            throw new IllegalArgumentException("IRcspAuthOp can not be null.");
        }
        this.mRcspAuthOp = cVar;
        this.mListener = dVar;
        loadLibrariesOnce(null);
        boolean zNativeInit = nativeInit();
        this.isLibInit = zNativeInit;
        onInitResult(zNativeInit);
    }

    private String getErrorMsg(int i) {
        switch (i) {
            case ERR_AUTH_DEVICE_TIMEOUT /* 40977 */:
                return "Auth device timeout.";
            case ERR_AUTH_USER_STOP /* 40978 */:
                return "User stop auth device.";
            case ERR_AUTH_DATA_SEND /* 40979 */:
                return "Failed to send data.";
            case ERR_AUTH_DATA_CHECK /* 40980 */:
                return "Check auth data error.";
            default:
                return "";
        }
    }

    private byte[] getResetAuthFlagCmdData() {
        return mj1.hexStr2Bytes("FEDCBAC00600020001EF");
    }

    private boolean isValidAuthData(byte[] bArr) {
        byte b2;
        return (bArr == null || bArr.length == 0 || ((bArr.length != 5 || bArr[0] != 2) && (bArr.length != 17 || ((b2 = bArr[0]) != 0 && b2 != 1)))) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onInitResult$0(boolean z) {
        this.mListener.onInitResult(z);
    }

    public static void loadLibrariesOnce(q68 q68Var) {
        synchronized (RcspAuth.class) {
            try {
                if (!mIsLibLoaded) {
                    if (q68Var == null) {
                        q68Var = sLocalLibLoader;
                    }
                    q68Var.loadLibrary(h71.a);
                    mIsLibLoaded = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAuthFailed(BluetoothDevice bluetoothDevice, int i) {
        onAuthFailed(bluetoothDevice, i, getErrorMsg(i));
    }

    private void onAuthSuccess(BluetoothDevice bluetoothDevice) {
        n48.w(TAG, "onAuthSuccess", oc2.formatString("Device = %s,  auth ok.", bluetoothDevice));
        if (bluetoothDevice != null) {
            this.mAuthTaskMap.remove(bluetoothDevice.getAddress());
        }
        d dVar = this.mListener;
        if (dVar != null) {
            dVar.onAuthSuccess(bluetoothDevice);
        }
    }

    private void onInitResult(final boolean z) {
        if (this.mListener != null) {
            this.mHandler.postDelayed(new Runnable() { // from class: p7d
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onInitResult$0(z);
                }
            }, 50L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean sendAuthDataToDevice(BluetoothDevice bluetoothDevice, byte[] bArr) {
        if (bluetoothDevice == null || bArr == null) {
            return false;
        }
        boolean zSendAuthDataToDevice = this.mRcspAuthOp.sendAuthDataToDevice(bluetoothDevice, bArr);
        n48.i(TAG, "sendAuthDataToDevice", oc2.formatString("device : %s, send ---> %s, authData : %s", bluetoothDevice, Boolean.valueOf(zSendAuthDataToDevice), mj1.byte2HexStr(bArr)));
        return zSendAuthDataToDevice;
    }

    public static boolean setAuthTimeout(long j) {
        if (j < 500) {
            n48.d(TAG, "setAuthTimeout", oc2.formatString("The set time[%d] cannot be less than the minimum time[%d].", Long.valueOf(j), 500L));
            return false;
        }
        DELAY_AUTH_WAITING_TIME = j;
        return true;
    }

    @Deprecated
    public void addListener(d dVar) {
    }

    public void destroy() {
        this.mHandler.removeCallbacksAndMessages(null);
        this.mAuthTaskMap.clear();
        this.isLibInit = false;
        mIsLibLoaded = false;
    }

    public byte[] getAuthData(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return getEncryptedAuthData(bArr);
    }

    public byte[] getAuthOkData() {
        return new byte[]{2, BuiltinOptions.ReadVariableOptions, BuiltinOptions.ScatterNdOptions, BuiltinOptions.BucketizeOptions, BuiltinOptions.BucketizeOptions};
    }

    public native byte[] getEncryptedAuthData(byte[] bArr);

    public native byte[] getRandomAuthData();

    public byte[] getRandomData() {
        return getRandomAuthData();
    }

    public void handleAuthData(BluetoothDevice bluetoothDevice, byte[] bArr) {
        b bVar;
        if (bluetoothDevice == null || !this.isLibInit || !isValidAuthData(bArr) || (bVar = this.mAuthTaskMap.get(bluetoothDevice.getAddress())) == null || bVar.isAuthDevice()) {
            return;
        }
        String str = TAG;
        n48.d(str, "handleAuthData", oc2.formatString("Device : %s, data : %s", bluetoothDevice, mj1.byte2HexStr(bArr)));
        boolean zIsAuthProgressResult = bVar.isAuthProgressResult();
        int i = ERR_AUTH_DATA_SEND;
        if (zIsAuthProgressResult) {
            if (bArr.length == 17 && bArr[0] == 0) {
                byte[] authData = getAuthData(bArr);
                if (sendAuthDataToDevice(bluetoothDevice, authData)) {
                    i = 0;
                }
                n48.i(str, "handleAuthData", "send ret : " + i + ", devAuthData : " + mj1.byte2HexStr(authData));
            } else {
                byte[] authOkData = getAuthOkData();
                if (bArr.length < authOkData.length) {
                    return;
                }
                int length = authOkData.length;
                byte[] bArr2 = new byte[length];
                System.arraycopy(bArr, 0, bArr2, 0, length);
                if (!Arrays.equals(bArr2, authOkData)) {
                    return;
                }
                bVar.setAuthDevice(true);
                onAuthSuccess(bluetoothDevice);
                i = 0;
            }
        } else {
            if (bArr.length != 17 || bArr[0] != 1) {
                return;
            }
            byte[] authData2 = getAuthData(bVar.getRandomData());
            if (authData2 == null || !Arrays.equals(authData2, bArr)) {
                n48.w(str, "handleAuthData", "Data not match. authData : " + mj1.byte2HexStr(authData2));
                i = ERR_AUTH_DATA_CHECK;
            } else if (sendAuthDataToDevice(bluetoothDevice, getAuthOkData())) {
                i = 0;
            }
        }
        bVar.setAuthProgressResult(i == 0);
        if (i != 0) {
            bVar.setAuthDevice(false);
            onAuthFailed(bluetoothDevice, i);
            return;
        }
        this.mHandler.removeMessages(17);
        this.mHandler.removeMessages(18);
        if (bVar.isAuthDevice()) {
            return;
        }
        Handler handler = this.mHandler;
        handler.sendMessageDelayed(handler.obtainMessage(18, bluetoothDevice), DELAY_AUTH_WAITING_TIME);
    }

    public native boolean nativeInit();

    @Deprecated
    public void removeListener(d dVar) {
    }

    public int setDeviceConnectionLinkKey(byte[] bArr) {
        return setLinkKey(bArr);
    }

    public native int setLinkKey(byte[] bArr);

    public boolean startAuth(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null || !this.isLibInit) {
            return false;
        }
        if (this.mAuthTaskMap.containsKey(bluetoothDevice.getAddress())) {
            b bVar = this.mAuthTaskMap.get(bluetoothDevice.getAddress());
            if (bVar != null && (bVar.isAuthDevice() || this.mHandler.hasMessages(18))) {
                n48.i(TAG, "startAuth", "The device has been certified or certification of device is in progress.");
                return true;
            }
            this.mAuthTaskMap.remove(bluetoothDevice.getAddress());
        }
        n48.d(TAG, "startAuth", "device : " + bluetoothDevice);
        b randomData = new b(null).setDevice(bluetoothDevice).setRandomData(getRandomData());
        this.mAuthTaskMap.put(bluetoothDevice.getAddress(), randomData);
        boolean zSendAuthDataToDevice = sendAuthDataToDevice(bluetoothDevice, getResetAuthFlagCmdData());
        if (zSendAuthDataToDevice) {
            this.mHandler.removeMessages(17);
            Handler handler = this.mHandler;
            handler.sendMessageDelayed(handler.obtainMessage(17, bluetoothDevice), DELAY_AUTH_WAITING_TIME);
            SystemClock.sleep(50L);
            zSendAuthDataToDevice = sendAuthDataToDevice(bluetoothDevice, randomData.getRandomData());
        }
        if (!zSendAuthDataToDevice) {
            onAuthFailed(bluetoothDevice, ERR_AUTH_DATA_SEND);
        }
        return zSendAuthDataToDevice;
    }

    public void stopAuth(BluetoothDevice bluetoothDevice) {
        stopAuth(bluetoothDevice, true);
    }

    private void onAuthFailed(BluetoothDevice bluetoothDevice, int i, String str) {
        n48.e(TAG, "onAuthFailed", oc2.formatString("Device = %s,  code = %d, message = %s.", bluetoothDevice, Integer.valueOf(i), str));
        this.mHandler.removeMessages(17);
        this.mHandler.removeMessages(18);
        if (bluetoothDevice != null) {
            this.mAuthTaskMap.remove(bluetoothDevice.getAddress());
        }
        d dVar = this.mListener;
        if (dVar != null) {
            dVar.onAuthFailed(bluetoothDevice, i, str);
        }
    }

    public void stopAuth(BluetoothDevice bluetoothDevice, boolean z) {
        if (bluetoothDevice == null || !this.isLibInit) {
            return;
        }
        b bVarRemove = this.mAuthTaskMap.remove(bluetoothDevice.getAddress());
        if (z) {
            if (bVarRemove != null) {
                onAuthFailed(bluetoothDevice, ERR_AUTH_USER_STOP);
            }
            this.mHandler.removeMessages(17);
            this.mHandler.removeMessages(18);
        }
    }
}
