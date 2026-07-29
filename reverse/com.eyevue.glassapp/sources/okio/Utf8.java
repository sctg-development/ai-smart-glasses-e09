package okio;

import com.arthenica.ffmpegkit.MediaInformation;
import defpackage.b15;
import defpackage.dza;
import defpackage.fb8;
import defpackage.gb8;
import defpackage.gm6;
import defpackage.p9f;
import defpackage.t08;
import defpackage.u0d;
import defpackage.u1h;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nUtf8.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Utf8.kt\nokio/Utf8\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,559:1\n397#1,9:563\n127#1:572\n406#1,20:574\n440#1,4:595\n127#1:599\n446#1,10:601\n127#1:611\n456#1,5:612\n127#1:617\n461#1,24:618\n500#1,4:643\n127#1:647\n506#1,2:649\n127#1:651\n510#1,10:652\n127#1:662\n520#1,5:663\n127#1:668\n525#1,5:669\n127#1:674\n530#1,28:675\n397#1,9:704\n127#1:713\n406#1,20:715\n440#1,4:736\n127#1:740\n446#1,10:742\n127#1:752\n456#1,5:753\n127#1:758\n461#1,24:759\n500#1,4:784\n127#1:788\n506#1,2:790\n127#1:792\n510#1,10:793\n127#1:803\n520#1,5:804\n127#1:809\n525#1,5:810\n127#1:815\n530#1,28:816\n127#1:844\n127#1:846\n127#1:848\n127#1:850\n127#1:852\n127#1:854\n127#1:856\n127#1:858\n127#1:860\n1#2:560\n74#3:561\n68#3:562\n74#3:573\n68#3:594\n74#3:600\n68#3:642\n74#3:648\n68#3:703\n74#3:714\n68#3:735\n74#3:741\n68#3:783\n74#3:789\n74#3:845\n74#3:847\n74#3:849\n74#3:851\n74#3:853\n74#3:855\n74#3:857\n74#3:859\n74#3:861\n*S KotlinDebug\n*F\n+ 1 Utf8.kt\nokio/Utf8\n*L\n228#1:563,9\n228#1:572\n228#1:574,20\n232#1:595,4\n232#1:599\n232#1:601,10\n232#1:611\n232#1:612,5\n232#1:617\n232#1:618,24\n236#1:643,4\n236#1:647\n236#1:649,2\n236#1:651\n236#1:652,10\n236#1:662\n236#1:663,5\n236#1:668\n236#1:669,5\n236#1:674\n236#1:675,28\n277#1:704,9\n277#1:713\n277#1:715,20\n281#1:736,4\n281#1:740\n281#1:742,10\n281#1:752\n281#1:753,5\n281#1:758\n281#1:759,24\n285#1:784,4\n285#1:788\n285#1:790,2\n285#1:792\n285#1:793,10\n285#1:803\n285#1:804,5\n285#1:809\n285#1:810,5\n285#1:815\n285#1:816,28\n405#1:844\n443#1:846\n455#1:848\n460#1:850\n503#1:852\n507#1:854\n519#1:856\n524#1:858\n529#1:860\n127#1:561\n226#1:562\n228#1:573\n230#1:594\n232#1:600\n234#1:642\n236#1:648\n275#1:703\n277#1:714\n279#1:735\n281#1:741\n283#1:783\n285#1:789\n405#1:845\n443#1:847\n455#1:849\n460#1:851\n503#1:853\n507#1:855\n519#1:857\n524#1:859\n529#1:861\n*E\n"})
@fb8(name = "Utf8")
public final class Utf8 {
    public static final int HIGH_SURROGATE_HEADER = 55232;
    public static final int LOG_SURROGATE_HEADER = 56320;
    public static final int MASK_2BYTES = 3968;
    public static final int MASK_3BYTES = -123008;
    public static final int MASK_4BYTES = 3678080;
    public static final byte REPLACEMENT_BYTE = 63;
    public static final char REPLACEMENT_CHARACTER = 65533;
    public static final int REPLACEMENT_CODE_POINT = 65533;

    public static final boolean isIsoControl(int i) {
        return (i >= 0 && i < 32) || (127 <= i && i < 160);
    }

