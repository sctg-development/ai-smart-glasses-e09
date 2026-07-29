package defpackage;

import android.graphics.Typeface;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.MetricAffectingSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.ScaleXSpan;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSpannableExtensions.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpannableExtensions.android.kt\nandroidx/compose/ui/text/platform/extensions/SpannableExtensions_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,566:1\n1#2:567\n235#3,3:568\n33#3,4:571\n238#3,2:575\n38#3:577\n240#3:578\n69#3,6:579\n33#3,6:585\n696#4:591\n696#4:592\n*S KotlinDebug\n*F\n+ 1 SpannableExtensions.android.kt\nandroidx/compose/ui/text/platform/extensions/SpannableExtensions_androidKt\n*L\n296#1:568,3\n296#1:571,4\n296#1:575,2\n296#1:577\n296#1:578\n364#1:579,6\n384#1:585,6\n448#1:591\n521#1:592\n*E\n"})
public final class kaf {

    public static final class a extends ah8 implements an6<eaf, Integer, Integer, u1h> {
        public final /* synthetic */ Spannable a;
        public final /* synthetic */ en6<lc6, rd6, nd6, od6, Typeface> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Spannable spannable, en6<? super lc6, ? super rd6, ? super nd6, ? super od6, ? extends Typeface> en6Var) {
            super(3);
            this.a = spannable;
            this.b = en6Var;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ u1h invoke(eaf eafVar, Integer num, Integer num2) {
            invoke(eafVar, num.intValue(), num2.intValue());
            return u1h.a;
        }

        public final void invoke(@dza eaf eafVar, int i, int i2) {
            Spannable spannable = this.a;
            en6<lc6, rd6, nd6, od6, Typeface> en6Var = this.b;
            lc6 fontFamily = eafVar.getFontFamily();
            rd6 fontWeight = eafVar.getFontWeight();
            if (fontWeight == null) {
                fontWeight = rd6.b.getNormal();
            }
            nd6 nd6VarM1650getFontStyle4Lr2A7w = eafVar.m1650getFontStyle4Lr2A7w();
            nd6 nd6VarM3387boximpl = nd6.m3387boximpl(nd6VarM1650getFontStyle4Lr2A7w != null ? nd6VarM1650getFontStyle4Lr2A7w.m3393unboximpl() : nd6.b.m3397getNormal_LCdwA());
            od6 od6VarM1651getFontSynthesisZQGJjVo = eafVar.m1651getFontSynthesisZQGJjVo();
            spannable.setSpan(new lwg(en6Var.invoke(fontFamily, fontWeight, nd6VarM3387boximpl, od6.m3570boximpl(od6VarM1651getFontSynthesisZQGJjVo != null ? od6VarM1651getFontSynthesisZQGJjVo.m3578unboximpl() : od6.b.m3579getAllGVVA2EU()))), i, i2, 33);
        }
    }

    /* JADX INFO: renamed from: createLetterSpacingSpan-eAf_CNQ, reason: not valid java name */
    private static final MetricAffectingSpan m2561createLetterSpacingSpaneAf_CNQ(long j, cz3 cz3Var) {
        long jM1255getTypeUIouoOA = d7g.m1255getTypeUIouoOA(j);
        f7g.a aVar = f7g.b;
        if (f7g.m1773equalsimpl0(jM1255getTypeUIouoOA, aVar.m1778getSpUIouoOA())) {
            return new nr8(cz3Var.mo647toPxR2X_6o(j));
        }
        if (f7g.m1773equalsimpl0(jM1255getTypeUIouoOA, aVar.m1777getEmUIouoOA())) {
            return new mr8(d7g.m1256getValueimpl(j));
        }
        return null;
    }

