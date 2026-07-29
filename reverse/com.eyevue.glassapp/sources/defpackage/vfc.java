package defpackage;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class vfc implements qc6 {
    public static final int b = 8;

    @dza
    public final ahc a = ehc.PlatformTypefaces();

    @Override // defpackage.qc6
    @k1b
    public kwg resolve(@dza iwg iwgVar, @dza wfc wfcVar, @dza gm6<? super kwg.b, u1h> gm6Var, @dza gm6<? super iwg, ? extends Object> gm6Var2) {
        Typeface typefaceMo3800getNativeTypefacePYhJU0U;
        lc6 fontFamily = iwgVar.getFontFamily();
        if (fontFamily == null ? true : fontFamily instanceof tp3) {
            typefaceMo3800getNativeTypefacePYhJU0U = this.a.mo163createDefaultFO1MlWM(iwgVar.getFontWeight(), iwgVar.m2338getFontStyle_LCdwA());
        } else if (fontFamily instanceof rq6) {
            typefaceMo3800getNativeTypefacePYhJU0U = this.a.mo164createNamedRetOiIg((rq6) iwgVar.getFontFamily(), iwgVar.getFontWeight(), iwgVar.m2338getFontStyle_LCdwA());
        } else {
            if (!(fontFamily instanceof mz8)) {
                return null;
            }
            tvg typeface = ((mz8) iwgVar.getFontFamily()).getTypeface();
            t08.checkNotNull(typeface, "null cannot be cast to non-null type androidx.compose.ui.text.platform.AndroidTypeface");
            typefaceMo3800getNativeTypefacePYhJU0U = ((rv) typeface).mo3800getNativeTypefacePYhJU0U(iwgVar.getFontWeight(), iwgVar.m2338getFontStyle_LCdwA(), iwgVar.m2339getFontSynthesisGVVA2EU());
        }
        return new kwg.b(typefaceMo3800getNativeTypefacePYhJU0U, false, 2, null);
    }
}
