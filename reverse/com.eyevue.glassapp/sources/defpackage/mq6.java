package defpackage;

import defpackage.mq6;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import mq6.b;

/* JADX INFO: loaded from: classes3.dex */
public abstract class mq6<MessageType extends mq6<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> extends d3<MessageType, BuilderType> {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, mq6<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected n2h unknownFields = n2h.getDefaultInstance();

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[jwh.c.values().length];
            a = iArr;
            try {
                iArr[jwh.c.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[jwh.c.ENUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static abstract class b<MessageType extends mq6<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> extends d3.a<MessageType, BuilderType> {
        public final MessageType a;
        public MessageType b;

        public b(MessageType messagetype) {
            this.a = messagetype;
            if (messagetype.D()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.b = (MessageType) newMutableInstance();
        }

        private static <MessageType> void mergeFromInstance(MessageType dest, MessageType src) {
            ezc.getInstance().schemaFor(dest).mergeFrom(dest, src);
        }

        private MessageType newMutableInstance() {
            return (MessageType) this.a.Q();
        }

        public final void e() {
            if (this.b.D()) {
                return;
            }
            f();
        }

        public void f() {
            MessageType messagetype = (MessageType) newMutableInstance();
            mergeFromInstance(messagetype, this.b);
            this.b = messagetype;
        }

        @Override // d3.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public BuilderType c(MessageType messagetype) {
            return (BuilderType) mergeFrom((mq6) messagetype);
        }

        @Override // defpackage.oca
        public final boolean isInitialized() {
            return mq6.C(this.b, false);
        }

        @Override // lca.a
        public final MessageType build() {
            MessageType messagetype = (MessageType) buildPartial();
            if (messagetype.isInitialized()) {
                return messagetype;
            }
            throw d3.a.d(messagetype);
        }

        @Override // lca.a
        public MessageType buildPartial() {
            if (!this.b.D()) {
                return this.b;
            }
            this.b.E();
            return this.b;
        }

        @Override // lca.a
        public final BuilderType clear() {
            if (this.a.D()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.b = (MessageType) newMutableInstance();
            return this;
        }

        @Override // defpackage.oca
        public MessageType getDefaultInstanceForType() {
            return this.a;
        }

        @Override // d3.a, lca.a
        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public BuilderType mo1213clone() {
            BuilderType buildertype = (BuilderType) getDefaultInstanceForType().newBuilderForType();
            buildertype.b = (MessageType) buildPartial();
            return buildertype;
        }

        public BuilderType mergeFrom(MessageType message) {
            if (getDefaultInstanceForType().equals(message)) {
                return this;
            }
            e();
            mergeFromInstance(this.b, message);
            return this;
        }

        @Override // d3.a, lca.a
        public BuilderType mergeFrom(byte[] input, int offset, int length, q75 extensionRegistry) throws i18 {
            e();
            try {
                ezc.getInstance().schemaFor(this.b).mergeFrom(this.b, input, offset, offset + length, new y50.b(extensionRegistry));
                return this;
            } catch (i18 e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException("Reading from byte array should not throw IOException.", e2);
            } catch (IndexOutOfBoundsException unused) {
                throw i18.l();
            }
        }

        @Override // d3.a, lca.a
        public BuilderType mergeFrom(byte[] bArr, int i, int i2) throws i18 {
            return (BuilderType) mergeFrom(bArr, i, i2, q75.getEmptyRegistry());
        }

        @Override // d3.a, lca.a
        public BuilderType mergeFrom(n42 input, q75 extensionRegistry) throws IOException {
            e();
            try {
                ezc.getInstance().schemaFor(this.b).mergeFrom(this.b, p42.forCodedInput(input), extensionRegistry);
                return this;
            } catch (RuntimeException e) {
                if (e.getCause() instanceof IOException) {
                    throw ((IOException) e.getCause());
                }
                throw e;
            }
        }
    }

    public static abstract class d<MessageType extends e<MessageType, BuilderType>, BuilderType extends d<MessageType, BuilderType>> extends b<MessageType, BuilderType> implements f<MessageType, BuilderType> {
        public d(MessageType defaultInstance) {
            super(defaultInstance);
        }

        private bh5<g> ensureExtensionsAreMutable() {
            bh5<g> bh5Var = ((e) this.b).extensions;
            if (!bh5Var.isImmutable()) {
                return bh5Var;
            }
            bh5 bh5VarClone = bh5Var.m905clone();
            ((e) this.b).extensions = bh5VarClone;
            return bh5VarClone;
        }

        private void verifyExtensionContainingType(final h<MessageType, ?> extension) {
            if (extension.getContainingTypeDefaultInstance() != getDefaultInstanceForType()) {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }

        public final <Type> BuilderType addExtension(final n75<MessageType, List<Type>> extension, final Type value) {
            h<MessageType, ?> hVarCheckIsLite = mq6.checkIsLite(extension);
            verifyExtensionContainingType(hVarCheckIsLite);
            e();
            ensureExtensionsAreMutable().addRepeatedField(hVarCheckIsLite.d, hVarCheckIsLite.d(value));
            return this;
        }

        public final BuilderType clearExtension(final n75<MessageType, ?> extension) {
            h<MessageType, ?> hVarCheckIsLite = mq6.checkIsLite(extension);
            verifyExtensionContainingType(hVarCheckIsLite);
            e();
            ensureExtensionsAreMutable().clearField(hVarCheckIsLite.d);
            return this;
        }

        @Override // mq6.b
        public void f() {
            super.f();
            if (((e) this.b).extensions != bh5.emptySet()) {
                MessageType messagetype = this.b;
                ((e) messagetype).extensions = ((e) messagetype).extensions.m905clone();
            }
        }

        @Override // mq6.f
        public final <Type> Type getExtension(n75<MessageType, Type> n75Var) {
            return (Type) ((e) this.b).getExtension(n75Var);
        }

        @Override // mq6.f
        public final <Type> int getExtensionCount(final n75<MessageType, List<Type>> extension) {
            return ((e) this.b).getExtensionCount(extension);
        }

        public void h(bh5<g> extensions) {
            e();
            ((e) this.b).extensions = extensions;
        }

        @Override // mq6.f
        public final <Type> boolean hasExtension(final n75<MessageType, Type> extension) {
            return ((e) this.b).hasExtension(extension);
        }

        public final <Type> BuilderType setExtension(final n75<MessageType, Type> extension, final Type value) {
            h<MessageType, ?> hVarCheckIsLite = mq6.checkIsLite(extension);
            verifyExtensionContainingType(hVarCheckIsLite);
            e();
            ensureExtensionsAreMutable().setField(hVarCheckIsLite.d, hVarCheckIsLite.e(value));
            return this;
        }

        @Override // mq6.f
        public final <Type> Type getExtension(n75<MessageType, List<Type>> n75Var, int i) {
            return (Type) ((e) this.b).getExtension(n75Var, i);
        }

        @Override // mq6.b, lca.a
        public final MessageType buildPartial() {
            if (!((e) this.b).D()) {
                return (MessageType) this.b;
            }
            ((e) this.b).extensions.makeImmutable();
            return (MessageType) super.buildPartial();
        }

        public final <Type> BuilderType setExtension(final n75<MessageType, List<Type>> extension, final int index, final Type value) {
            h<MessageType, ?> hVarCheckIsLite = mq6.checkIsLite(extension);
            verifyExtensionContainingType(hVarCheckIsLite);
            e();
            ensureExtensionsAreMutable().setRepeatedField(hVarCheckIsLite.d, index, hVarCheckIsLite.d(value));
            return this;
        }
    }

    public interface f<MessageType extends e<MessageType, BuilderType>, BuilderType extends d<MessageType, BuilderType>> extends oca {
        <Type> Type getExtension(n75<MessageType, Type> extension);

        <Type> Type getExtension(n75<MessageType, List<Type>> extension, int index);

        <Type> int getExtensionCount(n75<MessageType, List<Type>> extension);

        <Type> boolean hasExtension(n75<MessageType, Type> extension);
    }

    public static final class g implements bh5.c<g> {
        public final bx7.d<?> a;
        public final int b;
        public final jwh.b c;
        public final boolean d;
        public final boolean e;

        public g(final bx7.d<?> enumTypeMap, final int number, final jwh.b type, final boolean isRepeated, final boolean isPacked) {
            this.a = enumTypeMap;
            this.b = number;
            this.c = type;
            this.d = isRepeated;
            this.e = isPacked;
        }

        @Override // bh5.c
        public bx7.d<?> getEnumType() {
            return this.a;
        }

        @Override // bh5.c
        public jwh.c getLiteJavaType() {
            return this.c.getJavaType();
        }

        @Override // bh5.c
        public jwh.b getLiteType() {
            return this.c;
        }

        @Override // bh5.c
        public int getNumber() {
            return this.b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // bh5.c
        public lca.a internalMergeFrom(lca.a to, lca from) {
            return ((b) to).mergeFrom((mq6) from);
        }

        @Override // bh5.c
        public boolean isPacked() {
            return this.e;
        }

        @Override // bh5.c
        public boolean isRepeated() {
            return this.d;
        }

        @Override // java.lang.Comparable
        public int compareTo(g other) {
            return this.b - other.b;
        }
    }

    public static class h<ContainingType extends lca, Type> extends n75<ContainingType, Type> {
        public final ContainingType a;
        public final Type b;
        public final lca c;
        public final g d;

        public h(final ContainingType containingTypeDefaultInstance, final Type defaultValue, final lca messageDefaultInstance, final g descriptor, final Class singularType) {
            if (containingTypeDefaultInstance == null) {
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            }
            if (descriptor.getLiteType() == jwh.b.N && messageDefaultInstance == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            }
            this.a = containingTypeDefaultInstance;
            this.b = defaultValue;
            this.c = messageDefaultInstance;
            this.d = descriptor;
        }

        public Object b(Object value) {
            if (!this.d.isRepeated()) {
                return c(value);
            }
            if (this.d.getLiteJavaType() != jwh.c.ENUM) {
                return value;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                arrayList.add(c(it.next()));
            }
            return arrayList;
        }

        public Object c(Object value) {
            return this.d.getLiteJavaType() == jwh.c.ENUM ? this.d.a.findValueByNumber(((Integer) value).intValue()) : value;
        }

        public Object d(Object value) {
            return this.d.getLiteJavaType() == jwh.c.ENUM ? Integer.valueOf(((bx7.c) value).getNumber()) : value;
        }

        public Object e(Object value) {
            if (!this.d.isRepeated()) {
                return d(value);
            }
            if (this.d.getLiteJavaType() != jwh.c.ENUM) {
                return value;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                arrayList.add(d(it.next()));
            }
            return arrayList;
        }

        public ContainingType getContainingTypeDefaultInstance() {
            return this.a;
        }

        @Override // defpackage.n75
        public Type getDefaultValue() {
            return this.b;
        }

        @Override // defpackage.n75
        public jwh.b getLiteType() {
            return this.d.getLiteType();
        }

        @Override // defpackage.n75
        public lca getMessageDefaultInstance() {
            return this.c;
        }

        @Override // defpackage.n75
        public int getNumber() {
            return this.d.getNumber();
        }

        @Override // defpackage.n75
        public boolean isRepeated() {
            return this.d.d;
        }
    }

    public enum i {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    public static final class j implements Serializable {
        private static final long serialVersionUID = 0;
        public final Class<?> a;
        public final String b;
        public final byte[] c;

        public j(lca regularForm) {
            this.a = regularForm.getClass();
            this.b = regularForm.getClass().getName();
            this.c = regularForm.toByteArray();
        }

        public static j of(lca message) {
            return new j(message);
        }

        private Class<?> resolveMessageClass() throws ClassNotFoundException {
            Class<?> cls = this.a;
            return cls != null ? cls : Class.forName(this.b);
        }

        public Object readResolve() throws ObjectStreamException {
            try {
                Field declaredField = resolveMessageClass().getDeclaredField("DEFAULT_INSTANCE");
                declaredField.setAccessible(true);
                return ((lca) declaredField.get(null)).newBuilderForType().mergeFrom(this.c).buildPartial();
            } catch (i18 e) {
                throw new RuntimeException("Unable to understand proto buffer", e);
            } catch (ClassNotFoundException e2) {
                throw new RuntimeException("Unable to find proto buffer class: " + this.b, e2);
            } catch (IllegalAccessException e3) {
                throw new RuntimeException("Unable to call parsePartialFrom", e3);
            } catch (NoSuchFieldException e4) {
                throw new RuntimeException("Unable to find DEFAULT_INSTANCE in " + this.b, e4);
            } catch (SecurityException e5) {
                throw new RuntimeException("Unable to call DEFAULT_INSTANCE in " + this.b, e5);
            }
        }
    }

    public static Object B(Method method, Object object, Object... params) {
        try {
            return method.invoke(object, params);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e2);
        } catch (InvocationTargetException e3) {
            Throwable cause = e3.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static final <T extends mq6<T, ?>> boolean C(T message, boolean shouldMemoize) {
        byte bByteValue = ((Byte) message.o(i.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zIsInitialized = ezc.getInstance().schemaFor(message).isInitialized(message);
        if (shouldMemoize) {
            message.p(i.SET_MEMOIZED_IS_INITIALIZED, zIsInitialized ? message : null);
        }
        return zIsInitialized;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [bx7$a] */
    public static bx7.a J(bx7.a list) {
        int size = list.size();
        return list.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [bx7$b] */
    public static bx7.b K(bx7.b list) {
        int size = list.size();
        return list.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [bx7$f] */
    public static bx7.f L(bx7.f list) {
        int size = list.size();
        return list.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [bx7$g] */
    public static bx7.g M(bx7.g list) {
        int size = list.size();
        return list.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [bx7$j] */
    public static bx7.j N(bx7.j list) {
        int size = list.size();
        return list.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
    }

    public static <E> bx7.l<E> O(bx7.l<E> list) {
        int size = list.size();
        return list.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
    }

    public static Object P(lca defaultInstance, String info, Object[] objects) {
        return new f7d(defaultInstance, info, objects);
    }

    public static <T extends mq6<T, ?>> T R(T t, InputStream inputStream) throws i18 {
        return (T) checkMessageInitialized(parsePartialDelimitedFrom(t, inputStream, q75.getEmptyRegistry()));
    }

    public static <T extends mq6<T, ?>> T S(T t, InputStream inputStream, q75 q75Var) throws i18 {
        return (T) checkMessageInitialized(parsePartialDelimitedFrom(t, inputStream, q75Var));
    }

    public static <T extends mq6<T, ?>> T T(T t, vi1 vi1Var) throws i18 {
        return (T) checkMessageInitialized(U(t, vi1Var, q75.getEmptyRegistry()));
    }

    public static <T extends mq6<T, ?>> T U(T t, vi1 vi1Var, q75 q75Var) throws i18 {
        return (T) checkMessageInitialized(parsePartialFrom(t, vi1Var, q75Var));
    }

    public static <T extends mq6<T, ?>> T V(T t, n42 n42Var) throws i18 {
        return (T) W(t, n42Var, q75.getEmptyRegistry());
    }

    public static <T extends mq6<T, ?>> T W(T t, n42 n42Var, q75 q75Var) throws i18 {
        return (T) checkMessageInitialized(e0(t, n42Var, q75Var));
    }

    public static <T extends mq6<T, ?>> T X(T t, InputStream inputStream) throws i18 {
        return (T) checkMessageInitialized(e0(t, n42.newInstance(inputStream), q75.getEmptyRegistry()));
    }

    public static <T extends mq6<T, ?>> T Y(T t, InputStream inputStream, q75 q75Var) throws i18 {
        return (T) checkMessageInitialized(e0(t, n42.newInstance(inputStream), q75Var));
    }

    public static <T extends mq6<T, ?>> T Z(T t, ByteBuffer byteBuffer) throws i18 {
        return (T) a0(t, byteBuffer, q75.getEmptyRegistry());
    }

    public static <T extends mq6<T, ?>> T a0(T t, ByteBuffer byteBuffer, q75 q75Var) throws i18 {
        return (T) checkMessageInitialized(W(t, n42.newInstance(byteBuffer), q75Var));
    }

    public static <T extends mq6<T, ?>> T b0(T t, byte[] bArr) throws i18 {
        return (T) checkMessageInitialized(parsePartialFrom(t, bArr, 0, bArr.length, q75.getEmptyRegistry()));
    }

    public static <T extends mq6<T, ?>> T c0(T t, byte[] bArr, q75 q75Var) throws i18 {
        return (T) checkMessageInitialized(parsePartialFrom(t, bArr, 0, bArr.length, q75Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <MessageType extends e<MessageType, BuilderType>, BuilderType extends d<MessageType, BuilderType>, T> h<MessageType, T> checkIsLite(n75<MessageType, T> extension) {
        if (extension.a()) {
            return (h) extension;
        }
        throw new IllegalArgumentException("Expected a lite extension.");
    }

    private static <T extends mq6<T, ?>> T checkMessageInitialized(T message) throws i18 {
        if (message == null || message.isInitialized()) {
            return message;
        }
        throw message.e().asInvalidProtocolBufferException().setUnfinishedMessage(message);
    }

    private int computeSerializedSize(c7e<?> nullableSchema) {
        return nullableSchema == null ? ezc.getInstance().schemaFor(this).getSerializedSize(this) : nullableSchema.getSerializedSize(this);
    }

    public static <T extends mq6<T, ?>> T d0(T t, n42 n42Var) throws i18 {
        return (T) e0(t, n42Var, q75.getEmptyRegistry());
    }

    public static <T extends mq6<T, ?>> T e0(T t, n42 n42Var, q75 q75Var) throws i18 {
        T t2 = (T) t.Q();
        try {
            c7e c7eVarSchemaFor = ezc.getInstance().schemaFor(t2);
            c7eVarSchemaFor.mergeFrom(t2, p42.forCodedInput(n42Var), q75Var);
            c7eVarSchemaFor.makeImmutable(t2);
            return t2;
        } catch (i18 e2) {
            e = e2;
            if (e.a()) {
                e = new i18((IOException) e);
            }
            throw e.setUnfinishedMessage(t2);
        } catch (IOException e3) {
            if (e3.getCause() instanceof i18) {
                throw ((i18) e3.getCause());
            }
            throw new i18(e3).setUnfinishedMessage(t2);
        } catch (m1h e4) {
            throw e4.asInvalidProtocolBufferException().setUnfinishedMessage(t2);
        } catch (RuntimeException e5) {
            if (e5.getCause() instanceof i18) {
                throw ((i18) e5.getCause());
            }
            throw e5;
        }
    }

    private void ensureUnknownFieldsInitialized() {
        if (this.unknownFields == n2h.getDefaultInstance()) {
            this.unknownFields = n2h.g();
        }
    }

    public static <T extends mq6<?, ?>> void g0(Class<T> clazz, T defaultInstance) {
        defaultInstance.F();
        defaultInstanceMap.put(clazz, defaultInstance);
    }

    public static <ContainingType extends lca, Type> h<ContainingType, Type> newRepeatedGeneratedExtension(final ContainingType containingTypeDefaultInstance, final lca messageDefaultInstance, final bx7.d<?> enumTypeMap, final int number, final jwh.b type, final boolean isPacked, final Class singularType) {
        return new h<>(containingTypeDefaultInstance, Collections.emptyList(), messageDefaultInstance, new g(enumTypeMap, number, type, true, isPacked), singularType);
    }

    public static <ContainingType extends lca, Type> h<ContainingType, Type> newSingularGeneratedExtension(final ContainingType containingTypeDefaultInstance, final Type defaultValue, final lca messageDefaultInstance, final bx7.d<?> enumTypeMap, final int number, final jwh.b type, final Class singularType) {
        return new h<>(containingTypeDefaultInstance, defaultValue, messageDefaultInstance, new g(enumTypeMap, number, type, false, false), singularType);
    }

    private static <T extends mq6<T, ?>> T parsePartialDelimitedFrom(T t, InputStream inputStream, q75 q75Var) throws i18 {
        try {
            int i2 = inputStream.read();
            if (i2 == -1) {
                return null;
            }
            n42 n42VarNewInstance = n42.newInstance(new d3.a.C0315a(inputStream, n42.readRawVarint32(i2, inputStream)));
            T t2 = (T) e0(t, n42VarNewInstance, q75Var);
            try {
                n42VarNewInstance.checkLastTagWas(0);
                return t2;
            } catch (i18 e2) {
                throw e2.setUnfinishedMessage(t2);
            }
        } catch (i18 e3) {
            if (e3.a()) {
                throw new i18((IOException) e3);
            }
            throw e3;
        } catch (IOException e4) {
            throw new i18(e4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends mq6<T, ?>> T parsePartialFrom(T t, byte[] bArr, int i2, int i3, q75 q75Var) throws i18 {
        if (i3 == 0) {
            return t;
        }
        T t2 = (T) t.Q();
        try {
            c7e c7eVarSchemaFor = ezc.getInstance().schemaFor(t2);
            c7eVarSchemaFor.mergeFrom(t2, bArr, i2, i2 + i3, new y50.b(q75Var));
            c7eVarSchemaFor.makeImmutable(t2);
            return t2;
        } catch (i18 e2) {
            e = e2;
            if (e.a()) {
                e = new i18((IOException) e);
            }
            throw e.setUnfinishedMessage(t2);
        } catch (IOException e3) {
            if (e3.getCause() instanceof i18) {
                throw ((i18) e3.getCause());
            }
            throw new i18(e3).setUnfinishedMessage(t2);
        } catch (IndexOutOfBoundsException unused) {
            throw i18.l().setUnfinishedMessage(t2);
        } catch (m1h e4) {
            throw e4.asInvalidProtocolBufferException().setUnfinishedMessage(t2);
        }
    }

    public static bx7.a r() {
        return z81.emptyList();
    }

    public static bx7.b s() {
        return dd4.emptyList();
    }

    public static bx7.f t() {
        return ls5.emptyList();
    }

    public static bx7.g u() {
        return jt7.emptyList();
    }

    public static bx7.j v() {
        return j79.emptyList();
    }

    public static <E> bx7.l<E> w() {
        return gzc.emptyList();
    }

    public static <T extends mq6<?, ?>> T x(Class<T> cls) {
        mq6<?, ?> mq6Var = defaultInstanceMap.get(cls);
        if (mq6Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                mq6Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e2) {
                throw new IllegalStateException("Class initialization cannot fail.", e2);
            }
        }
        if (mq6Var == null) {
            mq6Var = (T) ((mq6) v3h.l(cls)).getDefaultInstanceForType();
            if (mq6Var == null) {
                throw new IllegalStateException();
            }
            defaultInstanceMap.put(cls, mq6Var);
        }
        return (T) mq6Var;
    }

    public static Method z(Class clazz, String name, Class... params) {
        try {
            return clazz.getMethod(name, params);
        } catch (NoSuchMethodException e2) {
            throw new RuntimeException("Generated message class \"" + clazz.getName() + "\" missing method \"" + name + "\".", e2);
        }
    }

    public boolean A() {
        return y() == 0;
    }

    public boolean D() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    public void E() {
        ezc.getInstance().schemaFor(this).makeImmutable(this);
        F();
    }

    public void F() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public void G(int fieldNumber, vi1 value) {
        ensureUnknownFieldsInitialized();
        this.unknownFields.d(fieldNumber, value);
    }

    public final void H(n2h unknownFields) {
        this.unknownFields = n2h.f(this.unknownFields, unknownFields);
    }

    public void I(int tag, int value) {
        ensureUnknownFieldsInitialized();
        this.unknownFields.e(tag, value);
    }

    public MessageType Q() {
        return (MessageType) o(i.NEW_MUTABLE_INSTANCE);
    }

    @Override // defpackage.d3
    public int c() {
        return this.memoizedSerializedSize & Integer.MAX_VALUE;
    }

    @Override // defpackage.d3
    public int d(c7e schema) {
        if (!D()) {
            if (c() != Integer.MAX_VALUE) {
                return c();
            }
            int iComputeSerializedSize = computeSerializedSize(schema);
            f(iComputeSerializedSize);
            return iComputeSerializedSize;
        }
        int iComputeSerializedSize2 = computeSerializedSize(schema);
        if (iComputeSerializedSize2 >= 0) {
            return iComputeSerializedSize2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iComputeSerializedSize2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other != null && getClass() == other.getClass()) {
            return ezc.getInstance().schemaFor(this).equals(this, (mq6) other);
        }
        return false;
    }

    @Override // defpackage.d3
    public void f(int size) {
        if (size >= 0) {
            this.memoizedSerializedSize = (size & Integer.MAX_VALUE) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
        } else {
            throw new IllegalStateException("serialized size must be non-negative, was " + size);
        }
    }

    public boolean f0(int tag, n42 input) throws IOException {
        if (jwh.getTagWireType(tag) == 4) {
            return false;
        }
        ensureUnknownFieldsInitialized();
        return this.unknownFields.b(tag, input);
    }

    @Override // defpackage.lca
    public final z0c<MessageType> getParserForType() {
        return (z0c) o(i.GET_PARSER);
    }

    @Override // defpackage.lca
    public int getSerializedSize() {
        return d(null);
    }

    public void h0(int value) {
        this.memoizedHashCode = value;
    }

    public int hashCode() {
        if (D()) {
            return l();
        }
        if (A()) {
            h0(l());
        }
        return y();
    }

    public Object i() throws Exception {
        return o(i.BUILD_MESSAGE_INFO);
    }

    @Override // defpackage.oca
    public final boolean isInitialized() {
        return C(this, true);
    }

    public void j() {
        this.memoizedHashCode = 0;
    }

    public void k() {
        f(Integer.MAX_VALUE);
    }

    public int l() {
        return ezc.getInstance().schemaFor(this).hashCode(this);
    }

    public final <MessageType extends mq6<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> BuilderType m() {
        return (BuilderType) o(i.NEW_BUILDER);
    }

    public final <MessageType extends mq6<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> BuilderType n(MessageType messagetype) {
        return (BuilderType) m().mergeFrom((mq6) messagetype);
    }

    public Object o(i method) {
        return q(method, null, null);
    }

    @xn1
    public Object p(i method, Object arg0) {
        return q(method, arg0, null);
    }

    public abstract Object q(i method, Object arg0, Object arg1);

    public String toString() {
        return qca.b(this, super.toString());
    }

    @Override // defpackage.lca
    public void writeTo(r42 output) throws IOException {
        ezc.getInstance().schemaFor(this).writeTo(this, t42.forCodedOutput(output));
    }

    public int y() {
        return this.memoizedHashCode;
    }

    @Override // defpackage.oca
    public final MessageType getDefaultInstanceForType() {
        return (MessageType) o(i.GET_DEFAULT_INSTANCE);
    }

    @Override // defpackage.lca
    public final BuilderType newBuilderForType() {
        return (BuilderType) o(i.NEW_BUILDER);
    }

    @Override // defpackage.lca
    public final BuilderType toBuilder() {
        return (BuilderType) ((b) o(i.NEW_BUILDER)).mergeFrom(this);
    }

    public static class c<T extends mq6<T, ?>> extends z3<T> {
        public final T b;

        public c(T defaultInstance) {
            this.b = defaultInstance;
        }

        @Override // defpackage.z0c
        public T parsePartialFrom(n42 n42Var, q75 q75Var) throws i18 {
            return (T) mq6.e0(this.b, n42Var, q75Var);
        }

        @Override // defpackage.z3, defpackage.z0c
        public T parsePartialFrom(byte[] bArr, int i, int i2, q75 q75Var) throws i18 {
            return (T) mq6.parsePartialFrom(this.b, bArr, i, i2, q75Var);
        }
    }

    public static abstract class e<MessageType extends e<MessageType, BuilderType>, BuilderType extends d<MessageType, BuilderType>> extends mq6<MessageType, BuilderType> implements f<MessageType, BuilderType> {
        protected bh5<g> extensions = bh5.emptySet();

        public class a {
            public final Iterator<Map.Entry<g, Object>> a;
            public Map.Entry<g, Object> b;
            public final boolean c;

            public /* synthetic */ a(e eVar, boolean z, a aVar) {
                this(z);
            }

            public void writeUntil(final int end, final r42 output) throws IOException {
                while (true) {
                    Map.Entry<g, Object> entry = this.b;
                    if (entry == null || entry.getKey().getNumber() >= end) {
                        return;
                    }
                    g key = this.b.getKey();
                    if (this.c && key.getLiteJavaType() == jwh.c.MESSAGE && !key.isRepeated()) {
                        output.writeMessageSetExtension(key.getNumber(), (lca) this.b.getValue());
                    } else {
                        bh5.writeField(key, this.b.getValue(), output);
                    }
                    if (this.a.hasNext()) {
                        this.b = this.a.next();
                    } else {
                        this.b = null;
                    }
                }
            }

            private a(boolean messageSetWireFormat) {
                Iterator it = e.this.extensions.iterator();
                this.a = it;
                if (it.hasNext()) {
                    this.b = (Map.Entry) it.next();
                }
                this.c = messageSetWireFormat;
            }
        }

        private void eagerlyMergeMessageSetExtension(n42 input, h<?, ?> extension, q75 extensionRegistry, int typeId) throws IOException {
            parseExtension(input, extensionRegistry, extension, jwh.a(typeId, 2), typeId);
        }

        private void mergeMessageSetExtensionFromBytes(vi1 rawBytes, q75 extensionRegistry, h<?, ?> extension) throws IOException {
            lca lcaVar = (lca) this.extensions.getField(extension.d);
            lca.a builder = lcaVar != null ? lcaVar.toBuilder() : null;
            if (builder == null) {
                builder = extension.getMessageDefaultInstance().newBuilderForType();
            }
            builder.mergeFrom(rawBytes, extensionRegistry);
            i0().setField(extension.d, extension.d(builder.build()));
        }

        private <MessageType extends lca> void mergeMessageSetExtensionFromCodedStream(MessageType defaultInstance, n42 input, q75 extensionRegistry) throws IOException {
            int uInt32 = 0;
            vi1 bytes = null;
            h<?, ?> hVarFindLiteExtensionByNumber = null;
            while (true) {
                int tag = input.readTag();
                if (tag == 0) {
                    break;
                }
                if (tag == jwh.s) {
                    uInt32 = input.readUInt32();
                    if (uInt32 != 0) {
                        hVarFindLiteExtensionByNumber = extensionRegistry.findLiteExtensionByNumber(defaultInstance, uInt32);
                    }
                } else if (tag == jwh.t) {
                    if (uInt32 == 0 || hVarFindLiteExtensionByNumber == null) {
                        bytes = input.readBytes();
                    } else {
                        eagerlyMergeMessageSetExtension(input, hVarFindLiteExtensionByNumber, extensionRegistry, uInt32);
                        bytes = null;
                    }
                } else if (!input.skipField(tag)) {
                    break;
                }
            }
            input.checkLastTagWas(jwh.r);
            if (bytes == null || uInt32 == 0) {
                return;
            }
            if (hVarFindLiteExtensionByNumber != null) {
                mergeMessageSetExtensionFromBytes(bytes, extensionRegistry, hVarFindLiteExtensionByNumber);
            } else {
                G(uInt32, bytes);
            }
        }

        /* JADX WARN: Code duplicated, block: B:4:0x0008  */
        private boolean parseExtension(n42 input, q75 extensionRegistry, h<?, ?> extension, int tag, int fieldNumber) throws IOException {
            boolean z;
            boolean z2;
            Object objBuild;
            lca lcaVar;
            int tagWireType = jwh.getTagWireType(tag);
            if (extension == null) {
                z2 = true;
                z = false;
            } else if (tagWireType == bh5.k(extension.d.getLiteType(), false)) {
                z2 = false;
                z = false;
            } else {
                g gVar = extension.d;
                if (gVar.d && gVar.c.isPackable() && tagWireType == bh5.k(extension.d.getLiteType(), true)) {
                    z = true;
                    z2 = false;
                } else {
                    z2 = true;
                    z = false;
                }
            }
            if (z2) {
                return f0(tag, input);
            }
            i0();
            if (z) {
                int iPushLimit = input.pushLimit(input.readRawVarint32());
                if (extension.d.getLiteType() == jwh.b.Y) {
                    while (input.getBytesUntilLimit() > 0) {
                        bx7.c cVarFindValueByNumber = extension.d.getEnumType().findValueByNumber(input.readEnum());
                        if (cVarFindValueByNumber == null) {
                            return true;
                        }
                        this.extensions.addRepeatedField(extension.d, extension.d(cVarFindValueByNumber));
                    }
                } else {
                    while (input.getBytesUntilLimit() > 0) {
                        this.extensions.addRepeatedField(extension.d, bh5.readPrimitiveField(input, extension.d.getLiteType(), false));
                    }
                }
                input.popLimit(iPushLimit);
            } else {
                int i = a.a[extension.d.getLiteJavaType().ordinal()];
                if (i == 1) {
                    lca.a builder = (extension.d.isRepeated() || (lcaVar = (lca) this.extensions.getField(extension.d)) == null) ? null : lcaVar.toBuilder();
                    if (builder == null) {
                        builder = extension.getMessageDefaultInstance().newBuilderForType();
                    }
                    if (extension.d.getLiteType() == jwh.b.M) {
                        input.readGroup(extension.getNumber(), builder, extensionRegistry);
                    } else {
                        input.readMessage(builder, extensionRegistry);
                    }
                    objBuild = builder.build();
                } else if (i != 2) {
                    objBuild = bh5.readPrimitiveField(input, extension.d.getLiteType(), false);
                } else {
                    int i2 = input.readEnum();
                    bx7.c cVarFindValueByNumber2 = extension.d.getEnumType().findValueByNumber(i2);
                    if (cVarFindValueByNumber2 == null) {
                        I(fieldNumber, i2);
                        return true;
                    }
                    objBuild = cVarFindValueByNumber2;
                }
                if (extension.d.isRepeated()) {
                    this.extensions.addRepeatedField(extension.d, extension.d(objBuild));
                } else {
                    this.extensions.setField(extension.d, extension.d(objBuild));
                }
            }
            return true;
        }

        private void verifyExtensionContainingType(final h<MessageType, ?> extension) {
            if (extension.getContainingTypeDefaultInstance() != getDefaultInstanceForType()) {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }

        @Override // defpackage.mq6, defpackage.oca
        public /* bridge */ /* synthetic */ lca getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        @Override // mq6.f
        public final <Type> Type getExtension(n75<MessageType, Type> n75Var) {
            h<MessageType, ?> hVarCheckIsLite = mq6.checkIsLite(n75Var);
            verifyExtensionContainingType(hVarCheckIsLite);
            Object field = this.extensions.getField(hVarCheckIsLite.d);
            return field == null ? hVarCheckIsLite.b : (Type) hVarCheckIsLite.b(field);
        }

        @Override // mq6.f
        public final <Type> int getExtensionCount(final n75<MessageType, List<Type>> extension) {
            h<MessageType, ?> hVarCheckIsLite = mq6.checkIsLite(extension);
            verifyExtensionContainingType(hVarCheckIsLite);
            return this.extensions.getRepeatedFieldCount(hVarCheckIsLite.d);
        }

        @Override // mq6.f
        public final <Type> boolean hasExtension(final n75<MessageType, Type> extension) {
            h<MessageType, ?> hVarCheckIsLite = mq6.checkIsLite(extension);
            verifyExtensionContainingType(hVarCheckIsLite);
            return this.extensions.hasField(hVarCheckIsLite.d);
        }

        @xn1
        public bh5<g> i0() {
            if (this.extensions.isImmutable()) {
                this.extensions = this.extensions.m905clone();
            }
            return this.extensions;
        }

        public boolean j0() {
            return this.extensions.isInitialized();
        }

        public int k0() {
            return this.extensions.getSerializedSize();
        }

        public int l0() {
            return this.extensions.getMessageSetSerializedSize();
        }

        public final void m0(final MessageType other) {
            if (this.extensions.isImmutable()) {
                this.extensions = this.extensions.m905clone();
            }
            this.extensions.mergeFrom(other.extensions);
        }

        public e<MessageType, BuilderType>.a n0() {
            return new a(this, false, null);
        }

        @Override // defpackage.mq6, defpackage.lca
        public /* bridge */ /* synthetic */ lca.a newBuilderForType() {
            return super.newBuilderForType();
        }

        public e<MessageType, BuilderType>.a o0() {
            return new a(this, true, null);
        }

        public <MessageType extends lca> boolean p0(MessageType defaultInstance, n42 input, q75 extensionRegistry, int tag) throws IOException {
            int tagFieldNumber = jwh.getTagFieldNumber(tag);
            return parseExtension(input, extensionRegistry, extensionRegistry.findLiteExtensionByNumber(defaultInstance, tagFieldNumber), tag, tagFieldNumber);
        }

        public <MessageType extends lca> boolean q0(MessageType defaultInstance, n42 input, q75 extensionRegistry, int tag) throws IOException {
            if (tag != jwh.q) {
                return jwh.getTagWireType(tag) == 2 ? p0(defaultInstance, input, extensionRegistry, tag) : input.skipField(tag);
            }
            mergeMessageSetExtensionFromCodedStream(defaultInstance, input, extensionRegistry);
            return true;
        }

        @Override // defpackage.mq6, defpackage.lca
        public /* bridge */ /* synthetic */ lca.a toBuilder() {
            return super.toBuilder();
        }

        @Override // mq6.f
        public final <Type> Type getExtension(n75<MessageType, List<Type>> n75Var, int i) {
            h<MessageType, ?> hVarCheckIsLite = mq6.checkIsLite(n75Var);
            verifyExtensionContainingType(hVarCheckIsLite);
            return (Type) hVarCheckIsLite.c(this.extensions.getRepeatedField(hVarCheckIsLite.d, i));
        }
    }

    private static <T extends mq6<T, ?>> T parsePartialFrom(T t, vi1 vi1Var, q75 q75Var) throws i18 {
        n42 n42VarNewCodedInput = vi1Var.newCodedInput();
        T t2 = (T) e0(t, n42VarNewCodedInput, q75Var);
        try {
            n42VarNewCodedInput.checkLastTagWas(0);
            return t2;
        } catch (i18 e2) {
            throw e2.setUnfinishedMessage(t2);
        }
    }
}
