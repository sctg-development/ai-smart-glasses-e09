package defpackage;

import android.bluetooth.BluetoothDevice;
import android.text.TextUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class u0c {
    public static final String a = "ParseHelper";
    public static final byte b = -2;
    public static final byte c = -36;
    public static final byte d = -70;
    public static final byte e = -17;
    public static byte[] g;
    public static final byte[] f = {-2, -36, -70};
    public static int h = 0;
    public static final char[] i = "0123456789ABCDEF".toCharArray();

    private static int a(byte[] bArr, int i2, int i3) {
        int length = bArr.length;
        while (i2 < length) {
            if (bArr[i2] == -2) {
                int i4 = length - i2;
                byte[] bArr2 = f;
                if (i4 < bArr2.length) {
                    b(bArr, i2, i4);
                    return -1;
                }
                int length2 = bArr2.length;
                byte[] bArr3 = new byte[length2];
                System.arraycopy(bArr, i2, bArr3, 0, length2);
                if (!Arrays.equals(bArr3, bArr2)) {
                    continue;
                } else {
                    if (i4 <= bArr2.length + 4) {
                        b(bArr, i2, i4);
                        return -1;
                    }
                    int length3 = bArr2.length + i2;
                    byte[] bArr4 = new byte[2];
                    System.arraycopy(bArr, length3 + 2, bArr4, 0, 2);
                    int iBytesToInt = mj1.bytesToInt(bArr4[0], bArr4[1]);
                    if (iBytesToInt > i3 - 8) {
                        n48.e(a, "findPacketData", oc2.formatString("data length[%d] over MAX_RECEIVE_MTU[%d], cast away", Integer.valueOf(iBytesToInt), Integer.valueOf(i3)));
                    } else {
                        if (i4 <= bArr2.length + 4 + iBytesToInt) {
                            int i5 = length - length3;
                            byte[] bArr5 = new byte[i5];
                            System.arraycopy(bArr, length3, bArr5, 0, i5);
                            int iA = a(bArr5, 0, i3);
                            String str = a;
                            n48.i(str, "findPacketData", "check left data, index = " + iA);
                            if (iA < bArr2.length) {
                                b(bArr, i2, i4);
                                return -1;
                            }
                            int i6 = length3 + iA;
                            n48.w(str, "findPacketData", "found headIndex = " + i6);
                            return i6;
                        }
                        if (bArr[length3 + 4 + iBytesToInt] == -17) {
                            return length3;
                        }
                    }
                    i2 = length3 - 1;
                }
            }
            i2++;
        }
        return -1;
    }

    private static byte[] b(byte[] bArr) {
        int length = bArr.length;
        int i2 = h;
        if (i2 <= 0) {
            return (byte[]) bArr.clone();
        }
        byte[] bArr2 = new byte[i2 + length];
        System.arraycopy(g, 0, bArr2, 0, i2);
        System.arraycopy(bArr, 0, bArr2, h, length);
        h = 0;
        return bArr2;
    }

    private static zq0 c(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int i2 = 4;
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
                i2 = 5;
            }
            zq0Var.setOpCodeSn(mj1.byteToInt(bArr[i2]));
            int i3 = i2 + 1;
            if (iByteToInt == 1) {
                zq0Var.setXmOpCode(mj1.byteToInt(bArr[i3]));
                i3 = i2 + 2;
            }
            int i4 = iBytesToInt - (i3 - 4);
            byte[] bArr2 = new byte[i4];
            System.arraycopy(bArr, i3, bArr2, 0, i4);
            zq0Var.setParamData(bArr2);
            n48.d(a, "parsePacketData", oc2.formatString("packet type : %d, opCode : %d, sn :%d", Integer.valueOf(zq0Var.getType()), Integer.valueOf(zq0Var.getOpCode()), Integer.valueOf(zq0Var.getOpCodeSn())));
        }
        return zq0Var;
    }

    public static zq0 convert2BasePacket(sb2 sb2Var, int i2) {
        if (sb2Var == null) {
            return null;
        }
        int i3 = 0;
        boolean z = i2 == 1;
        int type = sb2Var.getType();
        if (z && (type == 2 || type == 3)) {
            i3 = 1;
        }
        zq0 status = new zq0().setType(i2).setHasResponse(i3).setOpCode(sb2Var.getId()).setOpCodeSn(sb2Var.getOpCodeSn()).setStatus(sb2Var.getStatus());
        int length = z ? 1 : 2;
        if (sb2Var.getParam() != null) {
            if (status.getOpCode() == 1) {
                status.setXmOpCode(sb2Var.getParam().getXmOpCode());
                length++;
            }
            byte[] paramData = sb2Var.getParam().getParamData();
            if (paramData != null && paramData.length > 0) {
                status.setParamData(paramData);
                length += paramData.length;
            }
        }
        status.setParamLen(length);
        return status;
    }

    public static sb2 convert2Command(zq0 zq0Var, sb2 sb2Var) {
        if (zq0Var == null) {
            return null;
        }
        sb2 sb2VarA = a(zq0Var, sb2Var);
        return sb2VarA != null ? sb2VarA : new q7d().parseDataToCmd(zq0Var, sb2Var);
    }

    public static int convertVersionByString(String str) {
        if (!TextUtils.isEmpty(str)) {
            n48.i(a, "convertVersionByString", "version = " + str);
            String[] strArrSplit = str.replace(b15.X4, "").replace("v", "").split("\\.");
            int length = strArrSplit.length;
            int[] iArr = new int[length];
            for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                String str2 = strArrSplit[i2];
                if (TextUtils.isDigitsOnly(str2)) {
                    iArr[i2] = Integer.parseInt(str2);
                }
            }
            if (length == 4) {
                byte[] booleanArray = mj1.getBooleanArray((byte) iArr[0]);
                byte[] booleanArray2 = mj1.getBooleanArray((byte) iArr[1]);
                byte[] bArr = new byte[8];
                System.arraycopy(booleanArray, 4, bArr, 0, 4);
                System.arraycopy(booleanArray2, 4, bArr, 4, 4);
                byte bA = (byte) a(bArr);
                byte[] booleanArray3 = mj1.getBooleanArray((byte) iArr[2]);
                byte[] booleanArray4 = mj1.getBooleanArray((byte) iArr[3]);
                byte[] bArr2 = new byte[8];
                System.arraycopy(booleanArray3, 4, bArr2, 0, 4);
                System.arraycopy(booleanArray4, 4, bArr2, 4, 4);
                byte bA2 = (byte) a(bArr2);
                n48.i(a, "convertVersionByString", "versionCode : 0, heightValue : " + mj1.byte2HexStr(bArr) + ", lowValue : " + mj1.byte2HexStr(bArr2));
                return mj1.bytesToInt(bA, bA2);
            }
        }
        return 0;
    }

    public static ArrayList<zq0> findPacketData(BluetoothDevice bluetoothDevice, int i2, byte[] bArr) {
        return findPacketData(i2, bArr);
    }

    public static String hexDataCovetToAddress(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        if (bArr != null && bArr.length == 6) {
            for (int i2 = 0; i2 < bArr.length; i2++) {
                char[] cArr = i;
                sb.append(cArr[(bArr[i2] & 255) >> 4]);
                sb.append(cArr[bArr[i2] & 15]);
                if (i2 != bArr.length - 1) {
                    sb.append(j9h.c);
                }
            }
        }
        return sb.toString();
    }

    public static byte[] packSendBasePacket(zq0 zq0Var) {
        int i2;
        int i3;
        if (zq0Var == null) {
            return null;
        }
        int paramLen = zq0Var.getParamLen();
        int i4 = paramLen + 4;
        byte[] bArr = new byte[paramLen + 8];
        byte[] bArr2 = new byte[i4];
        byte[] bArr3 = new byte[2];
        if (zq0Var.getType() == 1) {
            bArr3[0] = (byte) (bArr3[0] | 128);
        }
        if (zq0Var.getHasResponse() == 1) {
            bArr3[0] = (byte) (bArr3[0] | 64);
        }
        bArr3[1] = (byte) zq0Var.getOpCode();
        byte[] bArrInt2byte2 = mj1.int2byte2(paramLen);
        byte[] bArr4 = new byte[paramLen];
        byte[] bArr5 = {(byte) zq0Var.getStatus()};
        byte[] bArr6 = {(byte) zq0Var.getOpCodeSn()};
        if (zq0Var.getType() == 1) {
            System.arraycopy(bArr6, 0, bArr4, 0, 1);
            if (zq0Var.getOpCode() == 1) {
                System.arraycopy(new byte[]{(byte) zq0Var.getXmOpCode()}, 0, bArr4, 1, 1);
                i2 = 2;
            } else {
                i2 = 1;
            }
            if (zq0Var.getParamData() != null && zq0Var.getParamData().length >= (i3 = paramLen - i2)) {
                System.arraycopy(zq0Var.getParamData(), 0, bArr4, i2, i3);
                i2 += i3;
            }
        } else {
            System.arraycopy(bArr5, 0, bArr4, 0, 1);
            System.arraycopy(bArr6, 0, bArr4, 1, 1);
            if (zq0Var.getOpCode() == 1) {
                System.arraycopy(new byte[]{(byte) zq0Var.getXmOpCode()}, 0, bArr4, 2, 1);
                i2 = 3;
            } else {
                i2 = 2;
            }
            if (zq0Var.getParamData() != null) {
                i3 = paramLen - i2;
                System.arraycopy(zq0Var.getParamData(), 0, bArr4, i2, i3);
                i2 += i3;
            }
        }
        if (i2 != paramLen) {
            n48.e(a, "packSendBasePacket", "param data is error. index : " + i2 + ", paramLen : " + paramLen);
            return null;
        }
        System.arraycopy(bArr3, 0, bArr2, 0, 2);
        System.arraycopy(bArrInt2byte2, 0, bArr2, 2, 2);
        System.arraycopy(bArr4, 0, bArr2, 4, paramLen);
        System.arraycopy(new byte[]{-2, -36, -70}, 0, bArr, 0, 3);
        System.arraycopy(bArr2, 0, bArr, 3, i4);
        System.arraycopy(new byte[]{-17}, 0, bArr, paramLen + 7, 1);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.BIG_ENDIAN);
        return byteBufferWrap.array();
    }

    public static void parseNotifyADVInfo(t0b t0bVar, zq0 zq0Var) {
        byte[] paramData;
        if (zq0Var == null || (paramData = zq0Var.getParamData()) == null || paramData.length < 18) {
            return;
        }
        byte[] bArr = new byte[2];
        System.arraycopy(paramData, 0, bArr, 0, 2);
        int iBytesToInt = mj1.bytesToInt(bArr[0], bArr[1]);
        System.arraycopy(paramData, 2, bArr, 0, 2);
        int iBytesToInt2 = mj1.bytesToInt(bArr[0], bArr[1]);
        System.arraycopy(paramData, 4, bArr, 0, 2);
        int iBytesToInt3 = mj1.bytesToInt(bArr[0], bArr[1]);
        byte b2 = paramData[6];
        byte[] bArr2 = new byte[6];
        System.arraycopy(paramData, 7, bArr2, 0, 6);
        String strHexDataCovetToAddress = hexDataCovetToAddress(bArr2);
        int iByteToInt = mj1.byteToInt(paramData[13]);
        byte b3 = paramData[14];
        int i2 = (b3 >> 7) & 1;
        int i3 = b3 & 127;
        byte b4 = paramData[15];
        int i4 = (b4 >> 7) & 1;
        int i5 = b4 & 127;
        byte b5 = paramData[16];
        int i6 = (b5 >> 7) & 1;
        t0bVar.setVid(iBytesToInt).setUid(iBytesToInt2).setPid(iBytesToInt3).setDeviceType((b2 >> 4) & 255).setVersion(b2 & 15).setEdrAddr(strHexDataCovetToAddress).setAction(iByteToInt).setLeftCharging(i2 == 1).setLeftDeviceQuantity(i3).setRightCharging(i4 == 1).setRightDeviceQuantity(i5).setDeviceCharging(i6 == 1).setChargingBinQuantity(b5 & 127).setSeq(mj1.byteToInt(paramData[17]));
    }

    public static void parseTargetInfo(dyf dyfVar, zq0 zq0Var) {
        byte[] paramData = zq0Var.getParamData();
        if (paramData == null || paramData.length == 0) {
            return;
        }
        dyfVar.parse(paramData);
    }

    public static ArrayList<zq0> findPacketData(int i2, byte[] bArr) {
        if (i2 == 0 || bArr == null || bArr.length == 0) {
            return null;
        }
        ArrayList<zq0> arrayList = new ArrayList<>();
        byte[] bArrB = b(bArr);
        int length = bArrB.length;
        n48.d(a, "findPacketData", "data : " + mj1.byte2HexStr(bArrB));
        int i3 = 0;
        while (i3 < length) {
            int iA = a(bArrB, i3, i2);
            if (iA < f.length) {
                n48.w(a, "findPacketData", "not find head data : ");
                return arrayList;
            }
            n48.i(a, "findPacketData", "prefixIndex = " + iA);
            int iBytesToInt = mj1.bytesToInt(bArrB, iA + 2, 2);
            int i4 = iBytesToInt + 4;
            byte[] bArr2 = new byte[i4];
            System.arraycopy(bArrB, iA, bArr2, 0, i4);
            zq0 zq0VarC = c(bArr2);
            if (zq0VarC != null) {
                arrayList.add(zq0VarC);
            }
            i3 = iA + 4 + iBytesToInt + 1;
        }
        return arrayList;
    }

    private static void b(byte[] bArr, int i2, int i3) {
        if (bArr == null || bArr.length <= 0 || i2 < 0 || i3 <= 0 || i2 + i3 > bArr.length) {
            return;
        }
        byte[] bArr2 = new byte[i3];
        g = bArr2;
        System.arraycopy(bArr, i2, bArr2, 0, i3);
        h = i3;
    }

    private static sb2 a(zq0 zq0Var, sb2 sb2Var) {
        Map<Integer, xc7> validCommandList;
        xc7 xc7Var;
        if (zq0Var == null || (validCommandList = rb2.getValidCommandList()) == null || (xc7Var = validCommandList.get(Integer.valueOf(zq0Var.getOpCode()))) == null) {
            return null;
        }
        return xc7Var.parseDataToCmd(zq0Var, sb2Var);
    }

    private static int a(byte[] bArr) {
        if (bArr != null && bArr.length == 8) {
            StringBuilder sb = new StringBuilder();
            for (byte b2 : bArr) {
                sb.append(b2 & 255);
            }
            try {
                return Integer.valueOf(sb.toString(), 2).intValue();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return 0;
    }
}
