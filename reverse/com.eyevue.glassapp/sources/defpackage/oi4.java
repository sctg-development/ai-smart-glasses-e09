package defpackage;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes4.dex */
public class oi4 implements nog<Drawable> {
    public final int a;
    public final boolean b;
    public pi4 c;

    public static class a {
        public static final int c = 300;
        public final int a;
        public boolean b;

        public a() {
            this(300);
        }

        public oi4 build() {
            return new oi4(this.a, this.b);
        }

        public a setCrossFadeEnabled(boolean z) {
            this.b = z;
            return this;
        }

        public a(int i) {
            this.a = i;
        }
    }

    public oi4(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    private jog<Drawable> getResourceTransition() {
        if (this.c == null) {
            this.c = new pi4(this.a, this.b);
        }
        return this.c;
    }

    @Override // defpackage.nog
    public jog<Drawable> build(ig3 ig3Var, boolean z) {
        return ig3Var == ig3.MEMORY_CACHE ? hxa.get() : getResourceTransition();
    }
}
