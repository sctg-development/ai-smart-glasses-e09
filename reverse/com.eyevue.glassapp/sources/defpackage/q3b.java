package defpackage;

import java.lang.annotation.Annotation;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nObjectSerializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ObjectSerializer.kt\nkotlinx/serialization/internal/ObjectSerializer\n+ 2 Decoding.kt\nkotlinx/serialization/encoding/DecodingKt\n*L\n1#1,57:1\n570#2,4:58\n*S KotlinDebug\n*F\n+ 1 ObjectSerializer.kt\nkotlinx/serialization/internal/ObjectSerializer\n*L\n43#1:58,4\n*E\n"})
@o1d
public final class q3b<T> implements tc8<T> {

    @dza
    public final T a;

    @dza
    public List<? extends Annotation> b;

    @dza
    public final kk8 c;

    public q3b(@dza final String str, @dza T t) {
        t08.checkNotNullParameter(str, "serialName");
        t08.checkNotNullParameter(t, "objectInstance");
        this.a = t;
        this.b = t82.emptyList();
        this.c = mm8.lazy(mq8.PUBLICATION, new dm6() { // from class: o3b
            @Override // defpackage.dm6
            public final Object invoke() {
                return q3b.descriptor_delegate$lambda$1(str, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final hhe descriptor_delegate$lambda$1(String str, final q3b q3bVar) {
        return phe.buildSerialDescriptor(str, knf.d.a, new hhe[0], new gm6() { // from class: p3b
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return q3b.descriptor_delegate$lambda$1$lambda$0(this.a, (az1) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h descriptor_delegate$lambda$1$lambda$0(q3b q3bVar, az1 az1Var) {
        t08.checkNotNullParameter(az1Var, "$this$buildSerialDescriptor");
        az1Var.setAnnotations(q3bVar.b);
        return u1h.a;
    }

    @Override // defpackage.t04
    @dza
    public T deserialize(@dza vj3 vj3Var) {
        int iDecodeElementIndex;
        t08.checkNotNullParameter(vj3Var, "decoder");
        hhe descriptor = getDescriptor();
        vm2 vm2VarBeginStructure = vj3Var.beginStructure(descriptor);
        if (vm2VarBeginStructure.decodeSequentially() || (iDecodeElementIndex = vm2VarBeginStructure.decodeElementIndex(getDescriptor())) == -1) {
            u1h u1hVar = u1h.a;
            vm2VarBeginStructure.endStructure(descriptor);
            return this.a;
        }
        throw new fie("Unexpected index " + iDecodeElementIndex);
    }

    @Override // defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return (hhe) this.c.getValue();
    }

    @Override // defpackage.gie
    public void serialize(@dza et4 et4Var, @dza T t) {
        t08.checkNotNullParameter(et4Var, "encoder");
        t08.checkNotNullParameter(t, "value");
        et4Var.beginStructure(getDescriptor()).endStructure(getDescriptor());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @o1d
    public q3b(@dza String str, @dza T t, @dza Annotation[] annotationArr) {
        this(str, t);
        t08.checkNotNullParameter(str, "serialName");
        t08.checkNotNullParameter(t, "objectInstance");
        t08.checkNotNullParameter(annotationArr, "classAnnotations");
        this.b = q70.asList(annotationArr);
    }
}
