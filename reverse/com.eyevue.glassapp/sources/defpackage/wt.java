package defpackage;

import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class wt implements mwb {
    public static final int m = 8;

    @dza
    public final String a;

    @dza
    public final s6g b;

    @dza
    public final List<iz.c<eaf>> c;

    @dza
    public final List<iz.c<efc>> d;

    @dza
    public final lc6.b e;

    @dza
    public final cz3 f;

    @dza
    public final kv g;

    @dza
    public final CharSequence h;

    @dza
    public final dj8 i;

    @k1b
    public ewg j;
    public final boolean k;
    public final int l;

    public static final class a extends ah8 implements en6<lc6, rd6, nd6, od6, Typeface> {
        public a() {
            super(4);
        }

        @Override // defpackage.en6
        public /* bridge */ /* synthetic */ Typeface invoke(lc6 lc6Var, rd6 rd6Var, nd6 nd6Var, od6 od6Var) {
            return m5145invokeDPcqOEQ(lc6Var, rd6Var, nd6Var.m3393unboximpl(), od6Var.m3578unboximpl());
        }

        @dza
        /* JADX INFO: renamed from: invoke-DPcqOEQ, reason: not valid java name */
        public final Typeface m5145invokeDPcqOEQ(@k1b lc6 lc6Var, @dza rd6 rd6Var, int i, int i2) {
            bff<Object> bffVarMo3055resolveDPcqOEQ = wt.this.getFontFamilyResolver().mo3055resolveDPcqOEQ(lc6Var, rd6Var, i, i2);
            if (bffVarMo3055resolveDPcqOEQ instanceof kwg.b) {
                Object value = bffVarMo3055resolveDPcqOEQ.getValue();
                t08.checkNotNull(value, "null cannot be cast to non-null type android.graphics.Typeface");
                return (Typeface) value;
            }
            ewg ewgVar = new ewg(bffVarMo3055resolveDPcqOEQ, wt.this.j);
            wt.this.j = ewgVar;
            return ewgVar.getTypeface();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.List, java.util.List<iz$c<eaf>>] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    public wt(@dza String str, @dza s6g s6gVar, @dza List<iz.c<eaf>> list, @dza List<iz.c<efc>> list2, @dza lc6.b bVar, @dza cz3 cz3Var) {
        this.a = str;
        this.b = s6gVar;
        this.c = list;
        this.d = list2;
        this.e = bVar;
        this.f = cz3Var;
        kv kvVar = new kv(1, cz3Var.getDensity());
        this.g = kvVar;
        this.k = !xt.getHasEmojiCompat(s6gVar) ? false : nq4.a.getFontLoaded().getValue().booleanValue();
        this.l = xt.m5238resolveTextDirectionHeuristicsHklW4sA(s6gVar.m4304getTextDirections_7Xco(), s6gVar.getLocaleList());
        a aVar = new a();
        x5g.setTextMotion(kvVar, s6gVar.getTextMotion());
        eaf eafVarApplySpanStyle = x5g.applySpanStyle(kvVar, s6gVar.toSpanStyle(), aVar, cz3Var, !((Collection) list).isEmpty());
        if (eafVarApplySpanStyle != null) {
            int size = list.size() + 1;
            list = new ArrayList<>(size);
            int i = 0;
            while (i < size) {
                list.add(i == 0 ? new iz.c<>(eafVarApplySpanStyle, 0, this.a.length()) : this.c.get(i - 1));
                i++;
            }
        }
        CharSequence charSequenceCreateCharSequence = vt.createCharSequence(this.a, this.g.getTextSize(), this.b, list, this.d, this.f, aVar, this.k);
        this.h = charSequenceCreateCharSequence;
        this.i = new dj8(charSequenceCreateCharSequence, this.g, this.l);
    }

    @dza
    public final CharSequence getCharSequence$ui_text_release() {
        return this.h;
    }

    @dza
    public final cz3 getDensity() {
        return this.f;
    }

    @dza
    public final lc6.b getFontFamilyResolver() {
        return this.e;
    }

    @Override // defpackage.mwb
    public boolean getHasStaleResolvedFonts() {
        ewg ewgVar = this.j;
        return (ewgVar != null ? ewgVar.isStaleResolvedFont() : false) || (!this.k && xt.getHasEmojiCompat(this.b) && nq4.a.getFontLoaded().getValue().booleanValue());
    }

    @dza
    public final dj8 getLayoutIntrinsics$ui_text_release() {
        return this.i;
    }

    @Override // defpackage.mwb
    public float getMaxIntrinsicWidth() {
        return this.i.getMaxIntrinsicWidth();
    }

    @Override // defpackage.mwb
    public float getMinIntrinsicWidth() {
        return this.i.getMinIntrinsicWidth();
    }

    @dza
    public final List<iz.c<efc>> getPlaceholders() {
        return this.d;
    }

    @dza
    public final List<iz.c<eaf>> getSpanStyles() {
        return this.c;
    }

    @dza
    public final s6g getStyle() {
        return this.b;
    }

    @dza
    public final String getText() {
        return this.a;
    }

    public final int getTextDirectionHeuristic$ui_text_release() {
        return this.l;
    }

    @dza
    public final kv getTextPaint$ui_text_release() {
        return this.g;
    }
}
