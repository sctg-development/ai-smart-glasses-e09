package defpackage;

import android.graphics.Rect;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class zh1 {
    public final ByteBuffer a;
    public final int b;
    public final int c;
    public final int d;
    public int e = 0;
    public Rect f;

    public zh1(@kya ByteBuffer byteBuffer, int i, int i2, int i3) {
        this.a = byteBuffer;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.f = new Rect(0, 0, i, i2);
    }

    @kya
    public dga build() {
        return new dga(new jdi(this.a, this.d), this.e, this.f, 0L, this.b, this.c);
    }

    @kya
    public zh1 setRotation(int i) {
        dga.c(i);
        this.e = i;
        return this;
    }
}
