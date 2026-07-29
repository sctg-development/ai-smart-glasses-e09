package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nTreeJsonDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TreeJsonDecoder.kt\nkotlinx/serialization/json/internal/JsonPrimitiveDecoder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,334:1\n1#2:335\n*E\n"})
public final class o98 extends h2 {

    @dza
    public final a88 j;

    public /* synthetic */ o98(j78 j78Var, a88 a88Var, String str, int i, oo3 oo3Var) {
        this(j78Var, a88Var, (i & 4) != 0 ? null : str);
    }

    @Override // defpackage.vm2
    public int decodeElementIndex(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return 0;
    }

    @Override // defpackage.h2
    @dza
    public a88 getValue() {
        return this.j;
    }

    @Override // defpackage.h2
    @dza
    public a88 o(@dza String str) {
        t08.checkNotNullParameter(str, "tag");
        if (str == mrg.a) {
            return getValue();
        }
        throw new IllegalArgumentException("This input can only handle primitives with 'primitive' tag");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o98(@dza j78 j78Var, @dza a88 a88Var, @k1b String str) {
        super(j78Var, a88Var, str, null);
        t08.checkNotNullParameter(j78Var, "json");
        t08.checkNotNullParameter(a88Var, "value");
        this.j = a88Var;
        i(mrg.a);
    }
}
