package defpackage;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class rfe {

    @AutoValue.Builder
    public static abstract class a {
        public abstract a a(it4 it4Var);

        public abstract a b(jx4<?> jx4Var);

        public abstract rfe build();

        public abstract a c(ung<?, byte[]> ungVar);

        public <T> a setEvent(jx4<T> jx4Var, it4 it4Var, ung<T, byte[]> ungVar) {
            b(jx4Var);
            a(it4Var);
            c(ungVar);
            return this;
        }

        public abstract a setTransportContext(mqg mqgVar);

        public abstract a setTransportName(String str);
    }

    public static a builder() {
        return new ek0.b();
    }

    public abstract jx4<?> a();

    public abstract ung<?, byte[]> b();

    public abstract it4 getEncoding();

    public byte[] getPayload() {
        return b().apply(a().getPayload());
    }

    public abstract mqg getTransportContext();

    public abstract String getTransportName();
}
