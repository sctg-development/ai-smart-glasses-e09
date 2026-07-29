package defpackage;

import defpackage.nq6;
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
import nq6.b;

/* JADX INFO: loaded from: classes5.dex */
public abstract class nq6<MessageType extends nq6<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> extends e3<MessageType, BuilderType> {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, nq6<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected m2h unknownFields = m2h.getDefaultInstance();

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[kwh.c.values().length];
            a = iArr;
            try {
                iArr[kwh.c.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[kwh.c.ENUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static abstract class b<MessageType extends nq6<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> extends e3.a<MessageType, BuilderType> {
        public final MessageType a;
        public MessageType b;

        public b(MessageType messagetype) {
            this.a = messagetype;
            if (messagetype.E()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.b = (MessageType) newMutableInstance();
        }

        private static <MessageType> void mergeFromInstance(MessageType dest, MessageType src) {
            dzc.getInstance().schemaFor(dest).mergeFrom(dest, src);
        }

        private MessageType newMutableInstance() {
            return (MessageType) this.a.R();
        }

        public final void e() {
            if (this.b.E()) {
                return;
            }
            f();
        }

        public void f() {
            MessageType messagetype = (MessageType) newMutableInstance();
            mergeFromInstance(messagetype, this.b);
            this.b = messagetype;
        }

        @Override // e3.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public BuilderType c(MessageType messagetype) {
            return (BuilderType) mergeFrom((nq6) messagetype);
        }

        @Override // defpackage.nca
        public final boolean isInitialized() {
            return nq6.D(this.b, false);
        }

        @Override // mca.a
        public final MessageType build() {
            MessageType messagetype = (MessageType) buildPartial();
            if (messagetype.isInitialized()) {
                return messagetype;
            }
            throw e3.a.d(messagetype);
        }

        @Override // mca.a
        public MessageType buildPartial() {
            if (!this.b.E()) {
                return this.b;
            }
            this.b.F();
            return this.b;
        }

        @Override // mca.a
        public final BuilderType clear() {
            if (this.a.E()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.b = (MessageType) newMutableInstance();
            return this;
        }

        @Override // defpackage.nca
        public MessageType getDefaultInstanceForType() {
            return this.a;
        }

        @Override // e3.a, mca.a
        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public BuilderType mo1519clone() {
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

        @Override // e3.a, mca.a
        public BuilderType mergeFrom(byte[] input, int offset, int length, r75 extensionRegistry) throws j18 {
            e();
            try {
                dzc.getInstance().schemaFor(this.b).mergeFrom(this.b, input, offset, offset + length, new z50.b(extensionRegistry));
                return this;
            } catch (j18 e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException("Reading from byte array should not throw IOException.", e2);
            } catch (IndexOutOfBoundsException unused) {
                throw j18.l();
            }
        }

        @Override // e3.a, mca.a
        public BuilderType mergeFrom(byte[] bArr, int i, int i2) throws j18 {
            return (BuilderType) mergeFrom(bArr, i, i2, r75.getEmptyRegistry());
        }

        @Override // e3.a, mca.a
        public BuilderType mergeFrom(o42 input, r75 extensionRegistry) throws IOException {
            e();
            try {
                dzc.getInstance().schemaFor(this.b).mergeFrom(this.b, q42.forCodedInput(input), extensionRegistry);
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

        private ch5<g> ensureExtensionsAreMutable() {
            ch5<g> ch5Var = ((e) this.b).extensions;
            if (!ch5Var.isImmutable()) {
                return ch5Var;
            }
            ch5 ch5VarClone = ch5Var.m1037clone();
            ((e) this.b).extensions = ch5VarClone;
            return ch5VarClone;
        }

        private void verifyExtensionContainingType(final h<MessageType, ?> extension) {
            if (extension.getContainingTypeDefaultInstance() != getDefaultInstanceForType()) {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }

        public final <Type> BuilderType addExtension(final m75<MessageType, List<Type>> extension, final Type value) {
            h<MessageType, ?> hVarCheckIsLite = nq6.checkIsLite(extension);
            verifyExtensionContainingType(hVarCheckIsLite);
            e();
            ensureExtensionsAreMutable().addRepeatedField(hVarCheckIsLite.d, hVarCheckIsLite.d(value));
            return this;
        }

        public final BuilderType clearExtension(final m75<MessageType, ?> extension) {
            h<MessageType, ?> hVarCheckIsLite = nq6.checkIsLite(extension);
            verifyExtensionContainingType(hVarCheckIsLite);
            e();
            ensureExtensionsAreMutable().clearField(hVarCheckIsLite.d);
            return this;
        }

        @Override // nq6.b
        public void f() {
            super.f();
            if (((e) this.b).extensions != ch5.emptySet()) {
                MessageType messagetype = this.b;
                ((e) messagetype).extensions = ((e) messagetype).extensions.m1037clone();
            }
        }

        @Override // nq6.f
        public final <Type> Type getExtension(m75<MessageType, Type> m75Var) {
            return (Type) ((e) this.b).getExtension(m75Var);
        }

        @Override // nq6.f
        public final <Type> int getExtensionCount(final m75<MessageType, List<Type>> extension) {
            return ((e) this.b).getExtensionCount(extension);
        }

        public void h(ch5<g> extensions) {
            e();
            ((e) this.b).extensions = extensions;
        }

        @Override // nq6.f
        public final <Type> boolean hasExtension(final m75<MessageType, Type> extension) {
            return ((e) this.b).hasExtension(extension);
        }

        public final <Type> BuilderType setExtension(final m75<MessageType, Type> extension, final Type value) {
            h<MessageType, ?> hVarCheckIsLite = nq6.checkIsLite(extension);
            verifyExtensionContainingType(hVarCheckIsLite);
            e();
            ensureExtensionsAreMutable().setField(hVarCheckIsLite.d, hVarCheckIsLite.e(value));
            return this;
        }

        @Override // nq6.f
        public final <Type> Type getExtension(m75<MessageType, List<Type>> m75Var, int i) {
            return (Type) ((e) this.b).getExtension(m75Var, i);
        }

        @Override // nq6.b, mca.a
        public final MessageType buildPartial() {
            if (!((e) this.b).E()) {
                return (MessageType) this.b;
            }
            ((e) this.b).extensions.makeImmutable();
            return (MessageType) super.buildPartial();
        }

        public final <Type> BuilderType setExtension(final m75<MessageType, List<Type>> extension, final int index, final Type value) {
            h<MessageType, ?> hVarCheckIsLite = nq6.checkIsLite(extension);
            verifyExtensionContainingType(hVarCheckIsLite);
            e();
            ensureExtensionsAreMutable().setRepeatedField(hVarCheckIsLite.d, index, hVarCheckIsLite.d(value));
            return this;
        }
    }

    public interface f<MessageType extends e<MessageType, BuilderType>, BuilderType extends d<MessageType, BuilderType>> extends nca {
        <Type> Type getExtension(m75<MessageType, Type> extension);

        <Type> Type getExtension(m75<MessageType, List<Type>> extension, int index);

        <Type> int getExtensionCount(m75<MessageType, List<Type>> extension);

        <Type> boolean hasExtension(m75<MessageType, Type> extension);
    }

    public static final class g implements ch5.c<g> {
        public final cx7.e<?> a;
        public final int b;
        public final kwh.b c;
        public final boolean d;
        public final boolean e;

        public g(final cx7.e<?> enumTypeMap, final int number, final kwh.b type, final boolean isRepeated, final boolean isPacked) {
            this.a = enumTypeMap;
            this.b = number;
            this.c = type;
            this.d = isRepeated;
            this.e = isPacked;
        }

        @Override // ch5.c
        public cx7.e<?> getEnumType() {
            return this.a;
        }

        @Override // ch5.c
        public kwh.c getLiteJavaType() {
            return this.c.getJavaType();
        }

        @Override // ch5.c
        public kwh.b getLiteType() {
            return this.c;
        }

        @Override // ch5.c
        public int getNumber() {
            return this.b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // ch5.c
        public mca.a internalMergeFrom(mca.a to, mca from) {
            return ((b) to).mergeFrom((nq6) from);
        }

        @Override // ch5.c
        public boolean isPacked() {
            return this.e;
        }

        @Override // ch5.c
        public boolean isRepeated() {
            return this.d;
        }

        @Override // java.lang.Comparable
        public int compareTo(g other) {
            return this.b - other.b;
        }
    }

    public static class h<ContainingType extends mca, Type> extends m75<ContainingType, Type> {
        public final ContainingType a;
        public final Type b;
        public final mca c;
        public final g d;

        public h(final ContainingType containingTypeDefaultInstance, final Type defaultValue, final mca messageDefaultInstance, final g descriptor, final Class singularType) {
            if (containingTypeDefaultInstance == null) {
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            }
            if (descriptor.getLiteType() == kwh.b.N && messageDefaultInstance == null) {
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
            if (this.d.getLiteJavaType() != kwh.c.ENUM) {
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
            return this.d.getLiteJavaType() == kwh.c.ENUM ? this.d.a.findValueByNumber(((Integer) value).intValue()) : value;
        }

        public Object d(Object value) {
            return this.d.getLiteJavaType() == kwh.c.ENUM ? Integer.valueOf(((cx7.d) value).getNumber()) : value;
        }

        public Object e(Object value) {
            if (!this.d.isRepeated()) {
                return d(value);
            }
            if (this.d.getLiteJavaType() != kwh.c.ENUM) {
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

        @Override // defpackage.m75
        public Type getDefaultValue() {
            return this.b;
        }

        @Override // defpackage.m75
        public kwh.b getLiteType() {
            return this.d.getLiteType();
        }

        @Override // defpackage.m75
        public mca getMessageDefaultInstance() {
            return this.c;
        }

        @Override // defpackage.m75
        public int getNumber() {
            return this.d.getNumber();
        }

        @Override // defpackage.m75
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

        public j(mca regularForm) {
            this.a = regularForm.getClass();
            this.b = regularForm.getClass().getName();
            this.c = regularForm.toByteArray();
        }

        public static j of(mca message) {
            return new j(message);
        }

        @Deprecated
        private Object readResolveFallback() throws ObjectStreamException {
            try {
                Field declaredField = resolveMessageClass().getDeclaredField("defaultInstance");
                declaredField.setAccessible(true);
                return ((mca) declaredField.get(null)).newBuilderForType().mergeFrom(this.c).buildPartial();
            } catch (j18 e) {
                throw new RuntimeException("Unable to understand proto buffer", e);
            } catch (ClassNotFoundException e2) {
                throw new RuntimeException("Unable to find proto buffer class: " + this.b, e2);
            } catch (IllegalAccessException e3) {
                throw new RuntimeException("Unable to call parsePartialFrom", e3);
            } catch (NoSuchFieldException e4) {
                throw new RuntimeException("Unable to find defaultInstance in " + this.b, e4);
            } catch (SecurityException e5) {
                throw new RuntimeException("Unable to call defaultInstance in " + this.b, e5);
            }
        }

        private Class<?> resolveMessageClass() throws ClassNotFoundException {
            Class<?> cls = this.a;
            return cls != null ? cls : Class.forName(this.b);
        }

        public Object readResolve() throws ObjectStreamException {
            try {
                Field declaredField = resolveMessageClass().getDeclaredField("DEFAULT_INSTANCE");
                declaredField.setAccessible(true);
                return ((mca) declaredField.get(null)).newBuilderForType().mergeFrom(this.c).buildPartial();
            } catch (j18 e) {
                throw new RuntimeException("Unable to understand proto buffer", e);
            } catch (ClassNotFoundException e2) {
                throw new RuntimeException("Unable to find proto buffer class: " + this.b, e2);
            } catch (IllegalAccessException e3) {
                throw new RuntimeException("Unable to call parsePartialFrom", e3);
            } catch (NoSuchFieldException unused) {
                return readResolveFallback();
            } catch (SecurityException e4) {
                throw new RuntimeException("Unable to call DEFAULT_INSTANCE in " + this.b, e4);
            }
        }
    }

    public static Method A(Class clazz, String name, Class... params) {
        try {
            return clazz.getMethod(name, params);
        } catch (NoSuchMethodException e2) {
            throw new RuntimeException("Generated message class \"" + clazz.getName() + "\" missing method \"" + name + "\".", e2);
        }
    }

    public static Object C(Method method, Object object, Object... params) {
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

    public static final <T extends nq6<T, ?>> boolean D(T message, boolean shouldMemoize) {
        byte bByteValue = ((Byte) message.p(i.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zIsInitialized = dzc.getInstance().schemaFor(message).isInitialized(message);
        if (shouldMemoize) {
            message.q(i.SET_MEMOIZED_IS_INITIALIZED, zIsInitialized ? message : null);
        }
        return zIsInitialized;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [cx7$b] */
    public static cx7.b K(cx7.b list) {
        int size = list.size();
        return list.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [cx7$c] */
    public static cx7.c L(cx7.c list) {
        int size = list.size();
        return list.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [cx7$g] */
    public static cx7.g M(cx7.g list) {
        int size = list.size();
        return list.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [cx7$h] */
    public static cx7.h N(cx7.h list) {
        int size = list.size();
        return list.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [cx7$j] */
    public static cx7.j O(cx7.j list) {
        int size = list.size();
        return list.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
    }

    public static <E> cx7.k<E> P(cx7.k<E> list) {
        int size = list.size();
        return list.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
    }

    public static Object Q(mca defaultInstance, String info, Object[] objects) {
        return new e7d(defaultInstance, info, objects);
    }

    public static <T extends nq6<T, ?>> T S(T t, InputStream inputStream) throws j18 {
        return (T) checkMessageInitialized(parsePartialDelimitedFrom(t, inputStream, r75.getEmptyRegistry()));
    }

    public static <T extends nq6<T, ?>> T T(T t, InputStream inputStream, r75 r75Var) throws j18 {
        return (T) checkMessageInitialized(parsePartialDelimitedFrom(t, inputStream, r75Var));
    }

    public static <T extends nq6<T, ?>> T U(T t, ui1 ui1Var) throws j18 {
        return (T) checkMessageInitialized(V(t, ui1Var, r75.getEmptyRegistry()));
    }

    public static <T extends nq6<T, ?>> T V(T t, ui1 ui1Var, r75 r75Var) throws j18 {
        return (T) checkMessageInitialized(parsePartialFrom(t, ui1Var, r75Var));
    }

    public static <T extends nq6<T, ?>> T W(T t, o42 o42Var) throws j18 {
        return (T) X(t, o42Var, r75.getEmptyRegistry());
    }

    public static <T extends nq6<T, ?>> T X(T t, o42 o42Var, r75 r75Var) throws j18 {
        return (T) checkMessageInitialized(f0(t, o42Var, r75Var));
    }

    public static <T extends nq6<T, ?>> T Y(T t, InputStream inputStream) throws j18 {
        return (T) checkMessageInitialized(f0(t, o42.newInstance(inputStream), r75.getEmptyRegistry()));
    }

    public static <T extends nq6<T, ?>> T Z(T t, InputStream inputStream, r75 r75Var) throws j18 {
        return (T) checkMessageInitialized(f0(t, o42.newInstance(inputStream), r75Var));
    }

    public static <T extends nq6<T, ?>> T a0(T t, ByteBuffer byteBuffer) throws j18 {
        return (T) b0(t, byteBuffer, r75.getEmptyRegistry());
    }

    public static <T extends nq6<T, ?>> T b0(T t, ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (T) checkMessageInitialized(X(t, o42.newInstance(byteBuffer), r75Var));
    }

    public static <T extends nq6<T, ?>> T c0(T t, byte[] bArr) throws j18 {
        return (T) checkMessageInitialized(parsePartialFrom(t, bArr, 0, bArr.length, r75.getEmptyRegistry()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <MessageType extends e<MessageType, BuilderType>, BuilderType extends d<MessageType, BuilderType>, T> h<MessageType, T> checkIsLite(m75<MessageType, T> extension) {
        if (extension.a()) {
            return (h) extension;
        }
        throw new IllegalArgumentException("Expected a lite extension.");
    }

    private static <T extends nq6<T, ?>> T checkMessageInitialized(T message) throws j18 {
        if (message == null || message.isInitialized()) {
            return message;
        }
        throw message.f().asInvalidProtocolBufferException().setUnfinishedMessage(message);
    }

    private int computeSerializedSize(b7e<?> nullableSchema) {
        return nullableSchema == null ? dzc.getInstance().schemaFor(this).getSerializedSize(this) : nullableSchema.getSerializedSize(this);
    }

    public static <T extends nq6<T, ?>> T d0(T t, byte[] bArr, r75 r75Var) throws j18 {
        return (T) checkMessageInitialized(parsePartialFrom(t, bArr, 0, bArr.length, r75Var));
    }

    public static <T extends nq6<T, ?>> T e0(T t, o42 o42Var) throws j18 {
        return (T) f0(t, o42Var, r75.getEmptyRegistry());
    }

    private void ensureUnknownFieldsInitialized() {
        if (this.unknownFields == m2h.getDefaultInstance()) {
            this.unknownFields = m2h.g();
        }
    }

    public static <T extends nq6<T, ?>> T f0(T t, o42 o42Var, r75 r75Var) throws j18 {
        T t2 = (T) t.R();
        try {
            b7e b7eVarSchemaFor = dzc.getInstance().schemaFor(t2);
            b7eVarSchemaFor.mergeFrom(t2, q42.forCodedInput(o42Var), r75Var);
            b7eVarSchemaFor.makeImmutable(t2);
            return t2;
        } catch (j18 e2) {
            e = e2;
            if (e.a()) {
                e = new j18((IOException) e);
            }
            throw e.setUnfinishedMessage(t2);
        } catch (IOException e3) {
            if (e3.getCause() instanceof j18) {
                throw ((j18) e3.getCause());
            }
            throw new j18(e3).setUnfinishedMessage(t2);
        } catch (l1h e4) {
            throw e4.asInvalidProtocolBufferException().setUnfinishedMessage(t2);
        } catch (RuntimeException e5) {
            if (e5.getCause() instanceof j18) {
                throw ((j18) e5.getCause());
            }
            throw e5;
        }
    }

    public static <T extends nq6<?, ?>> void h0(Class<T> clazz, T defaultInstance) {
        defaultInstance.G();
        defaultInstanceMap.put(clazz, defaultInstance);
    }

    public static <ContainingType extends mca, Type> h<ContainingType, Type> newRepeatedGeneratedExtension(final ContainingType containingTypeDefaultInstance, final mca messageDefaultInstance, final cx7.e<?> enumTypeMap, final int number, final kwh.b type, final boolean isPacked, final Class singularType) {
        return new h<>(containingTypeDefaultInstance, Collections.emptyList(), messageDefaultInstance, new g(enumTypeMap, number, type, true, isPacked), singularType);
    }

    public static <ContainingType extends mca, Type> h<ContainingType, Type> newSingularGeneratedExtension(final ContainingType containingTypeDefaultInstance, final Type defaultValue, final mca messageDefaultInstance, final cx7.e<?> enumTypeMap, final int number, final kwh.b type, final Class singularType) {
        return new h<>(containingTypeDefaultInstance, defaultValue, messageDefaultInstance, new g(enumTypeMap, number, type, false, false), singularType);
    }

    private static <T extends nq6<T, ?>> T parsePartialDelimitedFrom(T t, InputStream inputStream, r75 r75Var) throws j18 {
        try {
            int i2 = inputStream.read();
            if (i2 == -1) {
                return null;
            }
            o42 o42VarNewInstance = o42.newInstance(new e3.a.C0330a(inputStream, o42.readRawVarint32(i2, inputStream)));
            T t2 = (T) f0(t, o42VarNewInstance, r75Var);
            try {
                o42VarNewInstance.checkLastTagWas(0);
                return t2;
            } catch (j18 e2) {
                throw e2.setUnfinishedMessage(t2);
            }
        } catch (j18 e3) {
            if (e3.a()) {
                throw new j18((IOException) e3);
            }
            throw e3;
        } catch (IOException e4) {
            throw new j18(e4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends nq6<T, ?>> T parsePartialFrom(T t, byte[] bArr, int i2, int i3, r75 r75Var) throws j18 {
        T t2 = (T) t.R();
        try {
            b7e b7eVarSchemaFor = dzc.getInstance().schemaFor(t2);
            b7eVarSchemaFor.mergeFrom(t2, bArr, i2, i2 + i3, new z50.b(r75Var));
            b7eVarSchemaFor.makeImmutable(t2);
            return t2;
        } catch (j18 e2) {
            e = e2;
            if (e.a()) {
                e = new j18((IOException) e);
            }
            throw e.setUnfinishedMessage(t2);
        } catch (IOException e3) {
            if (e3.getCause() instanceof j18) {
                throw ((j18) e3.getCause());
            }
            throw new j18(e3).setUnfinishedMessage(t2);
        } catch (IndexOutOfBoundsException unused) {
            throw j18.l().setUnfinishedMessage(t2);
        } catch (l1h e4) {
            throw e4.asInvalidProtocolBufferException().setUnfinishedMessage(t2);
        }
    }

    public static cx7.b s() {
        return y81.emptyList();
    }

    public static cx7.c t() {
        return cd4.emptyList();
    }

    public static cx7.g u() {
        return ks5.emptyList();
    }

    public static cx7.h v() {
        return it7.emptyList();
    }

    public static cx7.j w() {
        return i79.emptyList();
    }

    public static <E> cx7.k<E> x() {
        return fzc.emptyList();
    }

    public static <T extends nq6<?, ?>> T y(Class<T> cls) {
        nq6<?, ?> nq6Var = defaultInstanceMap.get(cls);
        if (nq6Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                nq6Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e2) {
                throw new IllegalStateException("Class initialization cannot fail.", e2);
            }
        }
        if (nq6Var == null) {
            nq6Var = (T) ((nq6) u3h.l(cls)).getDefaultInstanceForType();
            if (nq6Var == null) {
                throw new IllegalStateException();
            }
            defaultInstanceMap.put(cls, nq6Var);
        }
        return (T) nq6Var;
    }

    public boolean B() {
        return z() == 0;
    }

    public boolean E() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    public void F() {
        dzc.getInstance().schemaFor(this).makeImmutable(this);
        G();
    }

    public void G() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public void H(int fieldNumber, ui1 value) {
        ensureUnknownFieldsInitialized();
        this.unknownFields.d(fieldNumber, value);
    }

    public final void I(m2h unknownFields) {
        this.unknownFields = m2h.f(this.unknownFields, unknownFields);
    }

    public void J(int tag, int value) {
        ensureUnknownFieldsInitialized();
        this.unknownFields.e(tag, value);
    }

    public MessageType R() {
        return (MessageType) p(i.NEW_MUTABLE_INSTANCE);
    }

    @Override // defpackage.e3
    public int d() {
        return this.memoizedSerializedSize & Integer.MAX_VALUE;
    }

    @Override // defpackage.e3
    public int e(b7e schema) {
        if (!E()) {
            if (d() != Integer.MAX_VALUE) {
                return d();
            }
            int iComputeSerializedSize = computeSerializedSize(schema);
            g(iComputeSerializedSize);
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
            return dzc.getInstance().schemaFor(this).equals(this, (nq6) other);
        }
        return false;
    }

    @Override // defpackage.e3
    public void g(int size) {
        if (size >= 0) {
            this.memoizedSerializedSize = (size & Integer.MAX_VALUE) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
        } else {
            throw new IllegalStateException("serialized size must be non-negative, was " + size);
        }
    }

    public boolean g0(int tag, o42 input) throws IOException {
        if (kwh.getTagWireType(tag) == 4) {
            return false;
        }
        ensureUnknownFieldsInitialized();
        return this.unknownFields.b(tag, input);
    }

    @Override // defpackage.mca
    public final y0c<MessageType> getParserForType() {
        return (y0c) p(i.GET_PARSER);
    }

    @Override // defpackage.mca
    public int getSerializedSize() {
        return e(null);
    }

    public int hashCode() {
        if (E()) {
            return m();
        }
        if (B()) {
            i0(m());
        }
        return z();
    }

    public void i0(int value) {
        this.memoizedHashCode = value;
    }

    @Override // defpackage.nca
    public final boolean isInitialized() {
        return D(this, true);
    }

    public Object j() throws Exception {
        return p(i.BUILD_MESSAGE_INFO);
    }

    public void k() {
        this.memoizedHashCode = 0;
    }

    public void l() {
        g(Integer.MAX_VALUE);
    }

    public int m() {
        return dzc.getInstance().schemaFor(this).hashCode(this);
    }

    public final <MessageType extends nq6<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> BuilderType n() {
        return (BuilderType) p(i.NEW_BUILDER);
    }

    public final <MessageType extends nq6<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> BuilderType o(MessageType messagetype) {
        return (BuilderType) n().mergeFrom((nq6) messagetype);
    }

    public Object p(i method) {
        return r(method, null, null);
    }

    @wn1
    public Object q(i method, Object arg0) {
        return r(method, arg0, null);
    }

    public abstract Object r(i method, Object arg0, Object arg1);

    public String toString() {
        return pca.b(this, super.toString());
    }

    @Override // defpackage.mca
    public void writeTo(s42 output) throws IOException {
        dzc.getInstance().schemaFor(this).writeTo(this, u42.forCodedOutput(output));
    }

    public int z() {
        return this.memoizedHashCode;
    }

    @Override // defpackage.nca
    public final MessageType getDefaultInstanceForType() {
        return (MessageType) p(i.GET_DEFAULT_INSTANCE);
    }

    @Override // defpackage.mca
    public final BuilderType newBuilderForType() {
        return (BuilderType) p(i.NEW_BUILDER);
    }

    @Override // defpackage.mca
    public final BuilderType toBuilder() {
        return (BuilderType) ((b) p(i.NEW_BUILDER)).mergeFrom(this);
    }

    public static class c<T extends nq6<T, ?>> extends y3<T> {
        public final T b;

        public c(T defaultInstance) {
            this.b = defaultInstance;
        }

        @Override // defpackage.y0c
        public T parsePartialFrom(o42 o42Var, r75 r75Var) throws j18 {
            return (T) nq6.f0(this.b, o42Var, r75Var);
        }

        @Override // defpackage.y3, defpackage.y0c
        public T parsePartialFrom(byte[] bArr, int i, int i2, r75 r75Var) throws j18 {
            return (T) nq6.parsePartialFrom(this.b, bArr, i, i2, r75Var);
        }
    }

    public static abstract class e<MessageType extends e<MessageType, BuilderType>, BuilderType extends d<MessageType, BuilderType>> extends nq6<MessageType, BuilderType> implements f<MessageType, BuilderType> {
        protected ch5<g> extensions = ch5.emptySet();

        public class a {
            public final Iterator<Map.Entry<g, Object>> a;
            public Map.Entry<g, Object> b;
            public final boolean c;

            public /* synthetic */ a(e eVar, boolean z, a aVar) {
                this(z);
            }

            public void writeUntil(final int end, final s42 output) throws IOException {
                while (true) {
                    Map.Entry<g, Object> entry = this.b;
                    if (entry == null || entry.getKey().getNumber() >= end) {
                        return;
                    }
                    g key = this.b.getKey();
                    if (this.c && key.getLiteJavaType() == kwh.c.MESSAGE && !key.isRepeated()) {
                        output.writeMessageSetExtension(key.getNumber(), (mca) this.b.getValue());
                    } else {
                        ch5.writeField(key, this.b.getValue(), output);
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

        private void eagerlyMergeMessageSetExtension(o42 input, h<?, ?> extension, r75 extensionRegistry, int typeId) throws IOException {
            parseExtension(input, extensionRegistry, extension, kwh.a(typeId, 2), typeId);
        }

        private void mergeMessageSetExtensionFromBytes(ui1 rawBytes, r75 extensionRegistry, h<?, ?> extension) throws IOException {
            mca mcaVar = (mca) this.extensions.getField(extension.d);
            mca.a builder = mcaVar != null ? mcaVar.toBuilder() : null;
            if (builder == null) {
                builder = extension.getMessageDefaultInstance().newBuilderForType();
            }
            builder.mergeFrom(rawBytes, extensionRegistry);
            j0().setField(extension.d, extension.d(builder.build()));
        }

        private <MessageType extends mca> void mergeMessageSetExtensionFromCodedStream(MessageType defaultInstance, o42 input, r75 extensionRegistry) throws IOException {
            int uInt32 = 0;
            ui1 bytes = null;
            h<?, ?> hVarFindLiteExtensionByNumber = null;
            while (true) {
                int tag = input.readTag();
                if (tag == 0) {
                    break;
                }
                if (tag == kwh.s) {
                    uInt32 = input.readUInt32();
                    if (uInt32 != 0) {
                        hVarFindLiteExtensionByNumber = extensionRegistry.findLiteExtensionByNumber(defaultInstance, uInt32);
                    }
                } else if (tag == kwh.t) {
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
            input.checkLastTagWas(kwh.r);
            if (bytes == null || uInt32 == 0) {
                return;
            }
            if (hVarFindLiteExtensionByNumber != null) {
                mergeMessageSetExtensionFromBytes(bytes, extensionRegistry, hVarFindLiteExtensionByNumber);
            } else {
                H(uInt32, bytes);
            }
        }

        /* JADX WARN: Code duplicated, block: B:4:0x0008  */
        private boolean parseExtension(o42 input, r75 extensionRegistry, h<?, ?> extension, int tag, int fieldNumber) throws IOException {
            boolean z;
            boolean z2;
            Object objBuild;
            mca mcaVar;
            int tagWireType = kwh.getTagWireType(tag);
            if (extension == null) {
                z2 = true;
                z = false;
            } else if (tagWireType == ch5.k(extension.d.getLiteType(), false)) {
                z2 = false;
                z = false;
            } else {
                g gVar = extension.d;
                if (gVar.d && gVar.c.isPackable() && tagWireType == ch5.k(extension.d.getLiteType(), true)) {
                    z = true;
                    z2 = false;
                } else {
                    z2 = true;
                    z = false;
                }
            }
            if (z2) {
                return g0(tag, input);
            }
            j0();
            if (z) {
                int iPushLimit = input.pushLimit(input.readRawVarint32());
                if (extension.d.getLiteType() == kwh.b.Y) {
                    while (input.getBytesUntilLimit() > 0) {
                        cx7.d dVarFindValueByNumber = extension.d.getEnumType().findValueByNumber(input.readEnum());
                        if (dVarFindValueByNumber == null) {
                            return true;
                        }
                        this.extensions.addRepeatedField(extension.d, extension.d(dVarFindValueByNumber));
                    }
                } else {
                    while (input.getBytesUntilLimit() > 0) {
                        this.extensions.addRepeatedField(extension.d, ch5.readPrimitiveField(input, extension.d.getLiteType(), false));
                    }
                }
                input.popLimit(iPushLimit);
            } else {
                int i = a.a[extension.d.getLiteJavaType().ordinal()];
                if (i == 1) {
                    mca.a builder = (extension.d.isRepeated() || (mcaVar = (mca) this.extensions.getField(extension.d)) == null) ? null : mcaVar.toBuilder();
                    if (builder == null) {
                        builder = extension.getMessageDefaultInstance().newBuilderForType();
                    }
                    if (extension.d.getLiteType() == kwh.b.M) {
                        input.readGroup(extension.getNumber(), builder, extensionRegistry);
                    } else {
                        input.readMessage(builder, extensionRegistry);
                    }
                    objBuild = builder.build();
                } else if (i != 2) {
                    objBuild = ch5.readPrimitiveField(input, extension.d.getLiteType(), false);
                } else {
                    int i2 = input.readEnum();
                    cx7.d dVarFindValueByNumber2 = extension.d.getEnumType().findValueByNumber(i2);
                    if (dVarFindValueByNumber2 == null) {
                        J(fieldNumber, i2);
                        return true;
                    }
                    objBuild = dVarFindValueByNumber2;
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

        @Override // defpackage.nq6, defpackage.nca
        public /* bridge */ /* synthetic */ mca getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        @Override // nq6.f
        public final <Type> Type getExtension(m75<MessageType, Type> m75Var) {
            h<MessageType, ?> hVarCheckIsLite = nq6.checkIsLite(m75Var);
            verifyExtensionContainingType(hVarCheckIsLite);
            Object field = this.extensions.getField(hVarCheckIsLite.d);
            return field == null ? hVarCheckIsLite.b : (Type) hVarCheckIsLite.b(field);
        }

        @Override // nq6.f
        public final <Type> int getExtensionCount(final m75<MessageType, List<Type>> extension) {
            h<MessageType, ?> hVarCheckIsLite = nq6.checkIsLite(extension);
            verifyExtensionContainingType(hVarCheckIsLite);
            return this.extensions.getRepeatedFieldCount(hVarCheckIsLite.d);
        }

        @Override // nq6.f
        public final <Type> boolean hasExtension(final m75<MessageType, Type> extension) {
            h<MessageType, ?> hVarCheckIsLite = nq6.checkIsLite(extension);
            verifyExtensionContainingType(hVarCheckIsLite);
            return this.extensions.hasField(hVarCheckIsLite.d);
        }

        @wn1
        public ch5<g> j0() {
            if (this.extensions.isImmutable()) {
                this.extensions = this.extensions.m1037clone();
            }
            return this.extensions;
        }

        public boolean k0() {
            return this.extensions.isInitialized();
        }

        public int l0() {
            return this.extensions.getSerializedSize();
        }

        public int m0() {
            return this.extensions.getMessageSetSerializedSize();
        }

        public final void n0(final MessageType other) {
            if (this.extensions.isImmutable()) {
                this.extensions = this.extensions.m1037clone();
            }
            this.extensions.mergeFrom(other.extensions);
        }

        @Override // defpackage.nq6, defpackage.mca
        public /* bridge */ /* synthetic */ mca.a newBuilderForType() {
            return super.newBuilderForType();
        }

        public e<MessageType, BuilderType>.a o0() {
            return new a(this, false, null);
        }

        public e<MessageType, BuilderType>.a p0() {
            return new a(this, true, null);
        }

        public <MessageType extends mca> boolean q0(MessageType defaultInstance, o42 input, r75 extensionRegistry, int tag) throws IOException {
            int tagFieldNumber = kwh.getTagFieldNumber(tag);
            return parseExtension(input, extensionRegistry, extensionRegistry.findLiteExtensionByNumber(defaultInstance, tagFieldNumber), tag, tagFieldNumber);
        }

        public <MessageType extends mca> boolean r0(MessageType defaultInstance, o42 input, r75 extensionRegistry, int tag) throws IOException {
            if (tag != kwh.q) {
                return kwh.getTagWireType(tag) == 2 ? q0(defaultInstance, input, extensionRegistry, tag) : input.skipField(tag);
            }
            mergeMessageSetExtensionFromCodedStream(defaultInstance, input, extensionRegistry);
            return true;
        }

        @Override // defpackage.nq6, defpackage.mca
        public /* bridge */ /* synthetic */ mca.a toBuilder() {
            return super.toBuilder();
        }

        @Override // nq6.f
        public final <Type> Type getExtension(m75<MessageType, List<Type>> m75Var, int i) {
            h<MessageType, ?> hVarCheckIsLite = nq6.checkIsLite(m75Var);
            verifyExtensionContainingType(hVarCheckIsLite);
            return (Type) hVarCheckIsLite.c(this.extensions.getRepeatedField(hVarCheckIsLite.d, i));
        }
    }

    private static <T extends nq6<T, ?>> T parsePartialFrom(T t, ui1 ui1Var, r75 r75Var) throws j18 {
        o42 o42VarNewCodedInput = ui1Var.newCodedInput();
        T t2 = (T) f0(t, o42VarNewCodedInput, r75Var);
        try {
            o42VarNewCodedInput.checkLastTagWas(0);
            return t2;
        } catch (j18 e2) {
            throw e2.setUnfinishedMessage(t2);
        }
    }
}
