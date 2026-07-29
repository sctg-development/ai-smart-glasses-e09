package defpackage;

import android.os.Parcel;
import android.util.Base64;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class qj3 {
    public static final int b = 8;

    @dza
    public final Parcel a;

    public qj3(@dza String str) {
        Parcel parcelObtain = Parcel.obtain();
        this.a = parcelObtain;
        byte[] bArrDecode = Base64.decode(str, 0);
        parcelObtain.unmarshall(bArrDecode, 0, bArrDecode.length);
        parcelObtain.setDataPosition(0);
    }

    private final int dataAvailable() {
        return this.a.dataAvail();
    }

    /* JADX INFO: renamed from: decodeBaselineShift-y9eOQZs, reason: not valid java name */
    private final float m3974decodeBaselineShifty9eOQZs() {
        return et0.m1728constructorimpl(decodeFloat());
    }

    private final byte decodeByte() {
        return this.a.readByte();
    }

    private final float decodeFloat() {
        return this.a.readFloat();
    }

    private final int decodeInt() {
        return this.a.readInt();
    }

    private final dpe decodeShadow() {
        return new dpe(m3976decodeColor0d7_KjU(), oib.Offset(decodeFloat(), decodeFloat()), decodeFloat(), null);
    }

    private final String decodeString() {
        return this.a.readString();
    }

    private final o1g decodeTextDecoration() {
        int iDecodeInt = decodeInt();
        o1g.a aVar = o1g.b;
        boolean z = (aVar.getLineThrough().getMask() & iDecodeInt) != 0;
        boolean z2 = (iDecodeInt & aVar.getUnderline().getMask()) != 0;
        if (z && z2) {
            return aVar.combine(t82.listOf((Object[]) new o1g[]{aVar.getLineThrough(), aVar.getUnderline()}));
        }
        if (z) {
            return aVar.getLineThrough();
        }
        return z2 ? aVar.getUnderline() : aVar.getNone();
    }

    private final b4g decodeTextGeometricTransform() {
        return new b4g(decodeFloat(), decodeFloat());
    }

    /* JADX INFO: renamed from: decodeULong-s-VKNKU, reason: not valid java name */
    private final long m3975decodeULongsVKNKU() {
        return iyg.m2347constructorimpl(this.a.readLong());
    }

    /* JADX INFO: renamed from: decodeColor-0d7_KjU, reason: not valid java name */
    public final long m3976decodeColor0d7_KjU() {
        return e92.m1580constructorimpl(m3975decodeULongsVKNKU());
    }

    /* JADX INFO: renamed from: decodeFontStyle-_-LCdwA, reason: not valid java name */
    public final int m3977decodeFontStyle_LCdwA() {
        byte bDecodeByte = decodeByte();
        if (bDecodeByte != 0 && bDecodeByte == 1) {
            return nd6.b.m3396getItalic_LCdwA();
        }
        return nd6.b.m3397getNormal_LCdwA();
    }

    /* JADX INFO: renamed from: decodeFontSynthesis-GVVA2EU, reason: not valid java name */
    public final int m3978decodeFontSynthesisGVVA2EU() {
        byte bDecodeByte = decodeByte();
        if (bDecodeByte == 0) {
            return od6.b.m3580getNoneGVVA2EU();
        }
        if (bDecodeByte == 1) {
            return od6.b.m3579getAllGVVA2EU();
        }
        if (bDecodeByte == 3) {
            return od6.b.m3581getStyleGVVA2EU();
        }
        return bDecodeByte == 2 ? od6.b.m3582getWeightGVVA2EU() : od6.b.m3580getNoneGVVA2EU();
    }

    @dza
    public final rd6 decodeFontWeight() {
        return new rd6(decodeInt());
    }

    @dza
    public final eaf decodeSpanStyle() {
        iqa iqaVar;
        iqa iqaVar2 = iqaVar;
        iqa iqaVar3 = new iqa(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 16383, null);
        while (this.a.dataAvail() > 1) {
            byte bDecodeByte = decodeByte();
            if (bDecodeByte != 1) {
                iqaVar = iqaVar2;
                if (bDecodeByte == 2) {
                    if (dataAvailable() < 5) {
                        return iqaVar.toSpanStyle();
                    }
                    iqaVar.m2315setFontSizeR2X_6o(m3979decodeTextUnitXSAIIZE());
                    iqaVar2 = iqaVar;
                } else if (bDecodeByte == 3) {
                    if (dataAvailable() < 4) {
                        return iqaVar.toSpanStyle();
                    }
                    iqaVar.setFontWeight(decodeFontWeight());
                    iqaVar2 = iqaVar;
                } else if (bDecodeByte == 4) {
                    if (dataAvailable() < 1) {
                        return iqaVar.toSpanStyle();
                    }
                    iqaVar.m2316setFontStylemLjRB2g(nd6.m3387boximpl(m3977decodeFontStyle_LCdwA()));
                    iqaVar2 = iqaVar;
                } else if (bDecodeByte != 5) {
                    if (bDecodeByte == 6) {
                        iqaVar.setFontFeatureSettings(decodeString());
                    } else if (bDecodeByte == 7) {
                        if (dataAvailable() < 5) {
                            return iqaVar.toSpanStyle();
                        }
                        iqaVar.m2318setLetterSpacingR2X_6o(m3979decodeTextUnitXSAIIZE());
                    } else if (bDecodeByte == 8) {
                        if (dataAvailable() < 4) {
                            return iqaVar.toSpanStyle();
                        }
                        iqaVar.m2313setBaselineShift_isdbwI(et0.m1727boximpl(m3974decodeBaselineShifty9eOQZs()));
                    } else if (bDecodeByte == 9) {
                        if (dataAvailable() < 8) {
                            return iqaVar.toSpanStyle();
                        }
                        iqaVar.setTextGeometricTransform(decodeTextGeometricTransform());
                    } else if (bDecodeByte == 10) {
                        if (dataAvailable() < 8) {
                            return iqaVar.toSpanStyle();
                        }
                        iqaVar.m2312setBackground8_81llA(m3976decodeColor0d7_KjU());
                    } else if (bDecodeByte == 11) {
                        if (dataAvailable() < 4) {
                            return iqaVar.toSpanStyle();
                        }
                        iqaVar.setTextDecoration(decodeTextDecoration());
                    } else if (bDecodeByte == 12) {
                        if (dataAvailable() < 20) {
                            return iqaVar.toSpanStyle();
                        }
                        iqaVar.setShadow(decodeShadow());
                    }
                    iqaVar2 = iqaVar;
                } else {
                    if (dataAvailable() < 1) {
                        return iqaVar.toSpanStyle();
                    }
                    iqaVar.m2317setFontSynthesistDdu0R4(od6.m3570boximpl(m3978decodeFontSynthesisGVVA2EU()));
                    iqaVar2 = iqaVar;
                }
            } else {
                if (dataAvailable() < 8) {
                    break;
                }
                iqaVar2.m2314setColor8_81llA(m3976decodeColor0d7_KjU());
            }
        }
        iqaVar = iqaVar2;
        return iqaVar.toSpanStyle();
    }

    /* JADX INFO: renamed from: decodeTextUnit-XSAIIZE, reason: not valid java name */
    public final long m3979decodeTextUnitXSAIIZE() {
        long jM1777getEmUIouoOA;
        byte bDecodeByte = decodeByte();
        if (bDecodeByte == 1) {
            jM1777getEmUIouoOA = f7g.b.m1778getSpUIouoOA();
        } else {
            jM1777getEmUIouoOA = bDecodeByte == 2 ? f7g.b.m1777getEmUIouoOA() : f7g.b.m1779getUnspecifiedUIouoOA();
        }
        return f7g.m1773equalsimpl0(jM1777getEmUIouoOA, f7g.b.m1779getUnspecifiedUIouoOA()) ? d7g.b.m1267getUnspecifiedXSAIIZE() : e7g.m1559TextUnitanM5pPY(decodeFloat(), jM1777getEmUIouoOA);
    }
}
