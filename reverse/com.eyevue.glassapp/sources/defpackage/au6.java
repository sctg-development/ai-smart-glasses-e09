package defpackage;

import com.bumptech.glide.load.resource.gif.GifDrawable;

/* JADX INFO: loaded from: classes4.dex */
public class au6 extends vi4<GifDrawable> implements uo7 {
    public au6(GifDrawable gifDrawable) {
        super(gifDrawable);
    }

    @Override // defpackage.jnd
    @kya
    public Class<GifDrawable> getResourceClass() {
        return GifDrawable.class;
    }

    @Override // defpackage.jnd
    public int getSize() {
        return ((GifDrawable) this.a).getSize();
    }

    @Override // defpackage.vi4, defpackage.uo7
    public void initialize() {
        ((GifDrawable) this.a).getFirstFrame().prepareToDraw();
    }

    @Override // defpackage.jnd
    public void recycle() {
        ((GifDrawable) this.a).stop();
        ((GifDrawable) this.a).recycle();
    }
}
