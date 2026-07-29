package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class arb implements xc7 {
    @Override // defpackage.xc7
    public sb2 parseDataToCmd(zq0 zq0Var, sb2 sb2Var) {
        int i;
        int iBytesToInt;
        int iBytesToInt2;
        if (zq0Var == null) {
            return null;
        }
        int opCode = zq0Var.getOpCode();
        if (opCode == 225 || opCode == 226 || opCode == 227 || opCode == 228 || opCode == 229 || opCode == 230 || opCode == 231 || opCode == 232) {
            byte[] paramData = zq0Var.getParamData();
            int iBytesToInt3 = 0;
            if (zq0Var.getType() == 1) {
                switch (opCode) {
                    case 225:
                        return new qt6().setOpCodeSn(zq0Var.getOpCodeSn());
                    case rb2.h /* 226 */:
                        byte[] bArr = new byte[0];
                        if (paramData == null || paramData.length <= 0) {
                            paramData = bArr;
                        }
                        return new rr7(new sr7(paramData)).setOpCodeSn(zq0Var.getOpCodeSn());
                    case rb2.i /* 227 */:
                        return new cv4().setOpCodeSn(zq0Var.getOpCodeSn());
                    case rb2.j /* 228 */:
                        return new l15().setOpCodeSn(zq0Var.getOpCodeSn());
                    case rb2.k /* 229 */:
                        if (paramData == null || paramData.length < 6) {
                            iBytesToInt = 0;
                        } else {
                            byte[] bArr2 = new byte[4];
                            System.arraycopy(paramData, 0, bArr2, 0, 4);
                            iBytesToInt3 = mj1.bytesToInt(bArr2);
                            iBytesToInt = mj1.bytesToInt(paramData[4], paramData[5]);
                        }
                        return new dq5(new eq5(iBytesToInt3, iBytesToInt)).setOpCodeSn(zq0Var.getOpCodeSn());
                    case rb2.l /* 230 */:
                        return new hq5().setOpCodeSn(zq0Var.getOpCodeSn());
                    case 231:
                        if (paramData != null && paramData.length > 0) {
                            iBytesToInt3 = mj1.byteToInt(paramData[0]);
                        }
                        return new x9d(new y9d(iBytesToInt3)).setOpCodeSn(zq0Var.getOpCodeSn());
                    case rb2.n /* 232 */:
                        if (paramData == null || paramData.length < 4) {
                            iBytesToInt2 = 0;
                        } else {
                            byte[] bArr3 = new byte[4];
                            System.arraycopy(paramData, 0, bArr3, 0, 4);
                            iBytesToInt2 = mj1.bytesToInt(bArr3);
                            if (paramData.length >= 8) {
                                System.arraycopy(paramData, 4, bArr3, 0, 4);
                                iBytesToInt3 = mj1.bytesToInt(bArr3);
                            }
                        }
                        return new y0b(new z0b(iBytesToInt2).setCurrentProgress(iBytesToInt3)).setOpCodeSn(zq0Var.getOpCodeSn());
                }
            }
            int iByteToInt = -1;
            switch (opCode) {
                case 225:
                    if (paramData == null || paramData.length < 6) {
                        i = 0;
                    } else {
                        byte[] bArr4 = new byte[4];
                        System.arraycopy(paramData, 0, bArr4, 0, 4);
                        int iBytesToInt4 = mj1.bytesToInt(bArr4);
                        iBytesToInt3 = mj1.bytesToInt(paramData[4], paramData[5]);
                        i = iBytesToInt4;
                    }
                    a5h a5hVar = new a5h();
                    a5hVar.setRawData(paramData);
                    a5hVar.setUpdateFileFlagOffset(i);
                    a5hVar.setUpdateFileFlagLen(iBytesToInt3);
                    qt6 qt6Var = sb2Var instanceof qt6 ? (qt6) sb2Var : new qt6();
                    qt6Var.setOpCodeSn(zq0Var.getOpCodeSn());
                    qt6Var.setStatus(zq0Var.getStatus());
                    qt6Var.setResponse(a5hVar);
                    return qt6Var;
                case rb2.h /* 226 */:
                    if (paramData != null && paramData.length > 0) {
                        iByteToInt = mj1.byteToInt(paramData[0]);
                    }
                    tr7 tr7Var = new tr7(iByteToInt);
                    tr7Var.setRawData(paramData);
                    rr7 rr7Var = sb2Var instanceof rr7 ? (rr7) sb2Var : new rr7(new sr7(new byte[0]));
                    rr7Var.setOpCodeSn(zq0Var.getOpCodeSn());
                    rr7Var.setStatus(zq0Var.getStatus());
                    rr7Var.setResponse(tr7Var);
                    return rr7Var;
                case rb2.i /* 227 */:
                    if (paramData != null && paramData.length > 0) {
                        iByteToInt = mj1.byteToInt(paramData[0]);
                    }
                    dv4 dv4Var = new dv4(iByteToInt);
                    dv4Var.setRawData(paramData);
                    cv4 cv4Var = sb2Var instanceof cv4 ? (cv4) sb2Var : new cv4();
                    cv4Var.setOpCodeSn(zq0Var.getOpCodeSn());
                    cv4Var.setStatus(zq0Var.getStatus());
                    cv4Var.setResponse(dv4Var);
                    return cv4Var;
                case rb2.j /* 228 */:
                    if (paramData != null && paramData.length > 0) {
                        iBytesToInt3 = mj1.byteToInt(paramData[0]);
                    }
                    m15 m15Var = new m15(iBytesToInt3);
                    m15Var.setRawData(paramData);
                    l15 l15Var = sb2Var instanceof l15 ? (l15) sb2Var : new l15();
                    l15Var.setOpCodeSn(zq0Var.getOpCodeSn());
                    l15Var.setStatus(zq0Var.getStatus());
                    l15Var.setResponse(m15Var);
                    return l15Var;
                case rb2.k /* 229 */:
                    byte[] bArr5 = new byte[0];
                    if (paramData != null && paramData.length > 0) {
                        bArr5 = paramData;
                    }
                    fq5 fq5Var = new fq5();
                    fq5Var.setRawData(paramData);
                    fq5Var.setFirmwareUpdateBlockData(bArr5);
                    dq5 dq5Var = sb2Var instanceof dq5 ? (dq5) sb2Var : new dq5(new eq5(0, 0));
                    dq5Var.setOpCodeSn(zq0Var.getOpCodeSn());
                    dq5Var.setStatus(zq0Var.getStatus());
                    dq5Var.setResponse(fq5Var);
                    return dq5Var;
                case rb2.l /* 230 */:
                    if (paramData != null && paramData.length > 0) {
                        iByteToInt = mj1.byteToInt(paramData[0]);
                    }
                    iq5 iq5Var = new iq5(iByteToInt);
                    iq5Var.setRawData(paramData);
                    hq5 hq5Var = sb2Var instanceof hq5 ? (hq5) sb2Var : new hq5();
                    hq5Var.setOpCodeSn(zq0Var.getOpCodeSn());
                    hq5Var.setStatus(zq0Var.getStatus());
                    hq5Var.setResponse(iq5Var);
                    return hq5Var;
                case 231:
                    if (paramData != null && paramData.length > 0) {
                        iByteToInt = mj1.byteToInt(paramData[0]);
                    }
                    z9d z9dVar = new z9d(iByteToInt);
                    z9dVar.setRawData(paramData);
                    x9d x9dVar = sb2Var instanceof x9d ? (x9d) sb2Var : new x9d(new y9d(0));
                    x9dVar.setOpCodeSn(zq0Var.getOpCodeSn());
                    x9dVar.setStatus(zq0Var.getStatus());
                    x9dVar.setResponse(z9dVar);
                    return x9dVar;
                case rb2.n /* 232 */:
                    nc2 nc2Var = new nc2();
                    nc2Var.setRawData(paramData);
                    y0b y0bVar = sb2Var instanceof y0b ? (y0b) sb2Var : new y0b(new z0b(0));
                    y0bVar.setOpCodeSn(zq0Var.getOpCodeSn());
                    y0bVar.setStatus(zq0Var.getStatus());
                    y0bVar.setResponse(nc2Var);
                    return y0bVar;
            }
        }
        return null;
    }
}
