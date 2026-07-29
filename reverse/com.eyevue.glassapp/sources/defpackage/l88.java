package defpackage;

import java.lang.annotation.Annotation;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class l88 {

    public static final class a implements hhe {
        public final kk8 a;

        public a(dm6<? extends hhe> dm6Var) {
            this.a = mm8.lazy(dm6Var);
        }

        private final hhe getOriginal() {
            return (hhe) this.a.getValue();
        }

        @Override // defpackage.hhe
        public List<Annotation> getAnnotations() {
            return hhe.a.getAnnotations(this);
        }

        @Override // defpackage.hhe
        public List<Annotation> getElementAnnotations(int i) {
            return getOriginal().getElementAnnotations(i);
        }

        @Override // defpackage.hhe
        public hhe getElementDescriptor(int i) {
            return getOriginal().getElementDescriptor(i);
        }

        @Override // defpackage.hhe
        public int getElementIndex(String str) {
            t08.checkNotNullParameter(str, "name");
            return getOriginal().getElementIndex(str);
        }

        @Override // defpackage.hhe
        public String getElementName(int i) {
            return getOriginal().getElementName(i);
        }

        @Override // defpackage.hhe
        public int getElementsCount() {
            return getOriginal().getElementsCount();
        }

        @Override // defpackage.hhe
        public whe getKind() {
            return getOriginal().getKind();
        }

        @Override // defpackage.hhe
        public String getSerialName() {
            return getOriginal().getSerialName();
        }

        @Override // defpackage.hhe
        public boolean isElementOptional(int i) {
            return getOriginal().isElementOptional(i);
        }

        @Override // defpackage.hhe
        public boolean isInline() {
            return hhe.a.isInline(this);
        }

        @Override // defpackage.hhe
        public boolean isNullable() {
            return hhe.a.isNullable(this);
        }
    }

    @dza
    public static final w78 asJsonDecoder(@dza vj3 vj3Var) {
        t08.checkNotNullParameter(vj3Var, "<this>");
        w78 w78Var = vj3Var instanceof w78 ? (w78) vj3Var : null;
        if (w78Var != null) {
            return w78Var;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got " + sdd.getOrCreateKotlinClass(vj3Var.getClass()));
    }

    @dza
    public static final m88 asJsonEncoder(@dza et4 et4Var) {
        t08.checkNotNullParameter(et4Var, "<this>");
        m88 m88Var = et4Var instanceof m88 ? (m88) et4Var : null;
        if (m88Var != null) {
            return m88Var;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got " + sdd.getOrCreateKotlinClass(et4Var.getClass()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final hhe defer(dm6<? extends hhe> dm6Var) {
        return new a(dm6Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void verify(et4 et4Var) {
        asJsonEncoder(et4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void verify(vj3 vj3Var) {
        asJsonDecoder(vj3Var);
    }
}
