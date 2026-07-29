package defpackage;

import java.lang.annotation.Annotation;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class kmc<T> extends c4<T> {

    @dza
    public final wb8<T> a;

    @dza
    public List<? extends Annotation> b;

    @dza
    public final kk8 c;

    public kmc(@dza wb8<T> wb8Var) {
        t08.checkNotNullParameter(wb8Var, "baseClass");
        this.a = wb8Var;
        this.b = t82.emptyList();
        this.c = mm8.lazy(mq8.PUBLICATION, new dm6() { // from class: jmc
            @Override // defpackage.dm6
            public final Object invoke() {
                return kmc.descriptor_delegate$lambda$1(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final hhe descriptor_delegate$lambda$1(final kmc kmcVar) {
        return fx2.withContext(phe.buildSerialDescriptor("kotlinx.serialization.Polymorphic", dmc.a.a, new hhe[0], new gm6() { // from class: imc
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return kmc.descriptor_delegate$lambda$1$lambda$0(this.a, (az1) obj);
            }
        }), kmcVar.getBaseClass());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h descriptor_delegate$lambda$1$lambda$0(kmc kmcVar, az1 az1Var) {
        t08.checkNotNullParameter(az1Var, "$this$buildSerialDescriptor");
        az1.element$default(az1Var, "type", qf1.serializer(yjf.a).getDescriptor(), null, false, 12, null);
        az1.element$default(az1Var, "value", phe.buildSerialDescriptor$default("kotlinx.serialization.Polymorphic<" + kmcVar.getBaseClass().getSimpleName() + '>', whe.a.a, new hhe[0], null, 8, null), null, false, 12, null);
        az1Var.setAnnotations(kmcVar.b);
        return u1h.a;
    }

    @Override // defpackage.c4
    @dza
    public wb8<T> getBaseClass() {
        return this.a;
    }

    @Override // defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return (hhe) this.c.getValue();
    }

    @dza
    public String toString() {
        return "kotlinx.serialization.PolymorphicSerializer(baseClass: " + getBaseClass() + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @o1d
    public kmc(@dza wb8<T> wb8Var, @dza Annotation[] annotationArr) {
        this(wb8Var);
        t08.checkNotNullParameter(wb8Var, "baseClass");
        t08.checkNotNullParameter(annotationArr, "classAnnotations");
        this.b = q70.asList(annotationArr);
    }
}
