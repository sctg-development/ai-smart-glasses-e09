package defpackage;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class e8d {
    public final String a = e8d.class.getSimpleName();
    public final ByteArrayOutputStream b = new ByteArrayOutputStream();
    public final byte[] c = {-2, -36, -70};

    private byte[] a(byte[] bArr) {
        int length = bArr.length;
        byte[] byteArray = this.b.toByteArray();
        int length2 = byteArray.length;
        if (length2 <= 0) {
            return (byte[]) bArr.clone();
        }
        byte[] bArr2 = new byte[length2 + length];
        System.arraycopy(byteArray, 0, bArr2, 0, length2);
        System.arraycopy(bArr, 0, bArr2, length2, length);
        this.b.reset();
        return bArr2;
    }

    private zq0 b(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int i = 4;
        if (bArr.length < 4) {
            return null;
        }
        byte[] booleanArrayBig = mj1.getBooleanArrayBig(bArr[0]);
        int iByteToInt = mj1.byteToInt(bArr[1]);
        int iBytesToInt = mj1.bytesToInt(bArr, 2, 2);
        zq0 zq0Var = new zq0();
        int iByteToInt2 = mj1.byteToInt(booleanArrayBig[7]);
        int iByteToInt3 = mj1.byteToInt(booleanArrayBig[6]);
        zq0Var.setType(iByteToInt2);
        zq0Var.setHasResponse(iByteToInt3);
        zq0Var.setOpCode(iByteToInt);
        zq0Var.setParamLen(iBytesToInt);
        if (iBytesToInt > 0) {
            if (iByteToInt2 == 0) {
                zq0Var.setStatus(mj1.byteToInt(bArr[4]));
                i = 5;
            }
            zq0Var.setOpCodeSn(mj1.byteToInt(bArr[i]));
            int i2 = i + 1;
            if (iByteToInt == 1) {
                zq0Var.setXmOpCode(mj1.byteToInt(bArr[i2]));
                i2 = i + 2;
            }
            int i3 = iBytesToInt - (i2 - 4);
            byte[] bArr2 = new byte[i3];
            System.arraycopy(bArr, i2, bArr2, 0, i3);
            zq0Var.setParamData(bArr2);
            n48.d(this.a, "parsePacketData", oc2.formatString("packet type : %d, opCode : %d, sn :%d", Integer.valueOf(zq0Var.getType()), Integer.valueOf(zq0Var.getOpCode()), Integer.valueOf(zq0Var.getOpCodeSn())));
        }
        return zq0Var;
    }

    public ArrayList<zq0> findPacketData(int i, byte[] bArr) {
        if (i == 0 || bArr == null || bArr.length == 0) {
            return null;
        }
        ArrayList<zq0> arrayList = new ArrayList<>();
        byte[] bArrA = a(bArr);
        int length = bArrA.length;
        n48.i(this.a, "findPacketData", "mtu = " + i);
        int i2 = 0;
        while (i2 < length) {
            int iA = a(bArrA, i2, i);
            if (iA < this.c.length) {
                n48.w(this.a, "findPacketData", "not find head data : ");
                return arrayList;
            }
            int iBytesToInt = mj1.bytesToInt(bArrA, iA + 2, 2);
            n48.i(this.a, "findPacketData", "prefixIndex = " + iA + ", paramLen = " + iBytesToInt);
            int i3 = iBytesToInt + 4;
            byte[] bArr2 = new byte[i3];
            System.arraycopy(bArrA, iA, bArr2, 0, i3);
            zq0 zq0VarB = b(bArr2);
            if (zq0VarB != null) {
                arrayList.add(zq0VarB);
            }
            i2 = iA + 4 + iBytesToInt + 1;
        }
        return arrayList;
    }

    public void release() {
        this.b.reset();
    }

    private int a(byte[] bArr, int i, int i2) {
        int length = bArr.length;
        while (i < length) {
            if (bArr[i] == -2) {
                int i3 = length - i;
                byte[] bArr2 = this.c;
                if (i3 < bArr2.length) {
                    b(bArr, i, i3);
                    return -1;
                }
                int length2 = bArr2.length;
                byte[] bArr3 = new byte[length2];
                System.arraycopy(bArr, i, bArr3, 0, length2);
                if (Arrays.equals(bArr3, this.c)) {
                    byte[] bArr4 = this.c;
                    if (i3 <= bArr4.length + 4) {
                        b(bArr, i, i3);
                        return -1;
                    }
                    int length3 = bArr4.length + i;
                    byte[] bArr5 = new byte[2];
                    System.arraycopy(bArr, length3 + 2, bArr5, 0, 2);
                    int iBytesToInt = mj1.bytesToInt(bArr5[0], bArr5[1]);
                    if (iBytesToInt > i2 - 8) {
                        n48.e(this.a, "findPacketData", oc2.formatString("data length[%d] over MAX_RECEIVE_MTU[%d], cast away", Integer.valueOf(iBytesToInt), Integer.valueOf(i2)));
                    } else {
                        if (i3 <= this.c.length + 4 + iBytesToInt) {
                            b(bArr, i, i3);
                            return -1;
                        }
                        if (bArr[length3 + 4 + iBytesToInt] == -17) {
                            return length3;
                        }
                    }
                    i = length3 - 1;
                } else {
                    continue;
                }
            }
            i++;
        }
        return -1;
    }

    private void b(byte[] bArr, int i, int i2) {
        int i3;
        if (bArr == null || bArr.length <= 0 || i < 0 || i2 <= 0 || (i3 = i2 + i) > bArr.length) {
            return;
        }
        try {
            this.b.write(Arrays.copyOfRange(bArr, i, i3));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
