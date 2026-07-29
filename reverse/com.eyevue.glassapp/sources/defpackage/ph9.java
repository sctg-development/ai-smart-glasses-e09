package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.support.v4.media.MediaDescriptionCompat;
import android.text.TextPaint;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class ph9 {
    public static final int A = 75;
    public static final float[] B = {2.0f, 1.5f, 1.17f, 1.0f, 0.83f, 0.67f};
    public static final int C = 25;
    public static final int x = 25;
    public static final int y = 25;
    public static final float z = 0.87f;
    public final int a;
    public final boolean b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final Typeface n;
    public final Typeface o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;
    public final Typeface t;
    public final float[] u;
    public final int v;
    public final int w;

    public ph9(@kya a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f;
        this.g = aVar.g;
        this.h = aVar.h;
        this.i = aVar.i;
        this.j = aVar.j;
        this.k = aVar.k;
        this.l = aVar.l;
        this.m = aVar.m;
        this.n = aVar.n;
        this.o = aVar.o;
        this.p = aVar.p;
        this.q = aVar.q;
        this.r = aVar.r;
        this.s = aVar.s;
        this.t = aVar.t;
        this.u = aVar.u;
        this.v = aVar.v;
        this.w = aVar.w;
    }

    @kya
    public static a builder(@kya ph9 ph9Var) {
        return new a(ph9Var);
    }

    @kya
    public static a builderWithDefaults(@kya Context context) {
        e64 e64VarCreate = e64.create(context);
        return new a().codeBlockMargin(e64VarCreate.toPx(8)).blockMargin(e64VarCreate.toPx(24)).blockQuoteWidth(e64VarCreate.toPx(4)).bulletListItemStrokeWidth(e64VarCreate.toPx(1)).headingBreakHeight(e64VarCreate.toPx(1)).thematicBreakHeight(e64VarCreate.toPx(4));
    }

    @kya
    public static ph9 create(@kya Context context) {
        return builderWithDefaults(context).build();
    }

    @kya
    public static a emptyBuilder() {
        return new a();
    }

    public void applyBlockQuoteStyle(@kya Paint paint) {
        int iApplyAlpha = this.e;
        if (iApplyAlpha == 0) {
            iApplyAlpha = db2.applyAlpha(paint.getColor(), 25);
        }
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(iApplyAlpha);
    }

    public void applyCodeBlockTextStyle(@kya Paint paint) {
        int i = this.j;
        if (i == 0) {
            i = this.i;
        }
        if (i != 0) {
            paint.setColor(i);
        }
        Typeface typeface = this.o;
        if (typeface == null) {
            typeface = this.n;
        }
        if (typeface != null) {
            paint.setTypeface(typeface);
            int i2 = this.q;
            if (i2 <= 0) {
                i2 = this.p;
            }
            if (i2 > 0) {
                paint.setTextSize(i2);
                return;
            }
            return;
        }
        paint.setTypeface(Typeface.MONOSPACE);
        int i3 = this.q;
        if (i3 <= 0) {
            i3 = this.p;
        }
        if (i3 > 0) {
            paint.setTextSize(i3);
        } else {
            paint.setTextSize(paint.getTextSize() * 0.87f);
        }
    }

    public void applyCodeTextStyle(@kya Paint paint) {
        int i = this.i;
        if (i != 0) {
            paint.setColor(i);
        }
        Typeface typeface = this.n;
        if (typeface != null) {
            paint.setTypeface(typeface);
            int i2 = this.p;
            if (i2 > 0) {
                paint.setTextSize(i2);
                return;
            }
            return;
        }
        paint.setTypeface(Typeface.MONOSPACE);
        int i3 = this.p;
        if (i3 > 0) {
            paint.setTextSize(i3);
        } else {
            paint.setTextSize(paint.getTextSize() * 0.87f);
        }
    }

    public void applyHeadingBreakStyle(@kya Paint paint) {
        int iApplyAlpha = this.s;
        if (iApplyAlpha == 0) {
            iApplyAlpha = db2.applyAlpha(paint.getColor(), 75);
        }
        paint.setColor(iApplyAlpha);
        paint.setStyle(Paint.Style.FILL);
        int i = this.r;
        if (i >= 0) {
            paint.setStrokeWidth(i);
        }
    }

    public void applyHeadingTextStyle(@kya Paint paint, @nu7(from = 1, to = MediaDescriptionCompat.BT_FOLDER_TYPE_YEARS) int i) {
        Typeface typeface = this.t;
        if (typeface == null) {
            paint.setFakeBoldText(true);
        } else {
            paint.setTypeface(typeface);
        }
        float[] fArr = this.u;
        if (fArr == null) {
            fArr = B;
        }
        if (fArr == null || fArr.length < i) {
            throw new IllegalStateException(String.format(Locale.US, "Supplied heading level: %d is invalid, where configured heading sizes are: `%s`", Integer.valueOf(i), Arrays.toString(fArr)));
        }
        paint.setTextSize(paint.getTextSize() * fArr[i - 1]);
    }

    public void applyLinkStyle(@kya TextPaint textPaint) {
        textPaint.setUnderlineText(this.b);
        int i = this.a;
        if (i != 0) {
            textPaint.setColor(i);
        } else {
            textPaint.setColor(textPaint.linkColor);
        }
    }

    public void applyListItemStyle(@kya Paint paint) {
        int color = this.f;
        if (color == 0) {
            color = paint.getColor();
        }
        paint.setColor(color);
        int i = this.g;
        if (i != 0) {
            paint.setStrokeWidth(i);
        }
    }

    public void applyThematicBreakStyle(@kya Paint paint) {
        int iApplyAlpha = this.v;
        if (iApplyAlpha == 0) {
            iApplyAlpha = db2.applyAlpha(paint.getColor(), 25);
        }
        paint.setColor(iApplyAlpha);
        paint.setStyle(Paint.Style.FILL);
        int i = this.w;
        if (i >= 0) {
            paint.setStrokeWidth(i);
        }
    }

    public int getBlockMargin() {
        return this.c;
    }

    public int getBlockQuoteWidth() {
        int i = this.d;
        return i == 0 ? (int) ((this.c * 0.25f) + 0.5f) : i;
    }

    public int getBulletWidth(int i) {
        int iMin = Math.min(this.c, i) / 2;
        int i2 = this.h;
        return (i2 == 0 || i2 > iMin) ? iMin : i2;
    }

    public int getCodeBackgroundColor(@kya Paint paint) {
        int i = this.k;
        return i != 0 ? i : db2.applyAlpha(paint.getColor(), 25);
    }

    public int getCodeBlockBackgroundColor(@kya Paint paint) {
        int i = this.l;
        if (i == 0) {
            i = this.k;
        }
        return i != 0 ? i : db2.applyAlpha(paint.getColor(), 25);
    }

    public int getCodeBlockMargin() {
        return this.m;
    }

    public static class a {
        public int a;
        public boolean b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;
        public int h;
        public int i;
        public int j;
        public int k;
        public int l;
        public int m;
        public Typeface n;
        public Typeface o;
        public int p;
        public int q;
        public int r;
        public int s;
        public Typeface t;
        public float[] u;
        public int v;
        public int w;

        public a() {
            this.b = true;
            this.r = -1;
            this.w = -1;
        }

        @kya
        public a blockMargin(@v1d int i) {
            this.c = i;
            return this;
        }

        @kya
        public a blockQuoteColor(@m92 int i) {
            this.e = i;
            return this;
        }

        @kya
        public a blockQuoteWidth(@v1d int i) {
            this.d = i;
            return this;
        }

        @kya
        public ph9 build() {
            return new ph9(this);
        }

        @kya
        public a bulletListItemStrokeWidth(@v1d int i) {
            this.g = i;
            return this;
        }

        @kya
        public a bulletWidth(@v1d int i) {
            this.h = i;
            return this;
        }

        @kya
        public a codeBackgroundColor(@m92 int i) {
            this.k = i;
            return this;
        }

        @kya
        public a codeBlockBackgroundColor(@m92 int i) {
            this.l = i;
            return this;
        }

        @kya
        public a codeBlockMargin(@v1d int i) {
            this.m = i;
            return this;
        }

        @kya
        public a codeBlockTextColor(@m92 int i) {
            this.j = i;
            return this;
        }

        @kya
        public a codeBlockTextSize(@v1d int i) {
            this.q = i;
            return this;
        }

        @kya
        public a codeBlockTypeface(@kya Typeface typeface) {
            this.o = typeface;
            return this;
        }

        @kya
        public a codeTextColor(@m92 int i) {
            this.i = i;
            return this;
        }

        @kya
        public a codeTextSize(@v1d int i) {
            this.p = i;
            return this;
        }

        @kya
        public a codeTypeface(@kya Typeface typeface) {
            this.n = typeface;
            return this;
        }

        @kya
        public a headingBreakColor(@m92 int i) {
            this.s = i;
            return this;
        }

        @kya
        public a headingBreakHeight(@v1d int i) {
            this.r = i;
            return this;
        }

        @kya
        public a headingTextSizeMultipliers(@kya @x3f(MediaDescriptionCompat.BT_FOLDER_TYPE_YEARS) float[] fArr) {
            this.u = fArr;
            return this;
        }

        @kya
        public a headingTypeface(@kya Typeface typeface) {
            this.t = typeface;
            return this;
        }

        @kya
        public a isLinkUnderlined(boolean z) {
            this.b = z;
            return this;
        }

        @kya
        public a linkColor(@m92 int i) {
            this.a = i;
            return this;
        }

        @kya
        public a listItemColor(@m92 int i) {
            this.f = i;
            return this;
        }

        @kya
        public a thematicBreakColor(@m92 int i) {
            this.v = i;
            return this;
        }

        @kya
        public a thematicBreakHeight(@v1d int i) {
            this.w = i;
            return this;
        }

        public a(@kya ph9 ph9Var) {
            this.b = true;
            this.r = -1;
            this.w = -1;
            this.a = ph9Var.a;
            this.b = ph9Var.b;
            this.c = ph9Var.c;
            this.d = ph9Var.d;
            this.e = ph9Var.e;
            this.f = ph9Var.f;
            this.g = ph9Var.g;
            this.h = ph9Var.h;
            this.i = ph9Var.i;
            this.j = ph9Var.j;
            this.k = ph9Var.k;
            this.l = ph9Var.l;
            this.m = ph9Var.m;
            this.n = ph9Var.n;
            this.p = ph9Var.p;
            this.r = ph9Var.r;
            this.s = ph9Var.s;
            this.t = ph9Var.t;
            this.u = ph9Var.u;
            this.v = ph9Var.v;
            this.w = ph9Var.w;
        }
    }

    public void applyLinkStyle(@kya Paint paint) {
        paint.setUnderlineText(this.b);
        int i = this.a;
        if (i != 0) {
            paint.setColor(i);
        } else if (paint instanceof TextPaint) {
            paint.setColor(((TextPaint) paint).linkColor);
        }
    }
}
