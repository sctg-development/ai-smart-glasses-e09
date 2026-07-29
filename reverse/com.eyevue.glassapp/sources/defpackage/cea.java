package defpackage;

import androidx.media3.common.a;

/* JADX INFO: loaded from: classes3.dex */
public final class cea {
    public static final int A = 1885823344;
    public static final int B = 1936683886;
    public static final int C = 1953919848;
    public static final int D = 757935405;
    public static final int E = 3;
    public static final int F = 169;
    public static final int G = 253;
    public static final String a = "MetadataUtil";
    public static final int b = 7233901;
    public static final int c = 7631467;
    public static final int d = 6516084;
    public static final int e = 6578553;
    public static final int f = 4280916;
    public static final int g = 7630703;
    public static final int h = 6384738;
    public static final int i = 6516589;
    public static final int j = 7828084;
    public static final int k = 7108978;
    public static final int l = 6776174;
    public static final int m = 1668249202;
    public static final int n = 1735291493;
    public static final int o = 6779504;
    public static final int p = 1684632427;
    public static final int q = 1953655662;
    public static final int r = 1953329263;
    public static final int s = 1668311404;
    public static final int t = 1631670868;
    public static final int u = 1936682605;
    public static final int v = 1936679276;
    public static final int w = 1936679282;
    public static final int x = 1936679265;
    public static final int y = 1936679791;
    public static final int z = 1920233063;

    private cea() {
    }

    @l1b
    public static dy9 findMdtaMetadataEntryWithKey(ada adaVar, String str) {
        for (int i2 = 0; i2 < adaVar.length(); i2++) {
            ada.a aVar = adaVar.get(i2);
            if (aVar instanceof dy9) {
                dy9 dy9Var = (dy9) aVar;
                if (dy9Var.a.equals(str)) {
                    return dy9Var;
                }
            }
        }
        return null;
    }

    @l1b
    private static zb2 parseCommentAttribute(int i2, o0c o0cVar) {
        int i3 = o0cVar.readInt();
        if (o0cVar.readInt() == 1684108385) {
            o0cVar.skipBytes(8);
            String nullTerminatedString = o0cVar.readNullTerminatedString(i3 - 16);
            return new zb2(ij1.n1, nullTerminatedString, nullTerminatedString);
        }
        q49.w(a, "Failed to parse comment attribute: " + pka.getBoxTypeString(i2));
        return null;
    }

    @l1b
    private static m10 parseCoverArt(o0c o0cVar) {
        String str;
        int i2 = o0cVar.readInt();
        if (o0cVar.readInt() != 1684108385) {
            q49.w(a, "Failed to parse cover art attribute");
            return null;
        }
        int fullBoxFlags = ya1.parseFullBoxFlags(o0cVar.readInt());
        if (fullBoxFlags == 13) {
            str = hfa.V0;
        } else {
            str = fullBoxFlags == 14 ? hfa.X0 : null;
        }
        if (str == null) {
            q49.w(a, "Unrecognized cover art flags: " + fullBoxFlags);
            return null;
        }
        o0cVar.skipBytes(4);
        int i3 = i2 - 16;
        byte[] bArr = new byte[i3];
        o0cVar.readBytes(bArr, 0, i3);
        return new m10(str, null, 3, bArr);
    }

