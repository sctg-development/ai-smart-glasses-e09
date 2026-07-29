package defpackage;

import android.util.Pair;
import androidx.media3.common.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
@f4h
@nrf({"InlinedApi"})
public final class m42 {
    public static final int c = 1;
    public static final int d = 32;
    public static final int e = 15;
    public static final int f = 0;
    public static final String g = "s263";
    public static final String h = "avc1";
    public static final String i = "avc2";
    public static final String j = "vp09";
    public static final String k = "hev1";
    public static final String l = "hvc1";
    public static final String m = "av01";
    public static final String n = "mp4a";
    public static final String o = "ac-4";
    public static final String p = "iamf";
    public static final String r = "CodecSpecificDataUtil";
    public static final byte[] a = {0, 0, 0, 1};
    public static final String[] b = {"", b15.W4, "B", "C"};
    public static final Pattern q = Pattern.compile("^\\D?(\\d+)$");

    private m42() {
    }

    private static int ac4BitstreamAndPresentationVersionsToProfileConst(int i2, int i3) {
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    if (i3 == 1) {
                        return zn.f0;
                    }
                    if (i3 == 2) {
                        return zn.h0;
                    }
                }
            } else {
                if (i3 == 0) {
                    return 513;
                }
                if (i3 == 1) {
                    return 514;
                }
            }
        } else if (i3 == 0) {
            return 257;
        }
        return -1;
    }

    private static int ac4LevelNumberToConst(int i2) {
        if (i2 == 0) {
            return 1;
        }
        if (i2 == 1) {
            return 2;
        }
        if (i2 == 2) {
            return 4;
        }
        if (i2 != 3) {
            return i2 != 4 ? -1 : 16;
        }
        return 8;
    }

    private static int av1LevelNumberToConst(int i2) {
        switch (i2) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                return 16;
            case 5:
                return 32;
            case 6:
                return 64;
            case 7:
                return 128;
            case 8:
                return 256;
            case 9:
                return 512;
            case 10:
                return 1024;
            case 11:
                return 2048;
            case 12:
                return 4096;
            case 13:
                return 8192;
            case 14:
                return 16384;
            case 15:
                return 32768;
            case 16:
                return 65536;
            case 17:
                return 131072;
            case 18:
                return 262144;
            case 19:
                return 524288;
            case 20:
                return 1048576;
            case 21:
                return 2097152;
            case 22:
                return 4194304;
            case 23:
                return 8388608;
            default:
                return -1;
        }
    }

    private static int avcLevelNumberToConst(int i2) {
        switch (i2) {
            case 10:
                return 1;
            case 11:
                return 4;
            case 12:
                return 8;
            case 13:
                return 16;
            default:
                switch (i2) {
                    case 20:
                        return 32;
                    case 21:
                        return 64;
                    case 22:
                        return 128;
                    default:
                        switch (i2) {
                            case 30:
                                return 256;
                            case 31:
                                return 512;
                            case 32:
                                return 1024;
                            default:
                                switch (i2) {
                                    case 40:
                                        return 2048;
                                    case 41:
                                        return 4096;
                                    case 42:
                                        return 8192;
                                    default:
                                        switch (i2) {
                                            case 50:
                                                return 16384;
                                            case 51:
                                                return 32768;
                                            case 52:
                                                return 65536;
                                            default:
                                                return -1;
                                        }
                                }
                        }
                }
        }
    }

    private static int avcProfileNumberToConst(int i2) {
        if (i2 == 66) {
            return 1;
        }
        if (i2 == 77) {
            return 2;
        }
        if (i2 == 88) {
            return 4;
        }
        if (i2 == 100) {
            return 8;
        }
        if (i2 == 110) {
            return 16;
        }
        if (i2 != 122) {
            return i2 != 244 ? -1 : 64;
        }
        return 32;
    }

    public static String buildAvcCodecString(int i2, int i3, int i4) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
    }

    public static List<byte[]> buildCea708InitializationData(boolean z) {
        return Collections.singletonList(z ? new byte[]{1} : new byte[]{0});
    }

    public static String buildDolbyVisionCodecString(int i2, int i3) {
        if (i2 > 9) {
            return x8h.formatInvariant("dvh1.%02d.%02d", Integer.valueOf(i2), Integer.valueOf(i3));
        }
        return i2 > 8 ? x8h.formatInvariant("dvav.%02d.%02d", Integer.valueOf(i2), Integer.valueOf(i3)) : x8h.formatInvariant("dvhe.%02d.%02d", Integer.valueOf(i2), Integer.valueOf(i3));
    }

    public static byte[] buildDolbyVisionInitializationData(int i2, int i3) {
        int i4;
        int i5;
        byte[] bArr = new byte[24];
        if (i2 == 8) {
            i4 = 4;
            i5 = 0;
        } else if (i2 == 9) {
            i4 = 2;
            i5 = 1;
        } else {
            i4 = 0;
            i5 = 0;
        }
        bArr[0] = 1;
        bArr[1] = 0;
        byte b2 = (byte) ((i2 & 127) << 1);
        bArr[2] = b2;
        bArr[2] = (byte) ((b2 | ((i3 >> 5) & 1)) & 255);
        byte b3 = (byte) ((i3 & 31) << 3);
        bArr[3] = b3;
        byte b4 = (byte) (b3 | 4);
        bArr[3] = b4;
        byte b5 = b4;
        bArr[3] = b5;
        bArr[3] = (byte) (b5 | 1);
        byte b6 = (byte) (i4 << 4);
        bArr[4] = b6;
        bArr[4] = (byte) (b6 | (i5 << 2));
        return bArr;
    }

    public static String buildH263CodecString(int i2, int i3) {
        return x8h.formatInvariant("s263.%d.%d", Integer.valueOf(i2), Integer.valueOf(i3));
    }

    public static String buildHevcCodecString(int i2, boolean z, int i3, int i4, int[] iArr, int i5) {
        StringBuilder sb = new StringBuilder(x8h.formatInvariant("hvc1.%s%d.%X.%c%d", b[i2], Integer.valueOf(i3), Integer.valueOf(i4), Character.valueOf(z ? t2c.h : t2c.f), Integer.valueOf(i5)));
        int length = iArr.length;
        while (length > 0 && iArr[length - 1] == 0) {
            length--;
        }
        for (int i6 = 0; i6 < length; i6++) {
            sb.append(String.format(".%02X", Integer.valueOf(iArr[i6])));
        }
        return sb.toString();
    }

    public static String buildIamfCodecString(byte[] bArr) {
        o0c o0cVar = new o0c(bArr);
        o0cVar.skipLeb128();
        o0cVar.skipBytes(4);
        int unsignedByte = o0cVar.readUnsignedByte();
        int unsignedByte2 = o0cVar.readUnsignedByte();
        o0cVar.skipBytes(1);
        o0cVar.skipLeb128();
        o0cVar.skipLeb128();
        String string = o0cVar.readString(4);
        if (string.equals(n)) {
            o0cVar.skipLeb128();
            o0cVar.skipBytes(2);
            n0c n0cVar = new n0c();
            n0cVar.reset(o0cVar);
            int bits = n0cVar.readBits(5);
            if (bits == 31) {
                bits = n0cVar.readBits(6) + 32;
            }
            string = string + ".40." + bits;
        }
        return x8h.formatInvariant("iamf.%03X.%03X.%s", Integer.valueOf(unsignedByte), Integer.valueOf(unsignedByte2), string);
    }

    public static byte[] buildNalUnit(byte[] bArr, int i2, int i3) {
        byte[] bArr2 = a;
        byte[] bArr3 = new byte[bArr2.length + i3];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, i2, bArr3, bArr2.length, i3);
        return bArr3;
    }

    public static qk7<byte[]> buildVp9CodecPrivateInitializationData(byte b2, byte b3, byte b4, byte b5) {
        return qk7.of(new byte[]{1, 1, b2, 2, 1, b3, 3, 1, b4, 4, 1, b5});
    }

    public static int dolbyVisionConstantToLevelNumber(int i2) {
        int i3 = 1;
        if (i2 != 1) {
            i3 = 2;
            if (i2 != 2) {
                switch (i2) {
                    case 4:
                        return 3;
                    case 8:
                        return 4;
                    case 16:
                        return 5;
                    case 32:
                        return 6;
                    case 64:
                        return 7;
                    case 128:
                        return 8;
                    case 256:
                        return 9;
                    case 512:
                        return 10;
                    case 1024:
                        return 11;
                    case 2048:
                        return 12;
                    case 4096:
                        return 13;
                    default:
                        throw new IllegalArgumentException("Unknown Dolby Vision level: " + i2);
                }
            }
        }
        return i3;
    }

    public static int dolbyVisionConstantToProfileNumber(int i2) {
        if (i2 == 1) {
            return 0;
        }
        if (i2 == 2) {
            return 1;
        }
        if (i2 == 4) {
            return 2;
        }
        if (i2 == 8) {
            return 3;
        }
        if (i2 == 16) {
            return 4;
        }
        if (i2 == 32) {
            return 5;
        }
        if (i2 == 64) {
            return 6;
        }
        if (i2 == 128) {
            return 7;
        }
        if (i2 == 256) {
            return 8;
        }
        if (i2 == 512) {
            return 9;
        }
        if (i2 == 1024) {
            return 10;
        }
        throw new IllegalArgumentException("Unknown Dolby Vision profile: " + i2);
    }

    @l1b
    private static Integer dolbyVisionStringToLevel(@l1b String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
            case "01":
                return 1;
            case "02":
                return 2;
            case "03":
                return 4;
            case "04":
                return 8;
            case "05":
                return 16;
            case "06":
                return 32;
            case "07":
                return 64;
            case "08":
                return 128;
            case "09":
                return 256;
            case "10":
                return 512;
            case "11":
                return 1024;
            case "12":
                return 2048;
            case "13":
                return 4096;
            default:
                return null;
        }
    }

    @l1b
    private static Integer dolbyVisionStringToProfile(@l1b String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
            case "00":
                return 1;
            case "01":
                return 2;
            case "02":
                return 4;
            case "03":
                return 8;
            case "04":
                return 16;
            case "05":
                return 32;
            case "06":
                return 64;
            case "07":
                return 128;
            case "08":
                return 256;
            case "09":
                return 512;
            case "10":
                return 1024;
            default:
                return null;
        }
    }

    private static int findNalStartCode(byte[] bArr, int i2) {
        int length = bArr.length - a.length;
        while (i2 <= length) {
            if (isNalStartCode(bArr, i2)) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    @l1b
    private static Pair<Integer, Integer> getAacCodecProfileAndLevel(String str, String[] strArr) {
        int iMp4aAudioObjectTypeToProfile;
        if (strArr.length != 3) {
            q49.w(r, "Ignoring malformed MP4A codec string: " + str);
            return null;
        }
        try {
            if (hfa.H.equals(hfa.getMimeTypeFromMp4ObjectType(Integer.parseInt(strArr[1], 16))) && (iMp4aAudioObjectTypeToProfile = mp4aAudioObjectTypeToProfile(Integer.parseInt(strArr[2]))) != -1) {
                return new Pair<>(Integer.valueOf(iMp4aAudioObjectTypeToProfile), 0);
            }
        } catch (NumberFormatException unused) {
            q49.w(r, "Ignoring malformed MP4A codec string: " + str);
        }
        return null;
    }

    @l1b
    private static Pair<Integer, Integer> getAc4CodecProfileAndLevel(String str, String[] strArr) {
        if (strArr.length != 4) {
            q49.w(r, "Ignoring malformed AC-4 codec string: " + str);
            return null;
        }
        try {
            int i2 = Integer.parseInt(strArr[1]);
            int i3 = Integer.parseInt(strArr[2]);
            int i4 = Integer.parseInt(strArr[3]);
            int iAc4BitstreamAndPresentationVersionsToProfileConst = ac4BitstreamAndPresentationVersionsToProfileConst(i2, i3);
            if (iAc4BitstreamAndPresentationVersionsToProfileConst == -1) {
                q49.w(r, "Unknown AC-4 profile: " + i2 + "." + i3);
                return null;
            }
            int iAc4LevelNumberToConst = ac4LevelNumberToConst(i4);
            if (iAc4LevelNumberToConst != -1) {
                return new Pair<>(Integer.valueOf(iAc4BitstreamAndPresentationVersionsToProfileConst), Integer.valueOf(iAc4LevelNumberToConst));
            }
            q49.w(r, "Unknown AC-4 level: " + i4);
            return null;
        } catch (NumberFormatException unused) {
            q49.w(r, "Ignoring malformed AC-4 codec string: " + str);
            return null;
        }
    }

    @l1b
    private static Pair<Integer, Integer> getAv1ProfileAndLevel(String str, String[] strArr, @l1b l92 l92Var) {
        int i2;
        if (strArr.length < 4) {
            q49.w(r, "Ignoring malformed AV1 codec string: " + str);
            return null;
        }
        int i3 = 1;
        try {
            int i4 = Integer.parseInt(strArr[1]);
            int i5 = Integer.parseInt(strArr[2].substring(0, 2));
            int i6 = Integer.parseInt(strArr[3]);
            if (i4 != 0) {
                q49.w(r, "Unknown AV1 profile: " + i4);
                return null;
            }
            if (i6 != 8 && i6 != 10) {
                q49.w(r, "Unknown AV1 bit depth: " + i6);
                return null;
            }
            if (i6 != 8) {
                i3 = (l92Var == null || !(l92Var.d != null || (i2 = l92Var.c) == 7 || i2 == 6)) ? 2 : 4096;
            }
            int iAv1LevelNumberToConst = av1LevelNumberToConst(i5);
            if (iAv1LevelNumberToConst != -1) {
                return new Pair<>(Integer.valueOf(i3), Integer.valueOf(iAv1LevelNumberToConst));
            }
            q49.w(r, "Unknown AV1 level: " + i5);
            return null;
        } catch (NumberFormatException unused) {
            q49.w(r, "Ignoring malformed AV1 codec string: " + str);
            return null;
        }
    }

    @l1b
    private static Pair<Integer, Integer> getAvcProfileAndLevel(String str, String[] strArr) {
        int i2;
        int i3;
        if (strArr.length < 2) {
            q49.w(r, "Ignoring malformed AVC codec string: " + str);
            return null;
        }
        try {
            if (strArr[1].length() == 6) {
                i3 = Integer.parseInt(strArr[1].substring(0, 2), 16);
                i2 = Integer.parseInt(strArr[1].substring(4), 16);
            } else {
                if (strArr.length < 3) {
                    q49.w(r, "Ignoring malformed AVC codec string: " + str);
                    return null;
                }
                int i4 = Integer.parseInt(strArr[1]);
                i2 = Integer.parseInt(strArr[2]);
                i3 = i4;
            }
            int iAvcProfileNumberToConst = avcProfileNumberToConst(i3);
            if (iAvcProfileNumberToConst == -1) {
                q49.w(r, "Unknown AVC profile: " + i3);
                return null;
            }
            int iAvcLevelNumberToConst = avcLevelNumberToConst(i2);
            if (iAvcLevelNumberToConst != -1) {
                return new Pair<>(Integer.valueOf(iAvcProfileNumberToConst), Integer.valueOf(iAvcLevelNumberToConst));
            }
            q49.w(r, "Unknown AVC level: " + i2);
            return null;
        } catch (NumberFormatException unused) {
            q49.w(r, "Ignoring malformed AVC codec string: " + str);
            return null;
        }
    }

    @l1b
    public static Pair<Integer, Integer> getCodecProfileAndLevel(a aVar) {
        byte b2 = 0;
        String str = aVar.k;
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("\\.");
        if (hfa.x.equals(aVar.o)) {
            return getDolbyVisionProfileAndLevel(aVar.k, strArrSplit);
        }
        String str2 = strArrSplit[0];
        str2.hashCode();
        switch (str2.hashCode()) {
            case 2986313:
                if (!str2.equals(o)) {
                    b2 = -1;
                }
                break;
            case 3004662:
                b2 = !str2.equals(m) ? (byte) -1 : (byte) 1;
                break;
            case 3006243:
                b2 = !str2.equals(h) ? (byte) -1 : (byte) 2;
                break;
            case 3006244:
                b2 = !str2.equals(i) ? (byte) -1 : (byte) 3;
                break;
            case 3199032:
                b2 = !str2.equals(k) ? (byte) -1 : (byte) 4;
                break;
            case 3214780:
                b2 = !str2.equals(l) ? (byte) -1 : (byte) 5;
                break;
            case 3224753:
                b2 = !str2.equals(p) ? (byte) -1 : (byte) 6;
                break;
            case 3356560:
                b2 = !str2.equals(n) ? (byte) -1 : (byte) 7;
                break;
            case 3475740:
                b2 = !str2.equals(g) ? (byte) -1 : (byte) 8;
                break;
            case 3624515:
                b2 = !str2.equals(j) ? (byte) -1 : (byte) 9;
                break;
            default:
                b2 = -1;
                break;
        }
        switch (b2) {
            case 0:
                return getAc4CodecProfileAndLevel(aVar.k, strArrSplit);
            case 1:
                return getAv1ProfileAndLevel(aVar.k, strArrSplit, aVar.E);
            case 2:
            case 3:
                return getAvcProfileAndLevel(aVar.k, strArrSplit);
            case 4:
            case 5:
                return getHevcProfileAndLevel(aVar.k, strArrSplit, aVar.E);
            case 6:
                return getIamfCodecProfileAndLevel(aVar.k, strArrSplit);
            case 7:
                return getAacCodecProfileAndLevel(aVar.k, strArrSplit);
            case 8:
                return getH263ProfileAndLevel(aVar.k, strArrSplit);
            case 9:
                return getVp9ProfileAndLevel(aVar.k, strArrSplit);
            default:
                return null;
        }
    }

    @l1b
    private static Pair<Integer, Integer> getDolbyVisionProfileAndLevel(String str, String[] strArr) {
        if (strArr.length < 3) {
            q49.w(r, "Ignoring malformed Dolby Vision codec string: " + str);
            return null;
        }
        Matcher matcher = q.matcher(strArr[1]);
        if (!matcher.matches()) {
            q49.w(r, "Ignoring malformed Dolby Vision codec string: " + str);
            return null;
        }
        String strGroup = matcher.group(1);
        Integer numDolbyVisionStringToProfile = dolbyVisionStringToProfile(strGroup);
        if (numDolbyVisionStringToProfile == null) {
            q49.w(r, "Unknown Dolby Vision profile string: " + strGroup);
            return null;
        }
        String str2 = strArr[2];
        Integer numDolbyVisionStringToLevel = dolbyVisionStringToLevel(str2);
        if (numDolbyVisionStringToLevel != null) {
            return new Pair<>(numDolbyVisionStringToProfile, numDolbyVisionStringToLevel);
        }
        q49.w(r, "Unknown Dolby Vision level string: " + str2);
        return null;
    }

    private static Pair<Integer, Integer> getH263ProfileAndLevel(String str, String[] strArr) {
        Pair<Integer, Integer> pair = new Pair<>(1, 1);
        if (strArr.length < 3) {
            q49.w(r, "Ignoring malformed H263 codec string: " + str);
            return pair;
        }
        try {
            return new Pair<>(Integer.valueOf(Integer.parseInt(strArr[1])), Integer.valueOf(Integer.parseInt(strArr[2])));
        } catch (NumberFormatException unused) {
            q49.w(r, "Ignoring malformed H263 codec string: " + str);
            return pair;
        }
    }

    @l1b
    public static Pair<Integer, Integer> getHevcProfileAndLevel(String str, String[] strArr, @l1b l92 l92Var) {
        if (strArr.length < 4) {
            q49.w(r, "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        int i2 = 1;
        Matcher matcher = q.matcher(strArr[1]);
        if (!matcher.matches()) {
            q49.w(r, "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        String strGroup = matcher.group(1);
        if (!"1".equals(strGroup)) {
            i2 = 6;
            if (b15.Y4.equals(strGroup)) {
                i2 = (l92Var == null || l92Var.c != 6) ? 2 : 4096;
            } else if (!"6".equals(strGroup)) {
                q49.w(r, "Unknown HEVC profile string: " + strGroup);
                return null;
            }
        }
        String str2 = strArr[3];
        Integer numHevcCodecStringToProfileLevel = hevcCodecStringToProfileLevel(str2);
        if (numHevcCodecStringToProfileLevel != null) {
            return new Pair<>(Integer.valueOf(i2), numHevcCodecStringToProfileLevel);
        }
        q49.w(r, "Unknown HEVC level string: " + str2);
        return null;
    }

    @l1b
    private static Pair<Integer, Integer> getIamfCodecProfileAndLevel(String str, String[] strArr) {
        int i2 = 2;
        if (strArr.length < 4) {
            q49.w(r, "Ignoring malformed IAMF codec string: " + str);
            return null;
        }
        try {
            int i3 = 1 << (Integer.parseInt(strArr[1]) + 16);
            String str2 = strArr[3];
            str2.hashCode();
            switch (str2) {
                case "Opus":
                    i2 = 1;
                    break;
                case "fLaC":
                    i2 = 4;
                    break;
                case "ipcm":
                    i2 = 8;
                    break;
                case "mp4a":
                    break;
                default:
                    q49.w(r, "Ignoring unknown codec identifier for IAMF auxiliary profile: " + strArr[3]);
                    return null;
            }
            return new Pair<>(Integer.valueOf(i3 | 16777216 | i2), 0);
        } catch (NumberFormatException e2) {
            q49.w(r, "Ignoring malformed primary profile in IAMF codec string: " + strArr[1], e2);
            return null;
        }
    }

    public static Pair<Integer, Integer> getVideoResolutionFromMpeg4VideoConfig(byte[] bArr) {
        boolean z;
        o0c o0cVar = new o0c(bArr);
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = i3 + 3;
            if (i4 >= bArr.length) {
                z = false;
                break;
            }
            if (o0cVar.readUnsignedInt24() == 1 && (bArr[i4] & 240) == 32) {
                z = true;
                break;
            }
            o0cVar.setPosition(o0cVar.getPosition() - 2);
            i3++;
        }
        r80.checkArgument(z, "Invalid input: VOL not found.");
        n0c n0cVar = new n0c(bArr);
        n0cVar.skipBits((i3 + 4) * 8);
        n0cVar.skipBits(1);
        n0cVar.skipBits(8);
        if (n0cVar.readBit()) {
            n0cVar.skipBits(4);
            n0cVar.skipBits(3);
        }
        if (n0cVar.readBits(4) == 15) {
            n0cVar.skipBits(8);
            n0cVar.skipBits(8);
        }
        if (n0cVar.readBit()) {
            n0cVar.skipBits(2);
            n0cVar.skipBits(1);
            if (n0cVar.readBit()) {
                n0cVar.skipBits(79);
            }
        }
        r80.checkArgument(n0cVar.readBits(2) == 0, "Only supports rectangular video object layer shape.");
        r80.checkArgument(n0cVar.readBit());
        int bits = n0cVar.readBits(16);
        r80.checkArgument(n0cVar.readBit());
        if (n0cVar.readBit()) {
            r80.checkArgument(bits > 0);
            for (int i5 = bits - 1; i5 > 0; i5 >>= 1) {
                i2++;
            }
            n0cVar.skipBits(i2);
        }
        r80.checkArgument(n0cVar.readBit());
        int bits2 = n0cVar.readBits(13);
        r80.checkArgument(n0cVar.readBit());
        int bits3 = n0cVar.readBits(13);
        r80.checkArgument(n0cVar.readBit());
        n0cVar.skipBits(1);
        return Pair.create(Integer.valueOf(bits2), Integer.valueOf(bits3));
    }

    @l1b
    private static Pair<Integer, Integer> getVp9ProfileAndLevel(String str, String[] strArr) {
        if (strArr.length < 3) {
            q49.w(r, "Ignoring malformed VP9 codec string: " + str);
            return null;
        }
        try {
            int i2 = Integer.parseInt(strArr[1]);
            int i3 = Integer.parseInt(strArr[2]);
            int iVp9ProfileNumberToConst = vp9ProfileNumberToConst(i2);
            if (iVp9ProfileNumberToConst == -1) {
                q49.w(r, "Unknown VP9 profile: " + i2);
                return null;
            }
            int iVp9LevelNumberToConst = vp9LevelNumberToConst(i3);
            if (iVp9LevelNumberToConst != -1) {
                return new Pair<>(Integer.valueOf(iVp9ProfileNumberToConst), Integer.valueOf(iVp9LevelNumberToConst));
            }
            q49.w(r, "Unknown VP9 level: " + i3);
            return null;
        } catch (NumberFormatException unused) {
            q49.w(r, "Ignoring malformed VP9 codec string: " + str);
            return null;
        }
    }

    @l1b
    private static Integer hevcCodecStringToProfileLevel(@l1b String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
            case "H30":
                return 2;
            case "H60":
                return 8;
            case "H63":
                return 32;
            case "H90":
                return 128;
            case "H93":
                return 512;
            case "L30":
                return 1;
            case "L60":
                return 4;
            case "L63":
                return 16;
            case "L90":
                return 64;
            case "L93":
                return 256;
            case "H120":
                return 2048;
            case "H123":
                return 8192;
            case "H150":
                return 32768;
            case "H153":
                return 131072;
            case "H156":
                return 524288;
            case "H180":
                return 2097152;
            case "H183":
                return 8388608;
            case "H186":
                return 33554432;
            case "L120":
                return 1024;
            case "L123":
                return 4096;
            case "L150":
                return 16384;
            case "L153":
                return 65536;
            case "L156":
                return 262144;
            case "L180":
                return 1048576;
            case "L183":
                return 4194304;
            case "L186":
                return 16777216;
            default:
                return null;
        }
    }

    private static boolean isNalStartCode(byte[] bArr, int i2) {
        if (bArr.length - i2 <= a.length) {
            return false;
        }
        int i3 = 0;
        while (true) {
            byte[] bArr2 = a;
            if (i3 >= bArr2.length) {
                return true;
            }
            if (bArr[i2 + i3] != bArr2[i3]) {
                return false;
            }
            i3++;
        }
    }

    private static int mp4aAudioObjectTypeToProfile(int i2) {
        int i3 = 17;
        if (i2 != 17) {
            i3 = 20;
            if (i2 != 20) {
                i3 = 23;
                if (i2 != 23) {
                    i3 = 29;
                    if (i2 != 29) {
                        i3 = 39;
                        if (i2 != 39) {
                            i3 = 42;
                            if (i2 != 42) {
                                switch (i2) {
                                    case 1:
                                        return 1;
                                    case 2:
                                        return 2;
                                    case 3:
                                        return 3;
                                    case 4:
                                        return 4;
                                    case 5:
                                        return 5;
                                    case 6:
                                        return 6;
                                    default:
                                        return -1;
                                }
                            }
                        }
                    }
                }
            }
        }
        return i3;
    }

    public static Pair<Integer, Integer> parseAlacAudioSpecificConfig(byte[] bArr) {
        o0c o0cVar = new o0c(bArr);
        o0cVar.setPosition(9);
        int unsignedByte = o0cVar.readUnsignedByte();
        o0cVar.setPosition(20);
        return Pair.create(Integer.valueOf(o0cVar.readUnsignedIntToInt()), Integer.valueOf(unsignedByte));
    }

    public static boolean parseCea708InitializationData(List<byte[]> list) {
        return list.size() == 1 && list.get(0).length == 1 && list.get(0)[0] == 1;
    }

    @l1b
    public static byte[][] splitNalUnits(byte[] bArr) {
        if (!isNalStartCode(bArr, 0)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int iFindNalStartCode = 0;
        do {
            arrayList.add(Integer.valueOf(iFindNalStartCode));
            iFindNalStartCode = findNalStartCode(bArr, iFindNalStartCode + a.length);
        } while (iFindNalStartCode != -1);
        byte[][] bArr2 = new byte[arrayList.size()][];
        int i2 = 0;
        while (i2 < arrayList.size()) {
            int iIntValue = ((Integer) arrayList.get(i2)).intValue();
            int iIntValue2 = (i2 < arrayList.size() + (-1) ? ((Integer) arrayList.get(i2 + 1)).intValue() : bArr.length) - iIntValue;
            byte[] bArr3 = new byte[iIntValue2];
            System.arraycopy(bArr, iIntValue, bArr3, 0, iIntValue2);
            bArr2[i2] = bArr3;
            i2++;
        }
        return bArr2;
    }

    private static int vp9LevelNumberToConst(int i2) {
        if (i2 == 10) {
            return 1;
        }
        if (i2 == 11) {
            return 2;
        }
        if (i2 == 20) {
            return 4;
        }
        if (i2 == 21) {
            return 8;
        }
        if (i2 == 30) {
            return 16;
        }
        if (i2 == 31) {
            return 32;
        }
        if (i2 == 40) {
            return 64;
        }
        if (i2 == 41) {
            return 128;
        }
        if (i2 == 50) {
            return 256;
        }
        if (i2 == 51) {
            return 512;
        }
        switch (i2) {
            case 60:
                return 2048;
            case 61:
                return 4096;
            case 62:
                return 8192;
            default:
                return -1;
        }
    }

    private static int vp9ProfileNumberToConst(int i2) {
        if (i2 == 0) {
            return 1;
        }
        if (i2 == 1) {
            return 2;
        }
        if (i2 != 2) {
            return i2 != 3 ? -1 : 8;
        }
        return 4;
    }
}
