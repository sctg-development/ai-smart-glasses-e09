package androidx.media3.ui;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import defpackage.a64;
import defpackage.d93;
import defpackage.eqf;
import defpackage.f4h;
import defpackage.fq1;
import defpackage.l1b;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class SubtitleView extends FrameLayout {
    public static final float L = 0.0533f;
    public static final float M = 0.08f;
    public static final int N = 1;
    public static final int Q = 2;
    public int C;
    public a F;
    public View H;
    public List<d93> a;
    public fq1 b;
    public int c;
    public float d;
    public float e;
    public boolean f;
    public boolean m;

    public interface a {
        void update(List<d93> list, fq1 fq1Var, float f, int i, float f2);
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public SubtitleView(Context context) {
        this(context, null);
    }

    private List<d93> getCuesWithStylingPreferencesApplied() {
        if (this.f && this.m) {
            return this.a;
        }
        ArrayList arrayList = new ArrayList(this.a.size());
        for (int i = 0; i < this.a.size(); i++) {
            arrayList.add(removeEmbeddedStyling(this.a.get(i)));
        }
        return arrayList;
    }

    private float getUserCaptionFontScale() {
        CaptioningManager captioningManager;
        if (isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return 1.0f;
        }
        return captioningManager.getFontScale();
    }

    private fq1 getUserCaptionStyle() {
        if (isInEditMode()) {
            return fq1.m;
        }
        CaptioningManager captioningManager = (CaptioningManager) getContext().getSystemService("captioning");
        return (captioningManager == null || !captioningManager.isEnabled()) ? fq1.m : fq1.createFromCaptionStyle(captioningManager.getUserStyle());
    }

    private d93 removeEmbeddedStyling(d93 d93Var) {
        d93.c cVarBuildUpon = d93Var.buildUpon();
        if (!this.f) {
            eqf.removeAllEmbeddedStyling(cVarBuildUpon);
        } else if (!this.m) {
            eqf.removeEmbeddedFontSizes(cVarBuildUpon);
        }
        return cVarBuildUpon.build();
    }

    private void setTextSize(int i, float f) {
        this.c = i;
        this.d = f;
        updateOutput();
    }

    private <T extends View & a> void setView(T t) {
        removeView(this.H);
        View view = this.H;
        if (view instanceof i) {
            ((i) view).destroy();
        }
        this.H = t;
        this.F = t;
        addView(t);
    }

    private void updateOutput() {
        this.F.update(getCuesWithStylingPreferencesApplied(), this.b, this.d, this.c, this.e);
    }

    public void setApplyEmbeddedFontSizes(boolean z) {
        this.m = z;
        updateOutput();
    }

    public void setApplyEmbeddedStyles(boolean z) {
        this.f = z;
        updateOutput();
    }

    public void setBottomPaddingFraction(float f) {
        this.e = f;
        updateOutput();
    }

    public void setCues(@l1b List<d93> list) {
        if (list == null) {
            list = Collections.emptyList();
        }
        this.a = list;
        updateOutput();
    }

    public void setFixedTextSize(@a64 int i, float f) {
        Context context = getContext();
        setTextSize(2, TypedValue.applyDimension(i, f, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }

    public void setFractionalTextSize(float f) {
        setFractionalTextSize(f, false);
    }

    public void setStyle(fq1 fq1Var) {
        this.b = fq1Var;
        updateOutput();
    }

    public void setUserDefaultStyle() {
        setStyle(getUserCaptionStyle());
    }

    public void setUserDefaultTextSize() {
        setFractionalTextSize(getUserCaptionFontScale() * 0.0533f);
    }

    public void setViewType(int i) {
        if (this.C == i) {
            return;
        }
        if (i == 1) {
            setView(new androidx.media3.ui.a(getContext()));
        } else {
            if (i != 2) {
                throw new IllegalArgumentException();
            }
            setView(new i(getContext()));
        }
        this.C = i;
    }

    public SubtitleView(Context context, @l1b AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = Collections.emptyList();
        this.b = fq1.m;
        this.c = 0;
        this.d = 0.0533f;
        this.e = 0.08f;
        this.f = true;
        this.m = true;
        androidx.media3.ui.a aVar = new androidx.media3.ui.a(context);
        this.F = aVar;
        this.H = aVar;
        addView(aVar);
        this.C = 1;
    }

    public void setFractionalTextSize(float f, boolean z) {
        setTextSize(z ? 1 : 0, f);
    }
}