    @l1b
    public static ada.a parseIlstElement(o0c o0cVar) {
        int position = o0cVar.getPosition() + o0cVar.readInt();
        int i2 = o0cVar.readInt();
        int i3 = (i2 >> 24) & 255;
        try {
            if (i3 == 169 || i3 == 253) {
                int i4 = 16777215 & i2;
                if (i4 == 6516084) {
                    zb2 commentAttribute = parseCommentAttribute(i2, o0cVar);
                    o0cVar.setPosition(position);
                    return commentAttribute;
                }
                if (i4 == 7233901 || i4 == 7631467) {
                    l4g textAttribute = parseTextAttribute(i2, "TIT2", o0cVar);
                    o0cVar.setPosition(position);
                    return textAttribute;
                }
                if (i4 == 6516589 || i4 == 7828084) {
                    l4g textAttribute2 = parseTextAttribute(i2, "TCOM", o0cVar);
                    o0cVar.setPosition(position);
                    return textAttribute2;
                }
                if (i4 == 6578553) {
                    l4g textAttribute3 = parseTextAttribute(i2, "TDRC", o0cVar);
                    o0cVar.setPosition(position);
                    return textAttribute3;
                }
                if (i4 == 4280916) {
                    l4g textAttribute4 = parseTextAttribute(i2, "TPE1", o0cVar);
                    o0cVar.setPosition(position);
                    return textAttribute4;
                }
                if (i4 == 7630703) {
                    l4g textAttribute5 = parseTextAttribute(i2, "TSSE", o0cVar);
                    o0cVar.setPosition(position);
                    return textAttribute5;
                }
                if (i4 == 6384738) {
                    l4g textAttribute6 = parseTextAttribute(i2, "TALB", o0cVar);
                    o0cVar.setPosition(position);
                    return textAttribute6;
                }
                if (i4 == 7108978) {
                    l4g textAttribute7 = parseTextAttribute(i2, "USLT", o0cVar);
                    o0cVar.setPosition(position);
                    return textAttribute7;
                }
                if (i4 == 6776174) {
                    l4g textAttribute8 = parseTextAttribute(i2, "TCON", o0cVar);
                    o0cVar.setPosition(position);
                    return textAttribute8;
                }
                if (i4 == 6779504) {
                    l4g textAttribute9 = parseTextAttribute(i2, "TIT1", o0cVar);
                    o0cVar.setPosition(position);
                    return textAttribute9;
                }
            } else {
                if (i2 == 1735291493) {
                    l4g standardGenreAttribute = parseStandardGenreAttribute(o0cVar);
                    o0cVar.setPosition(position);
                    return standardGenreAttribute;
                }
                if (i2 == 1684632427) {
                    l4g indexAndCountAttribute = parseIndexAndCountAttribute(i2, "TPOS", o0cVar);
                    o0cVar.setPosition(position);
                    return indexAndCountAttribute;
                }
                if (i2 == 1953655662) {
                    l4g indexAndCountAttribute2 = parseIndexAndCountAttribute(i2, "TRCK", o0cVar);
                    o0cVar.setPosition(position);
                    return indexAndCountAttribute2;
                }
                if (i2 == 1953329263) {
                    ge7 integerAttribute = parseIntegerAttribute(i2, "TBPM", o0cVar, true, false);
                    o0cVar.setPosition(position);
                    return integerAttribute;
                }
                if (i2 == 1668311404) {
                    ge7 integerAttribute2 = parseIntegerAttribute(i2, "TCMP", o0cVar, true, true);
                    o0cVar.setPosition(position);
                    return integerAttribute2;
                }
                if (i2 == 1668249202) {
                    m10 coverArt = parseCoverArt(o0cVar);
                    o0cVar.setPosition(position);
                    return coverArt;
                }
                if (i2 == 1631670868) {
                    l4g textAttribute10 = parseTextAttribute(i2, "TPE2", o0cVar);
                    o0cVar.setPosition(position);
                    return textAttribute10;
                }
                if (i2 == 1936682605) {
                    l4g textAttribute11 = parseTextAttribute(i2, "TSOT", o0cVar);
                    o0cVar.setPosition(position);
                    return textAttribute11;
                }
                if (i2 == 1936679276) {
                    l4g textAttribute12 = parseTextAttribute(i2, "TSOA", o0cVar);
                    o0cVar.setPosition(position);
                    return textAttribute12;
                }
                if (i2 == 1936679282) {
                    l4g textAttribute13 = parseTextAttribute(i2, "TSOP", o0cVar);
                    o0cVar.setPosition(position);
                    return textAttribute13;
                }
                if (i2 == 1936679265) {
                    l4g textAttribute14 = parseTextAttribute(i2, "TSO2", o0cVar);
                    o0cVar.setPosition(position);
                    return textAttribute14;
                }
                if (i2 == 1936679791) {
                    l4g textAttribute15 = parseTextAttribute(i2, "TSOC", o0cVar);
                    o0cVar.setPosition(position);
                    return textAttribute15;
                }
                if (i2 == 1920233063) {
                    ge7 integerAttribute3 = parseIntegerAttribute(i2, "ITUNESADVISORY", o0cVar, false, false);
                    o0cVar.setPosition(position);
                    return integerAttribute3;
                }
                if (i2 == 1885823344) {
                    ge7 integerAttribute4 = parseIntegerAttribute(i2, "ITUNESGAPLESS", o0cVar, false, true);
                    o0cVar.setPosition(position);
                    return integerAttribute4;
                }
                if (i2 == 1936683886) {
                    l4g textAttribute16 = parseTextAttribute(i2, "TVSHOWSORT", o0cVar);
                    o0cVar.setPosition(position);
                    return textAttribute16;
                }
                if (i2 == 1953919848) {
                    l4g textAttribute17 = parseTextAttribute(i2, "TVSHOW", o0cVar);
                    o0cVar.setPosition(position);
                    return textAttribute17;
                }
                if (i2 == 757935405) {
                    ge7 internalAttribute = parseInternalAttribute(o0cVar, position);
                    o0cVar.setPosition(position);
                    return internalAttribute;
                }
            }
            q49.d(a, "Skipped unknown metadata entry: " + pka.getBoxTypeString(i2));
            o0cVar.setPosition(position);
            return null;
        } catch (Throwable th) {
            o0cVar.setPosition(position);
            throw th;
        }
    }

