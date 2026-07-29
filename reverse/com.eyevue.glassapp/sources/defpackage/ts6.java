package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class ts6 implements xc7 {
    @Override // defpackage.xc7
    public sb2 parseDataToCmd(zq0 zq0Var, sb2 sb2Var) {
        if (zq0Var == null || zq0Var.getOpCode() != 2) {
            return null;
        }
        byte[] paramData = zq0Var.getParamData();
        if (zq0Var.getType() == 1) {
            return new ss6().setOpCodeSn(zq0Var.getOpCodeSn());
        }
        xxf xxfVar = new xxf();
        xxfVar.setRawData(paramData);
        if (paramData != null && paramData.length >= 4) {
            byte[] bArr = new byte[4];
            System.arraycopy(paramData, 0, bArr, 0, 4);
            xxfVar.setMask(mj1.bytesToInt(bArr));
        }
        ss6 ss6Var = sb2Var instanceof ss6 ? (ss6) sb2Var : new ss6();
        ss6Var.setOpCodeSn(zq0Var.getOpCodeSn());
        ss6Var.setStatus(zq0Var.getStatus());
        ss6Var.setResponse(xxfVar);
        return ss6Var;
    }
}
