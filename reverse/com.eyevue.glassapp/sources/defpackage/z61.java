package defpackage;

import android.bluetooth.BluetoothA2dp;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothHeadset;
import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class z61 extends f71 {

    @nrf({"StaticFieldLeak"})
    public static volatile z61 O;

    private z61(Context context) {
        super(context);
    }

    public static z61 getInstance() {
        return O;
    }

    public static void init(Context context) {
        if (O == null) {
            synchronized (z61.class) {
                try {
                    if (O == null) {
                        O = new z61(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static boolean isInit() {
        return O != null;
    }

    @Override // defpackage.b71
    public /* bridge */ /* synthetic */ void addOnBtAssistantCallback(xkb xkbVar) {
        super.addOnBtAssistantCallback(xkbVar);
    }

    @Override // defpackage.f71
    public /* bridge */ /* synthetic */ void addOnBtBleListener(ykb ykbVar) {
        super.addOnBtBleListener(ykbVar);
    }

    @Override // defpackage.b71
    public /* bridge */ /* synthetic */ void configure(s71 s71Var) {
        super.configure(s71Var);
    }

    @Override // defpackage.f71
    public /* bridge */ /* synthetic */ boolean connectBLEDevice(BluetoothDevice bluetoothDevice, s21 s21Var) {
        return super.connectBLEDevice(bluetoothDevice, s21Var);
    }

    @Override // defpackage.g71
    public /* bridge */ /* synthetic */ boolean deviceHasA2dp(BluetoothDevice bluetoothDevice) {
        return super.deviceHasA2dp(bluetoothDevice);
    }

    @Override // defpackage.g71
    public /* bridge */ /* synthetic */ boolean deviceHasHfp(BluetoothDevice bluetoothDevice) {
        return super.deviceHasHfp(bluetoothDevice);
    }

    @Override // defpackage.f71
    public /* bridge */ /* synthetic */ boolean disconnectBLEDevice(BluetoothDevice bluetoothDevice) {
        return super.disconnectBLEDevice(bluetoothDevice);
    }

    @Override // defpackage.g71
    @nrf({"MissingPermission"})
    public /* bridge */ /* synthetic */ boolean disconnectByProfiles(BluetoothDevice bluetoothDevice) {
        return super.disconnectByProfiles(bluetoothDevice);
    }

    @Override // defpackage.g71
    public /* bridge */ /* synthetic */ boolean disconnectFromA2dp(BluetoothDevice bluetoothDevice) {
        return super.disconnectFromA2dp(bluetoothDevice);
    }

    @Override // defpackage.g71
    public /* bridge */ /* synthetic */ boolean disconnectFromHfp(BluetoothDevice bluetoothDevice) {
        return super.disconnectFromHfp(bluetoothDevice);
    }

    @Override // defpackage.f71
    public /* bridge */ /* synthetic */ int getBleMtu(BluetoothDevice bluetoothDevice) {
        return super.getBleMtu(bluetoothDevice);
    }

    @Override // defpackage.g71
    public /* bridge */ /* synthetic */ BluetoothHeadset getBluetoothHfp() {
        return super.getBluetoothHfp();
    }

    @Override // defpackage.b71
    public /* bridge */ /* synthetic */ s71 getBluetoothOption() {
        return super.getBluetoothOption();
    }

    @Override // defpackage.f71
    public /* bridge */ /* synthetic */ List getConnectedBleDevices() {
        return super.getConnectedBleDevices();
    }

    @Override // defpackage.f71
    public /* bridge */ /* synthetic */ BluetoothDevice getConnectingBleDevice() {
        return super.getConnectingBleDevice();
    }

    @Override // defpackage.f71
    public /* bridge */ /* synthetic */ BluetoothGatt getDeviceGatt(BluetoothDevice bluetoothDevice) {
        return super.getDeviceGatt(bluetoothDevice);
    }

    @Override // defpackage.g71
    public /* bridge */ /* synthetic */ List getDevicesConnectedByProfile() {
        return super.getDevicesConnectedByProfile();
    }

    @Override // defpackage.j71
    public /* bridge */ /* synthetic */ ArrayList getDiscoveredBluetoothDevices() {
        return super.getDiscoveredBluetoothDevices();
    }

    @Override // defpackage.j71
    public /* bridge */ /* synthetic */ int getScanType() {
        return super.getScanType();
    }

    @Override // defpackage.f71
    public /* bridge */ /* synthetic */ BluetoothDevice getUsingBleDevice() {
        return super.getUsingBleDevice();
    }

    @Override // defpackage.g71
    public /* bridge */ /* synthetic */ BluetoothA2dp getmBluetoothA2dp() {
        return super.getmBluetoothA2dp();
    }

    @Override // defpackage.f71
    public /* bridge */ /* synthetic */ boolean isBleConnecting() {
        return super.isBleConnecting();
    }

    @Override // defpackage.b71
    public /* bridge */ /* synthetic */ boolean isBluetoothEnable() {
        return super.isBluetoothEnable();
    }

    @Override // defpackage.f71
    public /* bridge */ /* synthetic */ boolean isConnectedBLEDevice(BluetoothDevice bluetoothDevice) {
        return super.isConnectedBLEDevice(bluetoothDevice);
    }

    @Override // defpackage.g71
    @nrf({"MissingPermission"})
    public /* bridge */ /* synthetic */ int isConnectedByA2dp(BluetoothDevice bluetoothDevice) {
        return super.isConnectedByA2dp(bluetoothDevice);
    }

    @Override // defpackage.g71
    @nrf({"MissingPermission"})
    public /* bridge */ /* synthetic */ int isConnectedByHfp(BluetoothDevice bluetoothDevice) {
        return super.isConnectedByHfp(bluetoothDevice);
    }

    @Override // defpackage.g71
    @nrf({"MissingPermission"})
    public /* bridge */ /* synthetic */ int isConnectedByProfile(BluetoothDevice bluetoothDevice) {
        return super.isConnectedByProfile(bluetoothDevice);
    }

    @Override // defpackage.j71
    public /* bridge */ /* synthetic */ boolean isScanning() {
        return super.isScanning();
    }

    @Override // defpackage.f71, defpackage.g71, defpackage.j71, defpackage.b71
    public void release() {
        super.release();
        O = null;
    }

    @Override // defpackage.b71
    public /* bridge */ /* synthetic */ void removeOnBtAssistantCallback(xkb xkbVar) {
        super.removeOnBtAssistantCallback(xkbVar);
    }

    @Override // defpackage.f71
    public /* bridge */ /* synthetic */ void removeOnBtBleListener(ykb ykbVar) {
        super.removeOnBtBleListener(ykbVar);
    }

    @Override // defpackage.f71
    public /* bridge */ /* synthetic */ boolean requestBleMtu(BluetoothDevice bluetoothDevice, int i) {
        return super.requestBleMtu(bluetoothDevice, i);
    }

    @Override // defpackage.f71
    public /* bridge */ /* synthetic */ void sendBleData(q31 q31Var) {
        super.sendBleData(q31Var);
    }

    @Override // defpackage.j71
    @nrf({"MissingPermission"})
    public /* bridge */ /* synthetic */ int startBLEScan(long j) {
        return super.startBLEScan(j);
    }

    @Override // defpackage.j71
    @nrf({"MissingPermission"})
    public /* bridge */ /* synthetic */ int startDeviceScan(long j, int i) {
        return super.startDeviceScan(j, i);
    }

    @Override // defpackage.j71
    @nrf({"MissingPermission"})
    public /* bridge */ /* synthetic */ int stopBLEScan() {
        return super.stopBLEScan();
    }

    @Override // defpackage.j71
    @nrf({"MissingPermission"})
    public /* bridge */ /* synthetic */ int stopDeviceScan() {
        return super.stopDeviceScan();
    }

    @Override // defpackage.f71
    public /* bridge */ /* synthetic */ boolean switchBleCharacteristic(BluetoothGatt bluetoothGatt, o21 o21Var) {
        return super.switchBleCharacteristic(bluetoothGatt, o21Var);
    }

    @Override // defpackage.f71
    public /* bridge */ /* synthetic */ void switchConnectedBleDevice(BluetoothDevice bluetoothDevice) {
        super.switchConnectedBleDevice(bluetoothDevice);
    }

    @Override // defpackage.f71
    @nrf({"MissingPermission", "WrongConstant"})
    public /* bridge */ /* synthetic */ boolean writeBleData(q31 q31Var) {
        return super.writeBleData(q31Var);
    }

    @Override // defpackage.g71
    public /* bridge */ /* synthetic */ boolean disconnectFromA2dp(String str) {
        return super.disconnectFromA2dp(str);
    }

    @Override // defpackage.g71
    public /* bridge */ /* synthetic */ boolean disconnectFromHfp(String str) {
        return super.disconnectFromHfp(str);
    }
}
