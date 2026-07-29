package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class vs6 implements xc7 {
    @Override // defpackage.xc7
    public sb2 parseDataToCmd(zq0 zq0Var, sb2 sb2Var) {
        int iBytesToInt;
        if (zq0Var == null || zq0Var.getOpCode() != 3) {
            return null;
        }
        byte[] paramData = zq0Var.getParamData();
        byte b = 0;
        if (zq0Var.getType() != 1) {
            dyf dyfVar = new dyf();
            dyfVar.setRawData(paramData);
            u0c.parseTargetInfo(dyfVar, zq0Var);
            us6 us6Var = sb2Var instanceof us6 ? (us6) sb2Var : new us6(new ws6(0).setPlatform((byte) 0));
            us6Var.setOpCodeSn(zq0Var.getOpCodeSn());
            us6Var.setStatus(zq0Var.getStatus());
            us6Var.setResponse(dyfVar);
            return us6Var;
        }
        if (paramData == null || paramData.length < 4) {
            iBytesToInt = 0;
        } else {
            byte[] bArr = new byte[4];
            System.arraycopy(paramData, 0, bArr, 0, 4);
            iBytesToInt = mj1.bytesToInt(bArr);
            if (paramData.length >= 5) {
                b = paramData[4];
            }
        }
        return new us6(new ws6(iBytesToInt).setPlatform(b)).setOpCodeSn(zq0Var.getOpCodeSn());
    }
}
