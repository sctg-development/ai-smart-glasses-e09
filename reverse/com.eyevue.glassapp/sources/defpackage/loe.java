package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class loe implements xc7 {
    @Override // defpackage.xc7
    public sb2 parseDataToCmd(zq0 zq0Var, sb2 sb2Var) {
        if (zq0Var == null || zq0Var.getOpCode() != 209) {
            return null;
        }
        byte[] paramData = zq0Var.getParamData();
        int iBytesToInt = 530;
        if (zq0Var.getType() == 1) {
            if (paramData != null && paramData.length >= 2) {
                iBytesToInt = mj1.bytesToInt(paramData[0], paramData[1]);
            }
            return new koe(new moe(iBytesToInt)).setOpCodeSn(zq0Var.getOpCodeSn());
        }
        noe noeVar = new noe(530);
        noeVar.setRawData(paramData);
        if (paramData != null && paramData.length >= 2) {
            noeVar.setRealMtu(mj1.bytesToInt(paramData[0], paramData[1]));
        }
        koe koeVar = sb2Var instanceof koe ? (koe) sb2Var : new koe(new moe(530));
        koeVar.setOpCodeSn(zq0Var.getOpCodeSn());
        koeVar.setStatus(zq0Var.getStatus());
        koeVar.setResponse(noeVar);
        return koeVar;
    }
}