    @l1b
    private static l4g parseIndexAndCountAttribute(int i2, String str, o0c o0cVar) {
        int i3 = o0cVar.readInt();
        if (o0cVar.readInt() == 1684108385 && i3 >= 22) {
            o0cVar.skipBytes(10);
            int unsignedShort = o0cVar.readUnsignedShort();
            if (unsignedShort > 0) {
                String str2 = "" + unsignedShort;
                int unsignedShort2 = o0cVar.readUnsignedShort();
                if (unsignedShort2 > 0) {
                    str2 = str2 + rc4.b + unsignedShort2;
                }
                return new l4g(str, (String) null, qk7.of(str2));
            }
        }
        q49.w(a, "Failed to parse index/count attribute: " + pka.getBoxTypeString(i2));
        return null;
    }

    @l1b
    private static ge7 parseIntegerAttribute(int i2, String str, o0c o0cVar, boolean z2, boolean z3) {
        int integerAttribute = parseIntegerAttribute(o0cVar);
        if (z3) {
            integerAttribute = Math.min(1, integerAttribute);
        }
        if (integerAttribute >= 0) {
            return z2 ? new l4g(str, (String) null, qk7.of(Integer.toString(integerAttribute))) : new zb2(ij1.n1, str, Integer.toString(integerAttribute));
        }
        q49.w(a, "Failed to parse uint8 attribute: " + pka.getBoxTypeString(i2));
        return null;
    }

    @l1b
    private static ge7 parseInternalAttribute(o0c o0cVar, int i2) {
        String nullTerminatedString = null;
        String nullTerminatedString2 = null;
        int i3 = -1;
        int i4 = -1;
        while (o0cVar.getPosition() < i2) {
            int position = o0cVar.getPosition();
            int i5 = o0cVar.readInt();
            int i6 = o0cVar.readInt();
            o0cVar.skipBytes(4);
            if (i6 == 1835360622) {
                nullTerminatedString = o0cVar.readNullTerminatedString(i5 - 12);
            } else if (i6 == 1851878757) {
                nullTerminatedString2 = o0cVar.readNullTerminatedString(i5 - 12);
            } else {
                if (i6 == 1684108385) {
                    i3 = position;
                    i4 = i5;
                }
                o0cVar.skipBytes(i5 - 12);
            }
        }
        if (nullTerminatedString == null || nullTerminatedString2 == null || i3 == -1) {
            return null;
        }
        o0cVar.setPosition(i3);
        o0cVar.skipBytes(16);
        return new yx7(nullTerminatedString, nullTerminatedString2, o0cVar.readNullTerminatedString(i4 - 16));
    }

