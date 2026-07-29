package defpackage;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class c85 {

    @AutoValue.Builder
    public static abstract class a {
        @kya
        public abstract c85 build();

        @kya
        public abstract a setOriginAssociatedProductId(@l1b Integer num);
    }

    @kya
    public static a builder() {
        return new ej0.b();
    }

    @l1b
    public abstract Integer getOriginAssociatedProductId();
}
