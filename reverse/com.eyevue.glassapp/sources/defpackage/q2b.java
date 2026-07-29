package defpackage;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes5.dex */
public class q2b {
    public static ep0 buildError(int i) {
        return buildError(i, getErrorDesc(i));
    }

    public static String getErrorDesc(int i) {
        if (i == 12295) {
            return "Command waiting for the device to reply timed out.";
        }
        if (i == 12296) {
            return "Device returned the failed result.";
        }
        if (i == 12298) {
            return "Device returned an error result.";
        }
        if (i == 12299) {
            return "Waiting command timeout.";
        }
        if (i == 0) {
            return "Success.";
        }
        if (i == 4097) {
            return "Parameter error.";
        }
        if (i == 4099) {
            return "Bluetooth is close.";
        }
        if (i == 4114) {
            return "Bluetooth device is disconnected.";
        }
        if (i == 8194) {
            return "Searching for a Device Exception.";
        }
        if (i == 20481) {
            return "Device authentication fails.";
        }
        switch (i) {
            case 12290:
                return "Failed to send data.";
            case 12291:
                return "System is busy.";
            case 12292:
                return "Abnormal data format.";
            case 12293:
                return "Failed to parse data.";
            default:
                switch (i) {
                    case pw4.s /* 16385 */:
                        return "Update failed.";
                    case 16386:
                        return "Device is in low charge.";
                    case pw4.u /* 16387 */:
                        return "Corrupted upgrade file.";
                    case pw4.v /* 16388 */:
                        return "Data offset error.";
                    case pw4.w /* 16389 */:
                        return "Data verification failure.";
                    case pw4.x /* 16390 */:
                        return "Key of the upgrade file does not match.";
                    case pw4.y /* 16391 */:
                        return "The type of the upgrade file is incorrect.";
                    case pw4.z /* 16392 */:
                        return "OTA is in progress.";
                    case pw4.A /* 16393 */:
                        return "Data length error.";
                    case pw4.B /* 16394 */:
                        return "Flash IO exception.";
                    case pw4.C /* 16395 */:
                        return "Command processing timeout.";
                    case pw4.D /* 16396 */:
                        return "File version is the same as the device version.";
                    case pw4.E /* 16397 */:
                        return "The TWS is not connected.";
                    case pw4.F /* 16398 */:
                        return "The headphones are not in the charging bin.";
                    case pw4.G /* 16399 */:
                        return "Same upgrade file.";
                    case pw4.H /* 16400 */:
                        return "Unknown error code.";
                    case pw4.I /* 16401 */:
                        return "Reconnecting to the device timed out.";
                    case pw4.J /* 16402 */:
                        return "Failed to reconnect the device.";
                    case pw4.K /* 16403 */:
                        return "Device is being upgraded.";
                    case pw4.L /* 16404 */:
                        return "Device is in device dual mode.";
                    default:
                        switch (i) {
                            case pw4.O /* 20484 */:
                                return "Not found file.";
                            case pw4.P /* 20485 */:
                                return "No upgrade data found.";
                            case pw4.Q /* 20486 */:
                                return "I/O exception.";
                            case pw4.R /* 20487 */:
                                return "SDK is destroying.";
                            default:
                                return "Unknown Error";
                        }
                }
        }
    }

    public static ep0 buildError(int i, String str) {
        if (TextUtils.isEmpty(str)) {
            str = getErrorDesc(i);
        }
        return buildError(i, 0, str);
    }

    public static ep0 buildError(int i, int i2, String str) {
        return new ep0(i2, i, new ax4(i, getErrorDesc(i), i2, str).toString());
    }
}