    public static final void flattenFontStylesAndApply(@k1b eaf eafVar, @dza List<iz.c<eaf>> list, @dza an6<? super eaf, ? super Integer, ? super Integer, u1h> an6Var) {
        if (list.size() <= 1) {
            if (list.isEmpty()) {
                return;
            }
            an6Var.invoke(merge(eafVar, list.get(0).getItem()), Integer.valueOf(list.get(0).getStart()), Integer.valueOf(list.get(0).getEnd()));
            return;
        }
        int size = list.size();
        int i = size * 2;
        Integer[] numArr = new Integer[i];
        for (int i2 = 0; i2 < i; i2++) {
            numArr[i2] = 0;
        }
        int size2 = list.size();
        for (int i3 = 0; i3 < size2; i3++) {
            iz.c<eaf> cVar = list.get(i3);
            numArr[i3] = Integer.valueOf(cVar.getStart());
            numArr[i3 + size] = Integer.valueOf(cVar.getEnd());
        }
        q70.sort((Object[]) numArr);
        int iIntValue = ((Number) a80.first(numArr)).intValue();
        for (int i4 = 0; i4 < i; i4++) {
            Integer num = numArr[i4];
            int iIntValue2 = num.intValue();
            if (iIntValue2 != iIntValue) {
                int size3 = list.size();
                eaf eafVarMerge = eafVar;
                for (int i5 = 0; i5 < size3; i5++) {
                    iz.c<eaf> cVar2 = list.get(i5);
                    if (cVar2.getStart() != cVar2.getEnd() && jz.intersect(iIntValue, iIntValue2, cVar2.getStart(), cVar2.getEnd())) {
                        eafVarMerge = merge(eafVarMerge, cVar2.getItem());
                    }
                }
                if (eafVarMerge != null) {
                    an6Var.invoke(eafVarMerge, Integer.valueOf(iIntValue), num);
                }
                iIntValue = iIntValue2;
            }
        }
    }

    private static final boolean getNeedsLetterSpacingSpan(eaf eafVar) {
        long jM1255getTypeUIouoOA = d7g.m1255getTypeUIouoOA(eafVar.m1652getLetterSpacingXSAIIZE());
        f7g.a aVar = f7g.b;
        return f7g.m1773equalsimpl0(jM1255getTypeUIouoOA, aVar.m1778getSpUIouoOA()) || f7g.m1773equalsimpl0(d7g.m1255getTypeUIouoOA(eafVar.m1652getLetterSpacingXSAIIZE()), aVar.m1777getEmUIouoOA());
    }

    private static final boolean hasFontAttributes(s6g s6gVar) {
        return x5g.hasFontAttributes(s6gVar.toSpanStyle()) || s6gVar.m4294getFontSynthesisZQGJjVo() != null;
    }

    private static final boolean isNonLinearFontScalingActive(cz3 cz3Var) {
        return ((double) cz3Var.getFontScale()) > 1.05d;
    }

    private static final eaf merge(eaf eafVar, eaf eafVar2) {
        return eafVar == null ? eafVar2 : eafVar.merge(eafVar2);
    }

    /* JADX INFO: renamed from: resolveLineHeightInPx-o2QH7mI, reason: not valid java name */
    private static final float m2562resolveLineHeightInPxo2QH7mI(long j, float f, cz3 cz3Var) {
        float fM1256getValueimpl;
        long jM1255getTypeUIouoOA = d7g.m1255getTypeUIouoOA(j);
        f7g.a aVar = f7g.b;
        if (f7g.m1773equalsimpl0(jM1255getTypeUIouoOA, aVar.m1778getSpUIouoOA())) {
            if (!isNonLinearFontScalingActive(cz3Var)) {
                return cz3Var.mo647toPxR2X_6o(j);
            }
            fM1256getValueimpl = d7g.m1256getValueimpl(j) / d7g.m1256getValueimpl(cz3Var.mo651toSpkPz2Gy4(f));
        } else {
            if (!f7g.m1773equalsimpl0(jM1255getTypeUIouoOA, aVar.m1777getEmUIouoOA())) {
                return Float.NaN;
            }
            fM1256getValueimpl = d7g.m1256getValueimpl(j);
        }
        return fM1256getValueimpl * f;
    }

    /* JADX INFO: renamed from: setBackground-RPmYEkk, reason: not valid java name */
    public static final void m2563setBackgroundRPmYEkk(@dza Spannable spannable, long j, int i, int i2) {
        if (j != 16) {
            setSpan(spannable, new BackgroundColorSpan(p92.m3839toArgb8_81llA(j)), i, i2);
        }
    }

