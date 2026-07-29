package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class mp7 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class a<T> implements oq6<T> {
        public final /* synthetic */ tc8<T> a;

        public a(tc8<T> tc8Var) {
            this.a = tc8Var;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.oq6
        public tc8<?>[] childSerializers() {
            return new tc8[]{this.a};
        }

        @Override // defpackage.t04
        public T deserialize(vj3 vj3Var) {
            t08.checkNotNullParameter(vj3Var, "decoder");
            throw new IllegalStateException("unsupported");
        }

        @Override // defpackage.tc8, defpackage.gie, defpackage.t04
        public hhe getDescriptor() {
            throw new IllegalStateException("unsupported");
        }

        @Override // defpackage.gie
        public void serialize(et4 et4Var, T t) {
            t08.checkNotNullParameter(et4Var, "encoder");
            throw new IllegalStateException("unsupported");
        }

        @Override // defpackage.oq6
        public tc8<?>[] typeParametersSerializers() {
            return oq6.a.typeParametersSerializers(this);
        }
    }

    @uy7
    @dza
    public static final <T> hhe InlinePrimitiveDescriptor(@dza String str, @dza tc8<T> tc8Var) {
        t08.checkNotNullParameter(str, "name");
        t08.checkNotNullParameter(tc8Var, "primitiveSerializer");
        return new lp7(str, new a(tc8Var));
    }
}
