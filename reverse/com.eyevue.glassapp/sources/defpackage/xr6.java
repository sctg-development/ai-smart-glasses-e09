package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class xr6 implements xc7 {
    @Override // defpackage.xc7
    public sb2 parseDataToCmd(zq0 zq0Var, sb2 sb2Var) {
        String str;
        if (zq0Var == null || zq0Var.getOpCode() != 212) {
            return null;
        }
        byte[] paramData = zq0Var.getParamData();
        if (zq0Var.getType() == 1) {
            return new wr6().setOpCodeSn(zq0Var.getOpCodeSn());
        }
        if (paramData == null || paramData.length < 32) {
            str = "";
        } else {
            try {
                str = new String(paramData, 0, 32);
            } catch (Exception e) {
                e.printStackTrace();
                str = "";
            }
        }
        yr6 yr6Var = new yr6(str);
        yr6Var.setRawData(paramData);
        wr6 wr6Var = sb2Var instanceof wr6 ? (wr6) sb2Var : new wr6();
        wr6Var.setOpCodeSn(zq0Var.getOpCodeSn());
        wr6Var.setResponse(yr6Var);
        wr6Var.setStatus(zq0Var.getStatus());
        return wr6Var;
    }
}
