package defpackage;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes5.dex */
@xv1
public final class dzc {
    public static final dzc c = new dzc();
    public final ConcurrentMap<Class<?>, b7e<?>> b = new ConcurrentHashMap();
    public final e7e a = new se9();

    private dzc() {
    }

    public static dzc getInstance() {
        return c;
    }

    public int a() {
        int iB = 0;
        for (b7e<?> b7eVar : this.b.values()) {
            if (b7eVar instanceof sca) {
                iB += ((sca) b7eVar).b();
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

    public <T> void mergeFrom(T message, b9d reader) throws IOException {
        mergeFrom(message, reader, r75.getEmptyRegistry());
    }

    public b7e<?> registerSchema(Class<?> messageType, b7e<?> schema) {
        cx7.b(messageType, "messageType");
        cx7.b(schema, "schema");
        return this.b.putIfAbsent(messageType, schema);
    }

    @wn1
    public b7e<?> registerSchemaOverride(Class<?> messageType, b7e<?> schema) {
        cx7.b(messageType, "messageType");
        cx7.b(schema, "schema");
        return this.b.put(messageType, schema);
    }

    public <T> b7e<T> schemaFor(Class<T> cls) {
        cx7.b(cls, "messageType");
        b7e<T> b7eVar = (b7e) this.b.get(cls);
        if (b7eVar != null) {
            return b7eVar;
        }
        b7e<T> b7eVarCreateSchema = this.a.createSchema(cls);
        b7e<T> b7eVar2 = (b7e<T>) registerSchema(cls, b7eVarCreateSchema);
        return b7eVar2 != null ? b7eVar2 : b7eVarCreateSchema;
    }

    public <T> void writeTo(T message, szh writer) throws IOException {
        schemaFor(message).writeTo(message, writer);
    }

    public <T> void mergeFrom(T message, b9d reader, r75 extensionRegistry) throws IOException {
        schemaFor(message).mergeFrom(message, reader, extensionRegistry);
    }

    public <T> b7e<T> schemaFor(T message) {
        return schemaFor((Class) message.getClass());
    }
}
