package defpackage;

import android.os.Parcel;
import android.util.Base64;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class ws4 {
    public static final int b = 8;

    @dza
    public Parcel a = Parcel.obtain();

    public final void encode(@dza eaf eafVar) {
        long jM1648getColor0d7_KjU = eafVar.m1648getColor0d7_KjU();
        e92.a aVar = e92.b;
        if (!e92.m1585equalsimpl0(jM1648getColor0d7_KjU, aVar.m1620getUnspecified0d7_KjU())) {
            encode((byte) 1);
            m5137encode8_81llA(eafVar.m1648getColor0d7_KjU());
        }
        long jM1649getFontSizeXSAIIZE = eafVar.m1649getFontSizeXSAIIZE();
        d7g.a aVar2 = d7g.b;
        if (!d7g.m1253equalsimpl0(jM1649getFontSizeXSAIIZE, aVar2.m1267getUnspecifiedXSAIIZE())) {
            encode((byte) 2);
            m5134encodeR2X_6o(eafVar.m1649getFontSizeXSAIIZE());
        }
        rd6 fontWeight = eafVar.getFontWeight();
        if (fontWeight != null) {
            encode((byte) 3);
            encode(fontWeight);
        }
        nd6 nd6VarM1650getFontStyle4Lr2A7w = eafVar.m1650getFontStyle4Lr2A7w();
        if (nd6VarM1650getFontStyle4Lr2A7w != null) {
            int iM3393unboximpl = nd6VarM1650getFontStyle4Lr2A7w.m3393unboximpl();
            encode((byte) 4);
            m5139encodenzbMABs(iM3393unboximpl);
        }
        od6 od6VarM1651getFontSynthesisZQGJjVo = eafVar.m1651getFontSynthesisZQGJjVo();
        if (od6VarM1651getFontSynthesisZQGJjVo != null) {
            int iM3578unboximpl = od6VarM1651getFontSynthesisZQGJjVo.m3578unboximpl();
            encode((byte) 5);
            m5136encode6p3vJLY(iM3578unboximpl);
        }
        String fontFeatureSettings = eafVar.getFontFeatureSettings();
        if (fontFeatureSettings != null) {
            encode((byte) 6);
            encode(fontFeatureSettings);
        }
        if (!d7g.m1253equalsimpl0(eafVar.m1652getLetterSpacingXSAIIZE(), aVar2.m1267getUnspecifiedXSAIIZE())) {
            encode((byte) 7);
            m5134encodeR2X_6o(eafVar.m1652getLetterSpacingXSAIIZE());
        }
        et0 et0VarM1647getBaselineShift5SSeXJ0 = eafVar.m1647getBaselineShift5SSeXJ0();
        if (et0VarM1647getBaselineShift5SSeXJ0 != null) {
            float fM1733unboximpl = et0VarM1647getBaselineShift5SSeXJ0.m1733unboximpl();
            encode((byte) 8);
            m5135encode4Dl_Bck(fM1733unboximpl);
        }
        b4g textGeometricTransform = eafVar.getTextGeometricTransform();
        if (textGeometricTransform != null) {
            encode((byte) 9);
            encode(textGeometricTransform);
        }
        if (!e92.m1585equalsimpl0(eafVar.m1646getBackground0d7_KjU(), aVar.m1620getUnspecified0d7_KjU())) {
            encode((byte) 10);
            m5137encode8_81llA(eafVar.m1646getBackground0d7_KjU());
        }
        o1g textDecoration = eafVar.getTextDecoration();
        if (textDecoration != null) {
            encode((byte) 11);
            encode(textDecoration);
        }
        dpe shadow = eafVar.getShadow();
        if (shadow != null) {
            encode((byte) 12);
            encode(shadow);
        }
    }

    /* JADX INFO: renamed from: encode--R2X_6o, reason: not valid java name */
    public final void m5134encodeR2X_6o(long j) {
        long jM1255getTypeUIouoOA = d7g.m1255getTypeUIouoOA(j);
        f7g.a aVar = f7g.b;
        byte b2 = 0;
        if (!f7g.m1773equalsimpl0(jM1255getTypeUIouoOA, aVar.m1779getUnspecifiedUIouoOA())) {
            if (f7g.m1773equalsimpl0(jM1255getTypeUIouoOA, aVar.m1778getSpUIouoOA())) {
                b2 = 1;
            } else if (f7g.m1773equalsimpl0(jM1255getTypeUIouoOA, aVar.m1777getEmUIouoOA())) {
                b2 = 2;
            }
        }
        encode(b2);
        if (f7g.m1773equalsimpl0(d7g.m1255getTypeUIouoOA(j), aVar.m1779getUnspecifiedUIouoOA())) {
            return;
        }
        encode(d7g.m1256getValueimpl(j));
    }

    /* JADX INFO: renamed from: encode-4Dl_Bck, reason: not valid java name */
    public final void m5135encode4Dl_Bck(float f) {
        encode(f);
    }

    /* JADX INFO: renamed from: encode-6p3vJLY, reason: not valid java name */
    public final void m5136encode6p3vJLY(int i) {
        od6.a aVar = od6.b;
        byte b2 = 0;
        if (!od6.m3573equalsimpl0(i, aVar.m3580getNoneGVVA2EU())) {
            if (od6.m3573equalsimpl0(i, aVar.m3579getAllGVVA2EU())) {
                b2 = 1;
            } else if (od6.m3573equalsimpl0(i, aVar.m3582getWeightGVVA2EU())) {
                b2 = 2;
            } else if (od6.m3573equalsimpl0(i, aVar.m3581getStyleGVVA2EU())) {
                b2 = 3;
            }
        }
        encode(b2);
    }

    /* JADX INFO: renamed from: encode-8_81llA, reason: not valid java name */
    public final void m5137encode8_81llA(long j) {
        m5138encodeVKZWuLQ(j);
    }

    /* JADX INFO: renamed from: encode-VKZWuLQ, reason: not valid java name */
    public final void m5138encodeVKZWuLQ(long j) {
        this.a.writeLong(j);
    }

    /* JADX INFO: renamed from: encode-nzbMABs, reason: not valid java name */
    public final void m5139encodenzbMABs(int i) {
        nd6.a aVar = nd6.b;
        byte b2 = 0;
        if (!nd6.m3390equalsimpl0(i, aVar.m3397getNormal_LCdwA()) && nd6.m3390equalsimpl0(i, aVar.m3396getItalic_LCdwA())) {
            b2 = 1;
        }
        encode(b2);
    }

    @dza
    public final String encodedString() {
        return Base64.encodeToString(this.a.marshall(), 0);
    }

    public final void reset() {
        this.a.recycle();
        this.a = Parcel.obtain();
    }

    public final void encode(@dza rd6 rd6Var) {
        encode(rd6Var.getWeight());
    }

    public final void encode(@dza b4g b4gVar) {
        encode(b4gVar.getScaleX());
        encode(b4gVar.getSkewX());
    }

    public final void encode(@dza o1g o1gVar) {
        encode(o1gVar.getMask());
    }

    public final void encode(@dza dpe dpeVar) {
        m5137encode8_81llA(dpeVar.m1466getColor0d7_KjU());
        encode(kib.m2899getXimpl(dpeVar.m1467getOffsetF1C5BW0()));
        encode(kib.m2900getYimpl(dpeVar.m1467getOffsetF1C5BW0()));
        encode(dpeVar.getBlurRadius());
    }

    public final void encode(byte b2) {
        this.a.writeByte(b2);
    }

    public final void encode(int i) {
        this.a.writeInt(i);
    }

    public final void encode(float f) {
        this.a.writeFloat(f);
    }

    public final void encode(@dza String str) {
        this.a.writeString(str);
    }
}
