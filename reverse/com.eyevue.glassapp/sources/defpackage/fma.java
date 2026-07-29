package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nMultiParagraphIntrinsics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiParagraphIntrinsics.kt\nandroidx/compose/ui/text/MultiParagraphIntrinsics\n+ 2 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,154:1\n915#2:155\n916#2,5:164\n151#3,3:156\n33#3,4:159\n154#3:163\n155#3:169\n38#3:170\n156#3:171\n101#3,2:172\n33#3,6:174\n103#3:180\n*S KotlinDebug\n*F\n+ 1 MultiParagraphIntrinsics.kt\nandroidx/compose/ui/text/MultiParagraphIntrinsics\n*L\n96#1:155\n96#1:164,5\n96#1:156,3\n96#1:159,4\n96#1:163\n96#1:169\n96#1:170\n96#1:171\n121#1:172,2\n121#1:174,6\n121#1:180\n*E\n"})
public final class fma implements mwb {
    public static final int f = 8;

    @dza
    public final iz a;

    @dza
    public final List<iz.c<efc>> b;

    @dza
    public final kk8 c;

    @dza
    public final kk8 d;

    @dza
    public final List<lwb> e;

    @p9f({"SMAP\nMultiParagraphIntrinsics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiParagraphIntrinsics.kt\nandroidx/compose/ui/text/MultiParagraphIntrinsics$maxIntrinsicWidth$2\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,154:1\n171#2,13:155\n*S KotlinDebug\n*F\n+ 1 MultiParagraphIntrinsics.kt\nandroidx/compose/ui/text/MultiParagraphIntrinsics$maxIntrinsicWidth$2\n*L\n82#1:155,13\n*E\n"})
    public static final class a extends ah8 implements dm6<Float> {
        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Float invoke() {
            lwb lwbVar;
            mwb intrinsics;
            List<lwb> infoList$ui_text_release = fma.this.getInfoList$ui_text_release();
            if (infoList$ui_text_release.isEmpty()) {
                lwbVar = null;
            } else {
                lwb lwbVar2 = infoList$ui_text_release.get(0);
                float maxIntrinsicWidth = lwbVar2.getIntrinsics().getMaxIntrinsicWidth();
                int lastIndex = t82.getLastIndex(infoList$ui_text_release);
                int i = 1;
                if (1 <= lastIndex) {
                    while (true) {
                        lwb lwbVar3 = infoList$ui_text_release.get(i);
                        float maxIntrinsicWidth2 = lwbVar3.getIntrinsics().getMaxIntrinsicWidth();
                        if (Float.compare(maxIntrinsicWidth, maxIntrinsicWidth2) < 0) {
                            lwbVar2 = lwbVar3;
                            maxIntrinsicWidth = maxIntrinsicWidth2;
                        }
                        if (i == lastIndex) {
                            break;
                        }
                        i++;
                    }
                }
                lwbVar = lwbVar2;
            }
            lwb lwbVar4 = lwbVar;
            return Float.valueOf((lwbVar4 == null || (intrinsics = lwbVar4.getIntrinsics()) == null) ? 0.0f : intrinsics.getMaxIntrinsicWidth());
        }
    }

    @p9f({"SMAP\nMultiParagraphIntrinsics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiParagraphIntrinsics.kt\nandroidx/compose/ui/text/MultiParagraphIntrinsics$minIntrinsicWidth$2\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,154:1\n171#2,13:155\n*S KotlinDebug\n*F\n+ 1 MultiParagraphIntrinsics.kt\nandroidx/compose/ui/text/MultiParagraphIntrinsics$minIntrinsicWidth$2\n*L\n76#1:155,13\n*E\n"})
    public static final class b extends ah8 implements dm6<Float> {
        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Float invoke() {
            lwb lwbVar;
            mwb intrinsics;
            List<lwb> infoList$ui_text_release = fma.this.getInfoList$ui_text_release();
            if (infoList$ui_text_release.isEmpty()) {
                lwbVar = null;
            } else {
                lwb lwbVar2 = infoList$ui_text_release.get(0);
                float minIntrinsicWidth = lwbVar2.getIntrinsics().getMinIntrinsicWidth();
                int lastIndex = t82.getLastIndex(infoList$ui_text_release);
                int i = 1;
                if (1 <= lastIndex) {
                    while (true) {
                        lwb lwbVar3 = infoList$ui_text_release.get(i);
                        float minIntrinsicWidth2 = lwbVar3.getIntrinsics().getMinIntrinsicWidth();
                        if (Float.compare(minIntrinsicWidth, minIntrinsicWidth2) < 0) {
                            lwbVar2 = lwbVar3;
                            minIntrinsicWidth = minIntrinsicWidth2;
                        }
                        if (i == lastIndex) {
                            break;
                        }
                        i++;
                    }
                }
                lwbVar = lwbVar2;
            }
            lwb lwbVar4 = lwbVar;
            return Float.valueOf((lwbVar4 == null || (intrinsics = lwbVar4.getIntrinsics()) == null) ? 0.0f : intrinsics.getMinIntrinsicWidth());
        }
    }

