package defpackage;

import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: loaded from: classes4.dex */
public class k11 extends vi4<BitmapDrawable> implements uo7 {
    public final y11 b;

    public k11(BitmapDrawable bitmapDrawable, y11 y11Var) {
        super(bitmapDrawable);
        this.b = y11Var;
    }

    @Override // defpackage.jnd
    @kya
    public Class<BitmapDrawable> getResourceClass() {
        return BitmapDrawable.class;
    }

    @Override // defpackage.jnd
    public int getSize() {
        return z8h.getBitmapByteSize(((BitmapDrawable) this.a).getBitmap());
    }

    @Override // defpackage.vi4, defpackage.uo7
    public void initialize() {
        ((BitmapDrawable) this.a).getBitmap().prepareToDraw();
    }

    @Override // defpackage.jnd
    public void recycle() {
        this.b.put(((BitmapDrawable) this.a).getBitmap());
    }
}
