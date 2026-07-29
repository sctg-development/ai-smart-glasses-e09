package com.zego.ve;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.Intent;
import android.hardware.usb.UsbConfiguration;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbInterface;
import android.hardware.usb.UsbManager;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.MediaRouter;
import android.os.Build;
import defpackage.dr1;
import defpackage.pxf;
import defpackage.wja;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@pxf(24)
public class AudioDeviceHelper {
    public static final int AUDIO_ROUTE_AIR_PLAY = 5;
    public static final int AUDIO_ROUTE_BLUETOOTH = 2;
    public static final int AUDIO_ROUTE_BLUETOOTH_A2DP = 6;
    public static final int AUDIO_ROUTE_CHECK_SCO = -100;
    public static final int AUDIO_ROUTE_HEADSET = 1;
    public static final int AUDIO_ROUTE_INVALID = -1;
    public static final int AUDIO_ROUTE_RECEIVER = 3;
    public static final int AUDIO_ROUTE_SPEAKER = 0;
    public static final int AUDIO_ROUTE_USB_AUDIO = 4;
    public static final int AUDIO_ROUTE_USB_HEADSET = 7;
    private static Method getAddressMethod;

    @pxf(21)
    public static boolean DetectUsbDeviceState(Context context) {
        boolean z = false;
        try {
            Iterator<Map.Entry<String, UsbDevice>> it = ((UsbManager) context.getSystemService("usb")).getDeviceList().entrySet().iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                try {
                    UsbDevice value = it.next().getValue();
                    if (value != null) {
                        for (int i = 0; !z2 && i < value.getConfigurationCount(); i++) {
                            UsbConfiguration configuration = value.getConfiguration(i);
                            if (configuration != null) {
                                for (int i2 = 0; i2 < configuration.getInterfaceCount(); i2++) {
                                    UsbInterface usbInterface = configuration.getInterface(i2);
                                    if (usbInterface != null && 1 == usbInterface.getInterfaceClass()) {
                                        z2 = true;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    z = z2;
                    th.printStackTrace();
                    return z;
                }
            }
            return z2;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static int GetBluetoothClass(AudioDeviceInfo audioDeviceInfo) {
        String address = "";
        if (Build.VERSION.SDK_INT >= 28) {
            address = audioDeviceInfo.getAddress();
        } else {
            try {
                if (getAddressMethod == null) {
                    getAddressMethod = AudioDeviceInfo.class.getDeclaredMethod("getAddress", null);
                }
                Method method = getAddressMethod;
                if (method != null) {
                    address = (String) method.invoke(audioDeviceInfo, null);
                }
            } catch (Exception e) {
                Log.e(dr1.w, "Failed to get bluetooth address." + e);
            }
        }
        if (!BluetoothAdapter.checkBluetoothAddress(address)) {
            Log.e(dr1.w, "bluetooth address " + address + " is invalid");
            return -1;
        }
        try {
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            if (defaultAdapter != null) {
                return defaultAdapter.getRemoteDevice(address).getBluetoothClass().getDeviceClass();
            }
            return 0;
        } catch (Exception e2) {
            Log.e(dr1.w, "Failed to get bluetooth class." + e2);
            return -1;
        }
    }

    @pxf(21)
    public static boolean HasUsbAudioDevice(Intent intent) {
        UsbDevice usbDevice = (UsbDevice) intent.getParcelableExtra(dr1.w);
        if (usbDevice == null) {
            return false;
        }
        int configurationCount = usbDevice.getConfigurationCount();
        boolean z = false;
        for (int i = 0; !z && i < configurationCount; i++) {
            UsbConfiguration configuration = usbDevice.getConfiguration(i);
            if (configuration != null) {
                int interfaceCount = configuration.getInterfaceCount();
                for (int i2 = 0; i2 < interfaceCount; i2++) {
                    UsbInterface usbInterface = configuration.getInterface(i2);
                    if (usbInterface != null && usbInterface.getInterfaceClass() == 1) {
                        z = true;
                        break;
                    }
                }
            }
        }
        return z;
    }

    public static String RoutType2String(int i) {
        if (i == 0) {
            return "SPEAKER";
        }
        if (i == 1) {
            return "WIRED_HEADSET";
        }
        if (i == 2) {
            return "BLUETOOTH_SCO";
        }
        if (i == 3) {
            return "RECEIVER";
        }
        if (i == 4) {
            return "USB_AUDIO";
        }
        if (i != 6) {
            return i != 7 ? "DEV_UNKNOWN" : "USB_HEADSET";
        }
        return "BLUETOOTH_A2DP";
    }

    /* JADX WARN: Code duplicated, block: B:40:0x009e  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b2  */
    @pxf(23)
    public static int getCurrentRoute(Context context, int i) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        boolean zIsSpeakerphoneOn = audioManager.isSpeakerphoneOn();
        int i2 = 1;
        String string = ((MediaRouter) context.getSystemService("media_router")).getSelectedRoute(1).getName().toString();
        AudioDeviceInfo[] devices = audioManager.getDevices(2);
        int length = devices.length;
        int i3 = 0;
        int i4 = -1;
        boolean z = false;
        int i5 = 0;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        while (i3 < length) {
            AudioDeviceInfo audioDeviceInfo = devices[i3];
            int routeType = getRouteType(audioDeviceInfo.getType());
            if (i2 == routeType) {
                i5 = i2;
            } else if (2 == routeType) {
                if (1796 == GetBluetoothClass(audioDeviceInfo)) {
                    z4 = true;
                } else {
                    z = true;
                }
            } else if (6 == routeType) {
                z3 = true;
            } else if (7 == routeType) {
                z2 = true;
            } else if (4 == routeType) {
                z5 = true;
            }
            if (string.equals(audioDeviceInfo.getProductName().toString())) {
                i4 = routeType;
            }
            i3++;
            i2 = 1;
        }
        int i6 = 7;
        if (-1 != i4) {
            if (i4 == 6) {
                if (z) {
                    i6 = 2;
                } else if (3 == i) {
                    if (i5 != 0) {
                        i6 = 1;
                    } else if (zIsSpeakerphoneOn) {
                        i6 = 0;
                    } else {
                        i6 = 3;
                    }
                }
            }
            i6 = i4;
        } else if (string.equalsIgnoreCase("USB") || string.equalsIgnoreCase("iPhone") || string.equalsIgnoreCase("手机")) {
            if (!z2) {
                if (i5 != 0) {
                    i6 = 1;
                } else if (z) {
                    i6 = 2;
                } else if (z3) {
                    if (3 != i) {
                        i6 = 6;
                    } else if (zIsSpeakerphoneOn) {
                        i6 = 0;
                    } else {
                        i6 = 3;
                    }
                } else if (z5) {
                    i6 = 4;
                } else if (zIsSpeakerphoneOn) {
                    i6 = 0;
                } else {
                    i6 = 3;
                }
            }
        } else if (z || z4) {
            i6 = 2;
        } else if (z3) {
            if (3 != i) {
                i6 = 6;
            } else if (zIsSpeakerphoneOn) {
                i6 = 0;
            } else {
                i6 = 3;
            }
        } else if (!z2) {
            if (i5 != 0) {
                i6 = 1;
            } else if (z5) {
                i6 = 4;
            } else if (zIsSpeakerphoneOn) {
                i6 = 0;
            } else {
                i6 = 3;
            }
        }
        Log.i(dr1.w, "media route:" + string + " select route type:" + RoutType2String(i6));
        return i6;
    }

    public static String getDeviceTypeStr(int i) {
        switch (i) {
            case 1:
                return "BUILTIN_EARPIECE";
            case 2:
                return "BUILTIN_SPEAKER";
            case 3:
                return "WIRED_HEADSET";
            case 4:
                return "WIRED_HEADPHONES";
            case 5:
                return "LINE_ANALOG";
            case 6:
                return "LINE_DIGITAL";
            case 7:
                return "BLUETOOTH_SCO";
            case 8:
                return "BLUETOOTH_A2DP";
            case 9:
                return "HDMI";
            case 10:
                return "HDMI_ARC";
            case 11:
                return "USB_DEVICE";
            case 12:
                return "USB_ACCESSORY";
            case 13:
                return "DOCK";
            case 14:
                return "FM";
            case 15:
                return "BUILTIN_MIC";
            case 16:
                return "FM_TUNER";
            case 17:
                return "TV_TUNER";
            case 18:
                return "TELEPHONY";
            case 19:
                return "AUX_LINE";
            case 20:
                return "IP";
            case 21:
                return "BUS";
            case 22:
                return "USB_HEADSET";
            case 23:
                return "HEARING_AID";
            case 24:
                return "SPEAKER_SAFE";
            case 25:
                return "REMOTE_SUBMIX";
            case 26:
                return "BLE_HEADSET";
            default:
                return "UNKNOWN(" + i + wja.d;
        }
    }

    public static int getRouteType(int i) {
        int i2 = 1;
        if (i == 1) {
            return 3;
        }
        if (i != 2) {
            if (i != 3 && i != 4) {
                i2 = 7;
                if (i != 7) {
                    if (i == 8) {
                        return 6;
                    }
                    if (i == 11 || i == 12) {
                        return 4;
                    }
                    if (i != 22) {
                        switch (i) {
                            case 25:
                                return -1;
                        }
                    }
                }
                return 2;
            }
            return i2;
        }
        return 0;
    }

    public static boolean scoConnect(Context context) {
        for (AudioDeviceInfo audioDeviceInfo : ((AudioManager) context.getSystemService("audio")).getDevices(2)) {
            if (2 == getRouteType(audioDeviceInfo.getType())) {
                return true;
            }
        }
        return false;
    }
}
