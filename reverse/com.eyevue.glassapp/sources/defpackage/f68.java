package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class f68 {
    public static final int a = 1001;
    public static final mq6.h<l04.o, b> b = mq6.newSingularGeneratedExtension(l04.o.getDefaultInstance(), b.getDefaultInstance(), b.getDefaultInstance(), null, 1001, jwh.b.N, b.class);

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[mq6.i.values().length];
            a = iArr;
            try {
                iArr[mq6.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[mq6.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[mq6.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[mq6.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[mq6.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[mq6.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[mq6.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static final class b extends mq6<b, a> implements c {
        private static final b DEFAULT_INSTANCE;
        public static final int LEGACY_CLOSED_ENUM_FIELD_NUMBER = 1;
        private static volatile z0c<b> PARSER = null;
        public static final int UTF8_VALIDATION_FIELD_NUMBER = 2;
        private int bitField0_;
        private boolean legacyClosedEnum_;
        private int utf8Validation_;

        public static final class a extends mq6.b<b, a> implements c {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a clearLegacyClosedEnum() {
                e();
                ((b) this.b).clearLegacyClosedEnum();
                return this;
            }

            public a clearUtf8Validation() {
                e();
                ((b) this.b).clearUtf8Validation();
                return this;
            }

            @Override // f68.c
            public boolean getLegacyClosedEnum() {
                return ((b) this.b).getLegacyClosedEnum();
            }

            @Override // f68.c
            public EnumC0352b getUtf8Validation() {
                return ((b) this.b).getUtf8Validation();
            }

            @Override // f68.c
            public boolean hasLegacyClosedEnum() {
                return ((b) this.b).hasLegacyClosedEnum();
            }

            @Override // f68.c
            public boolean hasUtf8Validation() {
                return ((b) this.b).hasUtf8Validation();
            }

            public a setLegacyClosedEnum(boolean value) {
                e();
                ((b) this.b).setLegacyClosedEnum(value);
                return this;
            }

            public a setUtf8Validation(EnumC0352b value) {
                e();
                ((b) this.b).setUtf8Validation(value);
                return this;
            }

            private a() {
                super(b.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: renamed from: f68$b$b, reason: collision with other inner class name */
        public enum EnumC0352b implements bx7.c {
            UTF8_VALIDATION_UNKNOWN(0),
            DEFAULT(1),
            VERIFY(2);

            public static final bx7.d<EnumC0352b> C = new a();
            public static final int e = 0;
            public static final int f = 1;
            public static final int m = 2;
            public final int a;

            /* JADX INFO: renamed from: f68$b$b$a */
            public class a implements bx7.d<EnumC0352b> {
                @Override // bx7.d
                public EnumC0352b findValueByNumber(int number) {
                    return EnumC0352b.forNumber(number);
                }
            }

            /* JADX INFO: renamed from: f68$b$b$b, reason: collision with other inner class name */
            public static final class C0353b implements bx7.e {
                public static final bx7.e a = new C0353b();

                private C0353b() {
                }

                @Override // bx7.e
                public boolean isInRange(int number) {
                    return EnumC0352b.forNumber(number) != null;
                }
            }

            EnumC0352b(int value) {
                this.a = value;
            }

            public static EnumC0352b forNumber(int value) {
                if (value == 0) {
                    return UTF8_VALIDATION_UNKNOWN;
                }
                if (value == 1) {
                    return DEFAULT;
                }
                if (value != 2) {
                    return null;
                }
                return VERIFY;
            }

            public static bx7.d<EnumC0352b> internalGetValueMap() {
                return C;
            }

            public static bx7.e internalGetVerifier() {
                return C0353b.a;
            }

            @Override // bx7.c
            public final int getNumber() {
                return this.a;
            }

            @Deprecated
            public static EnumC0352b valueOf(int value) {
                return forNumber(value);
            }
        }

        static {
            b bVar = new b();
            DEFAULT_INSTANCE = bVar;
            mq6.g0(b.class, bVar);
        }

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLegacyClosedEnum() {
            this.bitField0_ &= -2;
            this.legacyClosedEnum_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUtf8Validation() {
            this.bitField0_ &= -3;
            this.utf8Validation_ = 0;
        }

        public static b getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.m();
        }

        public static b parseDelimitedFrom(InputStream input) throws IOException {
            return (b) mq6.R(DEFAULT_INSTANCE, input);
        }

        public static b parseFrom(ByteBuffer data) throws i18 {
            return (b) mq6.Z(DEFAULT_INSTANCE, data);
        }

        public static z0c<b> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLegacyClosedEnum(boolean value) {
            this.bitField0_ |= 1;
            this.legacyClosedEnum_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUtf8Validation(EnumC0352b value) {
            this.utf8Validation_ = value.getNumber();
            this.bitField0_ |= 2;
        }

        @Override // f68.c
        public boolean getLegacyClosedEnum() {
            return this.legacyClosedEnum_;
        }

        @Override // f68.c
        public EnumC0352b getUtf8Validation() {
            EnumC0352b enumC0352bForNumber = EnumC0352b.forNumber(this.utf8Validation_);
            return enumC0352bForNumber == null ? EnumC0352b.UTF8_VALIDATION_UNKNOWN : enumC0352bForNumber;
        }

        @Override // f68.c
        public boolean hasLegacyClosedEnum() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // f68.c
        public boolean hasUtf8Validation() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // defpackage.mq6
        public final Object q(mq6.i method, Object arg0, Object arg1) {
            a aVar = null;
            switch (a.a[method.ordinal()]) {
                case 1:
                    return new b();
                case 2:
                    return new a(aVar);
                case 3:
                    return mq6.P(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002᠌\u0001", new Object[]{"bitField0_", "legacyClosedEnum_", "utf8Validation_", EnumC0352b.internalGetVerifier()});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    z0c<b> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (b.class) {
                            try {
                                cVar = PARSER;
                                if (cVar == null) {
                                    cVar = new mq6.c<>(DEFAULT_INSTANCE);
                                    PARSER = cVar;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                            break;
                        }
                    }
                    return cVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static a newBuilder(b prototype) {
            return DEFAULT_INSTANCE.n(prototype);
        }

        public static b parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (b) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static b parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
            return (b) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static b parseFrom(vi1 data) throws i18 {
            return (b) mq6.T(DEFAULT_INSTANCE, data);
        }

        public static b parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
            return (b) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static b parseFrom(byte[] data) throws i18 {
            return (b) mq6.b0(DEFAULT_INSTANCE, data);
        }

        public static b parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
            return (b) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static b parseFrom(InputStream input) throws IOException {
            return (b) mq6.X(DEFAULT_INSTANCE, input);
        }

        public static b parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (b) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static b parseFrom(n42 input) throws IOException {
            return (b) mq6.V(DEFAULT_INSTANCE, input);
        }

        public static b parseFrom(n42 input, q75 extensionRegistry) throws IOException {
            return (b) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
        }
    }

    public interface c extends oca {
        boolean getLegacyClosedEnum();

        b.EnumC0352b getUtf8Validation();

        boolean hasLegacyClosedEnum();

        boolean hasUtf8Validation();
    }

    private f68() {
    }

    public static void registerAllExtensions(q75 registry) {
        registry.add((mq6.h<?, ?>) b);
    }
}