    public fma(@dza iz izVar, @dza s6g s6gVar, @dza List<iz.c<efc>> list, @dza cz3 cz3Var, @dza lc6.b bVar) {
        this.a = izVar;
        this.b = list;
        mq8 mq8Var = mq8.NONE;
        this.c = mm8.lazy(mq8Var, (dm6) new b());
        this.d = mm8.lazy(mq8Var, (dm6) new a());
        rwb paragraphStyle = s6gVar.toParagraphStyle();
        List<iz.c<rwb>> listNormalizedParagraphStyles = jz.normalizedParagraphStyles(izVar, paragraphStyle);
        ArrayList arrayList = new ArrayList(listNormalizedParagraphStyles.size());
        int size = listNormalizedParagraphStyles.size();
        for (int i = 0; i < size; i++) {
            iz.c<rwb> cVar = listNormalizedParagraphStyles.get(i);
            iz izVarSubstringWithoutParagraphStyles = jz.substringWithoutParagraphStyles(izVar, cVar.getStart(), cVar.getEnd());
            arrayList.add(new lwb(nwb.ParagraphIntrinsics(izVarSubstringWithoutParagraphStyles.getText(), s6gVar.merge(resolveTextDirection(cVar.getItem(), paragraphStyle)), izVarSubstringWithoutParagraphStyles.getSpanStyles(), (List<iz.c<efc>>) gma.getLocalPlaceholders(getPlaceholders(), cVar.getStart(), cVar.getEnd()), cz3Var, bVar), cVar.getStart(), cVar.getEnd()));
        }
        this.e = arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final rwb resolveTextDirection(rwb rwbVar, rwb rwbVar2) {
        return !u1g.m4566equalsimpl0(rwbVar.m4234getTextDirections_7Xco(), u1g.b.m4575getUnspecifieds_7Xco()) ? rwbVar : rwbVar.m4225copyykzQM6k((509 & 1) != 0 ? rwbVar.a : 0, (509 & 2) != 0 ? rwbVar.b : rwbVar2.m4234getTextDirections_7Xco(), (509 & 4) != 0 ? rwbVar.c : 0L, (509 & 8) != 0 ? rwbVar.d : null, (509 & 16) != 0 ? rwbVar.e : null, (509 & 32) != 0 ? rwbVar.f : null, (509 & 64) != 0 ? rwbVar.g : 0, (509 & 128) != 0 ? rwbVar.h : 0, (509 & 256) != 0 ? rwbVar.i : null);
    }

    @dza
    public final iz getAnnotatedString() {
        return this.a;
    }

    @Override // defpackage.mwb
    public boolean getHasStaleResolvedFonts() {
        List<lwb> list = this.e;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (list.get(i).getIntrinsics().getHasStaleResolvedFonts()) {
                return true;
            }
        }
        return false;
    }

    @dza
    public final List<lwb> getInfoList$ui_text_release() {
        return this.e;
    }

    @Override // defpackage.mwb
    public float getMaxIntrinsicWidth() {
        return ((Number) this.d.getValue()).floatValue();
    }

    @Override // defpackage.mwb
    public float getMinIntrinsicWidth() {
        return ((Number) this.c.getValue()).floatValue();
    }

    @dza
    public final List<iz.c<efc>> getPlaceholders() {
        return this.b;
    }

    @qz3(message = "Font.ResourceLoader is deprecated, call with fontFamilyResolver", replaceWith = @bkd(expression = "MultiParagraphIntrinsics(annotatedString, style, placeholders, density, fontFamilyResolver)", imports = {}))
    public fma(@dza iz izVar, @dza s6g s6gVar, @dza List<iz.c<efc>> list, @dza cz3 cz3Var, @dza fc6.b bVar) {
        this(izVar, s6gVar, list, cz3Var, dx3.createFontFamilyResolver(bVar));
    }
}
