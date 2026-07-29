package defpackage;

import android.os.Build;
import android.text.StaticLayout;

/* JADX INFO: loaded from: classes.dex */
@smd(23)
public final class bgf implements ogf {
    @Override // defpackage.ogf
    @la4
    @dza
    public StaticLayout create(@dza qgf qgfVar) {
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(qgfVar.getText(), qgfVar.getStart(), qgfVar.getEnd(), qgfVar.getPaint(), qgfVar.getWidth());
        builderObtain.setTextDirection(qgfVar.getTextDir());
        builderObtain.setAlignment(qgfVar.getAlignment());
        builderObtain.setMaxLines(qgfVar.getMaxLines());
        builderObtain.setEllipsize(qgfVar.getEllipsize());
        builderObtain.setEllipsizedWidth(qgfVar.getEllipsizedWidth());
        builderObtain.setLineSpacing(qgfVar.getLineSpacingExtra(), qgfVar.getLineSpacingMultiplier());
        builderObtain.setIncludePad(qgfVar.getIncludePadding());
        builderObtain.setBreakStrategy(qgfVar.getBreakStrategy());
        builderObtain.setHyphenationFrequency(qgfVar.getHyphenationFrequency());
        builderObtain.setIndents(qgfVar.getLeftIndents(), qgfVar.getRightIndents());
        int i = Build.VERSION.SDK_INT;
        cgf.setJustificationMode(builderObtain, qgfVar.getJustificationMode());
        if (i >= 28) {
            egf.setUseLineSpacingFromFallbacks(builderObtain, qgfVar.getUseFallbackLineSpacing());
        }
        if (i >= 33) {
            lgf.setLineBreakConfig(builderObtain, qgfVar.getLineBreakStyle(), qgfVar.getLineBreakWordStyle());
        }
        return builderObtain.build();
    }

    @Override // defpackage.ogf
    public boolean isFallbackLineSpacingEnabled(@dza StaticLayout staticLayout, boolean z) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            return lgf.isFallbackLineSpacingEnabled(staticLayout);
        }
        if (i >= 28) {
            return z;
        }
        return false;
    }
}
