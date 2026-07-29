package defpackage;

import java.lang.annotation.Annotation;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class m78 implements tc8<k78> {

    @dza
    public static final m78 a = new m78();

    @dza
    public static final hhe b = a.b;

    public static final class a implements hhe {

        @dza
        public static final a b = new a();

        @dza
        public static final String c = "kotlinx.serialization.json.JsonArray";
        public final /* synthetic */ hhe a = qf1.ListSerializer(k88.a).getDescriptor();

        private a() {
        }

        @j65
        public static /* synthetic */ void getSerialName$annotations() {
        }

        @Override // defpackage.hhe
        @dza
        public List<Annotation> getAnnotations() {
            return this.a.getAnnotations();
        }

        @Override // defpackage.hhe
        @j65
        @dza
        public List<Annotation> getElementAnnotations(int i) {
            return this.a.getElementAnnotations(i);
        }

        @Override // defpackage.hhe
        @j65
        @dza
        public hhe getElementDescriptor(int i) {
            return this.a.getElementDescriptor(i);
        }

        @Override // defpackage.hhe
        @j65
        public int getElementIndex(@dza String str) {
            t08.checkNotNullParameter(str, "name");
            return this.a.getElementIndex(str);
        }

        @Override // defpackage.hhe
        @j65
        @dza
        public String getElementName(int i) {
            return this.a.getElementName(i);
        }

        @Override // defpackage.hhe
        public int getElementsCount() {
            return this.a.getElementsCount();
        }

        @Override // defpackage.hhe
        @dza
        public whe getKind() {
            return this.a.getKind();
        }

        @Override // defpackage.hhe
        @dza
        public String getSerialName() {
            return c;
        }

        @Override // defpackage.hhe
        @j65
        public boolean isElementOptional(int i) {
            return this.a.isElementOptional(i);
        }

        @Override // defpackage.hhe
        public boolean isInline() {
            return this.a.isInline();
        }

        @Override // defpackage.hhe
        public boolean isNullable() {
            return this.a.isNullable();
        }
    }

    private m78() {
    }

    @Override // defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return b;
    }

    @Override // defpackage.t04
    @dza
    public k78 deserialize(@dza vj3 vj3Var) {
        t08.checkNotNullParameter(vj3Var, "decoder");
        l88.verify(vj3Var);
        return new k78((List) qf1.ListSerializer(k88.a).deserialize(vj3Var));
    }

    @Override // defpackage.gie
    public void serialize(@dza et4 et4Var, @dza k78 k78Var) {
        t08.checkNotNullParameter(et4Var, "encoder");
        t08.checkNotNullParameter(k78Var, "value");
        l88.verify(et4Var);
        qf1.ListSerializer(k88.a).serialize(et4Var, k78Var);
    }
}
