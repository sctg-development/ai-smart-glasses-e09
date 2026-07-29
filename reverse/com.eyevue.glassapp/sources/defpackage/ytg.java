package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class ytg implements xc7 {
    @Override // defpackage.xc7
    public sb2 parseDataToCmd(zq0 zq0Var, sb2 sb2Var) {
        if (zq0Var == null) {
            return null;
        }
        int opCode = zq0Var.getOpCode();
        if (opCode == 194 || opCode == 195 || opCode == 196) {
            byte[] paramData = zq0Var.getParamData();
            int iByteToInt = 0;
            if (zq0Var.getType() == 1) {
                switch (opCode) {
                    case rb2.r /* 194 */:
                        t0b t0bVar = new t0b();
                        u0c.parseNotifyADVInfo(t0bVar, zq0Var);
                        return new s0b(t0bVar).setOpCodeSn(zq0Var.getOpCodeSn());
                    case rb2.s /* 195 */:
                        if (paramData != null && paramData.length > 0) {
                            iByteToInt = mj1.byteToInt(paramData[0]);
                        }
                        return new kne(new lne(iByteToInt)).setOpCodeSn(zq0Var.getOpCodeSn());
                    case rb2.t /* 196 */:
                        if (paramData != null && paramData.length > 0) {
                            iByteToInt = mj1.byteToInt(paramData[0]);
                        }
                        return new kld(new lld(iByteToInt)).setOpCodeSn(zq0Var.getOpCodeSn());
                }
            }
            if (opCode == 195) {
                mne mneVar = new mne((paramData == null || paramData.length <= 0) ? -1 : mj1.byteToInt(paramData[0]));
                mneVar.setRawData(paramData);
                kne kneVar = sb2Var instanceof kne ? (kne) sb2Var : new kne(new lne(0));
                kneVar.setOpCodeSn(zq0Var.getOpCodeSn());
                kneVar.setStatus(zq0Var.getStatus());
                kneVar.setResponse(mneVar);
                return kneVar;
            }
            if (opCode == 196) {
                nc2 nc2Var = new nc2();
                nc2Var.setRawData(paramData);
                kld kldVar = sb2Var instanceof kld ? (kld) sb2Var : new kld(new lld(0));
                kldVar.setOpCodeSn(zq0Var.getOpCodeSn());
                kldVar.setStatus(zq0Var.getStatus());
                kldVar.setResponse(nc2Var);
                return kldVar;
            }
        }
        return null;
    }
}
