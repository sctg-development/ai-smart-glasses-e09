package defpackage;

import java.lang.annotation.Annotation;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@j65
public final class sy2<T> implements tc8<T> {

    @dza
    public final wb8<T> a;

    @k1b
    public final tc8<T> b;

    @dza
    public final List<tc8<?>> c;

    @dza
    public final hhe d;

    public sy2(@dza wb8<T> wb8Var, @k1b tc8<T> tc8Var, @dza tc8<?>[] tc8VarArr) {
        t08.checkNotNullParameter(wb8Var, "serializableClass");
        t08.checkNotNullParameter(tc8VarArr, "typeArgumentsSerializers");
        this.a = wb8Var;
        this.b = tc8Var;
        this.c = q70.asList(tc8VarArr);
        this.d = fx2.withContext(phe.buildSerialDescriptor("kotlinx.serialization.ContextualSerializer", whe.a.a, new hhe[0], new gm6() { // from class: ry2
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return sy2.descriptor$lambda$0(this.a, (az1) obj);
            }
        }), wb8Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h descriptor$lambda$0(sy2 sy2Var, az1 az1Var) {
        hhe descriptor;
        t08.checkNotNullParameter(az1Var, "$this$buildSerialDescriptor");
        tc8<T> tc8Var = sy2Var.b;
        List<Annotation> annotations = (tc8Var == null || (descriptor = tc8Var.getDescriptor()) == null) ? null : descriptor.getAnnotations();
        if (annotations == null) {
            annotations = t82.emptyList();
        }
        az1Var.setAnnotations(annotations);
        return u1h.a;
    }

    private final tc8<T> serializer(pje pjeVar) {
        tc8<T> contextual = pjeVar.getContextual(this.a, this.c);
        if (contextual != null || (contextual = this.b) != null) {
            return contextual;
        }
        fhc.serializerNotRegistered(this.a);
        throw new bg8();
    }

    @Override // defpackage.t04
    @dza
    public T deserialize(@dza vj3 vj3Var) {
        t08.checkNotNullParameter(vj3Var, "decoder");
        return (T) vj3Var.decodeSerializableValue(serializer(vj3Var.getSerializersModule()));
    }

    @Override // defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return this.d;
    }

    @Override // defpackage.gie
    public void serialize(@dza et4 et4Var, @dza T t) {
        t08.checkNotNullParameter(et4Var, "encoder");
        t08.checkNotNullParameter(t, "value");
        et4Var.encodeSerializableValue(serializer(et4Var.getSerializersModule()), t);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public sy2(@dza wb8<T> wb8Var) {
        this(wb8Var, null, qjc.a);
        t08.checkNotNullParameter(wb8Var, "serializableClass");
    }
}
