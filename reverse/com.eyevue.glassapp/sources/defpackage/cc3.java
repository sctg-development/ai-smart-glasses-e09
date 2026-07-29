package defpackage;

import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class cc3 implements xc7 {
    @Override // defpackage.xc7
    public sb2 parseDataToCmd(zq0 zq0Var, sb2 sb2Var) {
        if (zq0Var == null || zq0Var.getOpCode() != 255) {
            return null;
        }
        byte[] paramData = zq0Var.getParamData();
        int i = zq0Var.getHasResponse() == 1 ? 2 : 1;
        if (zq0Var.getType() == 1) {
            byte[] bArr = new byte[0];
            if (paramData == null || paramData.length <= 0) {
                paramData = bArr;
            }
            sc3 sc3Var = new sc3(paramData);
            sc3Var.setXmOpCode(zq0Var.getXmOpCode());
            bc3 bc3Var = new bc3(i, sc3Var);
            bc3Var.setOpCodeSn(zq0Var.getOpCodeSn());
            return bc3Var;
        }
        tc3 tc3Var = new tc3();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(zq0Var.getXmOpCode());
        try {
            byteArrayOutputStream.write(paramData);
        } catch (Exception e) {
            e.printStackTrace();
        }
        tc3Var.setRawData(byteArrayOutputStream.toByteArray());
        tc3Var.setData(paramData);
        tc3Var.setXmOpCode(zq0Var.getXmOpCode());
        bc3 bc3Var2 = sb2Var instanceof bc3 ? (bc3) sb2Var : new bc3(i, new sc3(new byte[0]));
        bc3Var2.setOpCodeSn(zq0Var.getOpCodeSn());
        bc3Var2.setStatus(zq0Var.getStatus());
        bc3Var2.setResponse(tc3Var);
        return bc3Var2;
    }
}
