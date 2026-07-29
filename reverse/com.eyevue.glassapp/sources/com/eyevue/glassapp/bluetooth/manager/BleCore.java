package com.eyevue.glassapp.bluetooth.manager;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.f;
import com.blankj.utilcode.util.k;
import com.eyevue.common.R;
import com.eyevue.glassapp.bluetooth.BlueConstant;
import com.eyevue.glassapp.bluetooth.BluetoothUtil;
import com.eyevue.glassapp.bluetooth.CommonUtil;
import com.eyevue.glassapp.bluetooth.HexConvert;
import com.eyevue.glassapp.bluetooth.manager.BleCore;
import com.eyevue.glassapp.bluetooth.protocol.Datagram;
import com.eyevue.glassapp.bluetooth.protocol.FileDatagram;
import defpackage.e0b;
import defpackage.kya;
import defpackage.nrf;
import defpackage.r71;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class BleCore extends BluetoothCore {
    private static final long CONNECT_TIMEOUT = 30000;
    private static final int MAX_WRITE_RETRY_COUNT = 3;
    private static final long WRITE_INTERVAL_MS = 50;
    private static final long WRITE_RETRY_DELAY_MS = 100;
    private BluetoothGatt bluetoothGatt;
    public BluetoothDevice curBluetoothDevice;
    private PendingWrite currentWrite;
    private boolean isCmdNotify;
    private boolean isPhotoNotify;
    private boolean isWriting;
    private long lastWriteFinishTime;
    private BluetoothLeScanner leScanner;
    private BluetoothGattCharacteristic mCmdWriteChar;
    private Context mContext;
    private int mMtu;
    private BluetoothCore.ScanDeviceCallback scanDeviceCallback;
    private static final String TAG = BleCore.class.toString();
    private static final UUID UUID_GENERIC_ACCESS_SERVICE = UUID.fromString("00001800-0000-1000-8000-00805f9b34fb");
    private static final UUID UUID_DEVICE_NAME_CHARACTERISTIC = UUID.fromString("00002a00-0000-1000-8000-00805f9b34fb");
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Queue<PendingWrite> sendQueue = new ArrayDeque();
    private final Runnable retryCurrentWriteRunnable = new Runnable() { // from class: w21
        @Override // java.lang.Runnable
        public final void run() {
            this.a.retryCurrentWrite();
        }
    };
    private final Runnable writeNextRunnable = new Runnable() { // from class: x21
        @Override // java.lang.Runnable
        public final void run() {
            this.a.startNextWrite();
        }
    };
    public boolean isConnected = false;
    private boolean isConnecting = false;
    private String deviceName = "";
    private boolean hasSendMtuOperation = false;
    private final BluetoothGattCallback gattCallback = new AnonymousClass1();
    private final Runnable timeoutRunnable = new Runnable() { // from class: y21
        @Override // java.lang.Runnable
        public final void run() {
            this.a.lambda$new$0();
        }
    };
    private final ScanCallback scanCallback = new ScanCallback() { // from class: com.eyevue.glassapp.bluetooth.manager.BleCore.2
        @Override // android.bluetooth.le.ScanCallback
        public void onScanFailed(int errorCode) {
            super.onScanFailed(errorCode);
            f.d(BleCore.TAG, "onScanFailed: " + errorCode);
            BleCore.this.scanDeviceCallback.onScanTimeout();
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanResult(int callbackType, ScanResult result) {
            super.onScanResult(callbackType, result);
            BleCore.this.scanDeviceCallback.onDeviceFound(result.getDevice(), result.getScanRecord());
        }
    };
    private final Runnable connectTimeOutRun = new Runnable() { // from class: com.eyevue.glassapp.bluetooth.manager.BleCore.3
        @Override // java.lang.Runnable
        public void run() {
            if (BleCore.this.isConnected()) {
                f.e(BleCore.TAG, "连接超时，已连接");
            } else {
                f.e(BleCore.TAG, "连接超时，断开");
                BleCore.this.disconnect();
            }
        }
    };
    private BluetoothAdapter bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();

    public static class PendingWrite {
        private final byte[] data;
        private int retryCount;

        public /* synthetic */ PendingWrite(byte[] bArr, AnonymousClass1 anonymousClass1) {
            this(bArr);
        }

        public static /* synthetic */ int access$1608(PendingWrite pendingWrite) {
            int i = pendingWrite.retryCount;
            pendingWrite.retryCount = i + 1;
            return i;
        }

        private PendingWrite(byte[] data) {
            this.data = data;
        }
    }

    public BleCore(Context context) {
        this.mContext = context;
        f.e(TAG, "设备是否支持2m::::" + this.bluetoothAdapter.isLe2MPhySupported());
    }

    private String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02X ", Byte.valueOf(b)));
        }
        return sb.toString().trim();
    }

    private void clearSendQueue() {
        this.handler.removeCallbacks(this.retryCurrentWriteRunnable);
        this.handler.removeCallbacks(this.writeNextRunnable);
        this.sendQueue.clear();
        this.currentWrite = null;
        this.isWriting = false;
        this.lastWriteFinishTime = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @nrf({"MissingPermission"})
    public void closeGatt() {
        try {
            f.e(TAG, "调用closeGatt，移除connectTimeOutRun");
            BluetoothGatt bluetoothGatt = this.bluetoothGatt;
            if (bluetoothGatt != null) {
                bluetoothGatt.close();
                this.bluetoothGatt = null;
            }
            this.handler.removeCallbacks(this.connectTimeOutRun);
            clearSendQueue();
            this.curBluetoothDevice = null;
            this.mCmdWriteChar = null;
            this.isConnected = false;
            this.isConnecting = false;
            this.isCmdNotify = false;
            this.isPhotoNotify = false;
            this.hasSendMtuOperation = false;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean deviceEquals(BluetoothDevice device1, BluetoothDevice device2) {
        return (device1 == null || device2 == null || !device1.getAddress().equals(device2.getAddress())) ? false : true;
    }

    private void finishCurrentWrite() {
        this.handler.removeCallbacks(this.retryCurrentWriteRunnable);
        this.currentWrite = null;
        this.lastWriteFinishTime = System.currentTimeMillis();
        this.isWriting = false;
        writeNextIfIdle();
    }

    public static List<BluetoothDevice> getConnectedBleDeviceList(Context context) {
        BluetoothManager bluetoothManager;
        if (context == null || !CommonUtil.checkHasConnectPermission(CommonUtil.getMainContext()) || (bluetoothManager = (BluetoothManager) context.getSystemService("bluetooth")) == null) {
            return null;
        }
        return bluetoothManager.getConnectedDevices(7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleCurrentWriteResult(int status) {
        if (this.currentWrite == null) {
            this.isWriting = false;
            writeNextIfIdle();
        } else {
            if (status == 0) {
                finishCurrentWrite();
                return;
            }
            retryOrDropCurrentWrite("onCharacteristicWrite status=" + status);
        }
    }

    public static boolean isBleConnected(Context context, BluetoothDevice device) {
        List<BluetoothDevice> connectedBleDeviceList;
        if (context == null || device == null || (connectedBleDeviceList = getConnectedBleDeviceList(context)) == null) {
            return false;
        }
        Iterator<BluetoothDevice> it = connectedBleDeviceList.iterator();
        while (it.hasNext()) {
            if (deviceEquals(device, it.next())) {
                return true;
            }
        }
        return false;
    }

    private boolean isWriteReady() {
        return (!this.isConnected || this.bluetoothGatt == null || this.mCmdWriteChar == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        stopScan();
        BluetoothCore.ScanDeviceCallback scanDeviceCallback = this.scanDeviceCallback;
        if (scanDeviceCallback != null) {
            scanDeviceCallback.onScanTimeout();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendData$1(byte[] bArr) {
        if (isWriteReady()) {
            this.sendQueue.offer(new PendingWrite(bArr, null));
            writeNextIfIdle();
            return;
        }
        clearSendQueue();
        f.e(TAG, "sendData: 写特征未就绪，丢弃数据 " + bytesToHex(bArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setupCharacteristics$2(BluetoothGattService bluetoothGattService, BluetoothGatt bluetoothGatt) {
        BluetoothGattCharacteristic characteristic = bluetoothGattService.getCharacteristic(BlueConstant.UUID_PHOTO_NOTIFY);
        bluetoothGatt.setCharacteristicNotification(characteristic, true);
        BluetoothGattDescriptor descriptor = characteristic.getDescriptor(BlueConstant.UUID_2902);
        descriptor.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
        bluetoothGatt.writeDescriptor(descriptor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @nrf({"MissingPermission"})
    public void readDeviceNameCharacteristic(BluetoothGatt gatt) {
        if (gatt == null) {
            f.e(TAG, "readDeviceNameCharacteristic: gatt为空，无法读取设备名");
            return;
        }
        BluetoothGattService service = gatt.getService(UUID_GENERIC_ACCESS_SERVICE);
        if (service == null) {
            f.e(TAG, "readDeviceNameCharacteristic: 未找到GAP服务，无法读取标准设备名");
            return;
        }
        BluetoothGattCharacteristic characteristic = service.getCharacteristic(UUID_DEVICE_NAME_CHARACTERISTIC);
        if (characteristic == null) {
            f.e(TAG, "readDeviceNameCharacteristic: 未找到Device Name特征值");
            return;
        }
        boolean characteristic2 = gatt.readCharacteristic(characteristic);
        f.e(TAG, "readDeviceNameCharacteristic: 发起读取标准设备名，result=" + characteristic2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void retryCurrentWrite() {
        writeCurrentData();
    }

    private void retryOrDropCurrentWrite(String reason) {
        PendingWrite pendingWrite = this.currentWrite;
        if (pendingWrite == null) {
            finishCurrentWrite();
            return;
        }
        if (pendingWrite.retryCount >= 3) {
            f.e(TAG, "sendData失败，超过最大重试次数，丢弃: " + reason, "data=" + bytesToHex(this.currentWrite.data));
            finishCurrentWrite();
            return;
        }
        PendingWrite.access$1608(this.currentWrite);
        f.e(TAG, "sendData失败，100ms后重试: " + reason, "retry=" + this.currentWrite.retryCount, "data=" + bytesToHex(this.currentWrite.data));
        this.handler.removeCallbacks(this.retryCurrentWriteRunnable);
        this.handler.postDelayed(this.retryCurrentWriteRunnable, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @nrf({"MissingPermission"})
    public void setupCharacteristics(final BluetoothGatt gatt) {
        final BluetoothGattService service = gatt.getService(BlueConstant.UUID_SERVICE);
        if (service != null) {
            this.mCmdWriteChar = service.getCharacteristic(BlueConstant.UUID_CMD_WRITE);
            BluetoothGattCharacteristic characteristic = service.getCharacteristic(BlueConstant.UUID_CMD_NOTIFY);
            gatt.setCharacteristicNotification(characteristic, true);
            BluetoothGattDescriptor descriptor = characteristic.getDescriptor(BlueConstant.UUID_2902);
            descriptor.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
            gatt.writeDescriptor(descriptor);
            k.runOnUiThreadDelayed(new Runnable() { // from class: z21
                @Override // java.lang.Runnable
                public final void run() {
                    BleCore.lambda$setupCharacteristics$2(service, gatt);
                }
            }, 500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @nrf({"MissingPermission"})
    public void startNextWrite() {
        PendingWrite pendingWritePoll = this.sendQueue.poll();
        this.currentWrite = pendingWritePoll;
        if (pendingWritePoll == null) {
            this.isWriting = false;
        } else {
            writeCurrentData();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDeviceNameFromCharacteristic(BluetoothGatt gatt, BluetoothGattCharacteristic characteristic, int status, byte[] value) {
        if (characteristic == null || !UUID_DEVICE_NAME_CHARACTERISTIC.equals(characteristic.getUuid())) {
            return;
        }
        if (status != 0 || value == null || value.length == 0) {
            f.e(TAG, "updateDeviceNameFromCharacteristic: 读取标准设备名失败，status=" + status);
            return;
        }
        String strTrim = new String(value, StandardCharsets.UTF_8).trim();
        if (TextUtils.isEmpty(strTrim)) {
            f.e(TAG, "updateDeviceNameFromCharacteristic: 标准设备名为空，继续使用系统缓存设备名=" + this.deviceName);
            return;
        }
        this.deviceName = strTrim;
        f.e(TAG, "updateDeviceNameFromCharacteristic: 使用标准设备名=" + this.deviceName);
    }

    @nrf({"MissingPermission"})
    private void writeCurrentData() {
        if (this.currentWrite == null) {
            finishCurrentWrite();
            return;
        }
        if (!isWriteReady()) {
            f.e(TAG, "sendData: 写特征未就绪，丢弃当前数据 " + bytesToHex(this.currentWrite.data));
            clearSendQueue();
            return;
        }
        this.mCmdWriteChar.setValue(this.currentWrite.data);
        boolean zWriteCharacteristic = this.bluetoothGatt.writeCharacteristic(this.mCmdWriteChar);
        f.e(TAG, "sendData: " + bytesToHex(this.currentWrite.data), "发送状态：" + zWriteCharacteristic, "重试次数：" + this.currentWrite.retryCount);
        if (zWriteCharacteristic) {
            return;
        }
        retryOrDropCurrentWrite("writeCharacteristic返回false");
    }

    @nrf({"MissingPermission"})
    private void writeNextIfIdle() {
        if (this.isWriting || this.sendQueue.isEmpty()) {
            return;
        }
        long jMax = Math.max(0L, 50 - (System.currentTimeMillis() - this.lastWriteFinishTime));
        this.isWriting = true;
        this.handler.removeCallbacks(this.writeNextRunnable);
        this.handler.postDelayed(this.writeNextRunnable, jMax);
    }

    @nrf({"MissingPermission"})
    public boolean checkBluetoothReady() {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter == null) {
            return false;
        }
        if (defaultAdapter.isEnabled()) {
            return true;
        }
        ToastUtils.showShort(this.mContext.getString(R.string.eyevue_bluetooth_is_close));
        return false;
    }

    @Override // com.eyevue.glassapp.bluetooth.manager.BluetoothCore
    @nrf({"MissingPermission"})
    public void connect(String deviceAddress) {
        BluetoothDevice bluetoothDevice;
        if (!TextUtils.isEmpty(deviceAddress) && (bluetoothDevice = this.curBluetoothDevice) != null && bluetoothDevice.getAddress().equals(deviceAddress) && (this.isConnected || this.isConnecting)) {
            f.e(TAG, "正在连接或已连接，不可重复连接");
            return;
        }
        clearSendQueue();
        this.mCmdWriteChar = null;
        this.isConnected = false;
        this.isConnecting = true;
        f.e(TAG, "开始连接:" + deviceAddress);
        BluetoothDevice remoteDevice = this.bluetoothAdapter.getRemoteDevice(deviceAddress);
        this.curBluetoothDevice = remoteDevice;
        this.bluetoothGatt = remoteDevice.connectGatt(this.mContext, false, this.gattCallback, 2);
        this.handler.removeCallbacks(this.connectTimeOutRun);
        this.handler.postDelayed(this.connectTimeOutRun, 30000L);
    }

    @Override // com.eyevue.glassapp.bluetooth.manager.BluetoothCore
    @nrf({"MissingPermission"})
    public boolean createBond(BluetoothDevice device) {
        return device.createBond();
    }

    @Override // com.eyevue.glassapp.bluetooth.manager.BluetoothCore
    @nrf({"MissingPermission"})
    public void disconnect() {
        try {
            f.e(TAG, "调用disconnect，移除connectTimeOutRun ");
            BluetoothGatt bluetoothGatt = this.bluetoothGatt;
            if (bluetoothGatt != null) {
                bluetoothGatt.disconnect();
                this.bluetoothGatt.close();
                this.bluetoothGatt = null;
                this.isConnected = false;
                this.isConnecting = false;
            }
            this.handler.removeCallbacks(this.connectTimeOutRun);
            clearSendQueue();
            this.curBluetoothDevice = null;
            this.mCmdWriteChar = null;
            this.isCmdNotify = false;
            this.isPhotoNotify = false;
            this.hasSendMtuOperation = false;
            r71 r71Var = new r71();
            r71Var.a = r71.f;
            e0b.defaultCenter().publish(r71Var);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public BluetoothGatt getBluetoothGatt() {
        return this.bluetoothGatt;
    }

    public BluetoothDevice getCurBluetoothDevice() {
        return this.curBluetoothDevice;
    }

    @Override // com.eyevue.glassapp.bluetooth.manager.BluetoothCore
    public List<BluetoothDevice> getSystemConnectedDeviceList() {
        return getConnectedBleDeviceList(this.mContext);
    }

    public int getmMtu() {
        return this.mMtu;
    }

    @Override // com.eyevue.glassapp.bluetooth.manager.BluetoothCore
    public boolean isConnected() {
        return this.isConnected;
    }

    public boolean isConnecting() {
        return this.isConnecting;
    }

    @Override // com.eyevue.glassapp.bluetooth.manager.BluetoothCore
    public boolean removeBond(BluetoothDevice device) {
        return false;
    }

    @Override // com.eyevue.glassapp.bluetooth.manager.BluetoothCore
    @nrf({"MissingPermission"})
    public void sendData(byte[] data) {
        if (data == null || data.length == 0) {
            return;
        }
        final byte[] bArr = (byte[]) data.clone();
        this.handler.post(new Runnable() { // from class: v21
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$sendData$1(bArr);
            }
        });
    }

    @Override // com.eyevue.glassapp.bluetooth.manager.BluetoothCore
    @nrf({"MissingPermission"})
    public void startScan(BluetoothCore.ScanDeviceCallback callback, long timeout) {
        if (checkBluetoothReady()) {
            this.scanDeviceCallback = callback;
            this.leScanner = this.bluetoothAdapter.getBluetoothLeScanner();
            ScanSettings scanSettingsBuild = new ScanSettings.Builder().setScanMode(2).build();
            ArrayList arrayList = new ArrayList();
            this.leScanner.stopScan(this.scanCallback);
            this.leScanner.startScan(arrayList, scanSettingsBuild, this.scanCallback);
            this.handler.postDelayed(this.timeoutRunnable, timeout);
        }
    }

    @Override // com.eyevue.glassapp.bluetooth.manager.BluetoothCore
    @nrf({"MissingPermission"})
    public void stopScan() {
        if (BluetoothUtil.isBluetoothEnable()) {
            BluetoothLeScanner bluetoothLeScanner = this.leScanner;
            if (bluetoothLeScanner != null) {
                bluetoothLeScanner.stopScan(this.scanCallback);
            }
        } else {
            ToastUtils.showShort(this.mContext.getString(R.string.eyevue_bluetooth_is_close));
        }
        this.handler.removeCallbacks(this.timeoutRunnable);
    }

    @nrf({"MissingPermission"})
    public boolean writeData(byte[] data) {
        BluetoothGattCharacteristic bluetoothGattCharacteristic;
        if (this.bluetoothGatt == null || (bluetoothGattCharacteristic = this.mCmdWriteChar) == null) {
            return false;
        }
        bluetoothGattCharacteristic.setValue(data);
        boolean zWriteCharacteristic = this.bluetoothGatt.writeCharacteristic(this.mCmdWriteChar);
        f.e(TAG, "sendData: " + bytesToHex(data), "发送状态：" + zWriteCharacteristic);
        return zWriteCharacteristic;
    }

    /* JADX INFO: renamed from: com.eyevue.glassapp.bluetooth.manager.BleCore$1, reason: invalid class name */
    public class AnonymousClass1 extends BluetoothGattCallback {
        public AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onCharacteristicWrite$2(int i) {
            BleCore.this.handleCurrentWriteResult(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onServicesDiscovered$0(BluetoothGatt bluetoothGatt) {
            BleCore.this.setupCharacteristics(bluetoothGatt);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onServicesDiscovered$1(BluetoothGatt bluetoothGatt) {
            bluetoothGatt.requestMtu(512);
            BleCore.this.hasSendMtuOperation = true;
            bluetoothGatt.setPreferredPhy(2, 2, 0);
            bluetoothGatt.requestConnectionPriority(1);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicChanged(BluetoothGatt gatt, BluetoothGattCharacteristic characteristic) {
            BluetoothCore.DataCallback dataCallback = BleCore.this.dataCallback;
            if (dataCallback != null) {
                dataCallback.onDataReceived(characteristic.getValue());
                BleCore.this.dataCallback.onDataReceived(gatt.getDevice(), characteristic.getValue());
            }
            if (!characteristic.getUuid().equals(BlueConstant.UUID_CMD_NOTIFY)) {
                if (characteristic.getUuid().equals(BlueConstant.UUID_PHOTO_NOTIFY)) {
                    ModUtils.modBleResponse().onRequestSyncFileResponse(new FileDatagram().recoverBytesToDatagram(HexConvert.convertArray2List(characteristic.getValue())), characteristic.getValue());
                    return;
                }
                return;
            }
            if (characteristic.getValue().length < 5) {
                f.i(BleCore.TAG, "onCharacteristicChanged: 指令数据长度小于5");
            } else {
                ModUtils.modBleResponse().onRequestSyncDataResponse(new Datagram().recoverBytesToDatagram(HexConvert.convertArray2List(characteristic.getValue())), characteristic.getValue());
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicRead(BluetoothGatt gatt, BluetoothGattCharacteristic characteristic, int status) {
            super.onCharacteristicRead(gatt, characteristic, status);
            BleCore.this.updateDeviceNameFromCharacteristic(gatt, characteristic, status, characteristic.getValue());
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicWrite(BluetoothGatt gatt, BluetoothGattCharacteristic characteristic, final int status) {
            super.onCharacteristicWrite(gatt, characteristic, status);
            if (characteristic.getUuid().equals(BlueConstant.UUID_CMD_WRITE)) {
                BleCore.this.handler.post(new Runnable() { // from class: com.eyevue.glassapp.bluetooth.manager.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onCharacteristicWrite$2(status);
                    }
                });
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        @nrf({"MissingPermission"})
        public void onConnectionStateChange(BluetoothGatt gatt, int status, int newState) {
            if (newState == 2) {
                gatt.discoverServices();
                return;
            }
            if (newState == 0) {
                BleCore.this.isConnecting = false;
                BluetoothCore.ConnectionCallback connectionCallback = BleCore.this.connectionCallback;
                if (connectionCallback != null) {
                    connectionCallback.onDisconnected();
                }
                r71 r71Var = new r71();
                r71Var.a = r71.f;
                e0b.defaultCenter().publish(r71Var);
                BleCore.this.closeGatt();
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onDescriptorRead(@kya BluetoothGatt gatt, @kya BluetoothGattDescriptor descriptor, int status, @kya byte[] value) {
            super.onDescriptorRead(gatt, descriptor, status, value);
            f.e(BleCore.TAG, "onDescriptorRead: " + descriptor.getCharacteristic().getUuid() + ", status=" + status + "::::" + value.length);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onDescriptorWrite(BluetoothGatt gatt, BluetoothGattDescriptor descriptor, int status) {
            super.onDescriptorWrite(gatt, descriptor, status);
            if (status == 0) {
                if (descriptor.getCharacteristic().getUuid().equals(BlueConstant.UUID_CMD_NOTIFY)) {
                    BleCore.this.isCmdNotify = true;
                } else if (descriptor.getCharacteristic().getUuid().equals(BlueConstant.UUID_PHOTO_NOTIFY)) {
                    BleCore.this.isPhotoNotify = true;
                }
            }
            f.e(BleCore.TAG, "onDescriptorWrite: " + descriptor.getCharacteristic().getUuid() + ", status=" + status);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onMtuChanged(BluetoothGatt gatt, int mtu, int status) {
            super.onMtuChanged(gatt, mtu, status);
            if (status == 0 && BleCore.this.hasSendMtuOperation) {
                f.e(BleCore.TAG, BleCore.this.isCmdNotify + "::::" + BleCore.this.isPhotoNotify);
                if (BleCore.this.isCmdNotify && BleCore.this.isPhotoNotify) {
                    BluetoothCore.ConnectionCallback connectionCallback = BleCore.this.connectionCallback;
                    if (connectionCallback != null) {
                        connectionCallback.onConnected(gatt.getDevice());
                    }
                    BleCore.this.isConnecting = false;
                    BleCore.this.isConnected = true;
                    r71 r71Var = new r71();
                    r71Var.a = r71.e;
                    r71Var.b = gatt.getDevice().getAddress();
                    r71Var.c = BleCore.this.deviceName;
                    r71Var.d = gatt.getDevice();
                    e0b.defaultCenter().publish(r71Var);
                    boolean zCreateBond = BluetoothUtil.createBond(gatt.getDevice(), 1);
                    f.e(BleCore.TAG, "创建配对：：：" + zCreateBond);
                    BleCore.this.mMtu = mtu;
                } else {
                    BluetoothCore.ConnectionCallback connectionCallback2 = BleCore.this.connectionCallback;
                    if (connectionCallback2 != null) {
                        connectionCallback2.onDisconnected();
                    }
                    BleCore.this.disconnect();
                }
            }
            f.e(BleCore.TAG, "onMtuChanged: mtu=" + mtu + ", status=" + status + "::::" + gatt.getDevice().getName() + ":::" + gatt.getDevice().getAddress());
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onPhyUpdate(BluetoothGatt gatt, int txPhy, int rxPhy, int status) {
            super.onPhyUpdate(gatt, txPhy, rxPhy, status);
            if (status != 0) {
                f.e(BleCore.TAG, "PHY更新失败，状态码: " + status);
                return;
            }
            if (txPhy == 2 && rxPhy == 2) {
                f.e(BleCore.TAG, "成功切换到 2M PHY");
                return;
            }
            f.e(BleCore.TAG, "PHY更新成功，但未使用2M。Tx PHY: " + txPhy + ", Rx PHY: " + rxPhy);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        @nrf({"MissingPermission"})
        public void onServicesDiscovered(final BluetoothGatt gatt, int status) {
            f.e(BleCore.TAG, "onServicesDiscovered：" + status);
            if (status == 0) {
                f.e(BleCore.TAG, "onServicesDiscovered: 发现服务成功，移除connectTimeOutRun");
                BleCore.this.handler.removeCallbacks(BleCore.this.connectTimeOutRun);
                k.runOnUiThreadDelayed(new Runnable() { // from class: com.eyevue.glassapp.bluetooth.manager.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onServicesDiscovered$0(gatt);
                    }
                }, 1000L);
                k.runOnUiThreadDelayed(new Runnable() { // from class: com.eyevue.glassapp.bluetooth.manager.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onServicesDiscovered$1(gatt);
                    }
                }, 3000L);
                BleCore.this.deviceName = TextUtils.isEmpty(gatt.getDevice().getName()) ? "" : gatt.getDevice().getName();
                f.e(BleCore.TAG, "onServicesDiscovered: 系统缓存设备名=" + BleCore.this.deviceName);
                BleCore.this.readDeviceNameCharacteristic(gatt);
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onDescriptorRead(BluetoothGatt gatt, BluetoothGattDescriptor descriptor, int status) {
            super.onDescriptorRead(gatt, descriptor, status);
            f.e(BleCore.TAG, "onDescriptorRead: " + descriptor.getCharacteristic().getUuid() + ", status=" + status);
        }
    }
}
