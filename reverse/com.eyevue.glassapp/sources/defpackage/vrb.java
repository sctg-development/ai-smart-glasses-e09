package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class vrb {

    public static final class a extends vrb {

        @dza
        public final w1c a;

        public a(@dza w1c w1cVar) {
            super(null);
            this.a = w1cVar;
        }

        @Override // defpackage.vrb
        @dza
        public ocd getBounds() {
            return this.a.getBounds();
        }

        @dza
        public final w1c getPath() {
            return this.a;
        }
    }

    @bk7
    public static final class b extends vrb {

        @dza
        public final ocd a;

        public b(@dza ocd ocdVar) {
            super(null);
            this.a = ocdVar;
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && t08.areEqual(this.a, ((b) obj).a);
        }

        @Override // defpackage.vrb
        @dza
        public ocd getBounds() {
            return this.a;
        }

        @dza
        public final ocd getRect() {
            return this.a;
        }

        public int hashCode() {
            return this.a.hashCode();
        }
    }

    @p9f({"SMAP\nOutline.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Outline.kt\nandroidx/compose/ui/graphics/Outline$Rounded\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,297:1\n1#2:298\n*E\n"})
    @bk7
    public static final class c extends vrb {

        @dza
        public final dtd a;

        @k1b
        public final w1c b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(@dza dtd dtdVar) {
            super(0 == true ? 1 : 0);
            w1c w1cVar = null;
            this.a = dtdVar;
            if (!gtd.isSimple(dtdVar)) {
                w1c w1cVarPath = hu.Path();
                w1c.addRoundRect$default(w1cVarPath, dtdVar, null, 2, null);
                w1cVar = w1cVarPath;
            }
            this.b = w1cVar;
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && t08.areEqual(this.a, ((c) obj).a);
        }

        @Override // defpackage.vrb
        @dza
        public ocd getBounds() {
            return gtd.getBoundingRect(this.a);
        }

        @dza
        public final dtd getRoundRect() {
            return this.a;
        }

        @k1b
        public final w1c getRoundRectPath$ui_graphics_release() {
            return this.b;
        }

        public int hashCode() {
            return this.a.hashCode();
        }
    }

    public /* synthetic */ vrb(oo3 oo3Var) {
        this();
    }

    @dza
    public abstract ocd getBounds();

    private vrb() {
    }
}
