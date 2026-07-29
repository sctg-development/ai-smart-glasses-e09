package defpackage;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class e85 {

    @AutoValue.Builder
    public static abstract class a {
        @kya
        public abstract e85 build();

        @kya
        public abstract a setPrequest(@l1b c85 c85Var);
    }

    @kya
    public static a builder() {
        return new fj0.b();
    }

    @l1b
    public abstract c85 getPrequest();
}
