package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public abstract class j78 implements ekf {

    @dza
    public static final a d = new a(null);

    @dza
    public final p78 a;

    @dza
    public final pje b;

    @dza
    public final p04 c;

    public static final class a extends j78 {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
            super(new p78(false, false, false, false, false, false, null, false, false, null, false, false, null, false, false, false, null, 131071, null), rje.EmptySerializersModule(), null);
        }
    }

    public /* synthetic */ j78(p78 p78Var, pje pjeVar, oo3 oo3Var) {
        this(p78Var, pjeVar);
    }

    @qz3(level = uz3.ERROR, message = "Should not be accessed directly, use Json.schemaCache accessor instead", replaceWith = @bkd(expression = "schemaCache", imports = {}))
    public static /* synthetic */ void get_schemaCache$kotlinx_serialization_json$annotations() {
    }

    public final <T> T decodeFromJsonElement(@dza t04<? extends T> t04Var, @dza a88 a88Var) {
        t08.checkNotNullParameter(t04Var, "deserializer");
        t08.checkNotNullParameter(a88Var, "element");
        return (T) krg.readJson(this, a88Var, t04Var);
    }

    public final /* synthetic */ <T> T decodeFromString(@hh8(prefix = "", suffix = "", value = "json") String str) {
        t08.checkNotNullParameter(str, svg.b.e);
        pje serializersModule = getSerializersModule();
        t08.reifiedOperationMarker(6, "T");
        kd9.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
        return (T) decodeFromString(kje.serializer(serializersModule, (uc8) null), str);
    }

    @dza
    public final <T> a88 encodeToJsonElement(@dza gie<? super T> gieVar, T t) {
        t08.checkNotNullParameter(gieVar, "serializer");
        return mrg.writeJson(this, t, gieVar);
    }

    @Override // defpackage.ekf
    @dza
    public final <T> String encodeToString(@dza gie<? super T> gieVar, T t) {
        t08.checkNotNullParameter(gieVar, "serializer");
        w98 w98Var = new w98();
        try {
            u98.encodeByWriter(this, w98Var, gieVar, t);
            return w98Var.toString();
        } finally {
            w98Var.release();
        }
    }

    @dza
    public final p78 getConfiguration() {
        return this.a;
    }

    @Override // defpackage.the
    @dza
    public pje getSerializersModule() {
        return this.b;
    }

    @dza
    public final p04 get_schemaCache$kotlinx_serialization_json() {
        return this.c;
    }

    @dza
    public final a88 parseToJsonElement(@hh8(prefix = "", suffix = "", value = "json") @dza String str) {
        t08.checkNotNullParameter(str, svg.b.e);
        return (a88) decodeFromString(k88.a, str);
    }

    private j78(p78 p78Var, pje pjeVar) {
        this.a = p78Var;
        this.b = pjeVar;
        this.c = new p04();
    }

    @Override // defpackage.ekf
    public final <T> T decodeFromString(@dza t04<? extends T> t04Var, @hh8(prefix = "", suffix = "", value = "json") @dza String str) {
        t08.checkNotNullParameter(t04Var, "deserializer");
        t08.checkNotNullParameter(str, svg.b.e);
        jkf jkfVarStringJsonLexer = kkf.StringJsonLexer(this, str);
        T t = (T) new ljf(this, dzh.OBJ, jkfVarStringJsonLexer, t04Var.getDescriptor(), null).decodeSerializableValue(t04Var);
        jkfVarStringJsonLexer.expectEof();
        return t;
    }
}