    public static final boolean isUtf8Continuation(byte b) {
        return (b & b15.o7) == 128;
    }

    public static final int process2Utf8Bytes(@dza byte[] bArr, int i, int i2, @dza gm6<? super Integer, u1h> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "yield");
        int i3 = i + 1;
        Integer numValueOf = Integer.valueOf(REPLACEMENT_CODE_POINT);
        if (i2 <= i3) {
            gm6Var.invoke(numValueOf);
            return 1;
        }
        byte b = bArr[i];
        byte b2 = bArr[i3];
        if ((b2 & b15.o7) != 128) {
            gm6Var.invoke(numValueOf);
            return 1;
        }
        int i4 = (b2 ^ 3968) ^ (b << 6);
        if (i4 < 128) {
            gm6Var.invoke(numValueOf);
            return 2;
        }
        gm6Var.invoke(Integer.valueOf(i4));
        return 2;
    }

    public static final int process3Utf8Bytes(@dza byte[] bArr, int i, int i2, @dza gm6<? super Integer, u1h> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "yield");
        int i3 = i + 2;
        Integer numValueOf = Integer.valueOf(REPLACEMENT_CODE_POINT);
        if (i2 <= i3) {
            gm6Var.invoke(numValueOf);
            int i4 = i + 1;
            return (i2 <= i4 || (bArr[i4] & b15.o7) != 128) ? 1 : 2;
        }
        byte b = bArr[i];
        byte b2 = bArr[i + 1];
        if ((b2 & b15.o7) != 128) {
            gm6Var.invoke(numValueOf);
            return 1;
        }
        byte b3 = bArr[i3];
        if ((b3 & b15.o7) != 128) {
            gm6Var.invoke(numValueOf);
            return 2;
        }
        int i5 = ((b3 ^ (-123008)) ^ (b2 << 6)) ^ (b << 12);
        if (i5 < 2048) {
            gm6Var.invoke(numValueOf);
            return 3;
        }
        if (55296 > i5 || i5 >= 57344) {
            gm6Var.invoke(Integer.valueOf(i5));
            return 3;
        }
        gm6Var.invoke(numValueOf);
        return 3;
    }

    public static final int process4Utf8Bytes(@dza byte[] bArr, int i, int i2, @dza gm6<? super Integer, u1h> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "yield");
        int i3 = i + 3;
        Integer numValueOf = Integer.valueOf(REPLACEMENT_CODE_POINT);
        if (i2 <= i3) {
            gm6Var.invoke(numValueOf);
            int i4 = i + 1;
            if (i2 <= i4 || (bArr[i4] & b15.o7) != 128) {
                return 1;
            }
            int i5 = i + 2;
            return (i2 <= i5 || (bArr[i5] & b15.o7) != 128) ? 2 : 3;
        }
        byte b = bArr[i];
        byte b2 = bArr[i + 1];
        if ((b2 & b15.o7) != 128) {
            gm6Var.invoke(numValueOf);
            return 1;
        }
        byte b3 = bArr[i + 2];
        if ((b3 & b15.o7) != 128) {
            gm6Var.invoke(numValueOf);
            return 2;
        }
        byte b4 = bArr[i3];
        if ((b4 & b15.o7) != 128) {
            gm6Var.invoke(numValueOf);
            return 3;
        }
        int i6 = (((b4 ^ 3678080) ^ (b3 << 6)) ^ (b2 << 12)) ^ (b << 18);
        if (i6 > 1114111) {
            gm6Var.invoke(numValueOf);
            return 4;
        }
        if (55296 <= i6 && i6 < 57344) {
            gm6Var.invoke(numValueOf);
            return 4;
        }
        if (i6 < 65536) {
            gm6Var.invoke(numValueOf);
            return 4;
        }
        gm6Var.invoke(Integer.valueOf(i6));
        return 4;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    public static final void processUtf16Chars(@dza byte[] bArr, int i, int i2, @dza gm6<? super Character, u1h> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "yield");
        while (i < i2) {
            byte b = bArr[i];
            if (b >= 0) {
                gm6Var.invoke(Character.valueOf((char) b));
                i++;
                while (i < i2) {
                    byte b2 = bArr[i];
                    if (b2 < 0) {
                        break;
                    }
                    i++;
                    gm6Var.invoke(Character.valueOf((char) b2));
                }
            } else {
                int i3 = 2;
                if ((b >> 5) == -2) {
                    int i4 = i + 1;
                    if (i2 > i4) {
                        byte b3 = bArr[i4];
                        if ((b3 & b15.o7) == 128) {
                            int i5 = (b << 6) ^ (b3 ^ 3968);
                            gm6Var.invoke(Character.valueOf(i5 < 128 ? (char) REPLACEMENT_CODE_POINT : (char) i5));
                            u1h u1hVar = u1h.a;
                        }
                        i += i3;
                    }
                    gm6Var.invoke(Character.valueOf((char) REPLACEMENT_CODE_POINT));
                    u1h u1hVar2 = u1h.a;
                    i3 = 1;
                    i += i3;
                } else if ((b >> 4) == -2) {
                    int i6 = i + 2;
                    if (i2 <= i6) {
                        gm6Var.invoke(Character.valueOf((char) REPLACEMENT_CODE_POINT));
                        u1h u1hVar3 = u1h.a;
                        int i7 = i + 1;
                        if (i2 <= i7 || (bArr[i7] & b15.o7) != 128) {
                            i3 = 1;
                        }
                    } else {
                        byte b4 = bArr[i + 1];
                        if ((b4 & b15.o7) == 128) {
                            byte b5 = bArr[i6];
                            if ((b5 & b15.o7) == 128) {
                                int i8 = (b << 12) ^ ((b5 ^ (-123008)) ^ (b4 << 6));
                                gm6Var.invoke(Character.valueOf((i8 >= 2048 && (55296 > i8 || i8 >= 57344)) ? (char) i8 : (char) REPLACEMENT_CODE_POINT));
                                u1h u1hVar4 = u1h.a;
                                i3 = 3;
                            } else {
                                gm6Var.invoke(Character.valueOf((char) REPLACEMENT_CODE_POINT));
                                u1h u1hVar5 = u1h.a;
                            }
                        } else {
                            gm6Var.invoke(Character.valueOf((char) REPLACEMENT_CODE_POINT));
                            u1h u1hVar6 = u1h.a;
                            i3 = 1;
                        }
                    }
                    i += i3;
                } else if ((b >> 3) == -2) {
                    int i9 = i + 3;
                    if (i2 <= i9) {
                        gm6Var.invoke((char) 65533);
                        u1h u1hVar7 = u1h.a;
                        int i10 = i + 1;
                        if (i2 <= i10 || (bArr[i10] & b15.o7) != 128) {
                            i3 = 1;
                        } else {
                            int i11 = i + 2;
                            if (i2 > i11 && (bArr[i11] & b15.o7) == 128) {
                                i3 = 3;
                            }
                        }
                    } else {
                        byte b6 = bArr[i + 1];
                        if ((b6 & b15.o7) == 128) {
                            byte b7 = bArr[i + 2];
                            if ((b7 & b15.o7) == 128) {
                                byte b8 = bArr[i9];
                                if ((b8 & b15.o7) == 128) {
                                    int i12 = (b << 18) ^ (((b8 ^ 3678080) ^ (b7 << 6)) ^ (b6 << 12));
                                    if (i12 <= 1114111 && ((55296 > i12 || i12 >= 57344) && i12 >= 65536 && i12 != 65533)) {
                                        gm6Var.invoke(Character.valueOf((char) ((i12 >>> 10) + 55232)));
                                        gm6Var.invoke(Character.valueOf((char) ((i12 & 1023) + 56320)));
                                    } else {
                                        gm6Var.invoke((char) 65533);
                                    }
                                    u1h u1hVar8 = u1h.a;
                                    i3 = 4;
                                } else {
                                    gm6Var.invoke((char) 65533);
                                    u1h u1hVar9 = u1h.a;
                                    i3 = 3;
                                }
                            } else {
                                gm6Var.invoke((char) 65533);
                                u1h u1hVar10 = u1h.a;
                            }
                        } else {
                            gm6Var.invoke((char) 65533);
                            u1h u1hVar11 = u1h.a;
                            i3 = 1;
                        }
                    }
                    i += i3;
                } else {
                    gm6Var.invoke((char) 65533);
                    i++;
                }
            }
        }
    }

    public static final void processUtf8Bytes(@dza String str, int i, int i2, @dza gm6<? super Byte, u1h> gm6Var) {
        int i3;
        char cCharAt;
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(gm6Var, "yield");
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (t08.compare((int) cCharAt2, 128) < 0) {
                gm6Var.invoke(Byte.valueOf((byte) cCharAt2));
                i++;
                while (i < i2 && t08.compare((int) str.charAt(i), 128) < 0) {
                    gm6Var.invoke(Byte.valueOf((byte) str.charAt(i)));
                    i++;
                }
            } else {
                if (t08.compare((int) cCharAt2, 2048) < 0) {
                    gm6Var.invoke(Byte.valueOf((byte) ((cCharAt2 >> 6) | u0d.x)));
                    gm6Var.invoke(Byte.valueOf((byte) ((cCharAt2 & '?') | 128)));
                } else if (55296 > cCharAt2 || cCharAt2 >= 57344) {
                    gm6Var.invoke(Byte.valueOf((byte) ((cCharAt2 >> '\f') | 224)));
                    gm6Var.invoke(Byte.valueOf((byte) (((cCharAt2 >> 6) & 63) | 128)));
                    gm6Var.invoke(Byte.valueOf((byte) ((cCharAt2 & '?') | 128)));
                } else if (t08.compare((int) cCharAt2, 56319) > 0 || i2 <= (i3 = i + 1) || 56320 > (cCharAt = str.charAt(i3)) || cCharAt >= 57344) {
                    gm6Var.invoke((byte) 63);
                } else {
                    int iCharAt = ((cCharAt2 << '\n') + str.charAt(i3)) - 56613888;
                    gm6Var.invoke(Byte.valueOf((byte) ((iCharAt >> 18) | 240)));
                    gm6Var.invoke(Byte.valueOf((byte) (((iCharAt >> 12) & 63) | 128)));
                    gm6Var.invoke(Byte.valueOf((byte) (((iCharAt >> 6) & 63) | 128)));
                    gm6Var.invoke(Byte.valueOf((byte) ((iCharAt & 63) | 128)));
                    i += 2;
                }
                i++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0042  */
    public static final void processUtf8CodePoints(@dza byte[] bArr, int i, int i2, @dza gm6<? super Integer, u1h> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "yield");
        while (i < i2) {
            byte b = bArr[i];
            if (b >= 0) {
                gm6Var.invoke(Integer.valueOf(b));
                i++;
                while (i < i2) {
                    byte b2 = bArr[i];
                    if (b2 < 0) {
                        break;
                    }
                    i++;
                    gm6Var.invoke(Integer.valueOf(b2));
                }
            } else {
                int i3 = 2;
                if ((b >> 5) == -2) {
                    int i4 = i + 1;
                    if (i2 > i4) {
                        byte b3 = bArr[i4];
                        if ((b3 & b15.o7) == 128) {
                            int i5 = (b << 6) ^ (b3 ^ 3968);
                            gm6Var.invoke(i5 < 128 ? Integer.valueOf(REPLACEMENT_CODE_POINT) : Integer.valueOf(i5));
                            u1h u1hVar = u1h.a;
                        }
                        i += i3;
                    }
                    gm6Var.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                    u1h u1hVar2 = u1h.a;
                    i3 = 1;
                    i += i3;
                } else if ((b >> 4) == -2) {
                    int i6 = i + 2;
                    if (i2 <= i6) {
                        gm6Var.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                        u1h u1hVar3 = u1h.a;
                        int i7 = i + 1;
                        if (i2 <= i7 || (bArr[i7] & b15.o7) != 128) {
                            i3 = 1;
                        }
                    } else {
                        byte b4 = bArr[i + 1];
                        if ((b4 & b15.o7) == 128) {
                            byte b5 = bArr[i6];
                            if ((b5 & b15.o7) == 128) {
                                int i8 = (b << 12) ^ ((b5 ^ (-123008)) ^ (b4 << 6));
                                gm6Var.invoke((i8 >= 2048 && (55296 > i8 || i8 >= 57344)) ? Integer.valueOf(i8) : Integer.valueOf(REPLACEMENT_CODE_POINT));
                                u1h u1hVar4 = u1h.a;
                                i3 = 3;
                            } else {
                                gm6Var.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                                u1h u1hVar5 = u1h.a;
                            }
                        } else {
                            gm6Var.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                            u1h u1hVar6 = u1h.a;
                            i3 = 1;
                        }
                    }
                    i += i3;
                } else if ((b >> 3) == -2) {
                    int i9 = i + 3;
                    if (i2 <= i9) {
                        gm6Var.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                        u1h u1hVar7 = u1h.a;
                        int i10 = i + 1;
                        if (i2 <= i10 || (bArr[i10] & b15.o7) != 128) {
                            i3 = 1;
                        } else {
                            int i11 = i + 2;
                            if (i2 > i11 && (bArr[i11] & b15.o7) == 128) {
                                i3 = 3;
                            }
                        }
                    } else {
                        byte b6 = bArr[i + 1];
                        if ((b6 & b15.o7) == 128) {
                            byte b7 = bArr[i + 2];
                            if ((b7 & b15.o7) == 128) {
                                byte b8 = bArr[i9];
                                if ((b8 & b15.o7) == 128) {
                                    int i12 = (b << 18) ^ (((b8 ^ 3678080) ^ (b7 << 6)) ^ (b6 << 12));
                                    gm6Var.invoke((i12 <= 1114111 && (55296 > i12 || i12 >= 57344) && i12 >= 65536) ? Integer.valueOf(i12) : Integer.valueOf(REPLACEMENT_CODE_POINT));
                                    u1h u1hVar8 = u1h.a;
                                    i3 = 4;
                                } else {
                                    gm6Var.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                                    u1h u1hVar9 = u1h.a;
                                    i3 = 3;
                                }
                            } else {
                                gm6Var.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                                u1h u1hVar10 = u1h.a;
                            }
                        } else {
                            gm6Var.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                            u1h u1hVar11 = u1h.a;
                            i3 = 1;
                        }
                    }
                    i += i3;
                } else {
                    gm6Var.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                    i++;
                }
            }
        }
    }

    @fb8(name = MediaInformation.KEY_SIZE)
    @gb8
    public static final long size(@dza String str) {
        t08.checkNotNullParameter(str, "<this>");
        return size$default(str, 0, 0, 3, null);
    }

    public static /* synthetic */ long size$default(String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        return size(str, i, i2);
    }

    @fb8(name = MediaInformation.KEY_SIZE)
    @gb8
    public static final long size(@dza String str, int i) {
        t08.checkNotNullParameter(str, "<this>");
        return size$default(str, i, 0, 2, null);
    }

    @fb8(name = MediaInformation.KEY_SIZE)
    @gb8
    public static final long size(@dza String str, int i, int i2) {
        int i3;
        t08.checkNotNullParameter(str, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i).toString());
        }
        if (i2 >= i) {
            if (i2 > str.length()) {
                throw new IllegalArgumentException(("endIndex > string.length: " + i2 + " > " + str.length()).toString());
            }
            long j = 0;
            while (i < i2) {
                char cCharAt = str.charAt(i);
                if (cCharAt < 128) {
                    j++;
                } else {
                    if (cCharAt < 2048) {
                        i3 = 2;
                    } else if (cCharAt < 55296 || cCharAt > 57343) {
                        i3 = 3;
                    } else {
                        int i4 = i + 1;
                        char cCharAt2 = i4 < i2 ? str.charAt(i4) : (char) 0;
                        if (cCharAt > 56319 || cCharAt2 < 56320 || cCharAt2 > 57343) {
                            j++;
                            i = i4;
                        } else {
                            j += (long) 4;
                            i += 2;
                        }
                    }
                    j += (long) i3;
                }
                i++;
            }
            return j;
        }
        throw new IllegalArgumentException(("endIndex < beginIndex: " + i2 + " < " + i).toString());
    }
}
