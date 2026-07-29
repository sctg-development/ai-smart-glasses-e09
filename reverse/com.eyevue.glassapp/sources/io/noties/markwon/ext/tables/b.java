package io.noties.markwon.ext.tables;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;
import defpackage.g5g;
import defpackage.h90;
import defpackage.haf;
import defpackage.kya;
import defpackage.l1b;
import defpackage.l90;
import defpackage.lwf;
import defpackage.nrf;
import defpackage.nu7;
import defpackage.oq8;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class b extends ReplacementSpan {
    public static final int M = 0;
    public static final int N = 1;
    public static final int Q = 2;
    public int F;
    public int H;
    public f L;
    public final io.noties.markwon.ext.tables.d a;
    public final List<e> b;
    public final List<Layout> c;
    public final boolean e;
    public final boolean f;
    public final Rect m = new Rect();
    public final Paint C = new Paint(1);
    public final TextPaint d = new TextPaint();

    public class a implements Runnable {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;
        public final /* synthetic */ e c;

        public a(int i, int i2, e eVar) {
            this.a = i;
            this.b = i2;
            this.c = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            f fVar = b.this.L;
            if (fVar != null) {
                b.this.c.remove(this.a);
                b.this.makeLayout(this.a, this.b, this.c);
                fVar.invalidate();
            }
        }
    }

    /* JADX INFO: renamed from: io.noties.markwon.ext.tables.b$b, reason: collision with other inner class name */
    public class C0428b extends d {
        public final /* synthetic */ Runnable a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0428b(Runnable runnable) {
            super(null);
            this.a = runnable;
        }

        @Override // io.noties.markwon.ext.tables.b.d, android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(@kya Drawable drawable) {
            this.a.run();
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    public static abstract class d implements Drawable.Callback {
        private d() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(@kya Drawable drawable) {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(@kya Drawable drawable, @kya Runnable runnable, long j) {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(@kya Drawable drawable, @kya Runnable runnable) {
        }

        public /* synthetic */ d(a aVar) {
            this();
        }
    }

    public static class e {
        public final int a;
        public final CharSequence b;

        public e(int i, CharSequence charSequence) {
            this.a = i;
            this.b = charSequence;
        }

        public int alignment() {
            return this.a;
        }

        public CharSequence text() {
            return this.b;
        }

        @kya
        public String toString() {
            return "Cell{alignment=" + this.a + ", text=" + ((Object) this.b) + '}';
        }
    }

    public interface f {
        void invalidate();
    }

    public b(@kya io.noties.markwon.ext.tables.d dVar, @kya List<e> list, boolean z, boolean z2) {
        this.a = dVar;
        this.b = list;
        this.c = new ArrayList(list.size());
        this.e = z;
        this.f = z2;
    }

    @nrf({"SwitchIntDef"})
    private static Layout.Alignment alignment(int i) {
        if (i != 1) {
            return i != 2 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void makeLayout(int i, int i2, @kya e eVar) {
        a aVar = new a(i, i2, eVar);
        CharSequence charSequence = eVar.b;
        Spannable spannableString = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(eVar.b);
        StaticLayout staticLayout = new StaticLayout(spannableString, this.d, i2, alignment(eVar.a), 1.0f, 0.0f, false);
        g5g.applyTo(spannableString, staticLayout);
        scheduleAsyncDrawables(spannableString, aVar);
        this.c.add(i, staticLayout);
    }

    private void makeNewLayouts() {
        this.d.setFakeBoldText(this.e);
        int size = this.b.size();
        int iD = d(size) - (this.a.tableCellPadding() * 2);
        this.c.clear();
        int size2 = this.b.size();
        for (int i = 0; i < size2; i++) {
            makeLayout(i, iD, this.b.get(i));
        }
    }

    private boolean recreateLayouts(int i) {
        return this.F != i;
    }

    private void scheduleAsyncDrawables(@kya Spannable spannable, @kya Runnable runnable) {
        l90[] l90VarArr = (l90[]) spannable.getSpans(0, spannable.length(), l90.class);
        if (l90VarArr == null || l90VarArr.length <= 0) {
            return;
        }
        for (l90 l90Var : l90VarArr) {
            h90 drawable = l90Var.getDrawable();
            if (!drawable.isAttached()) {
                drawable.setCallback2(new C0428b(runnable));
            }
        }
    }

    public int cellWidth() {
        return d(this.c.size());
    }

    public int d(int i) {
        return (int) (((this.F * 1.0f) / i) + 0.5f);
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0156  */
    @Override // android.text.style.ReplacementSpan
    public void draw(@kya Canvas canvas, CharSequence charSequence, @nu7(from = 0) int i, @nu7(from = 0) int i2, float f2, int i3, int i4, int i5, @kya Paint paint) {
        boolean z;
        f fVar;
        boolean z2;
        float f3 = f2;
        int iWidth = haf.width(canvas, charSequence);
        if (recreateLayouts(iWidth)) {
            this.F = iWidth;
            if (paint instanceof TextPaint) {
                this.d.set((TextPaint) paint);
            } else {
                this.d.set(paint);
            }
            makeNewLayouts();
        }
        int iTableCellPadding = this.a.tableCellPadding();
        int size = this.c.size();
        int iD = d(size);
        int i6 = iD - (this.F / size);
        if (this.e) {
            this.a.applyTableHeaderRowStyle(this.C);
        } else if (this.f) {
            this.a.applyTableOddRowStyle(this.C);
        } else {
            this.a.applyTableEvenRowStyle(this.C);
        }
        if (this.C.getColor() != 0) {
            int iSave = canvas.save();
            try {
                this.m.set(0, 0, this.F, i5 - i3);
                canvas.translate(f3, i3);
                canvas.drawRect(this.m, this.C);
                canvas.restoreToCount(iSave);
            } catch (Throwable th) {
                canvas.restoreToCount(iSave);
                throw th;
            }
        }
        this.C.set(paint);
        this.a.applyTableBorderStyle(this.C);
        int iTableBorderWidth = this.a.tableBorderWidth(this.C);
        boolean z3 = iTableBorderWidth > 0;
        int i7 = i5 - i3;
        int i8 = (i7 - this.H) / 4;
        if (z3) {
            lwf[] lwfVarArr = (lwf[]) ((Spanned) charSequence).getSpans(i, i2, lwf.class);
            if (lwfVarArr == null || lwfVarArr.length <= 0 || !oq8.selfStart(i, charSequence, lwfVarArr[0])) {
                z2 = false;
            } else {
                this.m.set((int) f3, i3, this.F, i3 + iTableBorderWidth);
                canvas.drawRect(this.m, this.C);
                z2 = true;
            }
            this.m.set((int) f3, i5 - iTableBorderWidth, this.F, i5);
            canvas.drawRect(this.m, this.C);
            z = z2;
        } else {
            z = false;
        }
        int i9 = iTableBorderWidth / 2;
        int i10 = z ? iTableBorderWidth : 0;
        int i11 = i7 - iTableBorderWidth;
        int i12 = 0;
        int height = 0;
        while (i12 < size) {
            Layout layout = this.c.get(i12);
            int iSave2 = canvas.save();
            try {
                canvas.translate((i12 * iD) + f3, i3);
                if (z3) {
                    if (i12 == 0) {
                        this.m.set(0, i10, iTableBorderWidth, i11);
                    } else {
                        this.m.set(-i9, i10, i9, i11);
                    }
                    canvas.drawRect(this.m, this.C);
                    if (i12 == size - 1) {
                        this.m.set((iD - iTableBorderWidth) - i6, i10, iD - i6, i11);
                        canvas.drawRect(this.m, this.C);
                    }
                }
                int i13 = iTableCellPadding;
                canvas.translate(i13, i13 + i8);
                layout.draw(canvas);
                if (layout.getHeight() > height) {
                    height = layout.getHeight();
                }
                canvas.restoreToCount(iSave2);
                i12++;
                f3 = f2;
                iTableCellPadding = i13;
                i9 = i9;
            } catch (Throwable th2) {
                canvas.restoreToCount(iSave2);
                throw th2;
            }
        }
        if (this.H == height || (fVar = this.L) == null) {
            return;
        }
        fVar.invalidate();
    }

    @l1b
    public Layout findLayoutForHorizontalOffset(int i) {
        int size = this.c.size();
        int iD = i / d(size);
        if (iD >= size) {
            return null;
        }
        return this.c.get(iD);
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(@kya Paint paint, CharSequence charSequence, @nu7(from = 0) int i, @nu7(from = 0) int i2, @l1b Paint.FontMetricsInt fontMetricsInt) {
        if (this.c.size() > 0 && fontMetricsInt != null) {
            Iterator<Layout> it = this.c.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                int height = it.next().getHeight();
                if (height > i3) {
                    i3 = height;
                }
            }
            this.H = i3;
            int i4 = -(i3 + (this.a.tableCellPadding() * 2));
            fontMetricsInt.ascent = i4;
            fontMetricsInt.descent = 0;
            fontMetricsInt.top = i4;
            fontMetricsInt.bottom = 0;
        }
        return this.F;
    }

    public void invalidator(@l1b f fVar) {
        this.L = fVar;
    }
}