    @l1b
    public static dy9 parseMdtaMetadataEntryFromIlst(o0c o0cVar, int i2, String str) {
        while (true) {
            int position = o0cVar.getPosition();
            if (position >= i2) {
                return null;
            }
            int i3 = o0cVar.readInt();
            if (o0cVar.readInt() == 1684108385) {
                int i4 = o0cVar.readInt();
                int i5 = o0cVar.readInt();
                int i6 = i3 - 16;
                byte[] bArr = new byte[i6];
                o0cVar.readBytes(bArr, 0, i6);
                return new dy9(str, bArr, i5, i4);
            }
            o0cVar.setPosition(position + i3);
        }
    }

    @l1b
    private static l4g parseStandardGenreAttribute(o0c o0cVar) {
        String strResolveV1Genre = je7.resolveV1Genre(parseIntegerAttribute(o0cVar) - 1);
        if (strResolveV1Genre != null) {
            return new l4g("TCON", (String) null, qk7.of(strResolveV1Genre));
        }
        q49.w(a, "Failed to parse standard genre code");
        return null;
    }

    @l1b
    private static l4g parseTextAttribute(int i2, String str, o0c o0cVar) {
        int i3 = o0cVar.readInt();
        if (o0cVar.readInt() == 1684108385) {
            o0cVar.skipBytes(8);
            return new l4g(str, (String) null, qk7.of(o0cVar.readNullTerminatedString(i3 - 16)));
        }
        q49.w(a, "Failed to parse text attribute: " + pka.getBoxTypeString(i2));
        return null;
    }

    public static void setFormatGaplessInfo(int i2, eq6 eq6Var, a.b bVar) {
        if (i2 == 1 && eq6Var.hasGaplessInfo()) {
            bVar.setEncoderDelay(eq6Var.a).setEncoderPadding(eq6Var.b);
        }
    }

    public static void setFormatMetadata(int i2, @l1b ada adaVar, a.b bVar, @l1b ada adaVar2, ada... adaVarArr) {
        if (adaVar2 == null) {
            adaVar2 = new ada(new ada.a[0]);
        }
        if (adaVar != null) {
            for (int i3 = 0; i3 < adaVar.length(); i3++) {
                ada.a aVar = adaVar.get(i3);
                if (aVar instanceof dy9) {
                    dy9 dy9Var = (dy9) aVar;
                    if (!dy9Var.a.equals(dy9.e)) {
                        adaVar2 = adaVar2.copyWithAppendedEntries(dy9Var);
                    } else if (i2 == 2) {
                        adaVar2 = adaVar2.copyWithAppendedEntries(dy9Var);
                    }
                }
            }
        }
        for (ada adaVar3 : adaVarArr) {
            adaVar2 = adaVar2.copyWithAppendedEntriesFrom(adaVar3);
        }
        if (adaVar2.length() > 0) {
            bVar.setMetadata(adaVar2);
        }
    }

    private static int parseIntegerAttribute(o0c o0cVar) {
        int i2 = o0cVar.readInt();
        if (o0cVar.readInt() == 1684108385) {
            o0cVar.skipBytes(8);
            int i3 = i2 - 16;
            if (i3 == 1) {
                return o0cVar.readUnsignedByte();
            }
            if (i3 == 2) {
                return o0cVar.readUnsignedShort();
            }
            if (i3 != 3) {
                if (i3 == 4 && (o0cVar.peekUnsignedByte() & 128) == 0) {
                    return o0cVar.readUnsignedIntToInt();
                }
            } else {
                return o0cVar.readUnsignedInt24();
            }
        }
        q49.w(a, "Failed to parse data atom to int");
        return -1;
    }
}
