package androidx.media3.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import defpackage.d93;
import defpackage.eqf;
import defpackage.fq1;
import defpackage.l1b;
import defpackage.vpf;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends View implements SubtitleView.a {
    public final List<vpf> a;
    public List<d93> b;
    public int c;
    public float d;
    public fq1 e;
    public float f;

    public a(Context context) {
        this(context, null);
    }

    private static d93 repositionVerticalCue(d93 d93Var) {
        d93.c textAlignment = d93Var.buildUpon().setPosition(-3.4028235E38f).setPositionAnchor(Integer.MIN_VALUE).setTextAlignment(null);
        if (d93Var.f == 0) {
            textAlignment.setLine(1.0f - d93Var.e, 0);
        } else {
            textAlignment.setLine((-d93Var.e) - 1.0f, 1);
        }
        int i = d93Var.g;
        if (i == 0) {
            textAlignment.setLineAnchor(2);
        } else if (i == 2) {
            textAlignment.setLineAnchor(0);
        }
        return textAlignment.build();
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        List<d93> list = this.b;
        if (list.isEmpty()) {
            return;
        }
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int paddingBottom = height - getPaddingBottom();
        if (paddingBottom <= paddingTop || width <= paddingLeft) {
            return;
        }
        int i = paddingBottom - paddingTop;
        float fResolveTextSize = eqf.resolveTextSize(this.c, this.d, height, i);
        if (fResolveTextSize <= 0.0f) {
            return;
        }
        int size = list.size();
        int i2 = 0;
        while (i2 < size) {
            d93 d93VarRepositionVerticalCue = list.get(i2);
            if (d93VarRepositionVerticalCue.p != Integer.MIN_VALUE) {
                d93VarRepositionVerticalCue = repositionVerticalCue(d93VarRepositionVerticalCue);
            }
            d93 d93Var = d93VarRepositionVerticalCue;
            int i3 = paddingBottom;
            this.a.get(i2).draw(d93Var, this.e, fResolveTextSize, eqf.resolveTextSize(d93Var.n, d93Var.o, height, i), this.f, canvas, paddingLeft, paddingTop, width, i3);
            i2++;
            size = size;
            i = i;
            paddingBottom = i3;
            width = width;
        }
    }

    @Override // androidx.media3.ui.SubtitleView.a
    public void update(List<d93> list, fq1 fq1Var, float f, int i, float f2) {
        this.b = list;
        this.e = fq1Var;
        this.d = f;
        this.c = i;
        this.f = f2;
        while (this.a.size() < list.size()) {
            this.a.add(new vpf(getContext()));
        }
        invalidate();
    }

    public a(Context context, @l1b AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new ArrayList();
        this.b = Collections.emptyList();
        this.c = 0;
        this.d = 0.0533f;
        this.e = fq1.m;
        this.f = 0.08f;
    }
}
