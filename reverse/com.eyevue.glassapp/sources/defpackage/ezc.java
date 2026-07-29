package defpackage;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes3.dex */
@bw1
public final class ezc {
    public static final ezc c = new ezc();
    public static boolean d = false;
    public final ConcurrentMap<Class<?>, c7e<?>> b = new ConcurrentHashMap();
    public final f7e a = new re9();

    private ezc() {
    }

    public static ezc getInstance() {
        return c;
    }

    public int a() {
        int iB = 0;
        for (c7e<?> c7eVar : this.b.values()) {
            if (c7eVar instanceof rca) {
                iB += ((rca) c7eVar).b();
            }
        }
        return iB;
    }

    public <T> boolean b(T message) {
        return schemaFor(message).isInitialized(message);
    }

    public <T> void makeImmutable(T message) {
        schemaFor(message).makeImmutable(message);
    }

    public <T> void mergeFrom(T message, c9d reader) throws IOException {
        mergeFrom(message, reader, q75.getEmptyRegistry());
    }

    public c7e<?> registerSchema(Class<?> messageType, c7e<?> schema) {
        bx7.b(messageType, "messageType");
        bx7.b(schema, "schema");
        return this.b.putIfAbsent(messageType, schema);
    }

    @xn1
    public c7e<?> registerSchemaOverride(Class<?> messageType, c7e<?> schema) {
        bx7.b(messageType, "messageType");
        bx7.b(schema, "schema");
        return this.b.put(messageType, schema);
    }

    public <T> c7e<T> schemaFor(Class<T> cls) {
        bx7.b(cls, "messageType");
        c7e<T> c7eVar = (c7e) this.b.get(cls);
        if (c7eVar != null) {
            return c7eVar;
        }
        c7e<T> c7eVarCreateSchema = this.a.createSchema(cls);
        c7e<T> c7eVar2 = (c7e<T>) registerSchema(cls, c7eVarCreateSchema);
        return c7eVar2 != null ? c7eVar2 : c7eVarCreateSchema;
    }

    public <T> void writeTo(T message, rzh writer) throws IOException {
        schemaFor(message).writeTo(message, writer);
    }

    public <T> void mergeFrom(T message, c9d reader, q75 extensionRegistry) throws IOException {
        schemaFor(message).mergeFrom(message, reader, extensionRegistry);
    }

    public <T> c7e<T> schemaFor(T message) {
        return schemaFor((Class) message.getClass());
    }
}
