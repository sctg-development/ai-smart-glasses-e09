package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class tb2 {
    public static bc3 buildCustomCmd(byte[] bArr) {
        return new bc3(new sc3(bArr));
    }

    public static sb2 buildCustomCmdWithoutResponse(byte[] bArr) {
        return new bc3(1, new sc3(bArr));
    }

    public static bf3 buildDataCmd(sb2 sb2Var, byte[] bArr) {
        if (sb2Var == null || bArr == null) {
            return null;
        }
        ag3 ag3Var = new ag3(bArr);
        ag3Var.setXmOpCode(sb2Var.getId());
        return new bf3(ag3Var);
    }

    public static uf3 buildDataCmdWithResponse(sb2 sb2Var, byte[] bArr) {
        if (sb2Var == null || bArr == null || bArr.length <= 0) {
            return null;
        }
        ag3 ag3Var = new ag3(bArr);
        ag3Var.setXmOpCode(sb2Var.getId());
        return new uf3(ag3Var);
    }

    public static us6 buildGetTargetInfoCmd(int i) {
        return buildGetTargetInfoCmd(i, (byte) 0);
    }

    public static us6 buildGetTargetInfoCmdForAll() {
        return buildGetTargetInfoCmd(-1, (byte) 0);
    }

    public static sb2 buildSetDeviceNotifyADVInfoCmd(int i) {
        return new kne(new lne(i));
    }

    public static sb2 buildStopDeviceNotifyADVInfoCmd() {
        return buildSetDeviceNotifyADVInfoCmd(0);
    }

    public static us6 buildGetTargetInfoCmd(int i, byte b) {
        return new us6(new ws6(i).setPlatform(b));
    }
}
