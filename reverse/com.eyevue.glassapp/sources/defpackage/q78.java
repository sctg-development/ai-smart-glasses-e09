package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public abstract class q78<T> implements tc8<T> {

    @dza
    public final wb8<T> a;

    @dza
    public final hhe b;

    public q78(@dza wb8<T> wb8Var) {
        t08.checkNotNullParameter(wb8Var, "baseClass");
        this.a = wb8Var;
        this.b = phe.buildSerialDescriptor$default("JsonContentPolymorphicSerializer<" + wb8Var.getSimpleName() + '>', dmc.b.a, new hhe[0], null, 8, null);
    }

    private final Void throwSubtypeNotRegistered(wb8<?> wb8Var, wb8<?> wb8Var2) {
        String simpleName = wb8Var.getSimpleName();
        if (simpleName == null) {
            simpleName = String.valueOf(wb8Var);
        }
        throw new fie("Class '" + simpleName + "' is not registered for polymorphic serialization " + ("in the scope of '" + wb8Var2.getSimpleName() + '\'') + ".\nMark the base class as 'sealed' or register the serializer explicitly.");
    }

    @dza
    public abstract t04<T> a(@dza a88 a88Var);

    @Override // defpackage.t04
    @dza
    public final T deserialize(@dza vj3 vj3Var) {
        t08.checkNotNullParameter(vj3Var, "decoder");
        w78 w78VarAsJsonDecoder = l88.asJsonDecoder(vj3Var);
        a88 a88VarDecodeJsonElement = w78VarAsJsonDecoder.decodeJsonElement();
        t04<T> t04VarA = a(a88VarDecodeJsonElement);
        t08.checkNotNull(t04VarA, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.json.JsonContentPolymorphicSerializer>");
        return (T) w78VarAsJsonDecoder.getJson().decodeFromJsonElement((tc8) t04VarA, a88VarDecodeJsonElement);
    }

    @Override // defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return this.b;
    }

    @Override // defpackage.gie
    public final void serialize(@dza et4 et4Var, @dza T t) {
        t08.checkNotNullParameter(et4Var, "encoder");
        t08.checkNotNullParameter(t, "value");
        gie<T> polymorphic = et4Var.getSerializersModule().getPolymorphic(this.a, t);
        if (polymorphic == null && (polymorphic = kje.serializerOrNull(sdd.getOrCreateKotlinClass(t.getClass()))) == null) {
            throwSubtypeNotRegistered(sdd.getOrCreateKotlinClass(t.getClass()), this.a);
            throw new bg8();
        }
        ((tc8) polymorphic).serialize(et4Var, t);
    }
}
