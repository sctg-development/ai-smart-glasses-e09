package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class f74 implements xc7 {
    @Override // defpackage.xc7
    public sb2 parseDataToCmd(zq0 zq0Var, sb2 sb2Var) {
        if (zq0Var == null || zq0Var.getOpCode() != 6) {
            return null;
        }
        byte[] paramData = zq0Var.getParamData();
        if (zq0Var.getType() == 1) {
            return new e74().setOpCodeSn(zq0Var.getOpCodeSn());
        }
        nc2 nc2Var = new nc2();
        nc2Var.setRawData(paramData);
        e74 e74Var = sb2Var instanceof e74 ? (e74) sb2Var : new e74();
        e74Var.setOpCodeSn(zq0Var.getOpCodeSn());
        e74Var.setStatus(zq0Var.getStatus());
        e74Var.setResponse(nc2Var);
        return e74Var;
    }
}
