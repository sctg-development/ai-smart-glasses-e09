package defpackage;

import android.util.SizeF;
import com.arthenica.ffmpegkit.StreamInformation;

/* JADX INFO: loaded from: classes.dex */
public final class a4f {
    public final float a;
    public final float b;

    @smd(21)
    public static final class a {
        private a() {
        }

        @kya
        @la4
        public static SizeF a(@kya a4f a4fVar) {
            fqc.checkNotNull(a4fVar);
            return new SizeF(a4fVar.getWidth(), a4fVar.getHeight());
        }

        @kya
        @la4
        public static a4f b(@kya SizeF sizeF) {
            fqc.checkNotNull(sizeF);
            return new a4f(sizeF.getWidth(), sizeF.getHeight());
        }
    }

    public a4f(float f, float f2) {
        this.a = fqc.checkArgumentFinite(f, StreamInformation.KEY_WIDTH);
        this.b = fqc.checkArgumentFinite(f2, StreamInformation.KEY_HEIGHT);
    }

    @kya
    @smd(21)
    public static a4f toSizeFCompat(@kya SizeF sizeF) {
        return a.b(sizeF);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a4f)) {
            return false;
        }
        a4f a4fVar = (a4f) obj;
        return a4fVar.a == this.a && a4fVar.b == this.b;
    }

    public float getHeight() {
        return this.b;
    }

    public float getWidth() {
        return this.a;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.a) ^ Float.floatToIntBits(this.b);
    }

    @kya
    @smd(21)
    public SizeF toSizeF() {
        return a.a(this);
    }

    @kya
    public String toString() {
        return this.a + "x" + this.b;
    }
}
