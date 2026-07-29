package defpackage;

import android.graphics.Rect;
import android.media.Image;

/* JADX INFO: loaded from: classes4.dex */
@smd(19)
public class y3a {
    public final Image a;
    public int b = 0;
    public Rect c;

    public y3a(@kya Image image) {
        this.a = image;
        this.c = new Rect(0, 0, image.getWidth(), image.getHeight());
    }

    @kya
    public dga build() {
        return new dga(new sdi(this.a), this.b, this.c, 0L, this.a.getWidth(), this.a.getHeight());
    }

    @kya
    public y3a setRotation(int i) {
        dga.c(i);
        this.b = i;
        return this;
    }
}