    /* JADX INFO: renamed from: setBaselineShift-0ocSgnM, reason: not valid java name */
    private static final void m2564setBaselineShift0ocSgnM(Spannable spannable, et0 et0Var, int i, int i2) {
        if (et0Var != null) {
            setSpan(spannable, new gt0(et0Var.m1733unboximpl()), i, i2);
        }
    }

    private static final void setBrush(Spannable spannable, qc1 qc1Var, float f, int i, int i2) {
        if (qc1Var != null) {
            if (qc1Var instanceof p8f) {
                m2565setColorRPmYEkk(spannable, ((p8f) qc1Var).m3828getValue0d7_KjU(), i, i2);
            } else if (qc1Var instanceof zoe) {
                setSpan(spannable, new ape((zoe) qc1Var, f), i, i2);
            }
        }
    }

    /* JADX INFO: renamed from: setColor-RPmYEkk, reason: not valid java name */
    public static final void m2565setColorRPmYEkk(@dza Spannable spannable, long j, int i, int i2) {
        if (j != 16) {
            setSpan(spannable, new ForegroundColorSpan(p92.m3839toArgb8_81llA(j)), i, i2);
        }
    }

    private static final void setDrawStyle(Spannable spannable, fi4 fi4Var, int i, int i2) {
        if (fi4Var != null) {
            setSpan(spannable, new gi4(fi4Var), i, i2);
        }
    }

