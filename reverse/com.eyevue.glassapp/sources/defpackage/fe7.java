package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class fe7 extends wwe {
    public static final a b = new a() { // from class: ee7
        @Override // fe7.a
        public final boolean evaluate(int i2, int i3, int i4, int i5, int i6) {
            return fe7.lambda$static$0(i2, i3, i4, i5, i6);
        }
    };
    public static final String c = "Id3Decoder";
    public static final int d = 4801587;
    public static final int e = 10;
    public static final int f = 128;
    public static final int g = 64;
    public static final int h = 32;
    public static final int i = 8;
    public static final int j = 4;
    public static final int k = 64;
    public static final int l = 2;
    public static final int m = 1;
    public static final int n = 0;
    public static final int o = 1;
    public static final int p = 2;
    public static final int q = 3;

    @l1b
    public final a a;

    public interface a {
        boolean evaluate(int i, int i2, int i3, int i4, int i5);
    }

    public static final class b {
        public final int a;
        public final boolean b;
        public final int c;

        public b(int i, boolean z, int i2) {
            this.a = i;
            this.b = z;
            this.c = i2;
        }
    }

    public fe7() {
        this(null);
    }

    private static byte[] copyOfRangeIfValid(byte[] bArr, int i2, int i3) {
        return i3 <= i2 ? x8h.f : Arrays.copyOfRange(bArr, i2, i3);
    }

    private static m10 decodeApicFrame(o0c o0cVar, int i2, int i3) {
        int iIndexOfZeroByte;
        String str;
        int unsignedByte = o0cVar.readUnsignedByte();
        Charset charset = getCharset(unsignedByte);
        int i4 = i2 - 1;
        byte[] bArr = new byte[i4];
        o0cVar.readBytes(bArr, 0, i4);
        if (i3 == 2) {
            str = "image/" + e80.toLowerCase(new String(bArr, 0, 3, StandardCharsets.ISO_8859_1));
            if ("image/jpg".equals(str)) {
                str = hfa.V0;
            }
            iIndexOfZeroByte = 2;
        } else {
            iIndexOfZeroByte = indexOfZeroByte(bArr, 0);
            String lowerCase = e80.toLowerCase(new String(bArr, 0, iIndexOfZeroByte, StandardCharsets.ISO_8859_1));
            if (lowerCase.indexOf(47) == -1) {
                str = "image/" + lowerCase;
            } else {
                str = lowerCase;
            }
        }
        int i5 = bArr[iIndexOfZeroByte + 1] & 255;
        int i6 = iIndexOfZeroByte + 2;
        int iIndexOfTerminator = indexOfTerminator(bArr, i6, unsignedByte);
        return new m10(str, new String(bArr, i6, iIndexOfTerminator - i6, charset), i5, copyOfRangeIfValid(bArr, iIndexOfTerminator + delimiterLength(unsignedByte), i4));
    }

    private static yz0 decodeBinaryFrame(o0c o0cVar, int i2, String str) {
        byte[] bArr = new byte[i2];
        o0cVar.readBytes(bArr, 0, i2);
        return new yz0(str, bArr);
    }

    private static dt1 decodeChapterFrame(o0c o0cVar, int i2, int i3, boolean z, int i4, @l1b a aVar) {
        int position = o0cVar.getPosition();
        int iIndexOfZeroByte = indexOfZeroByte(o0cVar.getData(), position);
        String str = new String(o0cVar.getData(), position, iIndexOfZeroByte - position, StandardCharsets.ISO_8859_1);
        o0cVar.setPosition(iIndexOfZeroByte + 1);
        int i5 = o0cVar.readInt();
        int i6 = o0cVar.readInt();
        long unsignedInt = o0cVar.readUnsignedInt();
        long j2 = unsignedInt == 4294967295L ? -1L : unsignedInt;
        long unsignedInt2 = o0cVar.readUnsignedInt();
        long j3 = unsignedInt2 == 4294967295L ? -1L : unsignedInt2;
        ArrayList arrayList = new ArrayList();
        int i7 = position + i2;
        while (o0cVar.getPosition() < i7) {
            ge7 ge7VarDecodeFrame = decodeFrame(i3, o0cVar, z, i4, aVar);
            if (ge7VarDecodeFrame != null) {
                arrayList.add(ge7VarDecodeFrame);
            }
        }
        return new dt1(str, i5, i6, j2, j3, (ge7[]) arrayList.toArray(new ge7[0]));
    }

    private static et1 decodeChapterTOCFrame(o0c o0cVar, int i2, int i3, boolean z, int i4, @l1b a aVar) {
        int position = o0cVar.getPosition();
        int iIndexOfZeroByte = indexOfZeroByte(o0cVar.getData(), position);
        String str = new String(o0cVar.getData(), position, iIndexOfZeroByte - position, StandardCharsets.ISO_8859_1);
        o0cVar.setPosition(iIndexOfZeroByte + 1);
        int unsignedByte = o0cVar.readUnsignedByte();
        boolean z2 = (unsignedByte & 2) != 0;
        boolean z3 = (unsignedByte & 1) != 0;
        int unsignedByte2 = o0cVar.readUnsignedByte();
        String[] strArr = new String[unsignedByte2];
        for (int i5 = 0; i5 < unsignedByte2; i5++) {
            int position2 = o0cVar.getPosition();
            int iIndexOfZeroByte2 = indexOfZeroByte(o0cVar.getData(), position2);
            strArr[i5] = new String(o0cVar.getData(), position2, iIndexOfZeroByte2 - position2, StandardCharsets.ISO_8859_1);
            o0cVar.setPosition(iIndexOfZeroByte2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i6 = position + i2;
        while (o0cVar.getPosition() < i6) {
            ge7 ge7VarDecodeFrame = decodeFrame(i3, o0cVar, z, i4, aVar);
            if (ge7VarDecodeFrame != null) {
                arrayList.add(ge7VarDecodeFrame);
            }
        }
        return new et1(str, z2, z3, strArr, (ge7[]) arrayList.toArray(new ge7[0]));
    }

    @l1b
    private static zb2 decodeCommentFrame(o0c o0cVar, int i2) {
        if (i2 < 4) {
            return null;
        }
        int unsignedByte = o0cVar.readUnsignedByte();
        Charset charset = getCharset(unsignedByte);
        byte[] bArr = new byte[3];
        o0cVar.readBytes(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i3 = i2 - 4;
        byte[] bArr2 = new byte[i3];
        o0cVar.readBytes(bArr2, 0, i3);
        int iIndexOfTerminator = indexOfTerminator(bArr2, 0, unsignedByte);
        String str2 = new String(bArr2, 0, iIndexOfTerminator, charset);
        int iDelimiterLength = iIndexOfTerminator + delimiterLength(unsignedByte);
        return new zb2(str, str2, decodeStringIfValid(bArr2, iDelimiterLength, indexOfTerminator(bArr2, iDelimiterLength, unsignedByte), charset));
    }

    /* JADX WARN: Code duplicated, block: B:137:0x019b  */
    /* JADX WARN: Code duplicated, block: B:144:0x01ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:145:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:150:0x01c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:151:0x01c8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:155:0x01de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:156:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:161:0x01ed A[Catch: all -> 0x011f, Exception -> 0x0122, OutOfMemoryError -> 0x0125, TRY_LEAVE, TryCatch #2 {Exception -> 0x0122, OutOfMemoryError -> 0x0125, all -> 0x011f, blocks: (B:91:0x0119, B:99:0x012a, B:106:0x0140, B:108:0x0148, B:116:0x0162, B:125:0x017a, B:136:0x0195, B:143:0x01a7, B:149:0x01b6, B:154:0x01ce, B:160:0x01e8, B:161:0x01ed), top: B:171:0x010f }] */
    @l1b
    private static ge7 decodeFrame(int i2, o0c o0cVar, boolean z, int i3, @l1b a aVar) {
        int unsignedIntToInt;
        int i4;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        ge7 ge7VarDecodeBinaryFrame;
        int unsignedByte = o0cVar.readUnsignedByte();
        int unsignedByte2 = o0cVar.readUnsignedByte();
        int unsignedByte3 = o0cVar.readUnsignedByte();
        int unsignedByte4 = i2 >= 3 ? o0cVar.readUnsignedByte() : 0;
        if (i2 == 4) {
            unsignedIntToInt = o0cVar.readUnsignedIntToInt();
            if (!z) {
                unsignedIntToInt = (((unsignedIntToInt >> 24) & 255) << 21) | (unsignedIntToInt & 255) | (((unsignedIntToInt >> 8) & 255) << 7) | (((unsignedIntToInt >> 16) & 255) << 14);
            }
        } else {
            unsignedIntToInt = i2 == 3 ? o0cVar.readUnsignedIntToInt() : o0cVar.readUnsignedInt24();
        }
        int iRemoveUnsynchronization = unsignedIntToInt;
        int unsignedShort = i2 >= 3 ? o0cVar.readUnsignedShort() : 0;
        ge7 ge7Var = null;
        if (unsignedByte == 0 && unsignedByte2 == 0 && unsignedByte3 == 0 && unsignedByte4 == 0 && iRemoveUnsynchronization == 0 && unsignedShort == 0) {
            o0cVar.setPosition(o0cVar.limit());
            return null;
        }
        int position = o0cVar.getPosition() + iRemoveUnsynchronization;
        if (position > o0cVar.limit()) {
            q49.w(c, "Frame size exceeds remaining tag data");
            o0cVar.setPosition(o0cVar.limit());
            return null;
        }
        if (aVar != null) {
            i4 = position;
            if (!aVar.evaluate(i2, unsignedByte, unsignedByte2, unsignedByte3, unsignedByte4)) {
                o0cVar.setPosition(i4);
                return null;
            }
        } else {
            i4 = position;
        }
        if (i2 == 3) {
            boolean z7 = (unsignedShort & 128) != 0;
            z4 = (unsignedShort & 64) != 0;
            z6 = z7;
            z5 = false;
            z3 = (unsignedShort & 32) != 0;
            z2 = z6;
        } else if (i2 == 4) {
            z3 = (unsignedShort & 64) != 0;
            boolean z8 = (unsignedShort & 8) != 0;
            boolean z9 = (unsignedShort & 4) != 0;
            z5 = (unsignedShort & 2) != 0;
            z6 = (unsignedShort & 1) != 0;
            z2 = z8;
            z4 = z9;
        } else {
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = false;
        }
        if (z2 || z4) {
            q49.w(c, "Skipping unsupported compressed or encrypted frame");
            o0cVar.setPosition(i4);
            return null;
        }
        if (z3) {
            iRemoveUnsynchronization--;
            o0cVar.skipBytes(1);
        }
        if (z6) {
            iRemoveUnsynchronization -= 4;
            o0cVar.skipBytes(4);
        }
        if (z5) {
            iRemoveUnsynchronization = removeUnsynchronization(o0cVar, iRemoveUnsynchronization);
        }
        try {
            if (unsignedByte == 84 && unsignedByte2 == 88 && unsignedByte3 == 88 && (i2 == 2 || unsignedByte4 == 88)) {
                ge7VarDecodeBinaryFrame = decodeTxxxFrame(o0cVar, iRemoveUnsynchronization);
            } else if (unsignedByte == 84) {
                ge7VarDecodeBinaryFrame = decodeTextInformationFrame(o0cVar, iRemoveUnsynchronization, getFrameId(i2, unsignedByte, unsignedByte2, unsignedByte3, unsignedByte4));
            } else if (unsignedByte == 87 && unsignedByte2 == 88 && unsignedByte3 == 88 && (i2 == 2 || unsignedByte4 == 88)) {
                ge7VarDecodeBinaryFrame = decodeWxxxFrame(o0cVar, iRemoveUnsynchronization);
            } else if (unsignedByte == 87) {
                ge7VarDecodeBinaryFrame = decodeUrlLinkFrame(o0cVar, iRemoveUnsynchronization, getFrameId(i2, unsignedByte, unsignedByte2, unsignedByte3, unsignedByte4));
            } else if (unsignedByte == 80 && unsignedByte2 == 82 && unsignedByte3 == 73 && unsignedByte4 == 86) {
                ge7VarDecodeBinaryFrame = decodePrivFrame(o0cVar, iRemoveUnsynchronization);
            } else if (unsignedByte == 71 && unsignedByte2 == 69 && unsignedByte3 == 79 && (unsignedByte4 == 66 || i2 == 2)) {
                ge7VarDecodeBinaryFrame = decodeGeobFrame(o0cVar, iRemoveUnsynchronization);
            } else if (i2 == 2) {
                if (unsignedByte == 80 && unsignedByte2 == 73 && unsignedByte3 == 67) {
                    ge7VarDecodeBinaryFrame = decodeApicFrame(o0cVar, iRemoveUnsynchronization, i2);
                } else if (unsignedByte != 67 && unsignedByte2 == 79 && unsignedByte3 == 77 && (unsignedByte4 == 77 || i2 == 2)) {
                    ge7VarDecodeBinaryFrame = decodeCommentFrame(o0cVar, iRemoveUnsynchronization);
                } else if (unsignedByte != 67 && unsignedByte2 == 72 && unsignedByte3 == 65 && unsignedByte4 == 80) {
                    ge7VarDecodeBinaryFrame = decodeChapterFrame(o0cVar, iRemoveUnsynchronization, i2, z, i3, aVar);
                } else if (unsignedByte != 67 && unsignedByte2 == 84 && unsignedByte3 == 79 && unsignedByte4 == 67) {
                    ge7VarDecodeBinaryFrame = decodeChapterTOCFrame(o0cVar, iRemoveUnsynchronization, i2, z, i3, aVar);
                } else if (unsignedByte != 77 && unsignedByte2 == 76 && unsignedByte3 == 76 && unsignedByte4 == 84) {
                    ge7VarDecodeBinaryFrame = decodeMlltFrame(o0cVar, iRemoveUnsynchronization);
                } else {
                    ge7VarDecodeBinaryFrame = decodeBinaryFrame(o0cVar, iRemoveUnsynchronization, getFrameId(i2, unsignedByte, unsignedByte2, unsignedByte3, unsignedByte4));
                }
            } else if (unsignedByte == 65 && unsignedByte2 == 80 && unsignedByte3 == 73 && unsignedByte4 == 67) {
                ge7VarDecodeBinaryFrame = decodeApicFrame(o0cVar, iRemoveUnsynchronization, i2);
            } else if (unsignedByte != 67) {
                if (unsignedByte != 67) {
                    if (unsignedByte != 67) {
                        if (unsignedByte != 77) {
                            ge7VarDecodeBinaryFrame = decodeBinaryFrame(o0cVar, iRemoveUnsynchronization, getFrameId(i2, unsignedByte, unsignedByte2, unsignedByte3, unsignedByte4));
                        } else {
                            ge7VarDecodeBinaryFrame = decodeBinaryFrame(o0cVar, iRemoveUnsynchronization, getFrameId(i2, unsignedByte, unsignedByte2, unsignedByte3, unsignedByte4));
                        }
                    } else if (unsignedByte != 77) {
                        ge7VarDecodeBinaryFrame = decodeBinaryFrame(o0cVar, iRemoveUnsynchronization, getFrameId(i2, unsignedByte, unsignedByte2, unsignedByte3, unsignedByte4));
                    } else {
                        ge7VarDecodeBinaryFrame = decodeBinaryFrame(o0cVar, iRemoveUnsynchronization, getFrameId(i2, unsignedByte, unsignedByte2, unsignedByte3, unsignedByte4));
                    }
                } else if (unsignedByte != 67) {
                    if (unsignedByte != 77) {
                        ge7VarDecodeBinaryFrame = decodeBinaryFrame(o0cVar, iRemoveUnsynchronization, getFrameId(i2, unsignedByte, unsignedByte2, unsignedByte3, unsignedByte4));
                    } else {
                        ge7VarDecodeBinaryFrame = decodeBinaryFrame(o0cVar, iRemoveUnsynchronization, getFrameId(i2, unsignedByte, unsignedByte2, unsignedByte3, unsignedByte4));
                    }
                } else if (unsignedByte != 77) {
                    ge7VarDecodeBinaryFrame = decodeBinaryFrame(o0cVar, iRemoveUnsynchronization, getFrameId(i2, unsignedByte, unsignedByte2, unsignedByte3, unsignedByte4));
                } else {
                    ge7VarDecodeBinaryFrame = decodeBinaryFrame(o0cVar, iRemoveUnsynchronization, getFrameId(i2, unsignedByte, unsignedByte2, unsignedByte3, unsignedByte4));
                }
            } else if (unsignedByte != 67) {
                if (unsignedByte != 67) {
                    if (unsignedByte != 77) {
                        ge7VarDecodeBinaryFrame = decodeBinaryFrame(o0cVar, iRemoveUnsynchronization, getFrameId(i2, unsignedByte, unsignedByte2, unsignedByte3, unsignedByte4));
                    } else {
                        ge7VarDecodeBinaryFrame = decodeBinaryFrame(o0cVar, iRemoveUnsynchronization, getFrameId(i2, unsignedByte, unsignedByte2, unsignedByte3, unsignedByte4));
                    }
                } else if (unsignedByte != 77) {
                    ge7VarDecodeBinaryFrame = decodeBinaryFrame(o0cVar, iRemoveUnsynchronization, getFrameId(i2, unsignedByte, unsignedByte2, unsignedByte3, unsignedByte4));
                } else {
                    ge7VarDecodeBinaryFrame = decodeBinaryFrame(o0cVar, iRemoveUnsynchronization, getFrameId(i2, unsignedByte, unsignedByte2, unsignedByte3, unsignedByte4));
                }
            } else if (unsignedByte != 67) {
                if (unsignedByte != 77) {
                    ge7VarDecodeBinaryFrame = decodeBinaryFrame(o0cVar, iRemoveUnsynchronization, getFrameId(i2, unsignedByte, unsignedByte2, unsignedByte3, unsignedByte4));
                } else {
                    ge7VarDecodeBinaryFrame = decodeBinaryFrame(o0cVar, iRemoveUnsynchronization, getFrameId(i2, unsignedByte, unsignedByte2, unsignedByte3, unsignedByte4));
                }
            } else if (unsignedByte != 77) {
                ge7VarDecodeBinaryFrame = decodeBinaryFrame(o0cVar, iRemoveUnsynchronization, getFrameId(i2, unsignedByte, unsignedByte2, unsignedByte3, unsignedByte4));
            } else {
                ge7VarDecodeBinaryFrame = decodeBinaryFrame(o0cVar, iRemoveUnsynchronization, getFrameId(i2, unsignedByte, unsignedByte2, unsignedByte3, unsignedByte4));
            }
            o0cVar.setPosition(i4);
            ge7Var = ge7VarDecodeBinaryFrame;
            e = null;
        } catch (Exception e2) {
            e = e2;
        } catch (OutOfMemoryError e3) {
            e = e3;
        } finally {
            o0cVar.setPosition(i4);
        }
        if (ge7Var == null) {
            q49.w(c, "Failed to decode frame: id=" + getFrameId(i2, unsignedByte, unsignedByte2, unsignedByte3, unsignedByte4) + ", frameSize=" + iRemoveUnsynchronization, e);
        }
        return ge7Var;
    }

    private static wq6 decodeGeobFrame(o0c o0cVar, int i2) {
        int unsignedByte = o0cVar.readUnsignedByte();
        Charset charset = getCharset(unsignedByte);
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        o0cVar.readBytes(bArr, 0, i3);
        int iIndexOfZeroByte = indexOfZeroByte(bArr, 0);
        String strNormalizeMimeType = hfa.normalizeMimeType(new String(bArr, 0, iIndexOfZeroByte, StandardCharsets.ISO_8859_1));
        int i4 = iIndexOfZeroByte + 1;
        int iIndexOfTerminator = indexOfTerminator(bArr, i4, unsignedByte);
        String strDecodeStringIfValid = decodeStringIfValid(bArr, i4, iIndexOfTerminator, charset);
        int iDelimiterLength = iIndexOfTerminator + delimiterLength(unsignedByte);
        int iIndexOfTerminator2 = indexOfTerminator(bArr, iDelimiterLength, unsignedByte);
        return new wq6(strNormalizeMimeType, strDecodeStringIfValid, decodeStringIfValid(bArr, iDelimiterLength, iIndexOfTerminator2, charset), copyOfRangeIfValid(bArr, iIndexOfTerminator2 + delimiterLength(unsignedByte), i3));
    }

    @l1b
    private static b decodeHeader(o0c o0cVar) {
        if (o0cVar.bytesLeft() < 10) {
            q49.w(c, "Data too short to be an ID3 tag");
            return null;
        }
        int unsignedInt24 = o0cVar.readUnsignedInt24();
        if (unsignedInt24 != 4801587) {
            q49.w(c, "Unexpected first three bytes of ID3 tag header: 0x" + String.format("%06X", Integer.valueOf(unsignedInt24)));
            return null;
        }
        int unsignedByte = o0cVar.readUnsignedByte();
        o0cVar.skipBytes(1);
        int unsignedByte2 = o0cVar.readUnsignedByte();
        int synchSafeInt = o0cVar.readSynchSafeInt();
        if (unsignedByte == 2) {
            if ((unsignedByte2 & 64) != 0) {
                q49.w(c, "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (unsignedByte == 3) {
            if ((unsignedByte2 & 64) != 0) {
                int i2 = o0cVar.readInt();
                o0cVar.skipBytes(i2);
                synchSafeInt -= i2 + 4;
            }
        } else {
            if (unsignedByte != 4) {
                q49.w(c, "Skipped ID3 tag with unsupported majorVersion=" + unsignedByte);
                return null;
            }
            if ((unsignedByte2 & 64) != 0) {
                int synchSafeInt2 = o0cVar.readSynchSafeInt();
                o0cVar.skipBytes(synchSafeInt2 - 4);
                synchSafeInt -= synchSafeInt2;
            }
            if ((unsignedByte2 & 16) != 0) {
                synchSafeInt -= 10;
            }
        }
        return new b(unsignedByte, unsignedByte < 4 && (unsignedByte2 & 128) != 0, synchSafeInt);
    }

    private static ega decodeMlltFrame(o0c o0cVar, int i2) {
        int unsignedShort = o0cVar.readUnsignedShort();
        int unsignedInt24 = o0cVar.readUnsignedInt24();
        int unsignedInt25 = o0cVar.readUnsignedInt24();
        int unsignedByte = o0cVar.readUnsignedByte();
        int unsignedByte2 = o0cVar.readUnsignedByte();
        n0c n0cVar = new n0c();
        n0cVar.reset(o0cVar);
        int i3 = ((i2 - 10) * 8) / (unsignedByte + unsignedByte2);
        int[] iArr = new int[i3];
        int[] iArr2 = new int[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            int bits = n0cVar.readBits(unsignedByte);
            int bits2 = n0cVar.readBits(unsignedByte2);
            iArr[i4] = bits;
            iArr2[i4] = bits2;
        }
        return new ega(unsignedShort, unsignedInt24, unsignedInt25, iArr, iArr2);
    }

    private static ouc decodePrivFrame(o0c o0cVar, int i2) {
        byte[] bArr = new byte[i2];
        o0cVar.readBytes(bArr, 0, i2);
        int iIndexOfZeroByte = indexOfZeroByte(bArr, 0);
        return new ouc(new String(bArr, 0, iIndexOfZeroByte, StandardCharsets.ISO_8859_1), copyOfRangeIfValid(bArr, iIndexOfZeroByte + 1, i2));
    }

    private static String decodeStringIfValid(byte[] bArr, int i2, int i3, Charset charset) {
        return (i3 <= i2 || i3 > bArr.length) ? "" : new String(bArr, i2, i3 - i2, charset);
    }

    @l1b
    private static l4g decodeTextInformationFrame(o0c o0cVar, int i2, String str) {
        if (i2 < 1) {
            return null;
        }
        int unsignedByte = o0cVar.readUnsignedByte();
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        o0cVar.readBytes(bArr, 0, i3);
        return new l4g(str, (String) null, decodeTextInformationFrameValues(bArr, unsignedByte, 0));
    }

    private static qk7<String> decodeTextInformationFrameValues(byte[] bArr, int i2, int i3) {
        if (i3 >= bArr.length) {
            return qk7.of("");
        }
        qk7.a aVarBuilder = qk7.builder();
        int iIndexOfTerminator = indexOfTerminator(bArr, i3, i2);
        while (i3 < iIndexOfTerminator) {
            aVarBuilder.add(new String(bArr, i3, iIndexOfTerminator - i3, getCharset(i2)));
            i3 = delimiterLength(i2) + iIndexOfTerminator;
            iIndexOfTerminator = indexOfTerminator(bArr, i3, i2);
        }
        qk7<String> qk7VarBuild = aVarBuilder.build();
        return qk7VarBuild.isEmpty() ? qk7.of("") : qk7VarBuild;
    }

    @l1b
    private static l4g decodeTxxxFrame(o0c o0cVar, int i2) {
        if (i2 < 1) {
            return null;
        }
        int unsignedByte = o0cVar.readUnsignedByte();
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        o0cVar.readBytes(bArr, 0, i3);
        int iIndexOfTerminator = indexOfTerminator(bArr, 0, unsignedByte);
        return new l4g("TXXX", new String(bArr, 0, iIndexOfTerminator, getCharset(unsignedByte)), decodeTextInformationFrameValues(bArr, unsignedByte, iIndexOfTerminator + delimiterLength(unsignedByte)));
    }

    private static o6h decodeUrlLinkFrame(o0c o0cVar, int i2, String str) {
        byte[] bArr = new byte[i2];
        o0cVar.readBytes(bArr, 0, i2);
        return new o6h(str, null, new String(bArr, 0, indexOfZeroByte(bArr, 0), StandardCharsets.ISO_8859_1));
    }

    @l1b
    private static o6h decodeWxxxFrame(o0c o0cVar, int i2) {
        if (i2 < 1) {
            return null;
        }
        int unsignedByte = o0cVar.readUnsignedByte();
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        o0cVar.readBytes(bArr, 0, i3);
        int iIndexOfTerminator = indexOfTerminator(bArr, 0, unsignedByte);
        String str = new String(bArr, 0, iIndexOfTerminator, getCharset(unsignedByte));
        int iDelimiterLength = iIndexOfTerminator + delimiterLength(unsignedByte);
        return new o6h("WXXX", str, decodeStringIfValid(bArr, iDelimiterLength, indexOfZeroByte(bArr, iDelimiterLength), StandardCharsets.ISO_8859_1));
    }

    private static int delimiterLength(int i2) {
        return (i2 == 0 || i2 == 3) ? 1 : 2;
    }

    private static Charset getCharset(int i2) {
        if (i2 == 1) {
            return StandardCharsets.UTF_16;
        }
        if (i2 != 2) {
            return i2 != 3 ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8;
        }
        return StandardCharsets.UTF_16BE;
    }

    private static String getFrameId(int i2, int i3, int i4, int i5, int i6) {
        return i2 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6));
    }

    private static int indexOfTerminator(byte[] bArr, int i2, int i3) {
        int iIndexOfZeroByte = indexOfZeroByte(bArr, i2);
        if (i3 == 0 || i3 == 3) {
            return iIndexOfZeroByte;
        }
        while (iIndexOfZeroByte < bArr.length - 1) {
            if ((iIndexOfZeroByte - i2) % 2 == 0 && bArr[iIndexOfZeroByte + 1] == 0) {
                return iIndexOfZeroByte;
            }
            iIndexOfZeroByte = indexOfZeroByte(bArr, iIndexOfZeroByte + 1);
        }
        return bArr.length;
    }

    private static int indexOfZeroByte(byte[] bArr, int i2) {
        while (i2 < bArr.length) {
            if (bArr[i2] == 0) {
                return i2;
            }
            i2++;
        }
        return bArr.length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$static$0(int i2, int i3, int i4, int i5, int i6) {
        return false;
    }

    private static int removeUnsynchronization(o0c o0cVar, int i2) {
        byte[] data = o0cVar.getData();
        int position = o0cVar.getPosition();
        int i3 = position;
        while (true) {
            int i4 = i3 + 1;
            if (i4 >= position + i2) {
                return i2;
            }
            if ((data[i3] & 255) == 255 && data[i4] == 0) {
                System.arraycopy(data, i3 + 2, data, i4, (i2 - (i3 - position)) - 2);
                i2--;
            }
            i3 = i4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007c A[PHI: r3
      0x007c: PHI (r3v16 int) = (r3v5 int), (r3v19 int) binds: [B:42:0x0089, B:33:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    private static boolean validateFrames(o0c o0cVar, int i2, int i3, boolean z) {
        int unsignedInt24;
        long unsignedInt25;
        int unsignedShort;
        int i4;
        int position = o0cVar.getPosition();
        while (true) {
            try {
                boolean z2 = true;
                if (o0cVar.bytesLeft() < i3) {
                    o0cVar.setPosition(position);
                    return true;
                }
                if (i2 >= 3) {
                    unsignedInt24 = o0cVar.readInt();
                    unsignedInt25 = o0cVar.readUnsignedInt();
                    unsignedShort = o0cVar.readUnsignedShort();
                } else {
                    unsignedInt24 = o0cVar.readUnsignedInt24();
                    unsignedInt25 = o0cVar.readUnsignedInt24();
                    unsignedShort = 0;
                }
                if (unsignedInt24 == 0 && unsignedInt25 == 0 && unsignedShort == 0) {
                    o0cVar.setPosition(position);
                    return true;
                }
                if (i2 == 4 && !z) {
                    if ((8421504 & unsignedInt25) != 0) {
                        o0cVar.setPosition(position);
                        return false;
                    }
                    unsignedInt25 = (((unsignedInt25 >> 24) & 255) << 21) | (unsignedInt25 & 255) | (((unsignedInt25 >> 8) & 255) << 7) | (((unsignedInt25 >> 16) & 255) << 14);
                }
                if (i2 == 4) {
                    i4 = (unsignedShort & 64) != 0 ? 1 : 0;
                    if ((unsignedShort & 1) == 0) {
                        z2 = false;
                    }
                } else if (i2 == 3) {
                    i4 = (unsignedShort & 32) != 0 ? 1 : 0;
                    if ((unsignedShort & 128) == 0) {
                        z2 = false;
                    }
                } else {
                    i4 = 0;
                    z2 = false;
                }
                if (z2) {
                    i4 += 4;
                }
                if (unsignedInt25 < i4) {
                    o0cVar.setPosition(position);
                    return false;
                }
                if (o0cVar.bytesLeft() < unsignedInt25) {
                    o0cVar.setPosition(position);
                    return false;
                }
                o0cVar.skipBytes((int) unsignedInt25);
            } catch (Throwable th) {
                o0cVar.setPosition(position);
                throw th;
            }
        }
    }

    @Override // defpackage.wwe
    @l1b
    public ada a(tda tdaVar, ByteBuffer byteBuffer) {
        return decode(byteBuffer.array(), byteBuffer.limit());
    }

    @l1b
    public ada decode(byte[] bArr, int i2) {
        ArrayList arrayList = new ArrayList();
        o0c o0cVar = new o0c(bArr, i2);
        b bVarDecodeHeader = decodeHeader(o0cVar);
        if (bVarDecodeHeader == null) {
            return null;
        }
        int position = o0cVar.getPosition();
        int i3 = bVarDecodeHeader.a == 2 ? 6 : 10;
        int iRemoveUnsynchronization = bVarDecodeHeader.c;
        if (bVarDecodeHeader.b) {
            iRemoveUnsynchronization = removeUnsynchronization(o0cVar, bVarDecodeHeader.c);
        }
        o0cVar.setLimit(position + iRemoveUnsynchronization);
        boolean z = false;
        if (!validateFrames(o0cVar, bVarDecodeHeader.a, i3, false)) {
            if (bVarDecodeHeader.a != 4 || !validateFrames(o0cVar, 4, i3, true)) {
                q49.w(c, "Failed to validate ID3 tag with majorVersion=" + bVarDecodeHeader.a);
                return null;
            }
            z = true;
        }
        while (o0cVar.bytesLeft() >= i3) {
            ge7 ge7VarDecodeFrame = decodeFrame(bVarDecodeHeader.a, o0cVar, z, i3, this.a);
            if (ge7VarDecodeFrame != null) {
                arrayList.add(ge7VarDecodeFrame);
            }
        }
        return new ada(arrayList);
    }

    public fe7(@l1b a aVar) {
        this.a = aVar;
    }
}
