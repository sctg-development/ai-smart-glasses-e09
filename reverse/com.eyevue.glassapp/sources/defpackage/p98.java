package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nTreeJsonEncoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TreeJsonEncoder.kt\nkotlinx/serialization/json/internal/JsonPrimitiveEncoder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,280:1\n1#2:281\n*E\n"})
public final class p98 extends j2 {

    @k1b
    public a88 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p98(@dza j78 j78Var, @dza gm6<? super a88, u1h> gm6Var) {
        super(j78Var, gm6Var, null);
        t08.checkNotNullParameter(j78Var, "json");
        t08.checkNotNullParameter(gm6Var, "nodeConsumer");
        f(mrg.a);
    }

    @Override // defpackage.j2
    @dza
    public a88 getCurrent() {
        a88 a88Var = this.g;
        if (a88Var != null) {
            return a88Var;
        }
        throw new IllegalArgumentException("Primitive element has not been recorded. Is call to .encodeXxx is missing in serializer?");
    }

    @Override // defpackage.j2
    public void putElement(@dza String str, @dza a88 a88Var) {
        t08.checkNotNullParameter(str, "key");
        t08.checkNotNullParameter(a88Var, "element");
        if (str != mrg.a) {
            throw new IllegalArgumentException("This output can only consume primitives with 'primitive' tag");
        }
        if (this.g != null) {
            throw new IllegalArgumentException("Primitive element was already recorded. Does call to .encodeXxx happen more than once?");
        }
        this.g = a88Var;
        y().invoke(a88Var);
    }
}
