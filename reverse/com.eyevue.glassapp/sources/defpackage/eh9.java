package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public class eh9 {
    public final ph9 a;
    public final i90 b;
    public final vtf c;
    public final lu8 d;
    public final eg7 e;
    public final aj7 f;
    public final nh9 g;

    public static class b {
        public ph9 a;
        public i90 b;
        public vtf c;
        public lu8 d;
        public eg7 e;
        public aj7 f;
        public nh9 g;

        @kya
        public b asyncDrawableLoader(@kya i90 i90Var) {
            this.b = i90Var;
            return this;
        }

        @kya
        public eh9 build(@kya ph9 ph9Var, @kya nh9 nh9Var) {
            this.a = ph9Var;
            this.g = nh9Var;
            if (this.b == null) {
                this.b = i90.noOp();
            }
            if (this.c == null) {
                this.c = new wtf();
            }
            if (this.d == null) {
                this.d = new mu8();
            }
            if (this.e == null) {
                this.e = eg7.noOp();
            }
            if (this.f == null) {
                this.f = new bj7();
            }
            return new eh9(this);
        }

        @kya
        public b imageDestinationProcessor(@kya eg7 eg7Var) {
            this.e = eg7Var;
            return this;
        }

        @kya
        public b imageSizeResolver(@kya aj7 aj7Var) {
            this.f = aj7Var;
            return this;
        }

        @kya
        public b linkResolver(@kya lu8 lu8Var) {
            this.d = lu8Var;
            return this;
        }

        @kya
        public b syntaxHighlight(@kya vtf vtfVar) {
            this.c = vtfVar;
            return this;
        }
    }

    @kya
    public static b builder() {
        return new b();
    }

    @kya
    public i90 asyncDrawableLoader() {
        return this.b;
    }

    @kya
    public eg7 imageDestinationProcessor() {
        return this.e;
    }

    @kya
    public aj7 imageSizeResolver() {
        return this.f;
    }

    @kya
    public lu8 linkResolver() {
        return this.d;
    }

    @kya
    public nh9 spansFactory() {
        return this.g;
    }

    @kya
    public vtf syntaxHighlight() {
        return this.c;
    }

    @kya
    public ph9 theme() {
        return this.a;
    }

    private eh9(@kya b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
        this.e = bVar.e;
        this.f = bVar.f;
        this.g = bVar.g;
    }
}
