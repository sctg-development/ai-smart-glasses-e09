package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class v0b implements xc7 {
    @Override // defpackage.xc7
    public sb2 parseDataToCmd(zq0 zq0Var, sb2 sb2Var) {
        int iByteToInt;
        if (zq0Var == null || zq0Var.getOpCode() != 11) {
            return null;
        }
        byte[] paramData = zq0Var.getParamData();
        int iByteToInt2 = 0;
        if (zq0Var.getType() == 1) {
            if (paramData == null || paramData.length <= 0) {
                iByteToInt = 0;
            } else {
                iByteToInt2 = mj1.byteToInt(paramData[0]);
                iByteToInt = paramData.length > 1 ? mj1.byteToInt(paramData[1]) : 0;
            }
            return new u0b(new w0b(iByteToInt2, iByteToInt)).setOpCodeSn(zq0Var.getOpCodeSn());
        }
        x0b x0bVar = new x0b();
        x0bVar.setRawData(paramData);
        if (paramData != null && paramData.length >= 1) {
            x0bVar.setFlag(mj1.byteToInt(paramData[0]));
        }
        u0b u0bVar = sb2Var instanceof u0b ? (u0b) sb2Var : new u0b(new w0b(0, 0));
        u0bVar.setOpCodeSn(zq0Var.getOpCodeSn());
        u0bVar.setStatus(zq0Var.getStatus());
        u0bVar.setResponse(x0bVar);
        return u0bVar;
    }
}