    private static final void setFontAttributes(Spannable spannable, s6g s6gVar, List<iz.c<eaf>> list, en6<? super lc6, ? super rd6, ? super nd6, ? super od6, ? extends Typeface> en6Var) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            iz.c<eaf> cVar = list.get(i);
            iz.c<eaf> cVar2 = cVar;
            if (x5g.hasFontAttributes(cVar2.getItem()) || cVar2.getItem().m1651getFontSynthesisZQGJjVo() != null) {
                arrayList.add(cVar);
            }
        }
        flattenFontStylesAndApply(hasFontAttributes(s6gVar) ? new eaf(0L, 0L, s6gVar.getFontWeight(), s6gVar.m4293getFontStyle4Lr2A7w(), s6gVar.m4294getFontSynthesisZQGJjVo(), s6gVar.getFontFamily(), (String) null, 0L, (et0) null, (b4g) null, (r19) null, 0L, (o1g) null, (dpe) null, (ogc) null, (fi4) null, 65475, (oo3) null) : null, arrayList, new a(spannable, en6Var));
    }

    private static final void setFontFeatureSettings(Spannable spannable, String str, int i, int i2) {
        if (str != null) {
            setSpan(spannable, new rc6(str), i, i2);
        }
    }

    /* JADX INFO: renamed from: setFontSize-KmRG4DE, reason: not valid java name */
    public static final void m2566setFontSizeKmRG4DE(@dza Spannable spannable, long j, @dza cz3 cz3Var, int i, int i2) {
        long jM1255getTypeUIouoOA = d7g.m1255getTypeUIouoOA(j);
        f7g.a aVar = f7g.b;
        if (f7g.m1773equalsimpl0(jM1255getTypeUIouoOA, aVar.m1778getSpUIouoOA())) {
            setSpan(spannable, new AbsoluteSizeSpan(fq9.roundToInt(cz3Var.mo647toPxR2X_6o(j)), false), i, i2);
        } else if (f7g.m1773equalsimpl0(jM1255getTypeUIouoOA, aVar.m1777getEmUIouoOA())) {
            setSpan(spannable, new RelativeSizeSpan(d7g.m1256getValueimpl(j)), i, i2);
        }
    }

    private static final void setGeometricTransform(Spannable spannable, b4g b4gVar, int i, int i2) {
        if (b4gVar != null) {
            setSpan(spannable, new ScaleXSpan(b4gVar.getScaleX()), i, i2);
            setSpan(spannable, new k4f(b4gVar.getSkewX()), i, i2);
        }
    }

    /* JADX INFO: renamed from: setLineHeight-KmRG4DE, reason: not valid java name */
    public static final void m2567setLineHeightKmRG4DE(@dza Spannable spannable, long j, float f, @dza cz3 cz3Var, @dza kt8 kt8Var) {
        float fM2562resolveLineHeightInPxo2QH7mI = m2562resolveLineHeightInPxo2QH7mI(j, f, cz3Var);
        if (Float.isNaN(fM2562resolveLineHeightInPxo2QH7mI)) {
            return;
        }
        setSpan(spannable, new lt8(fM2562resolveLineHeightInPxo2QH7mI, 0, (spannable.length() == 0 || gmf.last(spannable) == '\n') ? spannable.length() + 1 : spannable.length(), kt8.c.m2942isTrimFirstLineTopimpl$ui_text_release(kt8Var.m2925getTrimEVpEnUU()), kt8.c.m2943isTrimLastLineBottomimpl$ui_text_release(kt8Var.m2925getTrimEVpEnUU()), kt8Var.m2924getAlignmentPIaL0Z0()), 0, spannable.length());
    }

    /* JADX INFO: renamed from: setLineHeight-r9BaKPg, reason: not valid java name */
    public static final void m2568setLineHeightr9BaKPg(@dza Spannable spannable, long j, float f, @dza cz3 cz3Var) {
        float fM2562resolveLineHeightInPxo2QH7mI = m2562resolveLineHeightInPxo2QH7mI(j, f, cz3Var);
        if (Float.isNaN(fM2562resolveLineHeightInPxo2QH7mI)) {
            return;
        }
        setSpan(spannable, new jt8(fM2562resolveLineHeightInPxo2QH7mI), 0, spannable.length());
    }

    public static final void setLocaleList(@dza Spannable spannable, @k1b r19 r19Var, int i, int i2) {
        if (r19Var != null) {
            setSpan(spannable, w19.a.localeSpan(r19Var), i, i2);
        }
    }

    private static final void setShadow(Spannable spannable, dpe dpeVar, int i, int i2) {
        if (dpeVar != null) {
            setSpan(spannable, new ipe(p92.m3839toArgb8_81llA(dpeVar.m1466getColor0d7_KjU()), kib.m2899getXimpl(dpeVar.m1467getOffsetF1C5BW0()), kib.m2900getYimpl(dpeVar.m1467getOffsetF1C5BW0()), x5g.correctBlurRadius(dpeVar.getBlurRadius())), i, i2);
        }
    }

    public static final void setSpan(@dza Spannable spannable, @dza Object obj, int i, int i2) {
        spannable.setSpan(obj, i, i2, 33);
    }

    private static final void setSpanStyle(Spannable spannable, iz.c<eaf> cVar, cz3 cz3Var) {
        int start = cVar.getStart();
        int end = cVar.getEnd();
        eaf item = cVar.getItem();
        m2564setBaselineShift0ocSgnM(spannable, item.m1647getBaselineShift5SSeXJ0(), start, end);
        m2565setColorRPmYEkk(spannable, item.m1648getColor0d7_KjU(), start, end);
        setBrush(spannable, item.getBrush(), item.getAlpha(), start, end);
        setTextDecoration(spannable, item.getTextDecoration(), start, end);
        m2566setFontSizeKmRG4DE(spannable, item.m1649getFontSizeXSAIIZE(), cz3Var, start, end);
        setFontFeatureSettings(spannable, item.getFontFeatureSettings(), start, end);
        setGeometricTransform(spannable, item.getTextGeometricTransform(), start, end);
        setLocaleList(spannable, item.getLocaleList(), start, end);
        m2563setBackgroundRPmYEkk(spannable, item.m1646getBackground0d7_KjU(), start, end);
        setShadow(spannable, item.getShadow(), start, end);
        setDrawStyle(spannable, item.getDrawStyle(), start, end);
    }

    public static final void setSpanStyles(@dza Spannable spannable, @dza s6g s6gVar, @dza List<iz.c<eaf>> list, @dza cz3 cz3Var, @dza en6<? super lc6, ? super rd6, ? super nd6, ? super od6, ? extends Typeface> en6Var) {
        MetricAffectingSpan metricAffectingSpanM2561createLetterSpacingSpaneAf_CNQ;
        setFontAttributes(spannable, s6gVar, list, en6Var);
        int size = list.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            iz.c<eaf> cVar = list.get(i);
            int start = cVar.getStart();
            int end = cVar.getEnd();
            if (start >= 0 && start < spannable.length() && end > start && end <= spannable.length()) {
                setSpanStyle(spannable, cVar, cz3Var);
                if (getNeedsLetterSpacingSpan(cVar.getItem())) {
                    z = true;
                }
            }
        }
        if (z) {
            int size2 = list.size();
            for (int i2 = 0; i2 < size2; i2++) {
                iz.c<eaf> cVar2 = list.get(i2);
                int start2 = cVar2.getStart();
                int end2 = cVar2.getEnd();
                eaf item = cVar2.getItem();
                if (start2 >= 0 && start2 < spannable.length() && end2 > start2 && end2 <= spannable.length() && (metricAffectingSpanM2561createLetterSpacingSpaneAf_CNQ = m2561createLetterSpacingSpaneAf_CNQ(item.m1652getLetterSpacingXSAIIZE(), cz3Var)) != null) {
                    setSpan(spannable, metricAffectingSpanM2561createLetterSpacingSpaneAf_CNQ, start2, end2);
                }
            }
        }
    }

    public static final void setTextDecoration(@dza Spannable spannable, @k1b o1g o1gVar, int i, int i2) {
        if (o1gVar != null) {
            o1g.a aVar = o1g.b;
            setSpan(spannable, new p1g(o1gVar.contains(aVar.getUnderline()), o1gVar.contains(aVar.getLineThrough())), i, i2);
        }
    }

    public static final void setTextIndent(@dza Spannable spannable, @k1b j4g j4gVar, float f, @dza cz3 cz3Var) {
        float fM1256getValueimpl;
        if (j4gVar != null) {
            if ((d7g.m1253equalsimpl0(j4gVar.m2417getFirstLineXSAIIZE(), e7g.getSp(0)) && d7g.m1253equalsimpl0(j4gVar.m2418getRestLineXSAIIZE(), e7g.getSp(0))) || e7g.m1565isUnspecifiedR2X_6o(j4gVar.m2417getFirstLineXSAIIZE()) || e7g.m1565isUnspecifiedR2X_6o(j4gVar.m2418getRestLineXSAIIZE())) {
                return;
            }
            long jM1255getTypeUIouoOA = d7g.m1255getTypeUIouoOA(j4gVar.m2417getFirstLineXSAIIZE());
            f7g.a aVar = f7g.b;
            float fM1256getValueimpl2 = 0.0f;
            if (f7g.m1773equalsimpl0(jM1255getTypeUIouoOA, aVar.m1778getSpUIouoOA())) {
                fM1256getValueimpl = cz3Var.mo647toPxR2X_6o(j4gVar.m2417getFirstLineXSAIIZE());
            } else {
                fM1256getValueimpl = f7g.m1773equalsimpl0(jM1255getTypeUIouoOA, aVar.m1777getEmUIouoOA()) ? d7g.m1256getValueimpl(j4gVar.m2417getFirstLineXSAIIZE()) * f : 0.0f;
            }
            long jM1255getTypeUIouoOA2 = d7g.m1255getTypeUIouoOA(j4gVar.m2418getRestLineXSAIIZE());
            if (f7g.m1773equalsimpl0(jM1255getTypeUIouoOA2, aVar.m1778getSpUIouoOA())) {
                fM1256getValueimpl2 = cz3Var.mo647toPxR2X_6o(j4gVar.m2418getRestLineXSAIIZE());
            } else if (f7g.m1773equalsimpl0(jM1255getTypeUIouoOA2, aVar.m1777getEmUIouoOA())) {
                fM1256getValueimpl2 = d7g.m1256getValueimpl(j4gVar.m2418getRestLineXSAIIZE()) * f;
            }
            setSpan(spannable, new LeadingMarginSpan.Standard((int) Math.ceil(fM1256getValueimpl), (int) Math.ceil(fM1256getValueimpl2)), 0, spannable.length());
        }
    }
}
