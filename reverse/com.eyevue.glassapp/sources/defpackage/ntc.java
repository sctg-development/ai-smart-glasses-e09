package defpackage;

import defpackage.ltc;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nCollectionSerializers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectionSerializers.kt\nkotlinx/serialization/internal/PrimitiveArraySerializer\n+ 2 Encoding.kt\nkotlinx/serialization/encoding/EncodingKt\n*L\n1#1,283:1\n488#2,4:284\n*S KotlinDebug\n*F\n+ 1 CollectionSerializers.kt\nkotlinx/serialization/internal/PrimitiveArraySerializer\n*L\n174#1:284,4\n*E\n"})
@o1d
public abstract class ntc<Element, Array, Builder extends ltc<Array>> extends h82<Element, Array, Builder> {

    @dza
    public final hhe b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ntc(@dza tc8<Element> tc8Var) {
        super(tc8Var, null);
        t08.checkNotNullParameter(tc8Var, "primitiveSerializer");
        this.b = new mtc(tc8Var.getDescriptor());
    }

    @Override // defpackage.t0
    @dza
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Builder builder() {
        return toBuilder(empty());
    }

    @Override // defpackage.t0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final int builderSize(@dza Builder builder) {
        t08.checkNotNullParameter(builder, "<this>");
        return builder.getPosition$kotlinx_serialization_core();
    }

    @Override // defpackage.t0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final void checkCapacity(@dza Builder builder, int i) {
        t08.checkNotNullParameter(builder, "<this>");
        builder.ensureCapacity$kotlinx_serialization_core(i);
    }

    @Override // defpackage.t0
    @dza
    public final Iterator<Element> collectionIterator(Array array) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    @Override // defpackage.h82
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final void insert(@dza Builder builder, int i, Element element) {
        t08.checkNotNullParameter(builder, "<this>");
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }

    @Override // defpackage.t0, defpackage.t04
    public final Array deserialize(@dza vj3 vj3Var) {
        t08.checkNotNullParameter(vj3Var, "decoder");
        return merge(vj3Var, null);
    }

    @Override // defpackage.t0
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final Array toResult(@dza Builder builder) {
        t08.checkNotNullParameter(builder, "<this>");
        return (Array) builder.build$kotlinx_serialization_core();
    }

    public abstract Array empty();

    @Override // defpackage.h82, defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public final hhe getDescriptor() {
        return this.b;
    }

    public abstract void readElement(@dza vm2 vm2Var, int i, @dza Builder builder, boolean z);

    @Override // defpackage.h82, defpackage.t0, defpackage.gie
    public final void serialize(@dza et4 et4Var, Array array) {
        t08.checkNotNullParameter(et4Var, "encoder");
        int iCollectionSize = collectionSize(array);
        hhe hheVar = this.b;
        ym2 ym2VarBeginCollection = et4Var.beginCollection(hheVar, iCollectionSize);
        writeContent(ym2VarBeginCollection, array, iCollectionSize);
        ym2VarBeginCollection.endStructure(hheVar);
    }

    public abstract void writeContent(@dza ym2 ym2Var, Array array, int i);
}
