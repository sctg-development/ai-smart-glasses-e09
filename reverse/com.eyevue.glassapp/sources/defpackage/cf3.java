package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class cf3 implements xc7 {
    @Override // defpackage.xc7
    public sb2 parseDataToCmd(zq0 zq0Var, sb2 sb2Var) {
        if (zq0Var == null || zq0Var.getOpCode() != 1) {
            return null;
        }
        if (zq0Var.getType() == 1) {
            return zq0Var.getHasResponse() == 0 ? new bf3((ag3) new ag3(zq0Var.getParamData()).setXmOpCode(zq0Var.getXmOpCode())).setOpCodeSn(zq0Var.getOpCodeSn()) : new uf3((ag3) new ag3(zq0Var.getParamData()).setXmOpCode(zq0Var.getXmOpCode())).setOpCodeSn(zq0Var.getOpCodeSn());
        }
        nc2 nc2Var = new nc2();
        nc2Var.setRawData(zq0Var.getParamData());
        nc2Var.setXmOpCode(zq0Var.getXmOpCode());
        uf3 uf3Var = sb2Var instanceof uf3 ? (uf3) sb2Var : new uf3(new ag3(new byte[0]));
        uf3Var.setOpCodeSn(zq0Var.getOpCodeSn());
        uf3Var.setStatus(zq0Var.getStatus());
        uf3Var.setResponse(nc2Var);
        return uf3Var;
    }
}
