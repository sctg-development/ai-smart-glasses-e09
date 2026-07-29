package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class q7d implements xc7 {
    public static final String a = "RcspCmdHandler";

    @Override // defpackage.xc7
    public sb2 parseDataToCmd(zq0 zq0Var, sb2 sb2Var) {
        xb2 xb2Var;
        int type = 0;
        boolean z = zq0Var.getType() == 1;
        boolean z2 = zq0Var.getHasResponse() == 1;
        if (zq0Var.getParamData() != null && zq0Var.getParamData().length > 0) {
            type = 1;
        }
        if (z) {
            if (z2) {
                type = type != 0 ? 3 : 2;
            }
        } else {
            if (sb2Var == null) {
                byte[] bArrPackSendBasePacket = u0c.packSendBasePacket(zq0Var);
                n48.w(a, "parseDataToCmd", " unknown data ::::::: " + mj1.byte2HexStr(bArrPackSendBasePacket));
                return null;
            }
            type = sb2Var.getType();
        }
        if (type == 1) {
            ar0 ar0Var = new ar0();
            ar0Var.setXmOpCode(zq0Var.getXmOpCode());
            ar0Var.setParamData(zq0Var.getParamData());
            wb2 wb2Var = new wb2(zq0Var.getOpCode(), wb2.class.getSimpleName(), ar0Var);
            wb2Var.setOpCodeSn(zq0Var.getOpCodeSn()).setStatus(zq0Var.getStatus());
            return wb2Var;
        }
        if (type != 2) {
            if (type != 3) {
                return new sb2(zq0Var.getOpCode(), sb2.class.getSimpleName()).setOpCodeSn(zq0Var.getOpCodeSn()).setStatus(zq0Var.getStatus());
            }
            yb2 yb2Var = new yb2(zq0Var.getOpCode(), yb2.class.getSimpleName());
            if (!z) {
                nc2 nc2Var = new nc2();
                nc2Var.setRawData(zq0Var.getParamData());
                nc2Var.setXmOpCode(zq0Var.getXmOpCode());
                yb2Var.setResponse(nc2Var);
            }
            yb2Var.setOpCodeSn(zq0Var.getOpCodeSn());
            yb2Var.setStatus(zq0Var.getStatus());
            return yb2Var;
        }
        ar0 ar0Var2 = new ar0();
        ar0Var2.setXmOpCode(zq0Var.getXmOpCode());
        if (z) {
            ar0Var2.setParamData(zq0Var.getParamData());
            xb2Var = new xb2(zq0Var.getOpCode(), xb2.class.getSimpleName(), ar0Var2);
        } else {
            if (sb2Var.getParam() != null) {
                ar0Var2.setParamData(sb2Var.getParam().getParamData());
            }
            xb2Var = new xb2(zq0Var.getOpCode(), xb2.class.getSimpleName(), ar0Var2);
            nc2 nc2Var2 = new nc2();
            nc2Var2.setRawData(zq0Var.getParamData());
            nc2Var2.setXmOpCode(zq0Var.getXmOpCode());
            xb2Var.setResponse(nc2Var2);
        }
        xb2Var.setOpCodeSn(zq0Var.getOpCodeSn());
        xb2Var.setStatus(zq0Var.getStatus());
        return xb2Var;
    }
}
