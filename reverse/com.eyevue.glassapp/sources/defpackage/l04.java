package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class l04 {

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

    public static final class a0 extends mq6.e<a0, a> implements b0 {
        public static final int CC_ENABLE_ARENAS_FIELD_NUMBER = 31;
        public static final int CC_GENERIC_SERVICES_FIELD_NUMBER = 16;
        public static final int CSHARP_NAMESPACE_FIELD_NUMBER = 37;
        private static final a0 DEFAULT_INSTANCE;
        public static final int DEPRECATED_FIELD_NUMBER = 23;
        public static final int FEATURES_FIELD_NUMBER = 50;
        public static final int GO_PACKAGE_FIELD_NUMBER = 11;
        public static final int JAVA_GENERATE_EQUALS_AND_HASH_FIELD_NUMBER = 20;
        public static final int JAVA_GENERIC_SERVICES_FIELD_NUMBER = 17;
        public static final int JAVA_MULTIPLE_FILES_FIELD_NUMBER = 10;
        public static final int JAVA_OUTER_CLASSNAME_FIELD_NUMBER = 8;
        public static final int JAVA_PACKAGE_FIELD_NUMBER = 1;
        public static final int JAVA_STRING_CHECK_UTF8_FIELD_NUMBER = 27;
        public static final int OBJC_CLASS_PREFIX_FIELD_NUMBER = 36;
        public static final int OPTIMIZE_FOR_FIELD_NUMBER = 9;
        private static volatile z0c<a0> PARSER = null;
        public static final int PHP_CLASS_PREFIX_FIELD_NUMBER = 40;
        public static final int PHP_METADATA_NAMESPACE_FIELD_NUMBER = 44;
        public static final int PHP_NAMESPACE_FIELD_NUMBER = 41;
        public static final int PY_GENERIC_SERVICES_FIELD_NUMBER = 18;
        public static final int RUBY_PACKAGE_FIELD_NUMBER = 45;
        public static final int SWIFT_PREFIX_FIELD_NUMBER = 39;
        public static final int UNINTERPRETED_OPTION_FIELD_NUMBER = 999;
        private int bitField0_;
        private boolean ccGenericServices_;
        private boolean deprecated_;
        private o features_;
        private boolean javaGenerateEqualsAndHash_;
        private boolean javaGenericServices_;
        private boolean javaMultipleFiles_;
        private boolean javaStringCheckUtf8_;
        private boolean pyGenericServices_;
        private byte memoizedIsInitialized = 2;
        private String javaPackage_ = "";
        private String javaOuterClassname_ = "";
        private int optimizeFor_ = 1;
        private String goPackage_ = "";
        private boolean ccEnableArenas_ = true;
        private String objcClassPrefix_ = "";
        private String csharpNamespace_ = "";
        private String swiftPrefix_ = "";
        private String phpClassPrefix_ = "";
        private String phpNamespace_ = "";
        private String phpMetadataNamespace_ = "";
        private String rubyPackage_ = "";
        private bx7.l<u0> uninterpretedOption_ = mq6.w();

        public static final class a extends mq6.d<a0, a> implements b0 {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllUninterpretedOption(Iterable<? extends u0> values) {
                e();
                ((a0) this.b).addAllUninterpretedOption(values);
                return this;
            }

            public a addUninterpretedOption(u0 value) {
                e();
                ((a0) this.b).addUninterpretedOption(value);
                return this;
            }

            public a clearCcEnableArenas() {
                e();
                ((a0) this.b).clearCcEnableArenas();
                return this;
            }

            public a clearCcGenericServices() {
                e();
                ((a0) this.b).clearCcGenericServices();
                return this;
            }

            public a clearCsharpNamespace() {
                e();
                ((a0) this.b).clearCsharpNamespace();
                return this;
            }

            public a clearDeprecated() {
                e();
                ((a0) this.b).clearDeprecated();
                return this;
            }

            public a clearFeatures() {
                e();
                ((a0) this.b).clearFeatures();
                return this;
            }

            public a clearGoPackage() {
                e();
                ((a0) this.b).clearGoPackage();
                return this;
            }

            @Deprecated
            public a clearJavaGenerateEqualsAndHash() {
                e();
                ((a0) this.b).clearJavaGenerateEqualsAndHash();
                return this;
            }

            public a clearJavaGenericServices() {
                e();
                ((a0) this.b).clearJavaGenericServices();
                return this;
            }

            public a clearJavaMultipleFiles() {
                e();
                ((a0) this.b).clearJavaMultipleFiles();
                return this;
            }

            public a clearJavaOuterClassname() {
                e();
                ((a0) this.b).clearJavaOuterClassname();
                return this;
            }

            public a clearJavaPackage() {
                e();
                ((a0) this.b).clearJavaPackage();
                return this;
            }

            public a clearJavaStringCheckUtf8() {
                e();
                ((a0) this.b).clearJavaStringCheckUtf8();
                return this;
            }

            public a clearObjcClassPrefix() {
                e();
                ((a0) this.b).clearObjcClassPrefix();
                return this;
            }

            public a clearOptimizeFor() {
                e();
                ((a0) this.b).clearOptimizeFor();
                return this;
            }

            public a clearPhpClassPrefix() {
                e();
                ((a0) this.b).clearPhpClassPrefix();
                return this;
            }

            public a clearPhpMetadataNamespace() {
                e();
                ((a0) this.b).clearPhpMetadataNamespace();
                return this;
            }

            public a clearPhpNamespace() {
                e();
                ((a0) this.b).clearPhpNamespace();
                return this;
            }

            public a clearPyGenericServices() {
                e();
                ((a0) this.b).clearPyGenericServices();
                return this;
            }

            public a clearRubyPackage() {
                e();
                ((a0) this.b).clearRubyPackage();
                return this;
            }

            public a clearSwiftPrefix() {
                e();
                ((a0) this.b).clearSwiftPrefix();
                return this;
            }

            public a clearUninterpretedOption() {
                e();
                ((a0) this.b).clearUninterpretedOption();
                return this;
            }

            @Override // l04.b0
            public boolean getCcEnableArenas() {
                return ((a0) this.b).getCcEnableArenas();
            }

            @Override // l04.b0
            public boolean getCcGenericServices() {
                return ((a0) this.b).getCcGenericServices();
            }

            @Override // l04.b0
            public String getCsharpNamespace() {
                return ((a0) this.b).getCsharpNamespace();
            }

            @Override // l04.b0
            public vi1 getCsharpNamespaceBytes() {
                return ((a0) this.b).getCsharpNamespaceBytes();
            }

            @Override // l04.b0
            public boolean getDeprecated() {
                return ((a0) this.b).getDeprecated();
            }

            @Override // l04.b0
            public o getFeatures() {
                return ((a0) this.b).getFeatures();
            }

            @Override // l04.b0
            public String getGoPackage() {
                return ((a0) this.b).getGoPackage();
            }

            @Override // l04.b0
            public vi1 getGoPackageBytes() {
                return ((a0) this.b).getGoPackageBytes();
            }

            @Override // l04.b0
            @Deprecated
            public boolean getJavaGenerateEqualsAndHash() {
                return ((a0) this.b).getJavaGenerateEqualsAndHash();
            }

            @Override // l04.b0
            public boolean getJavaGenericServices() {
                return ((a0) this.b).getJavaGenericServices();
            }

            @Override // l04.b0
            public boolean getJavaMultipleFiles() {
                return ((a0) this.b).getJavaMultipleFiles();
            }

            @Override // l04.b0
            public String getJavaOuterClassname() {
                return ((a0) this.b).getJavaOuterClassname();
            }

            @Override // l04.b0
            public vi1 getJavaOuterClassnameBytes() {
                return ((a0) this.b).getJavaOuterClassnameBytes();
            }

            @Override // l04.b0
            public String getJavaPackage() {
                return ((a0) this.b).getJavaPackage();
            }

            @Override // l04.b0
            public vi1 getJavaPackageBytes() {
                return ((a0) this.b).getJavaPackageBytes();
            }

            @Override // l04.b0
            public boolean getJavaStringCheckUtf8() {
                return ((a0) this.b).getJavaStringCheckUtf8();
            }

            @Override // l04.b0
            public String getObjcClassPrefix() {
                return ((a0) this.b).getObjcClassPrefix();
            }

            @Override // l04.b0
            public vi1 getObjcClassPrefixBytes() {
                return ((a0) this.b).getObjcClassPrefixBytes();
            }

            @Override // l04.b0
            public b getOptimizeFor() {
                return ((a0) this.b).getOptimizeFor();
            }

            @Override // l04.b0
            public String getPhpClassPrefix() {
                return ((a0) this.b).getPhpClassPrefix();
            }

            @Override // l04.b0
            public vi1 getPhpClassPrefixBytes() {
                return ((a0) this.b).getPhpClassPrefixBytes();
            }

            @Override // l04.b0
            public String getPhpMetadataNamespace() {
                return ((a0) this.b).getPhpMetadataNamespace();
            }

            @Override // l04.b0
            public vi1 getPhpMetadataNamespaceBytes() {
                return ((a0) this.b).getPhpMetadataNamespaceBytes();
            }

            @Override // l04.b0
            public String getPhpNamespace() {
                return ((a0) this.b).getPhpNamespace();
            }

            @Override // l04.b0
            public vi1 getPhpNamespaceBytes() {
                return ((a0) this.b).getPhpNamespaceBytes();
            }

            @Override // l04.b0
            public boolean getPyGenericServices() {
                return ((a0) this.b).getPyGenericServices();
            }

            @Override // l04.b0
            public String getRubyPackage() {
                return ((a0) this.b).getRubyPackage();
            }

            @Override // l04.b0
            public vi1 getRubyPackageBytes() {
                return ((a0) this.b).getRubyPackageBytes();
            }

            @Override // l04.b0
            public String getSwiftPrefix() {
                return ((a0) this.b).getSwiftPrefix();
            }

            @Override // l04.b0
            public vi1 getSwiftPrefixBytes() {
                return ((a0) this.b).getSwiftPrefixBytes();
            }

            @Override // l04.b0
            public u0 getUninterpretedOption(int index) {
                return ((a0) this.b).getUninterpretedOption(index);
            }

            @Override // l04.b0
            public int getUninterpretedOptionCount() {
                return ((a0) this.b).getUninterpretedOptionCount();
            }

            @Override // l04.b0
            public List<u0> getUninterpretedOptionList() {
                return Collections.unmodifiableList(((a0) this.b).getUninterpretedOptionList());
            }

            @Override // l04.b0
            public boolean hasCcEnableArenas() {
                return ((a0) this.b).hasCcEnableArenas();
            }

            @Override // l04.b0
            public boolean hasCcGenericServices() {
                return ((a0) this.b).hasCcGenericServices();
            }

            @Override // l04.b0
            public boolean hasCsharpNamespace() {
                return ((a0) this.b).hasCsharpNamespace();
            }

            @Override // l04.b0
            public boolean hasDeprecated() {
                return ((a0) this.b).hasDeprecated();
            }

            @Override // l04.b0
            public boolean hasFeatures() {
                return ((a0) this.b).hasFeatures();
            }

            @Override // l04.b0
            public boolean hasGoPackage() {
                return ((a0) this.b).hasGoPackage();
            }

            @Override // l04.b0
            @Deprecated
            public boolean hasJavaGenerateEqualsAndHash() {
                return ((a0) this.b).hasJavaGenerateEqualsAndHash();
            }

            @Override // l04.b0
            public boolean hasJavaGenericServices() {
                return ((a0) this.b).hasJavaGenericServices();
            }

            @Override // l04.b0
            public boolean hasJavaMultipleFiles() {
                return ((a0) this.b).hasJavaMultipleFiles();
            }

            @Override // l04.b0
            public boolean hasJavaOuterClassname() {
                return ((a0) this.b).hasJavaOuterClassname();
            }

            @Override // l04.b0
            public boolean hasJavaPackage() {
                return ((a0) this.b).hasJavaPackage();
            }

            @Override // l04.b0
            public boolean hasJavaStringCheckUtf8() {
                return ((a0) this.b).hasJavaStringCheckUtf8();
            }

            @Override // l04.b0
            public boolean hasObjcClassPrefix() {
                return ((a0) this.b).hasObjcClassPrefix();
            }

            @Override // l04.b0
            public boolean hasOptimizeFor() {
                return ((a0) this.b).hasOptimizeFor();
            }

            @Override // l04.b0
            public boolean hasPhpClassPrefix() {
                return ((a0) this.b).hasPhpClassPrefix();
            }

            @Override // l04.b0
            public boolean hasPhpMetadataNamespace() {
                return ((a0) this.b).hasPhpMetadataNamespace();
            }

            @Override // l04.b0
            public boolean hasPhpNamespace() {
                return ((a0) this.b).hasPhpNamespace();
            }

            @Override // l04.b0
            public boolean hasPyGenericServices() {
                return ((a0) this.b).hasPyGenericServices();
            }

            @Override // l04.b0
            public boolean hasRubyPackage() {
                return ((a0) this.b).hasRubyPackage();
            }

            @Override // l04.b0
            public boolean hasSwiftPrefix() {
                return ((a0) this.b).hasSwiftPrefix();
            }

            public a mergeFeatures(o value) {
                e();
                ((a0) this.b).mergeFeatures(value);
                return this;
            }

            public a removeUninterpretedOption(int index) {
                e();
                ((a0) this.b).removeUninterpretedOption(index);
                return this;
            }

            public a setCcEnableArenas(boolean value) {
                e();
                ((a0) this.b).setCcEnableArenas(value);
                return this;
            }

            public a setCcGenericServices(boolean value) {
                e();
                ((a0) this.b).setCcGenericServices(value);
                return this;
            }

            public a setCsharpNamespace(String value) {
                e();
                ((a0) this.b).setCsharpNamespace(value);
                return this;
            }

            public a setCsharpNamespaceBytes(vi1 value) {
                e();
                ((a0) this.b).setCsharpNamespaceBytes(value);
                return this;
            }

            public a setDeprecated(boolean value) {
                e();
                ((a0) this.b).setDeprecated(value);
                return this;
            }

            public a setFeatures(o value) {
                e();
                ((a0) this.b).setFeatures(value);
                return this;
            }

            public a setGoPackage(String value) {
                e();
                ((a0) this.b).setGoPackage(value);
                return this;
            }

            public a setGoPackageBytes(vi1 value) {
                e();
                ((a0) this.b).setGoPackageBytes(value);
                return this;
            }

            @Deprecated
            public a setJavaGenerateEqualsAndHash(boolean value) {
                e();
                ((a0) this.b).setJavaGenerateEqualsAndHash(value);
                return this;
            }

            public a setJavaGenericServices(boolean value) {
                e();
                ((a0) this.b).setJavaGenericServices(value);
                return this;
            }

            public a setJavaMultipleFiles(boolean value) {
                e();
                ((a0) this.b).setJavaMultipleFiles(value);
                return this;
            }

            public a setJavaOuterClassname(String value) {
                e();
                ((a0) this.b).setJavaOuterClassname(value);
                return this;
            }

            public a setJavaOuterClassnameBytes(vi1 value) {
                e();
                ((a0) this.b).setJavaOuterClassnameBytes(value);
                return this;
            }

            public a setJavaPackage(String value) {
                e();
                ((a0) this.b).setJavaPackage(value);
                return this;
            }

            public a setJavaPackageBytes(vi1 value) {
                e();
                ((a0) this.b).setJavaPackageBytes(value);
                return this;
            }

            public a setJavaStringCheckUtf8(boolean value) {
                e();
                ((a0) this.b).setJavaStringCheckUtf8(value);
                return this;
            }

            public a setObjcClassPrefix(String value) {
                e();
                ((a0) this.b).setObjcClassPrefix(value);
                return this;
            }

            public a setObjcClassPrefixBytes(vi1 value) {
                e();
                ((a0) this.b).setObjcClassPrefixBytes(value);
                return this;
            }

            public a setOptimizeFor(b value) {
                e();
                ((a0) this.b).setOptimizeFor(value);
                return this;
            }

            public a setPhpClassPrefix(String value) {
                e();
                ((a0) this.b).setPhpClassPrefix(value);
                return this;
            }

            public a setPhpClassPrefixBytes(vi1 value) {
                e();
                ((a0) this.b).setPhpClassPrefixBytes(value);
                return this;
            }

            public a setPhpMetadataNamespace(String value) {
                e();
                ((a0) this.b).setPhpMetadataNamespace(value);
                return this;
            }

            public a setPhpMetadataNamespaceBytes(vi1 value) {
                e();
                ((a0) this.b).setPhpMetadataNamespaceBytes(value);
                return this;
            }

            public a setPhpNamespace(String value) {
                e();
                ((a0) this.b).setPhpNamespace(value);
                return this;
            }

            public a setPhpNamespaceBytes(vi1 value) {
                e();
                ((a0) this.b).setPhpNamespaceBytes(value);
                return this;
            }

            public a setPyGenericServices(boolean value) {
                e();
                ((a0) this.b).setPyGenericServices(value);
                return this;
            }

            public a setRubyPackage(String value) {
                e();
                ((a0) this.b).setRubyPackage(value);
                return this;
            }

            public a setRubyPackageBytes(vi1 value) {
                e();
                ((a0) this.b).setRubyPackageBytes(value);
                return this;
            }

            public a setSwiftPrefix(String value) {
                e();
                ((a0) this.b).setSwiftPrefix(value);
                return this;
            }

            public a setSwiftPrefixBytes(vi1 value) {
                e();
                ((a0) this.b).setSwiftPrefixBytes(value);
                return this;
            }

            public a setUninterpretedOption(int index, u0 value) {
                e();
                ((a0) this.b).setUninterpretedOption(index, value);
                return this;
            }

            private a() {
                super(a0.DEFAULT_INSTANCE);
            }

            public a addUninterpretedOption(int index, u0 value) {
                e();
                ((a0) this.b).addUninterpretedOption(index, value);
                return this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a setFeatures(o.a builderForValue) {
                e();
                ((a0) this.b).setFeatures((o) builderForValue.build());
                return this;
            }

            public a setUninterpretedOption(int index, u0.a builderForValue) {
                e();
                ((a0) this.b).setUninterpretedOption(index, builderForValue.build());
                return this;
            }

            public a addUninterpretedOption(u0.a builderForValue) {
                e();
                ((a0) this.b).addUninterpretedOption(builderForValue.build());
                return this;
            }

            public a addUninterpretedOption(int index, u0.a builderForValue) {
                e();
                ((a0) this.b).addUninterpretedOption(index, builderForValue.build());
                return this;
            }
        }

        public enum b implements bx7.c {
            SPEED(1),
            CODE_SIZE(2),
            LITE_RUNTIME(3);

            public static final bx7.d<b> C = new a();
            public static final int e = 1;
            public static final int f = 2;
            public static final int m = 3;
            public final int a;

            public class a implements bx7.d<b> {
                @Override // bx7.d
                public b findValueByNumber(int number) {
                    return b.forNumber(number);
                }
            }

            /* JADX INFO: renamed from: l04$a0$b$b, reason: collision with other inner class name */
            public static final class C0488b implements bx7.e {
                public static final bx7.e a = new C0488b();

                private C0488b() {
                }

                @Override // bx7.e
                public boolean isInRange(int number) {
                    return b.forNumber(number) != null;
                }
            }

            b(int value) {
                this.a = value;
            }

            public static b forNumber(int value) {
                if (value == 1) {
                    return SPEED;
                }
                if (value == 2) {
                    return CODE_SIZE;
                }
                if (value != 3) {
                    return null;
                }
                return LITE_RUNTIME;
            }

            public static bx7.d<b> internalGetValueMap() {
                return C;
            }

            public static bx7.e internalGetVerifier() {
                return C0488b.a;
            }

            @Override // bx7.c
            public final int getNumber() {
                return this.a;
            }

            @Deprecated
            public static b valueOf(int value) {
                return forNumber(value);
            }
        }

        static {
            a0 a0Var = new a0();
            DEFAULT_INSTANCE = a0Var;
            mq6.g0(a0.class, a0Var);
        }

        private a0() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllUninterpretedOption(Iterable<? extends u0> values) {
            ensureUninterpretedOptionIsMutable();
            d3.a(values, this.uninterpretedOption_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addUninterpretedOption(u0 value) {
            value.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCcEnableArenas() {
            this.bitField0_ &= -2049;
            this.ccEnableArenas_ = true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCcGenericServices() {
            this.bitField0_ &= -129;
            this.ccGenericServices_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCsharpNamespace() {
            this.bitField0_ &= -8193;
            this.csharpNamespace_ = getDefaultInstance().getCsharpNamespace();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDeprecated() {
            this.bitField0_ &= -1025;
            this.deprecated_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFeatures() {
            this.features_ = null;
            this.bitField0_ &= -524289;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearGoPackage() {
            this.bitField0_ &= -65;
            this.goPackage_ = getDefaultInstance().getGoPackage();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearJavaGenerateEqualsAndHash() {
            this.bitField0_ &= -9;
            this.javaGenerateEqualsAndHash_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearJavaGenericServices() {
            this.bitField0_ &= -257;
            this.javaGenericServices_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearJavaMultipleFiles() {
            this.bitField0_ &= -5;
            this.javaMultipleFiles_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearJavaOuterClassname() {
            this.bitField0_ &= -3;
            this.javaOuterClassname_ = getDefaultInstance().getJavaOuterClassname();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearJavaPackage() {
            this.bitField0_ &= -2;
            this.javaPackage_ = getDefaultInstance().getJavaPackage();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearJavaStringCheckUtf8() {
            this.bitField0_ &= -17;
            this.javaStringCheckUtf8_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearObjcClassPrefix() {
            this.bitField0_ &= -4097;
            this.objcClassPrefix_ = getDefaultInstance().getObjcClassPrefix();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOptimizeFor() {
            this.bitField0_ &= -33;
            this.optimizeFor_ = 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPhpClassPrefix() {
            this.bitField0_ &= -32769;
            this.phpClassPrefix_ = getDefaultInstance().getPhpClassPrefix();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPhpMetadataNamespace() {
            this.bitField0_ &= -131073;
            this.phpMetadataNamespace_ = getDefaultInstance().getPhpMetadataNamespace();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPhpNamespace() {
            this.bitField0_ &= -65537;
            this.phpNamespace_ = getDefaultInstance().getPhpNamespace();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPyGenericServices() {
            this.bitField0_ &= -513;
            this.pyGenericServices_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRubyPackage() {
            this.bitField0_ &= -262145;
            this.rubyPackage_ = getDefaultInstance().getRubyPackage();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSwiftPrefix() {
            this.bitField0_ &= -16385;
            this.swiftPrefix_ = getDefaultInstance().getSwiftPrefix();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUninterpretedOption() {
            this.uninterpretedOption_ = mq6.w();
        }

        private void ensureUninterpretedOptionIsMutable() {
            bx7.l<u0> lVar = this.uninterpretedOption_;
            if (lVar.isModifiable()) {
                return;
            }
            this.uninterpretedOption_ = mq6.O(lVar);
        }

        public static a0 getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public void mergeFeatures(o value) {
            value.getClass();
            o oVar = this.features_;
            if (oVar == null || oVar == o.getDefaultInstance()) {
                this.features_ = value;
            } else {
                this.features_ = ((o.a) o.newBuilder(this.features_).mergeFrom(value)).buildPartial();
            }
            this.bitField0_ |= 524288;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.m();
        }

        public static a0 parseDelimitedFrom(InputStream input) throws IOException {
            return (a0) mq6.R(DEFAULT_INSTANCE, input);
        }

        public static a0 parseFrom(ByteBuffer data) throws i18 {
            return (a0) mq6.Z(DEFAULT_INSTANCE, data);
        }

        public static z0c<a0> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeUninterpretedOption(int index) {
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCcEnableArenas(boolean value) {
            this.bitField0_ |= 2048;
            this.ccEnableArenas_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCcGenericServices(boolean value) {
            this.bitField0_ |= 128;
            this.ccGenericServices_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCsharpNamespace(String value) {
            value.getClass();
            this.bitField0_ |= 8192;
            this.csharpNamespace_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCsharpNamespaceBytes(vi1 value) {
            this.csharpNamespace_ = value.toStringUtf8();
            this.bitField0_ |= 8192;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeprecated(boolean value) {
            this.bitField0_ |= 1024;
            this.deprecated_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFeatures(o value) {
            value.getClass();
            this.features_ = value;
            this.bitField0_ |= 524288;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setGoPackage(String value) {
            value.getClass();
            this.bitField0_ |= 64;
            this.goPackage_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setGoPackageBytes(vi1 value) {
            this.goPackage_ = value.toStringUtf8();
            this.bitField0_ |= 64;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setJavaGenerateEqualsAndHash(boolean value) {
            this.bitField0_ |= 8;
            this.javaGenerateEqualsAndHash_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setJavaGenericServices(boolean value) {
            this.bitField0_ |= 256;
            this.javaGenericServices_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setJavaMultipleFiles(boolean value) {
            this.bitField0_ |= 4;
            this.javaMultipleFiles_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setJavaOuterClassname(String value) {
            value.getClass();
            this.bitField0_ |= 2;
            this.javaOuterClassname_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setJavaOuterClassnameBytes(vi1 value) {
            this.javaOuterClassname_ = value.toStringUtf8();
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setJavaPackage(String value) {
            value.getClass();
            this.bitField0_ |= 1;
            this.javaPackage_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setJavaPackageBytes(vi1 value) {
            this.javaPackage_ = value.toStringUtf8();
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setJavaStringCheckUtf8(boolean value) {
            this.bitField0_ |= 16;
            this.javaStringCheckUtf8_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setObjcClassPrefix(String value) {
            value.getClass();
            this.bitField0_ |= 4096;
            this.objcClassPrefix_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setObjcClassPrefixBytes(vi1 value) {
            this.objcClassPrefix_ = value.toStringUtf8();
            this.bitField0_ |= 4096;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOptimizeFor(b value) {
            this.optimizeFor_ = value.getNumber();
            this.bitField0_ |= 32;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPhpClassPrefix(String value) {
            value.getClass();
            this.bitField0_ |= 32768;
            this.phpClassPrefix_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPhpClassPrefixBytes(vi1 value) {
            this.phpClassPrefix_ = value.toStringUtf8();
            this.bitField0_ |= 32768;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPhpMetadataNamespace(String value) {
            value.getClass();
            this.bitField0_ |= 131072;
            this.phpMetadataNamespace_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPhpMetadataNamespaceBytes(vi1 value) {
            this.phpMetadataNamespace_ = value.toStringUtf8();
            this.bitField0_ |= 131072;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPhpNamespace(String value) {
            value.getClass();
            this.bitField0_ |= 65536;
            this.phpNamespace_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPhpNamespaceBytes(vi1 value) {
            this.phpNamespace_ = value.toStringUtf8();
            this.bitField0_ |= 65536;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPyGenericServices(boolean value) {
            this.bitField0_ |= 512;
            this.pyGenericServices_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRubyPackage(String value) {
            value.getClass();
            this.bitField0_ |= 262144;
            this.rubyPackage_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRubyPackageBytes(vi1 value) {
            this.rubyPackage_ = value.toStringUtf8();
            this.bitField0_ |= 262144;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSwiftPrefix(String value) {
            value.getClass();
            this.bitField0_ |= 16384;
            this.swiftPrefix_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSwiftPrefixBytes(vi1 value) {
            this.swiftPrefix_ = value.toStringUtf8();
            this.bitField0_ |= 16384;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUninterpretedOption(int index, u0 value) {
            value.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.set(index, value);
        }

        @Override // l04.b0
        public boolean getCcEnableArenas() {
            return this.ccEnableArenas_;
        }

        @Override // l04.b0
        public boolean getCcGenericServices() {
            return this.ccGenericServices_;
        }

        @Override // l04.b0
        public String getCsharpNamespace() {
            return this.csharpNamespace_;
        }

        @Override // l04.b0
        public vi1 getCsharpNamespaceBytes() {
            return vi1.copyFromUtf8(this.csharpNamespace_);
        }

        @Override // l04.b0
        public boolean getDeprecated() {
            return this.deprecated_;
        }

        @Override // l04.b0
        public o getFeatures() {
            o oVar = this.features_;
            return oVar == null ? o.getDefaultInstance() : oVar;
        }

        @Override // l04.b0
        public String getGoPackage() {
            return this.goPackage_;
        }

        @Override // l04.b0
        public vi1 getGoPackageBytes() {
            return vi1.copyFromUtf8(this.goPackage_);
        }

        @Override // l04.b0
        @Deprecated
        public boolean getJavaGenerateEqualsAndHash() {
            return this.javaGenerateEqualsAndHash_;
        }

        @Override // l04.b0
        public boolean getJavaGenericServices() {
            return this.javaGenericServices_;
        }

        @Override // l04.b0
        public boolean getJavaMultipleFiles() {
            return this.javaMultipleFiles_;
        }

        @Override // l04.b0
        public String getJavaOuterClassname() {
            return this.javaOuterClassname_;
        }

        @Override // l04.b0
        public vi1 getJavaOuterClassnameBytes() {
            return vi1.copyFromUtf8(this.javaOuterClassname_);
        }

        @Override // l04.b0
        public String getJavaPackage() {
            return this.javaPackage_;
        }

        @Override // l04.b0
        public vi1 getJavaPackageBytes() {
            return vi1.copyFromUtf8(this.javaPackage_);
        }

        @Override // l04.b0
        public boolean getJavaStringCheckUtf8() {
            return this.javaStringCheckUtf8_;
        }

        @Override // l04.b0
        public String getObjcClassPrefix() {
            return this.objcClassPrefix_;
        }

        @Override // l04.b0
        public vi1 getObjcClassPrefixBytes() {
            return vi1.copyFromUtf8(this.objcClassPrefix_);
        }

        @Override // l04.b0
        public b getOptimizeFor() {
            b bVarForNumber = b.forNumber(this.optimizeFor_);
            return bVarForNumber == null ? b.SPEED : bVarForNumber;
        }

        @Override // l04.b0
        public String getPhpClassPrefix() {
            return this.phpClassPrefix_;
        }

        @Override // l04.b0
        public vi1 getPhpClassPrefixBytes() {
            return vi1.copyFromUtf8(this.phpClassPrefix_);
        }

        @Override // l04.b0
        public String getPhpMetadataNamespace() {
            return this.phpMetadataNamespace_;
        }

        @Override // l04.b0
        public vi1 getPhpMetadataNamespaceBytes() {
            return vi1.copyFromUtf8(this.phpMetadataNamespace_);
        }

        @Override // l04.b0
        public String getPhpNamespace() {
            return this.phpNamespace_;
        }

        @Override // l04.b0
        public vi1 getPhpNamespaceBytes() {
            return vi1.copyFromUtf8(this.phpNamespace_);
        }

        @Override // l04.b0
        public boolean getPyGenericServices() {
            return this.pyGenericServices_;
        }

        @Override // l04.b0
        public String getRubyPackage() {
            return this.rubyPackage_;
        }

        @Override // l04.b0
        public vi1 getRubyPackageBytes() {
            return vi1.copyFromUtf8(this.rubyPackage_);
        }

        @Override // l04.b0
        public String getSwiftPrefix() {
            return this.swiftPrefix_;
        }

        @Override // l04.b0
        public vi1 getSwiftPrefixBytes() {
            return vi1.copyFromUtf8(this.swiftPrefix_);
        }

        @Override // l04.b0
        public u0 getUninterpretedOption(int index) {
            return this.uninterpretedOption_.get(index);
        }

        @Override // l04.b0
        public int getUninterpretedOptionCount() {
            return this.uninterpretedOption_.size();
        }

        @Override // l04.b0
        public List<u0> getUninterpretedOptionList() {
            return this.uninterpretedOption_;
        }

        public v0 getUninterpretedOptionOrBuilder(int index) {
            return this.uninterpretedOption_.get(index);
        }

        public List<? extends v0> getUninterpretedOptionOrBuilderList() {
            return this.uninterpretedOption_;
        }

        @Override // l04.b0
        public boolean hasCcEnableArenas() {
            return (this.bitField0_ & 2048) != 0;
        }

        @Override // l04.b0
        public boolean hasCcGenericServices() {
            return (this.bitField0_ & 128) != 0;
        }

        @Override // l04.b0
        public boolean hasCsharpNamespace() {
            return (this.bitField0_ & 8192) != 0;
        }

        @Override // l04.b0
        public boolean hasDeprecated() {
            return (this.bitField0_ & 1024) != 0;
        }

        @Override // l04.b0
        public boolean hasFeatures() {
            return (this.bitField0_ & 524288) != 0;
        }

        @Override // l04.b0
        public boolean hasGoPackage() {
            return (this.bitField0_ & 64) != 0;
        }

        @Override // l04.b0
        @Deprecated
        public boolean hasJavaGenerateEqualsAndHash() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // l04.b0
        public boolean hasJavaGenericServices() {
            return (this.bitField0_ & 256) != 0;
        }

        @Override // l04.b0
        public boolean hasJavaMultipleFiles() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // l04.b0
        public boolean hasJavaOuterClassname() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // l04.b0
        public boolean hasJavaPackage() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // l04.b0
        public boolean hasJavaStringCheckUtf8() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // l04.b0
        public boolean hasObjcClassPrefix() {
            return (this.bitField0_ & 4096) != 0;
        }

        @Override // l04.b0
        public boolean hasOptimizeFor() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // l04.b0
        public boolean hasPhpClassPrefix() {
            return (this.bitField0_ & 32768) != 0;
        }

        @Override // l04.b0
        public boolean hasPhpMetadataNamespace() {
            return (this.bitField0_ & 131072) != 0;
        }

        @Override // l04.b0
        public boolean hasPhpNamespace() {
            return (this.bitField0_ & 65536) != 0;
        }

        @Override // l04.b0
        public boolean hasPyGenericServices() {
            return (this.bitField0_ & 512) != 0;
        }

        @Override // l04.b0
        public boolean hasRubyPackage() {
            return (this.bitField0_ & 262144) != 0;
        }

        @Override // l04.b0
        public boolean hasSwiftPrefix() {
            return (this.bitField0_ & 16384) != 0;
        }

        @Override // defpackage.mq6
        public final Object q(mq6.i method, Object arg0, Object arg1) {
            a aVar = null;
            switch (a.a[method.ordinal()]) {
                case 1:
                    return new a0();
                case 2:
                    return new a(aVar);
                case 3:
                    return mq6.P(DEFAULT_INSTANCE, "\u0001\u0015\u0000\u0001\u0001ϧ\u0015\u0000\u0001\u0002\u0001ဈ\u0000\bဈ\u0001\t᠌\u0005\nဇ\u0002\u000bဈ\u0006\u0010ဇ\u0007\u0011ဇ\b\u0012ဇ\t\u0014ဇ\u0003\u0017ဇ\n\u001bဇ\u0004\u001fဇ\u000b$ဈ\f%ဈ\r'ဈ\u000e(ဈ\u000f)ဈ\u0010,ဈ\u0011-ဈ\u00122ᐉ\u0013ϧЛ", new Object[]{"bitField0_", "javaPackage_", "javaOuterClassname_", "optimizeFor_", b.internalGetVerifier(), "javaMultipleFiles_", "goPackage_", "ccGenericServices_", "javaGenericServices_", "pyGenericServices_", "javaGenerateEqualsAndHash_", "deprecated_", "javaStringCheckUtf8_", "ccEnableArenas_", "objcClassPrefix_", "csharpNamespace_", "swiftPrefix_", "phpClassPrefix_", "phpNamespace_", "phpMetadataNamespace_", "rubyPackage_", "features_", "uninterpretedOption_", u0.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    z0c<a0> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (a0.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a newBuilder(a0 prototype) {
            return (a) DEFAULT_INSTANCE.n(prototype);
        }

        public static a0 parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (a0) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static a0 parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
            return (a0) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static a0 parseFrom(vi1 data) throws i18 {
            return (a0) mq6.T(DEFAULT_INSTANCE, data);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addUninterpretedOption(int index, u0 value) {
            value.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.add(index, value);
        }

        public static a0 parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
            return (a0) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static a0 parseFrom(byte[] data) throws i18 {
            return (a0) mq6.b0(DEFAULT_INSTANCE, data);
        }

        public static a0 parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
            return (a0) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static a0 parseFrom(InputStream input) throws IOException {
            return (a0) mq6.X(DEFAULT_INSTANCE, input);
        }

        public static a0 parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (a0) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static a0 parseFrom(n42 input) throws IOException {
            return (a0) mq6.V(DEFAULT_INSTANCE, input);
        }

        public static a0 parseFrom(n42 input, q75 extensionRegistry) throws IOException {
            return (a0) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
        }
    }

    public static final class b extends mq6<b, a> implements c {
        private static final b DEFAULT_INSTANCE;
        public static final int ENUM_TYPE_FIELD_NUMBER = 4;
        public static final int EXTENSION_FIELD_NUMBER = 6;
        public static final int EXTENSION_RANGE_FIELD_NUMBER = 5;
        public static final int FIELD_FIELD_NUMBER = 2;
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int NESTED_TYPE_FIELD_NUMBER = 3;
        public static final int ONEOF_DECL_FIELD_NUMBER = 8;
        public static final int OPTIONS_FIELD_NUMBER = 7;
        private static volatile z0c<b> PARSER = null;
        public static final int RESERVED_NAME_FIELD_NUMBER = 10;
        public static final int RESERVED_RANGE_FIELD_NUMBER = 9;
        private int bitField0_;
        private e0 options_;
        private byte memoizedIsInitialized = 2;
        private String name_ = "";
        private bx7.l<s> field_ = mq6.w();
        private bx7.l<s> extension_ = mq6.w();
        private bx7.l<b> nestedType_ = mq6.w();
        private bx7.l<e> enumType_ = mq6.w();
        private bx7.l<C0489b> extensionRange_ = mq6.w();
        private bx7.l<k0> oneofDecl_ = mq6.w();
        private bx7.l<d> reservedRange_ = mq6.w();
        private bx7.l<String> reservedName_ = mq6.w();

        public static final class a extends mq6.b<b, a> implements c {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllEnumType(Iterable<? extends e> values) {
                e();
                ((b) this.b).addAllEnumType(values);
                return this;
            }

            public a addAllExtension(Iterable<? extends s> values) {
                e();
                ((b) this.b).addAllExtension(values);
                return this;
            }

            public a addAllExtensionRange(Iterable<? extends C0489b> values) {
                e();
                ((b) this.b).addAllExtensionRange(values);
                return this;
            }

            public a addAllField(Iterable<? extends s> values) {
                e();
                ((b) this.b).addAllField(values);
                return this;
            }

            public a addAllNestedType(Iterable<? extends b> values) {
                e();
                ((b) this.b).addAllNestedType(values);
                return this;
            }

            public a addAllOneofDecl(Iterable<? extends k0> values) {
                e();
                ((b) this.b).addAllOneofDecl(values);
                return this;
            }

            public a addAllReservedName(Iterable<String> values) {
                e();
                ((b) this.b).addAllReservedName(values);
                return this;
            }

            public a addAllReservedRange(Iterable<? extends d> values) {
                e();
                ((b) this.b).addAllReservedRange(values);
                return this;
            }

            public a addEnumType(e value) {
                e();
                ((b) this.b).addEnumType(value);
                return this;
            }

            public a addExtension(s value) {
                e();
                ((b) this.b).addExtension(value);
                return this;
            }

            public a addExtensionRange(C0489b value) {
                e();
                ((b) this.b).addExtensionRange(value);
                return this;
            }

            public a addField(s value) {
                e();
                ((b) this.b).addField(value);
                return this;
            }

            public a addNestedType(b value) {
                e();
                ((b) this.b).addNestedType(value);
                return this;
            }

            public a addOneofDecl(k0 value) {
                e();
                ((b) this.b).addOneofDecl(value);
                return this;
            }

            public a addReservedName(String value) {
                e();
                ((b) this.b).addReservedName(value);
                return this;
            }

            public a addReservedNameBytes(vi1 value) {
                e();
                ((b) this.b).addReservedNameBytes(value);
                return this;
            }

            public a addReservedRange(d value) {
                e();
                ((b) this.b).addReservedRange(value);
                return this;
            }

            public a clearEnumType() {
                e();
                ((b) this.b).clearEnumType();
                return this;
            }

            public a clearExtension() {
                e();
                ((b) this.b).clearExtension();
                return this;
            }

            public a clearExtensionRange() {
                e();
                ((b) this.b).clearExtensionRange();
                return this;
            }

            public a clearField() {
                e();
                ((b) this.b).clearField();
                return this;
            }

            public a clearName() {
                e();
                ((b) this.b).clearName();
                return this;
            }

            public a clearNestedType() {
                e();
                ((b) this.b).clearNestedType();
                return this;
            }

            public a clearOneofDecl() {
                e();
                ((b) this.b).clearOneofDecl();
                return this;
            }

            public a clearOptions() {
                e();
                ((b) this.b).clearOptions();
                return this;
            }

            public a clearReservedName() {
                e();
                ((b) this.b).clearReservedName();
                return this;
            }

            public a clearReservedRange() {
                e();
                ((b) this.b).clearReservedRange();
                return this;
            }

            @Override // l04.c
            public e getEnumType(int index) {
                return ((b) this.b).getEnumType(index);
            }

            @Override // l04.c
            public int getEnumTypeCount() {
                return ((b) this.b).getEnumTypeCount();
            }

            @Override // l04.c
            public List<e> getEnumTypeList() {
                return Collections.unmodifiableList(((b) this.b).getEnumTypeList());
            }

            @Override // l04.c
            public s getExtension(int index) {
                return ((b) this.b).getExtension(index);
            }

            @Override // l04.c
            public int getExtensionCount() {
                return ((b) this.b).getExtensionCount();
            }

            @Override // l04.c
            public List<s> getExtensionList() {
                return Collections.unmodifiableList(((b) this.b).getExtensionList());
            }

            @Override // l04.c
            public C0489b getExtensionRange(int index) {
                return ((b) this.b).getExtensionRange(index);
            }

            @Override // l04.c
            public int getExtensionRangeCount() {
                return ((b) this.b).getExtensionRangeCount();
            }

            @Override // l04.c
            public List<C0489b> getExtensionRangeList() {
                return Collections.unmodifiableList(((b) this.b).getExtensionRangeList());
            }

            @Override // l04.c
            public s getField(int index) {
                return ((b) this.b).getField(index);
            }

            @Override // l04.c
            public int getFieldCount() {
                return ((b) this.b).getFieldCount();
            }

            @Override // l04.c
            public List<s> getFieldList() {
                return Collections.unmodifiableList(((b) this.b).getFieldList());
            }

            @Override // l04.c
            public String getName() {
                return ((b) this.b).getName();
            }

            @Override // l04.c
            public vi1 getNameBytes() {
                return ((b) this.b).getNameBytes();
            }

            @Override // l04.c
            public b getNestedType(int index) {
                return ((b) this.b).getNestedType(index);
            }

            @Override // l04.c
            public int getNestedTypeCount() {
                return ((b) this.b).getNestedTypeCount();
            }

            @Override // l04.c
            public List<b> getNestedTypeList() {
                return Collections.unmodifiableList(((b) this.b).getNestedTypeList());
            }

            @Override // l04.c
            public k0 getOneofDecl(int index) {
                return ((b) this.b).getOneofDecl(index);
            }

            @Override // l04.c
            public int getOneofDeclCount() {
                return ((b) this.b).getOneofDeclCount();
            }

            @Override // l04.c
            public List<k0> getOneofDeclList() {
                return Collections.unmodifiableList(((b) this.b).getOneofDeclList());
            }

            @Override // l04.c
            public e0 getOptions() {
                return ((b) this.b).getOptions();
            }

            @Override // l04.c
            public String getReservedName(int index) {
                return ((b) this.b).getReservedName(index);
            }

            @Override // l04.c
            public vi1 getReservedNameBytes(int index) {
                return ((b) this.b).getReservedNameBytes(index);
            }

            @Override // l04.c
            public int getReservedNameCount() {
                return ((b) this.b).getReservedNameCount();
            }

            @Override // l04.c
            public List<String> getReservedNameList() {
                return Collections.unmodifiableList(((b) this.b).getReservedNameList());
            }

            @Override // l04.c
            public d getReservedRange(int index) {
                return ((b) this.b).getReservedRange(index);
            }

            @Override // l04.c
            public int getReservedRangeCount() {
                return ((b) this.b).getReservedRangeCount();
            }

            @Override // l04.c
            public List<d> getReservedRangeList() {
                return Collections.unmodifiableList(((b) this.b).getReservedRangeList());
            }

            @Override // l04.c
            public boolean hasName() {
                return ((b) this.b).hasName();
            }

            @Override // l04.c
            public boolean hasOptions() {
                return ((b) this.b).hasOptions();
            }

            public a mergeOptions(e0 value) {
                e();
                ((b) this.b).mergeOptions(value);
                return this;
            }

            public a removeEnumType(int index) {
                e();
                ((b) this.b).removeEnumType(index);
                return this;
            }

            public a removeExtension(int index) {
                e();
                ((b) this.b).removeExtension(index);
                return this;
            }

            public a removeExtensionRange(int index) {
                e();
                ((b) this.b).removeExtensionRange(index);
                return this;
            }

            public a removeField(int index) {
                e();
                ((b) this.b).removeField(index);
                return this;
            }

            public a removeNestedType(int index) {
                e();
                ((b) this.b).removeNestedType(index);
                return this;
            }

            public a removeOneofDecl(int index) {
                e();
                ((b) this.b).removeOneofDecl(index);
                return this;
            }

            public a removeReservedRange(int index) {
                e();
                ((b) this.b).removeReservedRange(index);
                return this;
            }

            public a setEnumType(int index, e value) {
                e();
                ((b) this.b).setEnumType(index, value);
                return this;
            }

            public a setExtension(int index, s value) {
                e();
                ((b) this.b).setExtension(index, value);
                return this;
            }

            public a setExtensionRange(int index, C0489b value) {
                e();
                ((b) this.b).setExtensionRange(index, value);
                return this;
            }

            public a setField(int index, s value) {
                e();
                ((b) this.b).setField(index, value);
                return this;
            }

            public a setName(String value) {
                e();
                ((b) this.b).setName(value);
                return this;
            }

            public a setNameBytes(vi1 value) {
                e();
                ((b) this.b).setNameBytes(value);
                return this;
            }

            public a setNestedType(int index, b value) {
                e();
                ((b) this.b).setNestedType(index, value);
                return this;
            }

            public a setOneofDecl(int index, k0 value) {
                e();
                ((b) this.b).setOneofDecl(index, value);
                return this;
            }

            public a setOptions(e0 value) {
                e();
                ((b) this.b).setOptions(value);
                return this;
            }

            public a setReservedName(int index, String value) {
                e();
                ((b) this.b).setReservedName(index, value);
                return this;
            }

            public a setReservedRange(int index, d value) {
                e();
                ((b) this.b).setReservedRange(index, value);
                return this;
            }

            private a() {
                super(b.DEFAULT_INSTANCE);
            }

            public a addEnumType(int index, e value) {
                e();
                ((b) this.b).addEnumType(index, value);
                return this;
            }

            public a addExtension(int index, s value) {
                e();
                ((b) this.b).addExtension(index, value);
                return this;
            }

            public a addExtensionRange(int index, C0489b value) {
                e();
                ((b) this.b).addExtensionRange(index, value);
                return this;
            }

            public a addField(int index, s value) {
                e();
                ((b) this.b).addField(index, value);
                return this;
            }

            public a addNestedType(int index, b value) {
                e();
                ((b) this.b).addNestedType(index, value);
                return this;
            }

            public a addOneofDecl(int index, k0 value) {
                e();
                ((b) this.b).addOneofDecl(index, value);
                return this;
            }

            public a addReservedRange(int index, d value) {
                e();
                ((b) this.b).addReservedRange(index, value);
                return this;
            }

            public a setEnumType(int index, e.a builderForValue) {
                e();
                ((b) this.b).setEnumType(index, builderForValue.build());
                return this;
            }

            public a setExtension(int index, s.a builderForValue) {
                e();
                ((b) this.b).setExtension(index, builderForValue.build());
                return this;
            }

            public a setExtensionRange(int index, C0489b.a builderForValue) {
                e();
                ((b) this.b).setExtensionRange(index, builderForValue.build());
                return this;
            }

            public a setField(int index, s.a builderForValue) {
                e();
                ((b) this.b).setField(index, builderForValue.build());
                return this;
            }

            public a setNestedType(int index, a builderForValue) {
                e();
                ((b) this.b).setNestedType(index, builderForValue.build());
                return this;
            }

            public a setOneofDecl(int index, k0.a builderForValue) {
                e();
                ((b) this.b).setOneofDecl(index, builderForValue.build());
                return this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a setOptions(e0.a builderForValue) {
                e();
                ((b) this.b).setOptions((e0) builderForValue.build());
                return this;
            }

            public a setReservedRange(int index, d.a builderForValue) {
                e();
                ((b) this.b).setReservedRange(index, builderForValue.build());
                return this;
            }

            public a addEnumType(e.a builderForValue) {
                e();
                ((b) this.b).addEnumType(builderForValue.build());
                return this;
            }

            public a addExtension(s.a builderForValue) {
                e();
                ((b) this.b).addExtension(builderForValue.build());
                return this;
            }

            public a addExtensionRange(C0489b.a builderForValue) {
                e();
                ((b) this.b).addExtensionRange(builderForValue.build());
                return this;
            }

            public a addField(s.a builderForValue) {
                e();
                ((b) this.b).addField(builderForValue.build());
                return this;
            }

            public a addNestedType(a builderForValue) {
                e();
                ((b) this.b).addNestedType(builderForValue.build());
                return this;
            }

            public a addOneofDecl(k0.a builderForValue) {
                e();
                ((b) this.b).addOneofDecl(builderForValue.build());
                return this;
            }

            public a addReservedRange(d.a builderForValue) {
                e();
                ((b) this.b).addReservedRange(builderForValue.build());
                return this;
            }

            public a addEnumType(int index, e.a builderForValue) {
                e();
                ((b) this.b).addEnumType(index, builderForValue.build());
                return this;
            }

            public a addExtension(int index, s.a builderForValue) {
                e();
                ((b) this.b).addExtension(index, builderForValue.build());
                return this;
            }

            public a addExtensionRange(int index, C0489b.a builderForValue) {
                e();
                ((b) this.b).addExtensionRange(index, builderForValue.build());
                return this;
            }

            public a addField(int index, s.a builderForValue) {
                e();
                ((b) this.b).addField(index, builderForValue.build());
                return this;
            }

            public a addNestedType(int index, a builderForValue) {
                e();
                ((b) this.b).addNestedType(index, builderForValue.build());
                return this;
            }

            public a addOneofDecl(int index, k0.a builderForValue) {
                e();
                ((b) this.b).addOneofDecl(index, builderForValue.build());
                return this;
            }

            public a addReservedRange(int index, d.a builderForValue) {
                e();
                ((b) this.b).addReservedRange(index, builderForValue.build());
                return this;
            }
        }

        /* JADX INFO: renamed from: l04$b$b, reason: collision with other inner class name */
        public static final class C0489b extends mq6<C0489b, a> implements c {
            private static final C0489b DEFAULT_INSTANCE;
            public static final int END_FIELD_NUMBER = 2;
            public static final int OPTIONS_FIELD_NUMBER = 3;
            private static volatile z0c<C0489b> PARSER = null;
            public static final int START_FIELD_NUMBER = 1;
            private int bitField0_;
            private int end_;
            private byte memoizedIsInitialized = 2;
            private m options_;
            private int start_;

            /* JADX INFO: renamed from: l04$b$b$a */
            public static final class a extends mq6.b<C0489b, a> implements c {
                public /* synthetic */ a(a aVar) {
                    this();
                }

                public a clearEnd() {
                    e();
                    ((C0489b) this.b).clearEnd();
                    return this;
                }

                public a clearOptions() {
                    e();
                    ((C0489b) this.b).clearOptions();
                    return this;
                }

                public a clearStart() {
                    e();
                    ((C0489b) this.b).clearStart();
                    return this;
                }

                @Override // l04.b.c
                public int getEnd() {
                    return ((C0489b) this.b).getEnd();
                }

                @Override // l04.b.c
                public m getOptions() {
                    return ((C0489b) this.b).getOptions();
                }

                @Override // l04.b.c
                public int getStart() {
                    return ((C0489b) this.b).getStart();
                }

                @Override // l04.b.c
                public boolean hasEnd() {
                    return ((C0489b) this.b).hasEnd();
                }

                @Override // l04.b.c
                public boolean hasOptions() {
                    return ((C0489b) this.b).hasOptions();
                }

                @Override // l04.b.c
                public boolean hasStart() {
                    return ((C0489b) this.b).hasStart();
                }

                public a mergeOptions(m value) {
                    e();
                    ((C0489b) this.b).mergeOptions(value);
                    return this;
                }

                public a setEnd(int value) {
                    e();
                    ((C0489b) this.b).setEnd(value);
                    return this;
                }

                public a setOptions(m value) {
                    e();
                    ((C0489b) this.b).setOptions(value);
                    return this;
                }

                public a setStart(int value) {
                    e();
                    ((C0489b) this.b).setStart(value);
                    return this;
                }

                private a() {
                    super(C0489b.DEFAULT_INSTANCE);
                }

                /* JADX WARN: Multi-variable type inference failed */
                public a setOptions(m.a builderForValue) {
                    e();
                    ((C0489b) this.b).setOptions((m) builderForValue.build());
                    return this;
                }
            }

            static {
                C0489b c0489b = new C0489b();
                DEFAULT_INSTANCE = c0489b;
                mq6.g0(C0489b.class, c0489b);
            }

            private C0489b() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearEnd() {
                this.bitField0_ &= -3;
                this.end_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearOptions() {
                this.options_ = null;
                this.bitField0_ &= -5;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearStart() {
                this.bitField0_ &= -2;
                this.start_ = 0;
            }

            public static C0489b getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Multi-variable type inference failed */
            public void mergeOptions(m value) {
                value.getClass();
                m mVar = this.options_;
                if (mVar == null || mVar == m.getDefaultInstance()) {
                    this.options_ = value;
                } else {
                    this.options_ = ((m.a) m.newBuilder(this.options_).mergeFrom(value)).buildPartial();
                }
                this.bitField0_ |= 4;
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.m();
            }

            public static C0489b parseDelimitedFrom(InputStream input) throws IOException {
                return (C0489b) mq6.R(DEFAULT_INSTANCE, input);
            }

            public static C0489b parseFrom(ByteBuffer data) throws i18 {
                return (C0489b) mq6.Z(DEFAULT_INSTANCE, data);
            }

            public static z0c<C0489b> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setEnd(int value) {
                this.bitField0_ |= 2;
                this.end_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setOptions(m value) {
                value.getClass();
                this.options_ = value;
                this.bitField0_ |= 4;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setStart(int value) {
                this.bitField0_ |= 1;
                this.start_ = value;
            }

            @Override // l04.b.c
            public int getEnd() {
                return this.end_;
            }

            @Override // l04.b.c
            public m getOptions() {
                m mVar = this.options_;
                return mVar == null ? m.getDefaultInstance() : mVar;
            }

            @Override // l04.b.c
            public int getStart() {
                return this.start_;
            }

            @Override // l04.b.c
            public boolean hasEnd() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // l04.b.c
            public boolean hasOptions() {
                return (this.bitField0_ & 4) != 0;
            }

            @Override // l04.b.c
            public boolean hasStart() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // defpackage.mq6
            public final Object q(mq6.i method, Object arg0, Object arg1) {
                a aVar = null;
                switch (a.a[method.ordinal()]) {
                    case 1:
                        return new C0489b();
                    case 2:
                        return new a(aVar);
                    case 3:
                        return mq6.P(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001င\u0000\u0002င\u0001\u0003ᐉ\u0002", new Object[]{"bitField0_", "start_", "end_", "options_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        z0c<C0489b> cVar = PARSER;
                        if (cVar == null) {
                            synchronized (C0489b.class) {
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
                        return Byte.valueOf(this.memoizedIsInitialized);
                    case 7:
                        this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                        return null;
                    default:
                        throw new UnsupportedOperationException();
                }
            }

            public static a newBuilder(C0489b prototype) {
                return DEFAULT_INSTANCE.n(prototype);
            }

            public static C0489b parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
                return (C0489b) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static C0489b parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
                return (C0489b) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static C0489b parseFrom(vi1 data) throws i18 {
                return (C0489b) mq6.T(DEFAULT_INSTANCE, data);
            }

            public static C0489b parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
                return (C0489b) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static C0489b parseFrom(byte[] data) throws i18 {
                return (C0489b) mq6.b0(DEFAULT_INSTANCE, data);
            }

            public static C0489b parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
                return (C0489b) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static C0489b parseFrom(InputStream input) throws IOException {
                return (C0489b) mq6.X(DEFAULT_INSTANCE, input);
            }

            public static C0489b parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
                return (C0489b) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static C0489b parseFrom(n42 input) throws IOException {
                return (C0489b) mq6.V(DEFAULT_INSTANCE, input);
            }

            public static C0489b parseFrom(n42 input, q75 extensionRegistry) throws IOException {
                return (C0489b) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
            }
        }

        public interface c extends oca {
            int getEnd();

            m getOptions();

            int getStart();

            boolean hasEnd();

            boolean hasOptions();

            boolean hasStart();
        }

        public static final class d extends mq6<d, a> implements e {
            private static final d DEFAULT_INSTANCE;
            public static final int END_FIELD_NUMBER = 2;
            private static volatile z0c<d> PARSER = null;
            public static final int START_FIELD_NUMBER = 1;
            private int bitField0_;
            private int end_;
            private int start_;

            public static final class a extends mq6.b<d, a> implements e {
                public /* synthetic */ a(a aVar) {
                    this();
                }

                public a clearEnd() {
                    e();
                    ((d) this.b).clearEnd();
                    return this;
                }

                public a clearStart() {
                    e();
                    ((d) this.b).clearStart();
                    return this;
                }

                @Override // l04.b.e
                public int getEnd() {
                    return ((d) this.b).getEnd();
                }

                @Override // l04.b.e
                public int getStart() {
                    return ((d) this.b).getStart();
                }

                @Override // l04.b.e
                public boolean hasEnd() {
                    return ((d) this.b).hasEnd();
                }

                @Override // l04.b.e
                public boolean hasStart() {
                    return ((d) this.b).hasStart();
                }

                public a setEnd(int value) {
                    e();
                    ((d) this.b).setEnd(value);
                    return this;
                }

                public a setStart(int value) {
                    e();
                    ((d) this.b).setStart(value);
                    return this;
                }

                private a() {
                    super(d.DEFAULT_INSTANCE);
                }
            }

            static {
                d dVar = new d();
                DEFAULT_INSTANCE = dVar;
                mq6.g0(d.class, dVar);
            }

            private d() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearEnd() {
                this.bitField0_ &= -3;
                this.end_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearStart() {
                this.bitField0_ &= -2;
                this.start_ = 0;
            }

            public static d getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.m();
            }

            public static d parseDelimitedFrom(InputStream input) throws IOException {
                return (d) mq6.R(DEFAULT_INSTANCE, input);
            }

            public static d parseFrom(ByteBuffer data) throws i18 {
                return (d) mq6.Z(DEFAULT_INSTANCE, data);
            }

            public static z0c<d> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setEnd(int value) {
                this.bitField0_ |= 2;
                this.end_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setStart(int value) {
                this.bitField0_ |= 1;
                this.start_ = value;
            }

            @Override // l04.b.e
            public int getEnd() {
                return this.end_;
            }

            @Override // l04.b.e
            public int getStart() {
                return this.start_;
            }

            @Override // l04.b.e
            public boolean hasEnd() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // l04.b.e
            public boolean hasStart() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // defpackage.mq6
            public final Object q(mq6.i method, Object arg0, Object arg1) {
                a aVar = null;
                switch (a.a[method.ordinal()]) {
                    case 1:
                        return new d();
                    case 2:
                        return new a(aVar);
                    case 3:
                        return mq6.P(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"bitField0_", "start_", "end_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        z0c<d> cVar = PARSER;
                        if (cVar == null) {
                            synchronized (d.class) {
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

            public static a newBuilder(d prototype) {
                return DEFAULT_INSTANCE.n(prototype);
            }

            public static d parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
                return (d) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static d parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
                return (d) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static d parseFrom(vi1 data) throws i18 {
                return (d) mq6.T(DEFAULT_INSTANCE, data);
            }

            public static d parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
                return (d) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static d parseFrom(byte[] data) throws i18 {
                return (d) mq6.b0(DEFAULT_INSTANCE, data);
            }

            public static d parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
                return (d) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static d parseFrom(InputStream input) throws IOException {
                return (d) mq6.X(DEFAULT_INSTANCE, input);
            }

            public static d parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
                return (d) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static d parseFrom(n42 input) throws IOException {
                return (d) mq6.V(DEFAULT_INSTANCE, input);
            }

            public static d parseFrom(n42 input, q75 extensionRegistry) throws IOException {
                return (d) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
            }
        }

        public interface e extends oca {
            int getEnd();

            int getStart();

            boolean hasEnd();

            boolean hasStart();
        }

        static {
            b bVar = new b();
            DEFAULT_INSTANCE = bVar;
            mq6.g0(b.class, bVar);
        }

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllEnumType(Iterable<? extends e> values) {
            ensureEnumTypeIsMutable();
            d3.a(values, this.enumType_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllExtension(Iterable<? extends s> values) {
            ensureExtensionIsMutable();
            d3.a(values, this.extension_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllExtensionRange(Iterable<? extends C0489b> values) {
            ensureExtensionRangeIsMutable();
            d3.a(values, this.extensionRange_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllField(Iterable<? extends s> values) {
            ensureFieldIsMutable();
            d3.a(values, this.field_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllNestedType(Iterable<? extends b> values) {
            ensureNestedTypeIsMutable();
            d3.a(values, this.nestedType_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllOneofDecl(Iterable<? extends k0> values) {
            ensureOneofDeclIsMutable();
            d3.a(values, this.oneofDecl_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllReservedName(Iterable<String> values) {
            ensureReservedNameIsMutable();
            d3.a(values, this.reservedName_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllReservedRange(Iterable<? extends d> values) {
            ensureReservedRangeIsMutable();
            d3.a(values, this.reservedRange_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addEnumType(e value) {
            value.getClass();
            ensureEnumTypeIsMutable();
            this.enumType_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addExtension(s value) {
            value.getClass();
            ensureExtensionIsMutable();
            this.extension_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addExtensionRange(C0489b value) {
            value.getClass();
            ensureExtensionRangeIsMutable();
            this.extensionRange_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addField(s value) {
            value.getClass();
            ensureFieldIsMutable();
            this.field_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addNestedType(b value) {
            value.getClass();
            ensureNestedTypeIsMutable();
            this.nestedType_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addOneofDecl(k0 value) {
            value.getClass();
            ensureOneofDeclIsMutable();
            this.oneofDecl_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addReservedName(String value) {
            value.getClass();
            ensureReservedNameIsMutable();
            this.reservedName_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addReservedNameBytes(vi1 value) {
            ensureReservedNameIsMutable();
            this.reservedName_.add(value.toStringUtf8());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addReservedRange(d value) {
            value.getClass();
            ensureReservedRangeIsMutable();
            this.reservedRange_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEnumType() {
            this.enumType_ = mq6.w();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExtension() {
            this.extension_ = mq6.w();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExtensionRange() {
            this.extensionRange_ = mq6.w();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearField() {
            this.field_ = mq6.w();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearName() {
            this.bitField0_ &= -2;
            this.name_ = getDefaultInstance().getName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearNestedType() {
            this.nestedType_ = mq6.w();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOneofDecl() {
            this.oneofDecl_ = mq6.w();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOptions() {
            this.options_ = null;
            this.bitField0_ &= -3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearReservedName() {
            this.reservedName_ = mq6.w();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearReservedRange() {
            this.reservedRange_ = mq6.w();
        }

        private void ensureEnumTypeIsMutable() {
            bx7.l<e> lVar = this.enumType_;
            if (lVar.isModifiable()) {
                return;
            }
            this.enumType_ = mq6.O(lVar);
        }

        private void ensureExtensionIsMutable() {
            bx7.l<s> lVar = this.extension_;
            if (lVar.isModifiable()) {
                return;
            }
            this.extension_ = mq6.O(lVar);
        }

        private void ensureExtensionRangeIsMutable() {
            bx7.l<C0489b> lVar = this.extensionRange_;
            if (lVar.isModifiable()) {
                return;
            }
            this.extensionRange_ = mq6.O(lVar);
        }

        private void ensureFieldIsMutable() {
            bx7.l<s> lVar = this.field_;
            if (lVar.isModifiable()) {
                return;
            }
            this.field_ = mq6.O(lVar);
        }

        private void ensureNestedTypeIsMutable() {
            bx7.l<b> lVar = this.nestedType_;
            if (lVar.isModifiable()) {
                return;
            }
            this.nestedType_ = mq6.O(lVar);
        }

        private void ensureOneofDeclIsMutable() {
            bx7.l<k0> lVar = this.oneofDecl_;
            if (lVar.isModifiable()) {
                return;
            }
            this.oneofDecl_ = mq6.O(lVar);
        }

        private void ensureReservedNameIsMutable() {
            bx7.l<String> lVar = this.reservedName_;
            if (lVar.isModifiable()) {
                return;
            }
            this.reservedName_ = mq6.O(lVar);
        }

        private void ensureReservedRangeIsMutable() {
            bx7.l<d> lVar = this.reservedRange_;
            if (lVar.isModifiable()) {
                return;
            }
            this.reservedRange_ = mq6.O(lVar);
        }

        public static b getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public void mergeOptions(e0 value) {
            value.getClass();
            e0 e0Var = this.options_;
            if (e0Var == null || e0Var == e0.getDefaultInstance()) {
                this.options_ = value;
            } else {
                this.options_ = ((e0.a) e0.newBuilder(this.options_).mergeFrom(value)).buildPartial();
            }
            this.bitField0_ |= 2;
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
        public void removeEnumType(int index) {
            ensureEnumTypeIsMutable();
            this.enumType_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeExtension(int index) {
            ensureExtensionIsMutable();
            this.extension_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeExtensionRange(int index) {
            ensureExtensionRangeIsMutable();
            this.extensionRange_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeField(int index) {
            ensureFieldIsMutable();
            this.field_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeNestedType(int index) {
            ensureNestedTypeIsMutable();
            this.nestedType_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeOneofDecl(int index) {
            ensureOneofDeclIsMutable();
            this.oneofDecl_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeReservedRange(int index) {
            ensureReservedRangeIsMutable();
            this.reservedRange_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEnumType(int index, e value) {
            value.getClass();
            ensureEnumTypeIsMutable();
            this.enumType_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExtension(int index, s value) {
            value.getClass();
            ensureExtensionIsMutable();
            this.extension_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExtensionRange(int index, C0489b value) {
            value.getClass();
            ensureExtensionRangeIsMutable();
            this.extensionRange_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setField(int index, s value) {
            value.getClass();
            ensureFieldIsMutable();
            this.field_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setName(String value) {
            value.getClass();
            this.bitField0_ |= 1;
            this.name_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNameBytes(vi1 value) {
            this.name_ = value.toStringUtf8();
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNestedType(int index, b value) {
            value.getClass();
            ensureNestedTypeIsMutable();
            this.nestedType_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOneofDecl(int index, k0 value) {
            value.getClass();
            ensureOneofDeclIsMutable();
            this.oneofDecl_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOptions(e0 value) {
            value.getClass();
            this.options_ = value;
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setReservedName(int index, String value) {
            value.getClass();
            ensureReservedNameIsMutable();
            this.reservedName_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setReservedRange(int index, d value) {
            value.getClass();
            ensureReservedRangeIsMutable();
            this.reservedRange_.set(index, value);
        }

        @Override // l04.c
        public e getEnumType(int index) {
            return this.enumType_.get(index);
        }

        @Override // l04.c
        public int getEnumTypeCount() {
            return this.enumType_.size();
        }

        @Override // l04.c
        public List<e> getEnumTypeList() {
            return this.enumType_;
        }

        public f getEnumTypeOrBuilder(int index) {
            return this.enumType_.get(index);
        }

        public List<? extends f> getEnumTypeOrBuilderList() {
            return this.enumType_;
        }

        @Override // l04.c
        public s getExtension(int index) {
            return this.extension_.get(index);
        }

        @Override // l04.c
        public int getExtensionCount() {
            return this.extension_.size();
        }

        @Override // l04.c
        public List<s> getExtensionList() {
            return this.extension_;
        }

        public t getExtensionOrBuilder(int index) {
            return this.extension_.get(index);
        }

        public List<? extends t> getExtensionOrBuilderList() {
            return this.extension_;
        }

        @Override // l04.c
        public C0489b getExtensionRange(int index) {
            return this.extensionRange_.get(index);
        }

        @Override // l04.c
        public int getExtensionRangeCount() {
            return this.extensionRange_.size();
        }

        @Override // l04.c
        public List<C0489b> getExtensionRangeList() {
            return this.extensionRange_;
        }

        public c getExtensionRangeOrBuilder(int index) {
            return this.extensionRange_.get(index);
        }

        public List<? extends c> getExtensionRangeOrBuilderList() {
            return this.extensionRange_;
        }

        @Override // l04.c
        public s getField(int index) {
            return this.field_.get(index);
        }

        @Override // l04.c
        public int getFieldCount() {
            return this.field_.size();
        }

        @Override // l04.c
        public List<s> getFieldList() {
            return this.field_;
        }

        public t getFieldOrBuilder(int index) {
            return this.field_.get(index);
        }

        public List<? extends t> getFieldOrBuilderList() {
            return this.field_;
        }

        @Override // l04.c
        public String getName() {
            return this.name_;
        }

        @Override // l04.c
        public vi1 getNameBytes() {
            return vi1.copyFromUtf8(this.name_);
        }

        @Override // l04.c
        public b getNestedType(int index) {
            return this.nestedType_.get(index);
        }

        @Override // l04.c
        public int getNestedTypeCount() {
            return this.nestedType_.size();
        }

        @Override // l04.c
        public List<b> getNestedTypeList() {
            return this.nestedType_;
        }

        public c getNestedTypeOrBuilder(int index) {
            return this.nestedType_.get(index);
        }

        public List<? extends c> getNestedTypeOrBuilderList() {
            return this.nestedType_;
        }

        @Override // l04.c
        public k0 getOneofDecl(int index) {
            return this.oneofDecl_.get(index);
        }

        @Override // l04.c
        public int getOneofDeclCount() {
            return this.oneofDecl_.size();
        }

        @Override // l04.c
        public List<k0> getOneofDeclList() {
            return this.oneofDecl_;
        }

        public l0 getOneofDeclOrBuilder(int index) {
            return this.oneofDecl_.get(index);
        }

        public List<? extends l0> getOneofDeclOrBuilderList() {
            return this.oneofDecl_;
        }

        @Override // l04.c
        public e0 getOptions() {
            e0 e0Var = this.options_;
            return e0Var == null ? e0.getDefaultInstance() : e0Var;
        }

        @Override // l04.c
        public String getReservedName(int index) {
            return this.reservedName_.get(index);
        }

        @Override // l04.c
        public vi1 getReservedNameBytes(int index) {
            return vi1.copyFromUtf8(this.reservedName_.get(index));
        }

        @Override // l04.c
        public int getReservedNameCount() {
            return this.reservedName_.size();
        }

        @Override // l04.c
        public List<String> getReservedNameList() {
            return this.reservedName_;
        }

        @Override // l04.c
        public d getReservedRange(int index) {
            return this.reservedRange_.get(index);
        }

        @Override // l04.c
        public int getReservedRangeCount() {
            return this.reservedRange_.size();
        }

        @Override // l04.c
        public List<d> getReservedRangeList() {
            return this.reservedRange_;
        }

        public e getReservedRangeOrBuilder(int index) {
            return this.reservedRange_.get(index);
        }

        public List<? extends e> getReservedRangeOrBuilderList() {
            return this.reservedRange_;
        }

        @Override // l04.c
        public boolean hasName() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // l04.c
        public boolean hasOptions() {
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
                    return mq6.P(DEFAULT_INSTANCE, "\u0001\n\u0000\u0001\u0001\n\n\u0000\b\u0007\u0001ဈ\u0000\u0002Л\u0003Л\u0004Л\u0005Л\u0006Л\u0007ᐉ\u0001\bЛ\t\u001b\n\u001a", new Object[]{"bitField0_", "name_", "field_", s.class, "nestedType_", b.class, "enumType_", e.class, "extensionRange_", C0489b.class, "extension_", s.class, "options_", "oneofDecl_", k0.class, "reservedRange_", d.class, "reservedName_"});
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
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

        /* JADX INFO: Access modifiers changed from: private */
        public void addEnumType(int index, e value) {
            value.getClass();
            ensureEnumTypeIsMutable();
            this.enumType_.add(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addExtension(int index, s value) {
            value.getClass();
            ensureExtensionIsMutable();
            this.extension_.add(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addExtensionRange(int index, C0489b value) {
            value.getClass();
            ensureExtensionRangeIsMutable();
            this.extensionRange_.add(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addField(int index, s value) {
            value.getClass();
            ensureFieldIsMutable();
            this.field_.add(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addNestedType(int index, b value) {
            value.getClass();
            ensureNestedTypeIsMutable();
            this.nestedType_.add(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addOneofDecl(int index, k0 value) {
            value.getClass();
            ensureOneofDeclIsMutable();
            this.oneofDecl_.add(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addReservedRange(int index, d value) {
            value.getClass();
            ensureReservedRangeIsMutable();
            this.reservedRange_.add(index, value);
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

    public interface b0 extends mq6.f<a0, a0.a> {
        boolean getCcEnableArenas();

        boolean getCcGenericServices();

        String getCsharpNamespace();

        vi1 getCsharpNamespaceBytes();

        boolean getDeprecated();

        o getFeatures();

        String getGoPackage();

        vi1 getGoPackageBytes();

        @Deprecated
        boolean getJavaGenerateEqualsAndHash();

        boolean getJavaGenericServices();

        boolean getJavaMultipleFiles();

        String getJavaOuterClassname();

        vi1 getJavaOuterClassnameBytes();

        String getJavaPackage();

        vi1 getJavaPackageBytes();

        boolean getJavaStringCheckUtf8();

        String getObjcClassPrefix();

        vi1 getObjcClassPrefixBytes();

        a0.b getOptimizeFor();

        String getPhpClassPrefix();

        vi1 getPhpClassPrefixBytes();

        String getPhpMetadataNamespace();

        vi1 getPhpMetadataNamespaceBytes();

        String getPhpNamespace();

        vi1 getPhpNamespaceBytes();

        boolean getPyGenericServices();

        String getRubyPackage();

        vi1 getRubyPackageBytes();

        String getSwiftPrefix();

        vi1 getSwiftPrefixBytes();

        u0 getUninterpretedOption(int index);

        int getUninterpretedOptionCount();

        List<u0> getUninterpretedOptionList();

        boolean hasCcEnableArenas();

        boolean hasCcGenericServices();

        boolean hasCsharpNamespace();

        boolean hasDeprecated();

        boolean hasFeatures();

        boolean hasGoPackage();

        @Deprecated
        boolean hasJavaGenerateEqualsAndHash();

        boolean hasJavaGenericServices();

        boolean hasJavaMultipleFiles();

        boolean hasJavaOuterClassname();

        boolean hasJavaPackage();

        boolean hasJavaStringCheckUtf8();

        boolean hasObjcClassPrefix();

        boolean hasOptimizeFor();

        boolean hasPhpClassPrefix();

        boolean hasPhpMetadataNamespace();

        boolean hasPhpNamespace();

        boolean hasPyGenericServices();

        boolean hasRubyPackage();

        boolean hasSwiftPrefix();
    }

    public interface c extends oca {
        e getEnumType(int index);

        int getEnumTypeCount();

        List<e> getEnumTypeList();

        s getExtension(int index);

        int getExtensionCount();

        List<s> getExtensionList();

        b.C0489b getExtensionRange(int index);

        int getExtensionRangeCount();

        List<b.C0489b> getExtensionRangeList();

        s getField(int index);

        int getFieldCount();

        List<s> getFieldList();

        String getName();

        vi1 getNameBytes();

        b getNestedType(int index);

        int getNestedTypeCount();

        List<b> getNestedTypeList();

        k0 getOneofDecl(int index);

        int getOneofDeclCount();

        List<k0> getOneofDeclList();

        e0 getOptions();

        String getReservedName(int index);

        vi1 getReservedNameBytes(int index);

        int getReservedNameCount();

        List<String> getReservedNameList();

        b.d getReservedRange(int index);

        int getReservedRangeCount();

        List<b.d> getReservedRangeList();

        boolean hasName();

        boolean hasOptions();
    }

    public static final class c0 extends mq6<c0, c> implements d0 {
        public static final int ANNOTATION_FIELD_NUMBER = 1;
        private static final c0 DEFAULT_INSTANCE;
        private static volatile z0c<c0> PARSER;
        private bx7.l<a> annotation_ = mq6.w();

        public static final class a extends mq6<a, C0490a> implements b {
            public static final int BEGIN_FIELD_NUMBER = 3;
            private static final a DEFAULT_INSTANCE;
            public static final int END_FIELD_NUMBER = 4;
            private static volatile z0c<a> PARSER = null;
            public static final int PATH_FIELD_NUMBER = 1;
            public static final int SEMANTIC_FIELD_NUMBER = 5;
            public static final int SOURCE_FILE_FIELD_NUMBER = 2;
            private int begin_;
            private int bitField0_;
            private int end_;
            private int semantic_;
            private int pathMemoizedSerializedSize = -1;
            private bx7.g path_ = mq6.u();
            private String sourceFile_ = "";

            /* JADX INFO: renamed from: l04$c0$a$a, reason: collision with other inner class name */
            public static final class C0490a extends mq6.b<a, C0490a> implements b {
                public /* synthetic */ C0490a(a aVar) {
                    this();
                }

                public C0490a addAllPath(Iterable<? extends Integer> values) {
                    e();
                    ((a) this.b).addAllPath(values);
                    return this;
                }

                public C0490a addPath(int value) {
                    e();
                    ((a) this.b).addPath(value);
                    return this;
                }

                public C0490a clearBegin() {
                    e();
                    ((a) this.b).clearBegin();
                    return this;
                }

                public C0490a clearEnd() {
                    e();
                    ((a) this.b).clearEnd();
                    return this;
                }

                public C0490a clearPath() {
                    e();
                    ((a) this.b).clearPath();
                    return this;
                }

                public C0490a clearSemantic() {
                    e();
                    ((a) this.b).clearSemantic();
                    return this;
                }

                public C0490a clearSourceFile() {
                    e();
                    ((a) this.b).clearSourceFile();
                    return this;
                }

                @Override // l04.c0.b
                public int getBegin() {
                    return ((a) this.b).getBegin();
                }

                @Override // l04.c0.b
                public int getEnd() {
                    return ((a) this.b).getEnd();
                }

                @Override // l04.c0.b
                public int getPath(int index) {
                    return ((a) this.b).getPath(index);
                }

                @Override // l04.c0.b
                public int getPathCount() {
                    return ((a) this.b).getPathCount();
                }

                @Override // l04.c0.b
                public List<Integer> getPathList() {
                    return Collections.unmodifiableList(((a) this.b).getPathList());
                }

                @Override // l04.c0.b
                public b getSemantic() {
                    return ((a) this.b).getSemantic();
                }

                @Override // l04.c0.b
                public String getSourceFile() {
                    return ((a) this.b).getSourceFile();
                }

                @Override // l04.c0.b
                public vi1 getSourceFileBytes() {
                    return ((a) this.b).getSourceFileBytes();
                }

                @Override // l04.c0.b
                public boolean hasBegin() {
                    return ((a) this.b).hasBegin();
                }

                @Override // l04.c0.b
                public boolean hasEnd() {
                    return ((a) this.b).hasEnd();
                }

                @Override // l04.c0.b
                public boolean hasSemantic() {
                    return ((a) this.b).hasSemantic();
                }

                @Override // l04.c0.b
                public boolean hasSourceFile() {
                    return ((a) this.b).hasSourceFile();
                }

                public C0490a setBegin(int value) {
                    e();
                    ((a) this.b).setBegin(value);
                    return this;
                }

                public C0490a setEnd(int value) {
                    e();
                    ((a) this.b).setEnd(value);
                    return this;
                }

                public C0490a setPath(int index, int value) {
                    e();
                    ((a) this.b).setPath(index, value);
                    return this;
                }

                public C0490a setSemantic(b value) {
                    e();
                    ((a) this.b).setSemantic(value);
                    return this;
                }

                public C0490a setSourceFile(String value) {
                    e();
                    ((a) this.b).setSourceFile(value);
                    return this;
                }

                public C0490a setSourceFileBytes(vi1 value) {
                    e();
                    ((a) this.b).setSourceFileBytes(value);
                    return this;
                }

                private C0490a() {
                    super(a.DEFAULT_INSTANCE);
                }
            }

            public enum b implements bx7.c {
                NONE(0),
                SET(1),
                ALIAS(2);

                public static final bx7.d<b> C = new C0491a();
                public static final int e = 0;
                public static final int f = 1;
                public static final int m = 2;
                public final int a;

                /* JADX INFO: renamed from: l04$c0$a$b$a, reason: collision with other inner class name */
                public class C0491a implements bx7.d<b> {
                    @Override // bx7.d
                    public b findValueByNumber(int number) {
                        return b.forNumber(number);
                    }
                }

                /* JADX INFO: renamed from: l04$c0$a$b$b, reason: collision with other inner class name */
                public static final class C0492b implements bx7.e {
                    public static final bx7.e a = new C0492b();

                    private C0492b() {
                    }

                    @Override // bx7.e
                    public boolean isInRange(int number) {
                        return b.forNumber(number) != null;
                    }
                }

                b(int value) {
                    this.a = value;
                }

                public static b forNumber(int value) {
                    if (value == 0) {
                        return NONE;
                    }
                    if (value == 1) {
                        return SET;
                    }
                    if (value != 2) {
                        return null;
                    }
                    return ALIAS;
                }

                public static bx7.d<b> internalGetValueMap() {
                    return C;
                }

                public static bx7.e internalGetVerifier() {
                    return C0492b.a;
                }

                @Override // bx7.c
                public final int getNumber() {
                    return this.a;
                }

                @Deprecated
                public static b valueOf(int value) {
                    return forNumber(value);
                }
            }

            static {
                a aVar = new a();
                DEFAULT_INSTANCE = aVar;
                mq6.g0(a.class, aVar);
            }

            private a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void addAllPath(Iterable<? extends Integer> values) {
                ensurePathIsMutable();
                d3.a(values, this.path_);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void addPath(int value) {
                ensurePathIsMutable();
                this.path_.addInt(value);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearBegin() {
                this.bitField0_ &= -3;
                this.begin_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearEnd() {
                this.bitField0_ &= -5;
                this.end_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearPath() {
                this.path_ = mq6.u();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearSemantic() {
                this.bitField0_ &= -9;
                this.semantic_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearSourceFile() {
                this.bitField0_ &= -2;
                this.sourceFile_ = getDefaultInstance().getSourceFile();
            }

            private void ensurePathIsMutable() {
                bx7.g gVar = this.path_;
                if (gVar.isModifiable()) {
                    return;
                }
                this.path_ = mq6.M(gVar);
            }

            public static a getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static C0490a newBuilder() {
                return DEFAULT_INSTANCE.m();
            }

            public static a parseDelimitedFrom(InputStream input) throws IOException {
                return (a) mq6.R(DEFAULT_INSTANCE, input);
            }

            public static a parseFrom(ByteBuffer data) throws i18 {
                return (a) mq6.Z(DEFAULT_INSTANCE, data);
            }

            public static z0c<a> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setBegin(int value) {
                this.bitField0_ |= 2;
                this.begin_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setEnd(int value) {
                this.bitField0_ |= 4;
                this.end_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setPath(int index, int value) {
                ensurePathIsMutable();
                this.path_.setInt(index, value);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setSemantic(b value) {
                this.semantic_ = value.getNumber();
                this.bitField0_ |= 8;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setSourceFile(String value) {
                value.getClass();
                this.bitField0_ |= 1;
                this.sourceFile_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setSourceFileBytes(vi1 value) {
                this.sourceFile_ = value.toStringUtf8();
                this.bitField0_ |= 1;
            }

            @Override // l04.c0.b
            public int getBegin() {
                return this.begin_;
            }

            @Override // l04.c0.b
            public int getEnd() {
                return this.end_;
            }

            @Override // l04.c0.b
            public int getPath(int index) {
                return this.path_.getInt(index);
            }

            @Override // l04.c0.b
            public int getPathCount() {
                return this.path_.size();
            }

            @Override // l04.c0.b
            public List<Integer> getPathList() {
                return this.path_;
            }

            @Override // l04.c0.b
            public b getSemantic() {
                b bVarForNumber = b.forNumber(this.semantic_);
                return bVarForNumber == null ? b.NONE : bVarForNumber;
            }

            @Override // l04.c0.b
            public String getSourceFile() {
                return this.sourceFile_;
            }

            @Override // l04.c0.b
            public vi1 getSourceFileBytes() {
                return vi1.copyFromUtf8(this.sourceFile_);
            }

            @Override // l04.c0.b
            public boolean hasBegin() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // l04.c0.b
            public boolean hasEnd() {
                return (this.bitField0_ & 4) != 0;
            }

            @Override // l04.c0.b
            public boolean hasSemantic() {
                return (this.bitField0_ & 8) != 0;
            }

            @Override // l04.c0.b
            public boolean hasSourceFile() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // defpackage.mq6
            public final Object q(mq6.i method, Object arg0, Object arg1) {
                a aVar = null;
                switch (a.a[method.ordinal()]) {
                    case 1:
                        return new a();
                    case 2:
                        return new C0490a(aVar);
                    case 3:
                        return mq6.P(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001'\u0002ဈ\u0000\u0003င\u0001\u0004င\u0002\u0005᠌\u0003", new Object[]{"bitField0_", "path_", "sourceFile_", "begin_", "end_", "semantic_", b.internalGetVerifier()});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        z0c<a> cVar = PARSER;
                        if (cVar == null) {
                            synchronized (a.class) {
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

            public static C0490a newBuilder(a prototype) {
                return DEFAULT_INSTANCE.n(prototype);
            }

            public static a parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
                return (a) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static a parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
                return (a) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static a parseFrom(vi1 data) throws i18 {
                return (a) mq6.T(DEFAULT_INSTANCE, data);
            }

            public static a parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
                return (a) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static a parseFrom(byte[] data) throws i18 {
                return (a) mq6.b0(DEFAULT_INSTANCE, data);
            }

            public static a parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
                return (a) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static a parseFrom(InputStream input) throws IOException {
                return (a) mq6.X(DEFAULT_INSTANCE, input);
            }

            public static a parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
                return (a) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static a parseFrom(n42 input) throws IOException {
                return (a) mq6.V(DEFAULT_INSTANCE, input);
            }

            public static a parseFrom(n42 input, q75 extensionRegistry) throws IOException {
                return (a) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
            }
        }

        public interface b extends oca {
            int getBegin();

            int getEnd();

            int getPath(int index);

            int getPathCount();

            List<Integer> getPathList();

            a.b getSemantic();

            String getSourceFile();

            vi1 getSourceFileBytes();

            boolean hasBegin();

            boolean hasEnd();

            boolean hasSemantic();

            boolean hasSourceFile();
        }

        public static final class c extends mq6.b<c0, c> implements d0 {
            public /* synthetic */ c(a aVar) {
                this();
            }

            public c addAllAnnotation(Iterable<? extends a> values) {
                e();
                ((c0) this.b).addAllAnnotation(values);
                return this;
            }

            public c addAnnotation(a value) {
                e();
                ((c0) this.b).addAnnotation(value);
                return this;
            }

            public c clearAnnotation() {
                e();
                ((c0) this.b).clearAnnotation();
                return this;
            }

            @Override // l04.d0
            public a getAnnotation(int index) {
                return ((c0) this.b).getAnnotation(index);
            }

            @Override // l04.d0
            public int getAnnotationCount() {
                return ((c0) this.b).getAnnotationCount();
            }

            @Override // l04.d0
            public List<a> getAnnotationList() {
                return Collections.unmodifiableList(((c0) this.b).getAnnotationList());
            }

            public c removeAnnotation(int index) {
                e();
                ((c0) this.b).removeAnnotation(index);
                return this;
            }

            public c setAnnotation(int index, a value) {
                e();
                ((c0) this.b).setAnnotation(index, value);
                return this;
            }

            private c() {
                super(c0.DEFAULT_INSTANCE);
            }

            public c addAnnotation(int index, a value) {
                e();
                ((c0) this.b).addAnnotation(index, value);
                return this;
            }

            public c setAnnotation(int index, a.C0490a builderForValue) {
                e();
                ((c0) this.b).setAnnotation(index, builderForValue.build());
                return this;
            }

            public c addAnnotation(a.C0490a builderForValue) {
                e();
                ((c0) this.b).addAnnotation(builderForValue.build());
                return this;
            }

            public c addAnnotation(int index, a.C0490a builderForValue) {
                e();
                ((c0) this.b).addAnnotation(index, builderForValue.build());
                return this;
            }
        }

        static {
            c0 c0Var = new c0();
            DEFAULT_INSTANCE = c0Var;
            mq6.g0(c0.class, c0Var);
        }

        private c0() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllAnnotation(Iterable<? extends a> values) {
            ensureAnnotationIsMutable();
            d3.a(values, this.annotation_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAnnotation(a value) {
            value.getClass();
            ensureAnnotationIsMutable();
            this.annotation_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAnnotation() {
            this.annotation_ = mq6.w();
        }

        private void ensureAnnotationIsMutable() {
            bx7.l<a> lVar = this.annotation_;
            if (lVar.isModifiable()) {
                return;
            }
            this.annotation_ = mq6.O(lVar);
        }

        public static c0 getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static c newBuilder() {
            return DEFAULT_INSTANCE.m();
        }

        public static c0 parseDelimitedFrom(InputStream input) throws IOException {
            return (c0) mq6.R(DEFAULT_INSTANCE, input);
        }

        public static c0 parseFrom(ByteBuffer data) throws i18 {
            return (c0) mq6.Z(DEFAULT_INSTANCE, data);
        }

        public static z0c<c0> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeAnnotation(int index) {
            ensureAnnotationIsMutable();
            this.annotation_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAnnotation(int index, a value) {
            value.getClass();
            ensureAnnotationIsMutable();
            this.annotation_.set(index, value);
        }

        @Override // l04.d0
        public a getAnnotation(int index) {
            return this.annotation_.get(index);
        }

        @Override // l04.d0
        public int getAnnotationCount() {
            return this.annotation_.size();
        }

        @Override // l04.d0
        public List<a> getAnnotationList() {
            return this.annotation_;
        }

        public b getAnnotationOrBuilder(int index) {
            return this.annotation_.get(index);
        }

        public List<? extends b> getAnnotationOrBuilderList() {
            return this.annotation_;
        }

        @Override // defpackage.mq6
        public final Object q(mq6.i method, Object arg0, Object arg1) {
            a aVar = null;
            switch (a.a[method.ordinal()]) {
                case 1:
                    return new c0();
                case 2:
                    return new c(aVar);
                case 3:
                    return mq6.P(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"annotation_", a.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    z0c<c0> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (c0.class) {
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

        public static c newBuilder(c0 prototype) {
            return DEFAULT_INSTANCE.n(prototype);
        }

        public static c0 parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (c0) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static c0 parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
            return (c0) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static c0 parseFrom(vi1 data) throws i18 {
            return (c0) mq6.T(DEFAULT_INSTANCE, data);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAnnotation(int index, a value) {
            value.getClass();
            ensureAnnotationIsMutable();
            this.annotation_.add(index, value);
        }

        public static c0 parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
            return (c0) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static c0 parseFrom(byte[] data) throws i18 {
            return (c0) mq6.b0(DEFAULT_INSTANCE, data);
        }

        public static c0 parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
            return (c0) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static c0 parseFrom(InputStream input) throws IOException {
            return (c0) mq6.X(DEFAULT_INSTANCE, input);
        }

        public static c0 parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (c0) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static c0 parseFrom(n42 input) throws IOException {
            return (c0) mq6.V(DEFAULT_INSTANCE, input);
        }

        public static c0 parseFrom(n42 input, q75 extensionRegistry) throws IOException {
            return (c0) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
        }
    }

    public enum d implements bx7.c {
        EDITION_UNKNOWN(0),
        EDITION_LEGACY(900),
        EDITION_PROTO2(Y),
        EDITION_PROTO3(999),
        EDITION_2023(1000),
        EDITION_2024(1001),
        EDITION_1_TEST_ONLY(1),
        EDITION_2_TEST_ONLY(2),
        EDITION_99997_TEST_ONLY(k1),
        EDITION_99998_TEST_ONLY(l1),
        EDITION_99999_TEST_ONLY(m1),
        EDITION_MAX(Integer.MAX_VALUE);

        public static final int Q = 0;
        public static final int X = 900;
        public static final int Y = 998;
        public static final int Z = 999;
        public static final int g1 = 1000;
        public static final int h1 = 1001;
        public static final int i1 = 1;
        public static final int j1 = 2;
        public static final int k1 = 99997;
        public static final int l1 = 99998;
        public static final int m1 = 99999;
        public static final int n1 = Integer.MAX_VALUE;
        public static final bx7.d<d> o1 = new a();
        public final int a;

        public class a implements bx7.d<d> {
            @Override // bx7.d
            public d findValueByNumber(int number) {
                return d.forNumber(number);
            }
        }

        public static final class b implements bx7.e {
            public static final bx7.e a = new b();

            private b() {
            }

            @Override // bx7.e
            public boolean isInRange(int number) {
                return d.forNumber(number) != null;
            }
        }

        d(int value) {
            this.a = value;
        }

        public static d forNumber(int value) {
            if (value == 0) {
                return EDITION_UNKNOWN;
            }
            if (value == 1) {
                return EDITION_1_TEST_ONLY;
            }
            if (value == 2) {
                return EDITION_2_TEST_ONLY;
            }
            if (value == 900) {
                return EDITION_LEGACY;
            }
            if (value == Integer.MAX_VALUE) {
                return EDITION_MAX;
            }
            switch (value) {
                case Y:
                    return EDITION_PROTO2;
                case 999:
                    return EDITION_PROTO3;
                case 1000:
                    return EDITION_2023;
                case 1001:
                    return EDITION_2024;
                default:
                    switch (value) {
                        case k1:
                            return EDITION_99997_TEST_ONLY;
                        case l1:
                            return EDITION_99998_TEST_ONLY;
                        case m1:
                            return EDITION_99999_TEST_ONLY;
                        default:
                            return null;
                    }
            }
        }

        public static bx7.d<d> internalGetValueMap() {
            return o1;
        }

        public static bx7.e internalGetVerifier() {
            return b.a;
        }

        @Override // bx7.c
        public final int getNumber() {
            return this.a;
        }

        @Deprecated
        public static d valueOf(int value) {
            return forNumber(value);
        }
    }

    public interface d0 extends oca {
        c0.a getAnnotation(int index);

        int getAnnotationCount();

        List<c0.a> getAnnotationList();
    }

    public static final class e extends mq6<e, a> implements f {
        private static final e DEFAULT_INSTANCE;
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int OPTIONS_FIELD_NUMBER = 3;
        private static volatile z0c<e> PARSER = null;
        public static final int RESERVED_NAME_FIELD_NUMBER = 5;
        public static final int RESERVED_RANGE_FIELD_NUMBER = 4;
        public static final int VALUE_FIELD_NUMBER = 2;
        private int bitField0_;
        private g options_;
        private byte memoizedIsInitialized = 2;
        private String name_ = "";
        private bx7.l<i> value_ = mq6.w();
        private bx7.l<b> reservedRange_ = mq6.w();
        private bx7.l<String> reservedName_ = mq6.w();

        public static final class a extends mq6.b<e, a> implements f {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllReservedName(Iterable<String> values) {
                e();
                ((e) this.b).addAllReservedName(values);
                return this;
            }

            public a addAllReservedRange(Iterable<? extends b> values) {
                e();
                ((e) this.b).addAllReservedRange(values);
                return this;
            }

            public a addAllValue(Iterable<? extends i> values) {
                e();
                ((e) this.b).addAllValue(values);
                return this;
            }

            public a addReservedName(String value) {
                e();
                ((e) this.b).addReservedName(value);
                return this;
            }

            public a addReservedNameBytes(vi1 value) {
                e();
                ((e) this.b).addReservedNameBytes(value);
                return this;
            }

            public a addReservedRange(b value) {
                e();
                ((e) this.b).addReservedRange(value);
                return this;
            }

            public a addValue(i value) {
                e();
                ((e) this.b).addValue(value);
                return this;
            }

            public a clearName() {
                e();
                ((e) this.b).clearName();
                return this;
            }

            public a clearOptions() {
                e();
                ((e) this.b).clearOptions();
                return this;
            }

            public a clearReservedName() {
                e();
                ((e) this.b).clearReservedName();
                return this;
            }

            public a clearReservedRange() {
                e();
                ((e) this.b).clearReservedRange();
                return this;
            }

            public a clearValue() {
                e();
                ((e) this.b).clearValue();
                return this;
            }

            @Override // l04.f
            public String getName() {
                return ((e) this.b).getName();
            }

            @Override // l04.f
            public vi1 getNameBytes() {
                return ((e) this.b).getNameBytes();
            }

            @Override // l04.f
            public g getOptions() {
                return ((e) this.b).getOptions();
            }

            @Override // l04.f
            public String getReservedName(int index) {
                return ((e) this.b).getReservedName(index);
            }

            @Override // l04.f
            public vi1 getReservedNameBytes(int index) {
                return ((e) this.b).getReservedNameBytes(index);
            }

            @Override // l04.f
            public int getReservedNameCount() {
                return ((e) this.b).getReservedNameCount();
            }

            @Override // l04.f
            public List<String> getReservedNameList() {
                return Collections.unmodifiableList(((e) this.b).getReservedNameList());
            }

            @Override // l04.f
            public b getReservedRange(int index) {
                return ((e) this.b).getReservedRange(index);
            }

            @Override // l04.f
            public int getReservedRangeCount() {
                return ((e) this.b).getReservedRangeCount();
            }

            @Override // l04.f
            public List<b> getReservedRangeList() {
                return Collections.unmodifiableList(((e) this.b).getReservedRangeList());
            }

            @Override // l04.f
            public i getValue(int index) {
                return ((e) this.b).getValue(index);
            }

            @Override // l04.f
            public int getValueCount() {
                return ((e) this.b).getValueCount();
            }

            @Override // l04.f
            public List<i> getValueList() {
                return Collections.unmodifiableList(((e) this.b).getValueList());
            }

            @Override // l04.f
            public boolean hasName() {
                return ((e) this.b).hasName();
            }

            @Override // l04.f
            public boolean hasOptions() {
                return ((e) this.b).hasOptions();
            }

            public a mergeOptions(g value) {
                e();
                ((e) this.b).mergeOptions(value);
                return this;
            }

            public a removeReservedRange(int index) {
                e();
                ((e) this.b).removeReservedRange(index);
                return this;
            }

            public a removeValue(int index) {
                e();
                ((e) this.b).removeValue(index);
                return this;
            }

            public a setName(String value) {
                e();
                ((e) this.b).setName(value);
                return this;
            }

            public a setNameBytes(vi1 value) {
                e();
                ((e) this.b).setNameBytes(value);
                return this;
            }

            public a setOptions(g value) {
                e();
                ((e) this.b).setOptions(value);
                return this;
            }

            public a setReservedName(int index, String value) {
                e();
                ((e) this.b).setReservedName(index, value);
                return this;
            }

            public a setReservedRange(int index, b value) {
                e();
                ((e) this.b).setReservedRange(index, value);
                return this;
            }

            public a setValue(int index, i value) {
                e();
                ((e) this.b).setValue(index, value);
                return this;
            }

            private a() {
                super(e.DEFAULT_INSTANCE);
            }

            public a addReservedRange(int index, b value) {
                e();
                ((e) this.b).addReservedRange(index, value);
                return this;
            }

            public a addValue(int index, i value) {
                e();
                ((e) this.b).addValue(index, value);
                return this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a setOptions(g.a builderForValue) {
                e();
                ((e) this.b).setOptions((g) builderForValue.build());
                return this;
            }

            public a setReservedRange(int index, b.a builderForValue) {
                e();
                ((e) this.b).setReservedRange(index, builderForValue.build());
                return this;
            }

            public a setValue(int index, i.a builderForValue) {
                e();
                ((e) this.b).setValue(index, builderForValue.build());
                return this;
            }

            public a addReservedRange(b.a builderForValue) {
                e();
                ((e) this.b).addReservedRange(builderForValue.build());
                return this;
            }

            public a addValue(i.a builderForValue) {
                e();
                ((e) this.b).addValue(builderForValue.build());
                return this;
            }

            public a addReservedRange(int index, b.a builderForValue) {
                e();
                ((e) this.b).addReservedRange(index, builderForValue.build());
                return this;
            }

            public a addValue(int index, i.a builderForValue) {
                e();
                ((e) this.b).addValue(index, builderForValue.build());
                return this;
            }
        }

        public static final class b extends mq6<b, a> implements c {
            private static final b DEFAULT_INSTANCE;
            public static final int END_FIELD_NUMBER = 2;
            private static volatile z0c<b> PARSER = null;
            public static final int START_FIELD_NUMBER = 1;
            private int bitField0_;
            private int end_;
            private int start_;

            public static final class a extends mq6.b<b, a> implements c {
                public /* synthetic */ a(a aVar) {
                    this();
                }

                public a clearEnd() {
                    e();
                    ((b) this.b).clearEnd();
                    return this;
                }

                public a clearStart() {
                    e();
                    ((b) this.b).clearStart();
                    return this;
                }

                @Override // l04.e.c
                public int getEnd() {
                    return ((b) this.b).getEnd();
                }

                @Override // l04.e.c
                public int getStart() {
                    return ((b) this.b).getStart();
                }

                @Override // l04.e.c
                public boolean hasEnd() {
                    return ((b) this.b).hasEnd();
                }

                @Override // l04.e.c
                public boolean hasStart() {
                    return ((b) this.b).hasStart();
                }

                public a setEnd(int value) {
                    e();
                    ((b) this.b).setEnd(value);
                    return this;
                }

                public a setStart(int value) {
                    e();
                    ((b) this.b).setStart(value);
                    return this;
                }

                private a() {
                    super(b.DEFAULT_INSTANCE);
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
            public void clearEnd() {
                this.bitField0_ &= -3;
                this.end_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearStart() {
                this.bitField0_ &= -2;
                this.start_ = 0;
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
            public void setEnd(int value) {
                this.bitField0_ |= 2;
                this.end_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setStart(int value) {
                this.bitField0_ |= 1;
                this.start_ = value;
            }

            @Override // l04.e.c
            public int getEnd() {
                return this.end_;
            }

            @Override // l04.e.c
            public int getStart() {
                return this.start_;
            }

            @Override // l04.e.c
            public boolean hasEnd() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // l04.e.c
            public boolean hasStart() {
                return (this.bitField0_ & 1) != 0;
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
                        return mq6.P(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"bitField0_", "start_", "end_"});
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
            int getEnd();

            int getStart();

            boolean hasEnd();

            boolean hasStart();
        }

        static {
            e eVar = new e();
            DEFAULT_INSTANCE = eVar;
            mq6.g0(e.class, eVar);
        }

        private e() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllReservedName(Iterable<String> values) {
            ensureReservedNameIsMutable();
            d3.a(values, this.reservedName_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllReservedRange(Iterable<? extends b> values) {
            ensureReservedRangeIsMutable();
            d3.a(values, this.reservedRange_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllValue(Iterable<? extends i> values) {
            ensureValueIsMutable();
            d3.a(values, this.value_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addReservedName(String value) {
            value.getClass();
            ensureReservedNameIsMutable();
            this.reservedName_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addReservedNameBytes(vi1 value) {
            ensureReservedNameIsMutable();
            this.reservedName_.add(value.toStringUtf8());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addReservedRange(b value) {
            value.getClass();
            ensureReservedRangeIsMutable();
            this.reservedRange_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addValue(i value) {
            value.getClass();
            ensureValueIsMutable();
            this.value_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearName() {
            this.bitField0_ &= -2;
            this.name_ = getDefaultInstance().getName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOptions() {
            this.options_ = null;
            this.bitField0_ &= -3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearReservedName() {
            this.reservedName_ = mq6.w();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearReservedRange() {
            this.reservedRange_ = mq6.w();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearValue() {
            this.value_ = mq6.w();
        }

        private void ensureReservedNameIsMutable() {
            bx7.l<String> lVar = this.reservedName_;
            if (lVar.isModifiable()) {
                return;
            }
            this.reservedName_ = mq6.O(lVar);
        }

        private void ensureReservedRangeIsMutable() {
            bx7.l<b> lVar = this.reservedRange_;
            if (lVar.isModifiable()) {
                return;
            }
            this.reservedRange_ = mq6.O(lVar);
        }

        private void ensureValueIsMutable() {
            bx7.l<i> lVar = this.value_;
            if (lVar.isModifiable()) {
                return;
            }
            this.value_ = mq6.O(lVar);
        }

        public static e getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public void mergeOptions(g value) {
            value.getClass();
            g gVar = this.options_;
            if (gVar == null || gVar == g.getDefaultInstance()) {
                this.options_ = value;
            } else {
                this.options_ = ((g.a) g.newBuilder(this.options_).mergeFrom(value)).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.m();
        }

        public static e parseDelimitedFrom(InputStream input) throws IOException {
            return (e) mq6.R(DEFAULT_INSTANCE, input);
        }

        public static e parseFrom(ByteBuffer data) throws i18 {
            return (e) mq6.Z(DEFAULT_INSTANCE, data);
        }

        public static z0c<e> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeReservedRange(int index) {
            ensureReservedRangeIsMutable();
            this.reservedRange_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeValue(int index) {
            ensureValueIsMutable();
            this.value_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setName(String value) {
            value.getClass();
            this.bitField0_ |= 1;
            this.name_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNameBytes(vi1 value) {
            this.name_ = value.toStringUtf8();
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOptions(g value) {
            value.getClass();
            this.options_ = value;
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setReservedName(int index, String value) {
            value.getClass();
            ensureReservedNameIsMutable();
            this.reservedName_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setReservedRange(int index, b value) {
            value.getClass();
            ensureReservedRangeIsMutable();
            this.reservedRange_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setValue(int index, i value) {
            value.getClass();
            ensureValueIsMutable();
            this.value_.set(index, value);
        }

        @Override // l04.f
        public String getName() {
            return this.name_;
        }

        @Override // l04.f
        public vi1 getNameBytes() {
            return vi1.copyFromUtf8(this.name_);
        }

        @Override // l04.f
        public g getOptions() {
            g gVar = this.options_;
            return gVar == null ? g.getDefaultInstance() : gVar;
        }

        @Override // l04.f
        public String getReservedName(int index) {
            return this.reservedName_.get(index);
        }

        @Override // l04.f
        public vi1 getReservedNameBytes(int index) {
            return vi1.copyFromUtf8(this.reservedName_.get(index));
        }

        @Override // l04.f
        public int getReservedNameCount() {
            return this.reservedName_.size();
        }

        @Override // l04.f
        public List<String> getReservedNameList() {
            return this.reservedName_;
        }

        @Override // l04.f
        public b getReservedRange(int index) {
            return this.reservedRange_.get(index);
        }

        @Override // l04.f
        public int getReservedRangeCount() {
            return this.reservedRange_.size();
        }

        @Override // l04.f
        public List<b> getReservedRangeList() {
            return this.reservedRange_;
        }

        public c getReservedRangeOrBuilder(int index) {
            return this.reservedRange_.get(index);
        }

        public List<? extends c> getReservedRangeOrBuilderList() {
            return this.reservedRange_;
        }

        @Override // l04.f
        public i getValue(int index) {
            return this.value_.get(index);
        }

        @Override // l04.f
        public int getValueCount() {
            return this.value_.size();
        }

        @Override // l04.f
        public List<i> getValueList() {
            return this.value_;
        }

        public j getValueOrBuilder(int index) {
            return this.value_.get(index);
        }

        public List<? extends j> getValueOrBuilderList() {
            return this.value_;
        }

        @Override // l04.f
        public boolean hasName() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // l04.f
        public boolean hasOptions() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // defpackage.mq6
        public final Object q(mq6.i method, Object arg0, Object arg1) {
            a aVar = null;
            switch (a.a[method.ordinal()]) {
                case 1:
                    return new e();
                case 2:
                    return new a(aVar);
                case 3:
                    return mq6.P(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0003\u0002\u0001ဈ\u0000\u0002Л\u0003ᐉ\u0001\u0004\u001b\u0005\u001a", new Object[]{"bitField0_", "name_", "value_", i.class, "options_", "reservedRange_", b.class, "reservedName_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    z0c<e> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (e.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static a newBuilder(e prototype) {
            return DEFAULT_INSTANCE.n(prototype);
        }

        public static e parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (e) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static e parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
            return (e) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static e parseFrom(vi1 data) throws i18 {
            return (e) mq6.T(DEFAULT_INSTANCE, data);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addReservedRange(int index, b value) {
            value.getClass();
            ensureReservedRangeIsMutable();
            this.reservedRange_.add(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addValue(int index, i value) {
            value.getClass();
            ensureValueIsMutable();
            this.value_.add(index, value);
        }

        public static e parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
            return (e) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static e parseFrom(byte[] data) throws i18 {
            return (e) mq6.b0(DEFAULT_INSTANCE, data);
        }

        public static e parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
            return (e) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static e parseFrom(InputStream input) throws IOException {
            return (e) mq6.X(DEFAULT_INSTANCE, input);
        }

        public static e parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (e) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static e parseFrom(n42 input) throws IOException {
            return (e) mq6.V(DEFAULT_INSTANCE, input);
        }

        public static e parseFrom(n42 input, q75 extensionRegistry) throws IOException {
            return (e) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
        }
    }

    public static final class e0 extends mq6.e<e0, a> implements f0 {
        private static final e0 DEFAULT_INSTANCE;
        public static final int DEPRECATED_FIELD_NUMBER = 3;
        public static final int DEPRECATED_LEGACY_JSON_FIELD_CONFLICTS_FIELD_NUMBER = 11;
        public static final int FEATURES_FIELD_NUMBER = 12;
        public static final int MAP_ENTRY_FIELD_NUMBER = 7;
        public static final int MESSAGE_SET_WIRE_FORMAT_FIELD_NUMBER = 1;
        public static final int NO_STANDARD_DESCRIPTOR_ACCESSOR_FIELD_NUMBER = 2;
        private static volatile z0c<e0> PARSER = null;
        public static final int UNINTERPRETED_OPTION_FIELD_NUMBER = 999;
        private int bitField0_;
        private boolean deprecatedLegacyJsonFieldConflicts_;
        private boolean deprecated_;
        private o features_;
        private boolean mapEntry_;
        private boolean messageSetWireFormat_;
        private boolean noStandardDescriptorAccessor_;
        private byte memoizedIsInitialized = 2;
        private bx7.l<u0> uninterpretedOption_ = mq6.w();

        public static final class a extends mq6.d<e0, a> implements f0 {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllUninterpretedOption(Iterable<? extends u0> values) {
                e();
                ((e0) this.b).addAllUninterpretedOption(values);
                return this;
            }

            public a addUninterpretedOption(u0 value) {
                e();
                ((e0) this.b).addUninterpretedOption(value);
                return this;
            }

            public a clearDeprecated() {
                e();
                ((e0) this.b).clearDeprecated();
                return this;
            }

            @Deprecated
            public a clearDeprecatedLegacyJsonFieldConflicts() {
                e();
                ((e0) this.b).clearDeprecatedLegacyJsonFieldConflicts();
                return this;
            }

            public a clearFeatures() {
                e();
                ((e0) this.b).clearFeatures();
                return this;
            }

            public a clearMapEntry() {
                e();
                ((e0) this.b).clearMapEntry();
                return this;
            }

            public a clearMessageSetWireFormat() {
                e();
                ((e0) this.b).clearMessageSetWireFormat();
                return this;
            }

            public a clearNoStandardDescriptorAccessor() {
                e();
                ((e0) this.b).clearNoStandardDescriptorAccessor();
                return this;
            }

            public a clearUninterpretedOption() {
                e();
                ((e0) this.b).clearUninterpretedOption();
                return this;
            }

            @Override // l04.f0
            public boolean getDeprecated() {
                return ((e0) this.b).getDeprecated();
            }

            @Override // l04.f0
            @Deprecated
            public boolean getDeprecatedLegacyJsonFieldConflicts() {
                return ((e0) this.b).getDeprecatedLegacyJsonFieldConflicts();
            }

            @Override // l04.f0
            public o getFeatures() {
                return ((e0) this.b).getFeatures();
            }

            @Override // l04.f0
            public boolean getMapEntry() {
                return ((e0) this.b).getMapEntry();
            }

            @Override // l04.f0
            public boolean getMessageSetWireFormat() {
                return ((e0) this.b).getMessageSetWireFormat();
            }

            @Override // l04.f0
            public boolean getNoStandardDescriptorAccessor() {
                return ((e0) this.b).getNoStandardDescriptorAccessor();
            }

            @Override // l04.f0
            public u0 getUninterpretedOption(int index) {
                return ((e0) this.b).getUninterpretedOption(index);
            }

            @Override // l04.f0
            public int getUninterpretedOptionCount() {
                return ((e0) this.b).getUninterpretedOptionCount();
            }

            @Override // l04.f0
            public List<u0> getUninterpretedOptionList() {
                return Collections.unmodifiableList(((e0) this.b).getUninterpretedOptionList());
            }

            @Override // l04.f0
            public boolean hasDeprecated() {
                return ((e0) this.b).hasDeprecated();
            }

            @Override // l04.f0
            @Deprecated
            public boolean hasDeprecatedLegacyJsonFieldConflicts() {
                return ((e0) this.b).hasDeprecatedLegacyJsonFieldConflicts();
            }

            @Override // l04.f0
            public boolean hasFeatures() {
                return ((e0) this.b).hasFeatures();
            }

            @Override // l04.f0
            public boolean hasMapEntry() {
                return ((e0) this.b).hasMapEntry();
            }

            @Override // l04.f0
            public boolean hasMessageSetWireFormat() {
                return ((e0) this.b).hasMessageSetWireFormat();
            }

            @Override // l04.f0
            public boolean hasNoStandardDescriptorAccessor() {
                return ((e0) this.b).hasNoStandardDescriptorAccessor();
            }

            public a mergeFeatures(o value) {
                e();
                ((e0) this.b).mergeFeatures(value);
                return this;
            }

            public a removeUninterpretedOption(int index) {
                e();
                ((e0) this.b).removeUninterpretedOption(index);
                return this;
            }

            public a setDeprecated(boolean value) {
                e();
                ((e0) this.b).setDeprecated(value);
                return this;
            }

            @Deprecated
            public a setDeprecatedLegacyJsonFieldConflicts(boolean value) {
                e();
                ((e0) this.b).setDeprecatedLegacyJsonFieldConflicts(value);
                return this;
            }

            public a setFeatures(o value) {
                e();
                ((e0) this.b).setFeatures(value);
                return this;
            }

            public a setMapEntry(boolean value) {
                e();
                ((e0) this.b).setMapEntry(value);
                return this;
            }

            public a setMessageSetWireFormat(boolean value) {
                e();
                ((e0) this.b).setMessageSetWireFormat(value);
                return this;
            }

            public a setNoStandardDescriptorAccessor(boolean value) {
                e();
                ((e0) this.b).setNoStandardDescriptorAccessor(value);
                return this;
            }

            public a setUninterpretedOption(int index, u0 value) {
                e();
                ((e0) this.b).setUninterpretedOption(index, value);
                return this;
            }

            private a() {
                super(e0.DEFAULT_INSTANCE);
            }

            public a addUninterpretedOption(int index, u0 value) {
                e();
                ((e0) this.b).addUninterpretedOption(index, value);
                return this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a setFeatures(o.a builderForValue) {
                e();
                ((e0) this.b).setFeatures((o) builderForValue.build());
                return this;
            }

            public a setUninterpretedOption(int index, u0.a builderForValue) {
                e();
                ((e0) this.b).setUninterpretedOption(index, builderForValue.build());
                return this;
            }

            public a addUninterpretedOption(u0.a builderForValue) {
                e();
                ((e0) this.b).addUninterpretedOption(builderForValue.build());
                return this;
            }

            public a addUninterpretedOption(int index, u0.a builderForValue) {
                e();
                ((e0) this.b).addUninterpretedOption(index, builderForValue.build());
                return this;
            }
        }

        static {
            e0 e0Var = new e0();
            DEFAULT_INSTANCE = e0Var;
            mq6.g0(e0.class, e0Var);
        }

        private e0() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllUninterpretedOption(Iterable<? extends u0> values) {
            ensureUninterpretedOptionIsMutable();
            d3.a(values, this.uninterpretedOption_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addUninterpretedOption(u0 value) {
            value.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDeprecated() {
            this.bitField0_ &= -5;
            this.deprecated_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDeprecatedLegacyJsonFieldConflicts() {
            this.bitField0_ &= -17;
            this.deprecatedLegacyJsonFieldConflicts_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFeatures() {
            this.features_ = null;
            this.bitField0_ &= -33;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMapEntry() {
            this.bitField0_ &= -9;
            this.mapEntry_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMessageSetWireFormat() {
            this.bitField0_ &= -2;
            this.messageSetWireFormat_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearNoStandardDescriptorAccessor() {
            this.bitField0_ &= -3;
            this.noStandardDescriptorAccessor_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUninterpretedOption() {
            this.uninterpretedOption_ = mq6.w();
        }

        private void ensureUninterpretedOptionIsMutable() {
            bx7.l<u0> lVar = this.uninterpretedOption_;
            if (lVar.isModifiable()) {
                return;
            }
            this.uninterpretedOption_ = mq6.O(lVar);
        }

        public static e0 getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public void mergeFeatures(o value) {
            value.getClass();
            o oVar = this.features_;
            if (oVar == null || oVar == o.getDefaultInstance()) {
                this.features_ = value;
            } else {
                this.features_ = ((o.a) o.newBuilder(this.features_).mergeFrom(value)).buildPartial();
            }
            this.bitField0_ |= 32;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.m();
        }

        public static e0 parseDelimitedFrom(InputStream input) throws IOException {
            return (e0) mq6.R(DEFAULT_INSTANCE, input);
        }

        public static e0 parseFrom(ByteBuffer data) throws i18 {
            return (e0) mq6.Z(DEFAULT_INSTANCE, data);
        }

        public static z0c<e0> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeUninterpretedOption(int index) {
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeprecated(boolean value) {
            this.bitField0_ |= 4;
            this.deprecated_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeprecatedLegacyJsonFieldConflicts(boolean value) {
            this.bitField0_ |= 16;
            this.deprecatedLegacyJsonFieldConflicts_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFeatures(o value) {
            value.getClass();
            this.features_ = value;
            this.bitField0_ |= 32;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMapEntry(boolean value) {
            this.bitField0_ |= 8;
            this.mapEntry_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMessageSetWireFormat(boolean value) {
            this.bitField0_ |= 1;
            this.messageSetWireFormat_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNoStandardDescriptorAccessor(boolean value) {
            this.bitField0_ |= 2;
            this.noStandardDescriptorAccessor_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUninterpretedOption(int index, u0 value) {
            value.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.set(index, value);
        }

        @Override // l04.f0
        public boolean getDeprecated() {
            return this.deprecated_;
        }

        @Override // l04.f0
        @Deprecated
        public boolean getDeprecatedLegacyJsonFieldConflicts() {
            return this.deprecatedLegacyJsonFieldConflicts_;
        }

        @Override // l04.f0
        public o getFeatures() {
            o oVar = this.features_;
            return oVar == null ? o.getDefaultInstance() : oVar;
        }

        @Override // l04.f0
        public boolean getMapEntry() {
            return this.mapEntry_;
        }

        @Override // l04.f0
        public boolean getMessageSetWireFormat() {
            return this.messageSetWireFormat_;
        }

        @Override // l04.f0
        public boolean getNoStandardDescriptorAccessor() {
            return this.noStandardDescriptorAccessor_;
        }

        @Override // l04.f0
        public u0 getUninterpretedOption(int index) {
            return this.uninterpretedOption_.get(index);
        }

        @Override // l04.f0
        public int getUninterpretedOptionCount() {
            return this.uninterpretedOption_.size();
        }

        @Override // l04.f0
        public List<u0> getUninterpretedOptionList() {
            return this.uninterpretedOption_;
        }

        public v0 getUninterpretedOptionOrBuilder(int index) {
            return this.uninterpretedOption_.get(index);
        }

        public List<? extends v0> getUninterpretedOptionOrBuilderList() {
            return this.uninterpretedOption_;
        }

        @Override // l04.f0
        public boolean hasDeprecated() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // l04.f0
        @Deprecated
        public boolean hasDeprecatedLegacyJsonFieldConflicts() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // l04.f0
        public boolean hasFeatures() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // l04.f0
        public boolean hasMapEntry() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // l04.f0
        public boolean hasMessageSetWireFormat() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // l04.f0
        public boolean hasNoStandardDescriptorAccessor() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // defpackage.mq6
        public final Object q(mq6.i method, Object arg0, Object arg1) {
            a aVar = null;
            switch (a.a[method.ordinal()]) {
                case 1:
                    return new e0();
                case 2:
                    return new a(aVar);
                case 3:
                    return mq6.P(DEFAULT_INSTANCE, "\u0001\u0007\u0000\u0001\u0001ϧ\u0007\u0000\u0001\u0002\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0007ဇ\u0003\u000bဇ\u0004\fᐉ\u0005ϧЛ", new Object[]{"bitField0_", "messageSetWireFormat_", "noStandardDescriptorAccessor_", "deprecated_", "mapEntry_", "deprecatedLegacyJsonFieldConflicts_", "features_", "uninterpretedOption_", u0.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    z0c<e0> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (e0.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a newBuilder(e0 prototype) {
            return (a) DEFAULT_INSTANCE.n(prototype);
        }

        public static e0 parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (e0) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static e0 parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
            return (e0) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static e0 parseFrom(vi1 data) throws i18 {
            return (e0) mq6.T(DEFAULT_INSTANCE, data);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addUninterpretedOption(int index, u0 value) {
            value.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.add(index, value);
        }

        public static e0 parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
            return (e0) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static e0 parseFrom(byte[] data) throws i18 {
            return (e0) mq6.b0(DEFAULT_INSTANCE, data);
        }

        public static e0 parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
            return (e0) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static e0 parseFrom(InputStream input) throws IOException {
            return (e0) mq6.X(DEFAULT_INSTANCE, input);
        }

        public static e0 parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (e0) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static e0 parseFrom(n42 input) throws IOException {
            return (e0) mq6.V(DEFAULT_INSTANCE, input);
        }

        public static e0 parseFrom(n42 input, q75 extensionRegistry) throws IOException {
            return (e0) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
        }
    }

    public interface f extends oca {
        String getName();

        vi1 getNameBytes();

        g getOptions();

        String getReservedName(int index);

        vi1 getReservedNameBytes(int index);

        int getReservedNameCount();

        List<String> getReservedNameList();

        e.b getReservedRange(int index);

        int getReservedRangeCount();

        List<e.b> getReservedRangeList();

        i getValue(int index);

        int getValueCount();

        List<i> getValueList();

        boolean hasName();

        boolean hasOptions();
    }

    public interface f0 extends mq6.f<e0, e0.a> {
        boolean getDeprecated();

        @Deprecated
        boolean getDeprecatedLegacyJsonFieldConflicts();

        o getFeatures();

        boolean getMapEntry();

        boolean getMessageSetWireFormat();

        boolean getNoStandardDescriptorAccessor();

        u0 getUninterpretedOption(int index);

        int getUninterpretedOptionCount();

        List<u0> getUninterpretedOptionList();

        boolean hasDeprecated();

        @Deprecated
        boolean hasDeprecatedLegacyJsonFieldConflicts();

        boolean hasFeatures();

        boolean hasMapEntry();

        boolean hasMessageSetWireFormat();

        boolean hasNoStandardDescriptorAccessor();
    }

    public static final class g extends mq6.e<g, a> implements h {
        public static final int ALLOW_ALIAS_FIELD_NUMBER = 2;
        private static final g DEFAULT_INSTANCE;
        public static final int DEPRECATED_FIELD_NUMBER = 3;
        public static final int DEPRECATED_LEGACY_JSON_FIELD_CONFLICTS_FIELD_NUMBER = 6;
        public static final int FEATURES_FIELD_NUMBER = 7;
        private static volatile z0c<g> PARSER = null;
        public static final int UNINTERPRETED_OPTION_FIELD_NUMBER = 999;
        private boolean allowAlias_;
        private int bitField0_;
        private boolean deprecatedLegacyJsonFieldConflicts_;
        private boolean deprecated_;
        private o features_;
        private byte memoizedIsInitialized = 2;
        private bx7.l<u0> uninterpretedOption_ = mq6.w();

        public static final class a extends mq6.d<g, a> implements h {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllUninterpretedOption(Iterable<? extends u0> values) {
                e();
                ((g) this.b).addAllUninterpretedOption(values);
                return this;
            }

            public a addUninterpretedOption(u0 value) {
                e();
                ((g) this.b).addUninterpretedOption(value);
                return this;
            }

            public a clearAllowAlias() {
                e();
                ((g) this.b).clearAllowAlias();
                return this;
            }

            public a clearDeprecated() {
                e();
                ((g) this.b).clearDeprecated();
                return this;
            }

            @Deprecated
            public a clearDeprecatedLegacyJsonFieldConflicts() {
                e();
                ((g) this.b).clearDeprecatedLegacyJsonFieldConflicts();
                return this;
            }

            public a clearFeatures() {
                e();
                ((g) this.b).clearFeatures();
                return this;
            }

            public a clearUninterpretedOption() {
                e();
                ((g) this.b).clearUninterpretedOption();
                return this;
            }

            @Override // l04.h
            public boolean getAllowAlias() {
                return ((g) this.b).getAllowAlias();
            }

            @Override // l04.h
            public boolean getDeprecated() {
                return ((g) this.b).getDeprecated();
            }

            @Override // l04.h
            @Deprecated
            public boolean getDeprecatedLegacyJsonFieldConflicts() {
                return ((g) this.b).getDeprecatedLegacyJsonFieldConflicts();
            }

            @Override // l04.h
            public o getFeatures() {
                return ((g) this.b).getFeatures();
            }

            @Override // l04.h
            public u0 getUninterpretedOption(int index) {
                return ((g) this.b).getUninterpretedOption(index);
            }

            @Override // l04.h
            public int getUninterpretedOptionCount() {
                return ((g) this.b).getUninterpretedOptionCount();
            }

            @Override // l04.h
            public List<u0> getUninterpretedOptionList() {
                return Collections.unmodifiableList(((g) this.b).getUninterpretedOptionList());
            }

            @Override // l04.h
            public boolean hasAllowAlias() {
                return ((g) this.b).hasAllowAlias();
            }

            @Override // l04.h
            public boolean hasDeprecated() {
                return ((g) this.b).hasDeprecated();
            }

            @Override // l04.h
            @Deprecated
            public boolean hasDeprecatedLegacyJsonFieldConflicts() {
                return ((g) this.b).hasDeprecatedLegacyJsonFieldConflicts();
            }

            @Override // l04.h
            public boolean hasFeatures() {
                return ((g) this.b).hasFeatures();
            }

            public a mergeFeatures(o value) {
                e();
                ((g) this.b).mergeFeatures(value);
                return this;
            }

            public a removeUninterpretedOption(int index) {
                e();
                ((g) this.b).removeUninterpretedOption(index);
                return this;
            }

            public a setAllowAlias(boolean value) {
                e();
                ((g) this.b).setAllowAlias(value);
                return this;
            }

            public a setDeprecated(boolean value) {
                e();
                ((g) this.b).setDeprecated(value);
                return this;
            }

            @Deprecated
            public a setDeprecatedLegacyJsonFieldConflicts(boolean value) {
                e();
                ((g) this.b).setDeprecatedLegacyJsonFieldConflicts(value);
                return this;
            }

            public a setFeatures(o value) {
                e();
                ((g) this.b).setFeatures(value);
                return this;
            }

            public a setUninterpretedOption(int index, u0 value) {
                e();
                ((g) this.b).setUninterpretedOption(index, value);
                return this;
            }

            private a() {
                super(g.DEFAULT_INSTANCE);
            }

            public a addUninterpretedOption(int index, u0 value) {
                e();
                ((g) this.b).addUninterpretedOption(index, value);
                return this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a setFeatures(o.a builderForValue) {
                e();
                ((g) this.b).setFeatures((o) builderForValue.build());
                return this;
            }

            public a setUninterpretedOption(int index, u0.a builderForValue) {
                e();
                ((g) this.b).setUninterpretedOption(index, builderForValue.build());
                return this;
            }

            public a addUninterpretedOption(u0.a builderForValue) {
                e();
                ((g) this.b).addUninterpretedOption(builderForValue.build());
                return this;
            }

            public a addUninterpretedOption(int index, u0.a builderForValue) {
                e();
                ((g) this.b).addUninterpretedOption(index, builderForValue.build());
                return this;
            }
        }

        static {
            g gVar = new g();
            DEFAULT_INSTANCE = gVar;
            mq6.g0(g.class, gVar);
        }

        private g() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllUninterpretedOption(Iterable<? extends u0> values) {
            ensureUninterpretedOptionIsMutable();
            d3.a(values, this.uninterpretedOption_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addUninterpretedOption(u0 value) {
            value.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAllowAlias() {
            this.bitField0_ &= -2;
            this.allowAlias_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDeprecated() {
            this.bitField0_ &= -3;
            this.deprecated_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDeprecatedLegacyJsonFieldConflicts() {
            this.bitField0_ &= -5;
            this.deprecatedLegacyJsonFieldConflicts_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFeatures() {
            this.features_ = null;
            this.bitField0_ &= -9;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUninterpretedOption() {
            this.uninterpretedOption_ = mq6.w();
        }

        private void ensureUninterpretedOptionIsMutable() {
            bx7.l<u0> lVar = this.uninterpretedOption_;
            if (lVar.isModifiable()) {
                return;
            }
            this.uninterpretedOption_ = mq6.O(lVar);
        }

        public static g getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public void mergeFeatures(o value) {
            value.getClass();
            o oVar = this.features_;
            if (oVar == null || oVar == o.getDefaultInstance()) {
                this.features_ = value;
            } else {
                this.features_ = ((o.a) o.newBuilder(this.features_).mergeFrom(value)).buildPartial();
            }
            this.bitField0_ |= 8;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.m();
        }

        public static g parseDelimitedFrom(InputStream input) throws IOException {
            return (g) mq6.R(DEFAULT_INSTANCE, input);
        }

        public static g parseFrom(ByteBuffer data) throws i18 {
            return (g) mq6.Z(DEFAULT_INSTANCE, data);
        }

        public static z0c<g> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeUninterpretedOption(int index) {
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAllowAlias(boolean value) {
            this.bitField0_ |= 1;
            this.allowAlias_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeprecated(boolean value) {
            this.bitField0_ |= 2;
            this.deprecated_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeprecatedLegacyJsonFieldConflicts(boolean value) {
            this.bitField0_ |= 4;
            this.deprecatedLegacyJsonFieldConflicts_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFeatures(o value) {
            value.getClass();
            this.features_ = value;
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUninterpretedOption(int index, u0 value) {
            value.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.set(index, value);
        }

        @Override // l04.h
        public boolean getAllowAlias() {
            return this.allowAlias_;
        }

        @Override // l04.h
        public boolean getDeprecated() {
            return this.deprecated_;
        }

        @Override // l04.h
        @Deprecated
        public boolean getDeprecatedLegacyJsonFieldConflicts() {
            return this.deprecatedLegacyJsonFieldConflicts_;
        }

        @Override // l04.h
        public o getFeatures() {
            o oVar = this.features_;
            return oVar == null ? o.getDefaultInstance() : oVar;
        }

        @Override // l04.h
        public u0 getUninterpretedOption(int index) {
            return this.uninterpretedOption_.get(index);
        }

        @Override // l04.h
        public int getUninterpretedOptionCount() {
            return this.uninterpretedOption_.size();
        }

        @Override // l04.h
        public List<u0> getUninterpretedOptionList() {
            return this.uninterpretedOption_;
        }

        public v0 getUninterpretedOptionOrBuilder(int index) {
            return this.uninterpretedOption_.get(index);
        }

        public List<? extends v0> getUninterpretedOptionOrBuilderList() {
            return this.uninterpretedOption_;
        }

        @Override // l04.h
        public boolean hasAllowAlias() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // l04.h
        public boolean hasDeprecated() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // l04.h
        @Deprecated
        public boolean hasDeprecatedLegacyJsonFieldConflicts() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // l04.h
        public boolean hasFeatures() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // defpackage.mq6
        public final Object q(mq6.i method, Object arg0, Object arg1) {
            a aVar = null;
            switch (a.a[method.ordinal()]) {
                case 1:
                    return new g();
                case 2:
                    return new a(aVar);
                case 3:
                    return mq6.P(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0002ϧ\u0005\u0000\u0001\u0002\u0002ဇ\u0000\u0003ဇ\u0001\u0006ဇ\u0002\u0007ᐉ\u0003ϧЛ", new Object[]{"bitField0_", "allowAlias_", "deprecated_", "deprecatedLegacyJsonFieldConflicts_", "features_", "uninterpretedOption_", u0.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    z0c<g> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (g.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a newBuilder(g prototype) {
            return (a) DEFAULT_INSTANCE.n(prototype);
        }

        public static g parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (g) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static g parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
            return (g) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static g parseFrom(vi1 data) throws i18 {
            return (g) mq6.T(DEFAULT_INSTANCE, data);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addUninterpretedOption(int index, u0 value) {
            value.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.add(index, value);
        }

        public static g parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
            return (g) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static g parseFrom(byte[] data) throws i18 {
            return (g) mq6.b0(DEFAULT_INSTANCE, data);
        }

        public static g parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
            return (g) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static g parseFrom(InputStream input) throws IOException {
            return (g) mq6.X(DEFAULT_INSTANCE, input);
        }

        public static g parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (g) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static g parseFrom(n42 input) throws IOException {
            return (g) mq6.V(DEFAULT_INSTANCE, input);
        }

        public static g parseFrom(n42 input, q75 extensionRegistry) throws IOException {
            return (g) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
        }
    }

    public static final class g0 extends mq6<g0, a> implements h0 {
        public static final int CLIENT_STREAMING_FIELD_NUMBER = 5;
        private static final g0 DEFAULT_INSTANCE;
        public static final int INPUT_TYPE_FIELD_NUMBER = 2;
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int OPTIONS_FIELD_NUMBER = 4;
        public static final int OUTPUT_TYPE_FIELD_NUMBER = 3;
        private static volatile z0c<g0> PARSER = null;
        public static final int SERVER_STREAMING_FIELD_NUMBER = 6;
        private int bitField0_;
        private boolean clientStreaming_;
        private i0 options_;
        private boolean serverStreaming_;
        private byte memoizedIsInitialized = 2;
        private String name_ = "";
        private String inputType_ = "";
        private String outputType_ = "";

        public static final class a extends mq6.b<g0, a> implements h0 {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a clearClientStreaming() {
                e();
                ((g0) this.b).clearClientStreaming();
                return this;
            }

            public a clearInputType() {
                e();
                ((g0) this.b).clearInputType();
                return this;
            }

            public a clearName() {
                e();
                ((g0) this.b).clearName();
                return this;
            }

            public a clearOptions() {
                e();
                ((g0) this.b).clearOptions();
                return this;
            }

            public a clearOutputType() {
                e();
                ((g0) this.b).clearOutputType();
                return this;
            }

            public a clearServerStreaming() {
                e();
                ((g0) this.b).clearServerStreaming();
                return this;
            }

            @Override // l04.h0
            public boolean getClientStreaming() {
                return ((g0) this.b).getClientStreaming();
            }

            @Override // l04.h0
            public String getInputType() {
                return ((g0) this.b).getInputType();
            }

            @Override // l04.h0
            public vi1 getInputTypeBytes() {
                return ((g0) this.b).getInputTypeBytes();
            }

            @Override // l04.h0
            public String getName() {
                return ((g0) this.b).getName();
            }

            @Override // l04.h0
            public vi1 getNameBytes() {
                return ((g0) this.b).getNameBytes();
            }

            @Override // l04.h0
            public i0 getOptions() {
                return ((g0) this.b).getOptions();
            }

            @Override // l04.h0
            public String getOutputType() {
                return ((g0) this.b).getOutputType();
            }

            @Override // l04.h0
            public vi1 getOutputTypeBytes() {
                return ((g0) this.b).getOutputTypeBytes();
            }

            @Override // l04.h0
            public boolean getServerStreaming() {
                return ((g0) this.b).getServerStreaming();
            }

            @Override // l04.h0
            public boolean hasClientStreaming() {
                return ((g0) this.b).hasClientStreaming();
            }

            @Override // l04.h0
            public boolean hasInputType() {
                return ((g0) this.b).hasInputType();
            }

            @Override // l04.h0
            public boolean hasName() {
                return ((g0) this.b).hasName();
            }

            @Override // l04.h0
            public boolean hasOptions() {
                return ((g0) this.b).hasOptions();
            }

            @Override // l04.h0
            public boolean hasOutputType() {
                return ((g0) this.b).hasOutputType();
            }

            @Override // l04.h0
            public boolean hasServerStreaming() {
                return ((g0) this.b).hasServerStreaming();
            }

            public a mergeOptions(i0 value) {
                e();
                ((g0) this.b).mergeOptions(value);
                return this;
            }

            public a setClientStreaming(boolean value) {
                e();
                ((g0) this.b).setClientStreaming(value);
                return this;
            }

            public a setInputType(String value) {
                e();
                ((g0) this.b).setInputType(value);
                return this;
            }

            public a setInputTypeBytes(vi1 value) {
                e();
                ((g0) this.b).setInputTypeBytes(value);
                return this;
            }

            public a setName(String value) {
                e();
                ((g0) this.b).setName(value);
                return this;
            }

            public a setNameBytes(vi1 value) {
                e();
                ((g0) this.b).setNameBytes(value);
                return this;
            }

            public a setOptions(i0 value) {
                e();
                ((g0) this.b).setOptions(value);
                return this;
            }

            public a setOutputType(String value) {
                e();
                ((g0) this.b).setOutputType(value);
                return this;
            }

            public a setOutputTypeBytes(vi1 value) {
                e();
                ((g0) this.b).setOutputTypeBytes(value);
                return this;
            }

            public a setServerStreaming(boolean value) {
                e();
                ((g0) this.b).setServerStreaming(value);
                return this;
            }

            private a() {
                super(g0.DEFAULT_INSTANCE);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a setOptions(i0.a builderForValue) {
                e();
                ((g0) this.b).setOptions((i0) builderForValue.build());
                return this;
            }
        }

        static {
            g0 g0Var = new g0();
            DEFAULT_INSTANCE = g0Var;
            mq6.g0(g0.class, g0Var);
        }

        private g0() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearClientStreaming() {
            this.bitField0_ &= -17;
            this.clientStreaming_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearInputType() {
            this.bitField0_ &= -3;
            this.inputType_ = getDefaultInstance().getInputType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearName() {
            this.bitField0_ &= -2;
            this.name_ = getDefaultInstance().getName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOptions() {
            this.options_ = null;
            this.bitField0_ &= -9;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOutputType() {
            this.bitField0_ &= -5;
            this.outputType_ = getDefaultInstance().getOutputType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearServerStreaming() {
            this.bitField0_ &= -33;
            this.serverStreaming_ = false;
        }

        public static g0 getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public void mergeOptions(i0 value) {
            value.getClass();
            i0 i0Var = this.options_;
            if (i0Var == null || i0Var == i0.getDefaultInstance()) {
                this.options_ = value;
            } else {
                this.options_ = ((i0.a) i0.newBuilder(this.options_).mergeFrom(value)).buildPartial();
            }
            this.bitField0_ |= 8;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.m();
        }

        public static g0 parseDelimitedFrom(InputStream input) throws IOException {
            return (g0) mq6.R(DEFAULT_INSTANCE, input);
        }

        public static g0 parseFrom(ByteBuffer data) throws i18 {
            return (g0) mq6.Z(DEFAULT_INSTANCE, data);
        }

        public static z0c<g0> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClientStreaming(boolean value) {
            this.bitField0_ |= 16;
            this.clientStreaming_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setInputType(String value) {
            value.getClass();
            this.bitField0_ |= 2;
            this.inputType_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setInputTypeBytes(vi1 value) {
            this.inputType_ = value.toStringUtf8();
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setName(String value) {
            value.getClass();
            this.bitField0_ |= 1;
            this.name_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNameBytes(vi1 value) {
            this.name_ = value.toStringUtf8();
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOptions(i0 value) {
            value.getClass();
            this.options_ = value;
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOutputType(String value) {
            value.getClass();
            this.bitField0_ |= 4;
            this.outputType_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOutputTypeBytes(vi1 value) {
            this.outputType_ = value.toStringUtf8();
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setServerStreaming(boolean value) {
            this.bitField0_ |= 32;
            this.serverStreaming_ = value;
        }

        @Override // l04.h0
        public boolean getClientStreaming() {
            return this.clientStreaming_;
        }

        @Override // l04.h0
        public String getInputType() {
            return this.inputType_;
        }

        @Override // l04.h0
        public vi1 getInputTypeBytes() {
            return vi1.copyFromUtf8(this.inputType_);
        }

        @Override // l04.h0
        public String getName() {
            return this.name_;
        }

        @Override // l04.h0
        public vi1 getNameBytes() {
            return vi1.copyFromUtf8(this.name_);
        }

        @Override // l04.h0
        public i0 getOptions() {
            i0 i0Var = this.options_;
            return i0Var == null ? i0.getDefaultInstance() : i0Var;
        }

        @Override // l04.h0
        public String getOutputType() {
            return this.outputType_;
        }

        @Override // l04.h0
        public vi1 getOutputTypeBytes() {
            return vi1.copyFromUtf8(this.outputType_);
        }

        @Override // l04.h0
        public boolean getServerStreaming() {
            return this.serverStreaming_;
        }

        @Override // l04.h0
        public boolean hasClientStreaming() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // l04.h0
        public boolean hasInputType() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // l04.h0
        public boolean hasName() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // l04.h0
        public boolean hasOptions() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // l04.h0
        public boolean hasOutputType() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // l04.h0
        public boolean hasServerStreaming() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // defpackage.mq6
        public final Object q(mq6.i method, Object arg0, Object arg1) {
            a aVar = null;
            switch (a.a[method.ordinal()]) {
                case 1:
                    return new g0();
                case 2:
                    return new a(aVar);
                case 3:
                    return mq6.P(DEFAULT_INSTANCE, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0001\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ᐉ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"bitField0_", "name_", "inputType_", "outputType_", "options_", "clientStreaming_", "serverStreaming_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    z0c<g0> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (g0.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static a newBuilder(g0 prototype) {
            return DEFAULT_INSTANCE.n(prototype);
        }

        public static g0 parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (g0) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static g0 parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
            return (g0) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static g0 parseFrom(vi1 data) throws i18 {
            return (g0) mq6.T(DEFAULT_INSTANCE, data);
        }

        public static g0 parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
            return (g0) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static g0 parseFrom(byte[] data) throws i18 {
            return (g0) mq6.b0(DEFAULT_INSTANCE, data);
        }

        public static g0 parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
            return (g0) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static g0 parseFrom(InputStream input) throws IOException {
            return (g0) mq6.X(DEFAULT_INSTANCE, input);
        }

        public static g0 parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (g0) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static g0 parseFrom(n42 input) throws IOException {
            return (g0) mq6.V(DEFAULT_INSTANCE, input);
        }

        public static g0 parseFrom(n42 input, q75 extensionRegistry) throws IOException {
            return (g0) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
        }
    }

    public interface h extends mq6.f<g, g.a> {
        boolean getAllowAlias();

        boolean getDeprecated();

        @Deprecated
        boolean getDeprecatedLegacyJsonFieldConflicts();

        o getFeatures();

        u0 getUninterpretedOption(int index);

        int getUninterpretedOptionCount();

        List<u0> getUninterpretedOptionList();

        boolean hasAllowAlias();

        boolean hasDeprecated();

        @Deprecated
        boolean hasDeprecatedLegacyJsonFieldConflicts();

        boolean hasFeatures();
    }

    public interface h0 extends oca {
        boolean getClientStreaming();

        String getInputType();

        vi1 getInputTypeBytes();

        String getName();

        vi1 getNameBytes();

        i0 getOptions();

        String getOutputType();

        vi1 getOutputTypeBytes();

        boolean getServerStreaming();

        boolean hasClientStreaming();

        boolean hasInputType();

        boolean hasName();

        boolean hasOptions();

        boolean hasOutputType();

        boolean hasServerStreaming();
    }

    public static final class i extends mq6<i, a> implements j {
        private static final i DEFAULT_INSTANCE;
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int NUMBER_FIELD_NUMBER = 2;
        public static final int OPTIONS_FIELD_NUMBER = 3;
        private static volatile z0c<i> PARSER;
        private int bitField0_;
        private byte memoizedIsInitialized = 2;
        private String name_ = "";
        private int number_;
        private k options_;

        public static final class a extends mq6.b<i, a> implements j {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a clearName() {
                e();
                ((i) this.b).clearName();
                return this;
            }

            public a clearNumber() {
                e();
                ((i) this.b).clearNumber();
                return this;
            }

            public a clearOptions() {
                e();
                ((i) this.b).clearOptions();
                return this;
            }

            @Override // l04.j
            public String getName() {
                return ((i) this.b).getName();
            }

            @Override // l04.j
            public vi1 getNameBytes() {
                return ((i) this.b).getNameBytes();
            }

            @Override // l04.j
            public int getNumber() {
                return ((i) this.b).getNumber();
            }

            @Override // l04.j
            public k getOptions() {
                return ((i) this.b).getOptions();
            }

            @Override // l04.j
            public boolean hasName() {
                return ((i) this.b).hasName();
            }

            @Override // l04.j
            public boolean hasNumber() {
                return ((i) this.b).hasNumber();
            }

            @Override // l04.j
            public boolean hasOptions() {
                return ((i) this.b).hasOptions();
            }

            public a mergeOptions(k value) {
                e();
                ((i) this.b).mergeOptions(value);
                return this;
            }

            public a setName(String value) {
                e();
                ((i) this.b).setName(value);
                return this;
            }

            public a setNameBytes(vi1 value) {
                e();
                ((i) this.b).setNameBytes(value);
                return this;
            }

            public a setNumber(int value) {
                e();
                ((i) this.b).setNumber(value);
                return this;
            }

            public a setOptions(k value) {
                e();
                ((i) this.b).setOptions(value);
                return this;
            }

            private a() {
                super(i.DEFAULT_INSTANCE);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a setOptions(k.a builderForValue) {
                e();
                ((i) this.b).setOptions((k) builderForValue.build());
                return this;
            }
        }

        static {
            i iVar = new i();
            DEFAULT_INSTANCE = iVar;
            mq6.g0(i.class, iVar);
        }

        private i() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearName() {
            this.bitField0_ &= -2;
            this.name_ = getDefaultInstance().getName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearNumber() {
            this.bitField0_ &= -3;
            this.number_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOptions() {
            this.options_ = null;
            this.bitField0_ &= -5;
        }

        public static i getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public void mergeOptions(k value) {
            value.getClass();
            k kVar = this.options_;
            if (kVar == null || kVar == k.getDefaultInstance()) {
                this.options_ = value;
            } else {
                this.options_ = ((k.a) k.newBuilder(this.options_).mergeFrom(value)).buildPartial();
            }
            this.bitField0_ |= 4;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.m();
        }

        public static i parseDelimitedFrom(InputStream input) throws IOException {
            return (i) mq6.R(DEFAULT_INSTANCE, input);
        }

        public static i parseFrom(ByteBuffer data) throws i18 {
            return (i) mq6.Z(DEFAULT_INSTANCE, data);
        }

        public static z0c<i> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setName(String value) {
            value.getClass();
            this.bitField0_ |= 1;
            this.name_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNameBytes(vi1 value) {
            this.name_ = value.toStringUtf8();
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNumber(int value) {
            this.bitField0_ |= 2;
            this.number_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOptions(k value) {
            value.getClass();
            this.options_ = value;
            this.bitField0_ |= 4;
        }

        @Override // l04.j
        public String getName() {
            return this.name_;
        }

        @Override // l04.j
        public vi1 getNameBytes() {
            return vi1.copyFromUtf8(this.name_);
        }

        @Override // l04.j
        public int getNumber() {
            return this.number_;
        }

        @Override // l04.j
        public k getOptions() {
            k kVar = this.options_;
            return kVar == null ? k.getDefaultInstance() : kVar;
        }

        @Override // l04.j
        public boolean hasName() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // l04.j
        public boolean hasNumber() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // l04.j
        public boolean hasOptions() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // defpackage.mq6
        public final Object q(mq6.i method, Object arg0, Object arg1) {
            a aVar = null;
            switch (a.a[method.ordinal()]) {
                case 1:
                    return new i();
                case 2:
                    return new a(aVar);
                case 3:
                    return mq6.P(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ဈ\u0000\u0002င\u0001\u0003ᐉ\u0002", new Object[]{"bitField0_", "name_", "number_", "options_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    z0c<i> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (i.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static a newBuilder(i prototype) {
            return DEFAULT_INSTANCE.n(prototype);
        }

        public static i parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (i) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static i parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
            return (i) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static i parseFrom(vi1 data) throws i18 {
            return (i) mq6.T(DEFAULT_INSTANCE, data);
        }

        public static i parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
            return (i) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static i parseFrom(byte[] data) throws i18 {
            return (i) mq6.b0(DEFAULT_INSTANCE, data);
        }

        public static i parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
            return (i) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static i parseFrom(InputStream input) throws IOException {
            return (i) mq6.X(DEFAULT_INSTANCE, input);
        }

        public static i parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (i) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static i parseFrom(n42 input) throws IOException {
            return (i) mq6.V(DEFAULT_INSTANCE, input);
        }

        public static i parseFrom(n42 input, q75 extensionRegistry) throws IOException {
            return (i) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
        }
    }

    public static final class i0 extends mq6.e<i0, a> implements j0 {
        private static final i0 DEFAULT_INSTANCE;
        public static final int DEPRECATED_FIELD_NUMBER = 33;
        public static final int FEATURES_FIELD_NUMBER = 35;
        public static final int IDEMPOTENCY_LEVEL_FIELD_NUMBER = 34;
        private static volatile z0c<i0> PARSER = null;
        public static final int UNINTERPRETED_OPTION_FIELD_NUMBER = 999;
        private int bitField0_;
        private boolean deprecated_;
        private o features_;
        private int idempotencyLevel_;
        private byte memoizedIsInitialized = 2;
        private bx7.l<u0> uninterpretedOption_ = mq6.w();

        public static final class a extends mq6.d<i0, a> implements j0 {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllUninterpretedOption(Iterable<? extends u0> values) {
                e();
                ((i0) this.b).addAllUninterpretedOption(values);
                return this;
            }

            public a addUninterpretedOption(u0 value) {
                e();
                ((i0) this.b).addUninterpretedOption(value);
                return this;
            }

            public a clearDeprecated() {
                e();
                ((i0) this.b).clearDeprecated();
                return this;
            }

            public a clearFeatures() {
                e();
                ((i0) this.b).clearFeatures();
                return this;
            }

            public a clearIdempotencyLevel() {
                e();
                ((i0) this.b).clearIdempotencyLevel();
                return this;
            }

            public a clearUninterpretedOption() {
                e();
                ((i0) this.b).clearUninterpretedOption();
                return this;
            }

            @Override // l04.j0
            public boolean getDeprecated() {
                return ((i0) this.b).getDeprecated();
            }

            @Override // l04.j0
            public o getFeatures() {
                return ((i0) this.b).getFeatures();
            }

            @Override // l04.j0
            public b getIdempotencyLevel() {
                return ((i0) this.b).getIdempotencyLevel();
            }

            @Override // l04.j0
            public u0 getUninterpretedOption(int index) {
                return ((i0) this.b).getUninterpretedOption(index);
            }

            @Override // l04.j0
            public int getUninterpretedOptionCount() {
                return ((i0) this.b).getUninterpretedOptionCount();
            }

            @Override // l04.j0
            public List<u0> getUninterpretedOptionList() {
                return Collections.unmodifiableList(((i0) this.b).getUninterpretedOptionList());
            }

            @Override // l04.j0
            public boolean hasDeprecated() {
                return ((i0) this.b).hasDeprecated();
            }

            @Override // l04.j0
            public boolean hasFeatures() {
                return ((i0) this.b).hasFeatures();
            }

            @Override // l04.j0
            public boolean hasIdempotencyLevel() {
                return ((i0) this.b).hasIdempotencyLevel();
            }

            public a mergeFeatures(o value) {
                e();
                ((i0) this.b).mergeFeatures(value);
                return this;
            }

            public a removeUninterpretedOption(int index) {
                e();
                ((i0) this.b).removeUninterpretedOption(index);
                return this;
            }

            public a setDeprecated(boolean value) {
                e();
                ((i0) this.b).setDeprecated(value);
                return this;
            }

            public a setFeatures(o value) {
                e();
                ((i0) this.b).setFeatures(value);
                return this;
            }

            public a setIdempotencyLevel(b value) {
                e();
                ((i0) this.b).setIdempotencyLevel(value);
                return this;
            }

            public a setUninterpretedOption(int index, u0 value) {
                e();
                ((i0) this.b).setUninterpretedOption(index, value);
                return this;
            }

            private a() {
                super(i0.DEFAULT_INSTANCE);
            }

            public a addUninterpretedOption(int index, u0 value) {
                e();
                ((i0) this.b).addUninterpretedOption(index, value);
                return this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a setFeatures(o.a builderForValue) {
                e();
                ((i0) this.b).setFeatures((o) builderForValue.build());
                return this;
            }

            public a setUninterpretedOption(int index, u0.a builderForValue) {
                e();
                ((i0) this.b).setUninterpretedOption(index, builderForValue.build());
                return this;
            }

            public a addUninterpretedOption(u0.a builderForValue) {
                e();
                ((i0) this.b).addUninterpretedOption(builderForValue.build());
                return this;
            }

            public a addUninterpretedOption(int index, u0.a builderForValue) {
                e();
                ((i0) this.b).addUninterpretedOption(index, builderForValue.build());
                return this;
            }
        }

        public enum b implements bx7.c {
            IDEMPOTENCY_UNKNOWN(0),
            NO_SIDE_EFFECTS(1),
            IDEMPOTENT(2);

            public static final bx7.d<b> C = new a();
            public static final int e = 0;
            public static final int f = 1;
            public static final int m = 2;
            public final int a;

            public class a implements bx7.d<b> {
                @Override // bx7.d
                public b findValueByNumber(int number) {
                    return b.forNumber(number);
                }
            }

            /* JADX INFO: renamed from: l04$i0$b$b, reason: collision with other inner class name */
            public static final class C0493b implements bx7.e {
                public static final bx7.e a = new C0493b();

                private C0493b() {
                }

                @Override // bx7.e
                public boolean isInRange(int number) {
                    return b.forNumber(number) != null;
                }
            }

            b(int value) {
                this.a = value;
            }

            public static b forNumber(int value) {
                if (value == 0) {
                    return IDEMPOTENCY_UNKNOWN;
                }
                if (value == 1) {
                    return NO_SIDE_EFFECTS;
                }
                if (value != 2) {
                    return null;
                }
                return IDEMPOTENT;
            }

            public static bx7.d<b> internalGetValueMap() {
                return C;
            }

            public static bx7.e internalGetVerifier() {
                return C0493b.a;
            }

            @Override // bx7.c
            public final int getNumber() {
                return this.a;
            }

            @Deprecated
            public static b valueOf(int value) {
                return forNumber(value);
            }
        }

        static {
            i0 i0Var = new i0();
            DEFAULT_INSTANCE = i0Var;
            mq6.g0(i0.class, i0Var);
        }

        private i0() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllUninterpretedOption(Iterable<? extends u0> values) {
            ensureUninterpretedOptionIsMutable();
            d3.a(values, this.uninterpretedOption_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addUninterpretedOption(u0 value) {
            value.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDeprecated() {
            this.bitField0_ &= -2;
            this.deprecated_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFeatures() {
            this.features_ = null;
            this.bitField0_ &= -5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIdempotencyLevel() {
            this.bitField0_ &= -3;
            this.idempotencyLevel_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUninterpretedOption() {
            this.uninterpretedOption_ = mq6.w();
        }

        private void ensureUninterpretedOptionIsMutable() {
            bx7.l<u0> lVar = this.uninterpretedOption_;
            if (lVar.isModifiable()) {
                return;
            }
            this.uninterpretedOption_ = mq6.O(lVar);
        }

        public static i0 getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public void mergeFeatures(o value) {
            value.getClass();
            o oVar = this.features_;
            if (oVar == null || oVar == o.getDefaultInstance()) {
                this.features_ = value;
            } else {
                this.features_ = ((o.a) o.newBuilder(this.features_).mergeFrom(value)).buildPartial();
            }
            this.bitField0_ |= 4;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.m();
        }

        public static i0 parseDelimitedFrom(InputStream input) throws IOException {
            return (i0) mq6.R(DEFAULT_INSTANCE, input);
        }

        public static i0 parseFrom(ByteBuffer data) throws i18 {
            return (i0) mq6.Z(DEFAULT_INSTANCE, data);
        }

        public static z0c<i0> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeUninterpretedOption(int index) {
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeprecated(boolean value) {
            this.bitField0_ |= 1;
            this.deprecated_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFeatures(o value) {
            value.getClass();
            this.features_ = value;
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIdempotencyLevel(b value) {
            this.idempotencyLevel_ = value.getNumber();
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUninterpretedOption(int index, u0 value) {
            value.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.set(index, value);
        }

        @Override // l04.j0
        public boolean getDeprecated() {
            return this.deprecated_;
        }

        @Override // l04.j0
        public o getFeatures() {
            o oVar = this.features_;
            return oVar == null ? o.getDefaultInstance() : oVar;
        }

        @Override // l04.j0
        public b getIdempotencyLevel() {
            b bVarForNumber = b.forNumber(this.idempotencyLevel_);
            return bVarForNumber == null ? b.IDEMPOTENCY_UNKNOWN : bVarForNumber;
        }

        @Override // l04.j0
        public u0 getUninterpretedOption(int index) {
            return this.uninterpretedOption_.get(index);
        }

        @Override // l04.j0
        public int getUninterpretedOptionCount() {
            return this.uninterpretedOption_.size();
        }

        @Override // l04.j0
        public List<u0> getUninterpretedOptionList() {
            return this.uninterpretedOption_;
        }

        public v0 getUninterpretedOptionOrBuilder(int index) {
            return this.uninterpretedOption_.get(index);
        }

        public List<? extends v0> getUninterpretedOptionOrBuilderList() {
            return this.uninterpretedOption_;
        }

        @Override // l04.j0
        public boolean hasDeprecated() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // l04.j0
        public boolean hasFeatures() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // l04.j0
        public boolean hasIdempotencyLevel() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // defpackage.mq6
        public final Object q(mq6.i method, Object arg0, Object arg1) {
            a aVar = null;
            switch (a.a[method.ordinal()]) {
                case 1:
                    return new i0();
                case 2:
                    return new a(aVar);
                case 3:
                    return mq6.P(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001!ϧ\u0004\u0000\u0001\u0002!ဇ\u0000\"᠌\u0001#ᐉ\u0002ϧЛ", new Object[]{"bitField0_", "deprecated_", "idempotencyLevel_", b.internalGetVerifier(), "features_", "uninterpretedOption_", u0.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    z0c<i0> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (i0.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a newBuilder(i0 prototype) {
            return (a) DEFAULT_INSTANCE.n(prototype);
        }

        public static i0 parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (i0) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static i0 parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
            return (i0) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static i0 parseFrom(vi1 data) throws i18 {
            return (i0) mq6.T(DEFAULT_INSTANCE, data);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addUninterpretedOption(int index, u0 value) {
            value.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.add(index, value);
        }

        public static i0 parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
            return (i0) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static i0 parseFrom(byte[] data) throws i18 {
            return (i0) mq6.b0(DEFAULT_INSTANCE, data);
        }

        public static i0 parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
            return (i0) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static i0 parseFrom(InputStream input) throws IOException {
            return (i0) mq6.X(DEFAULT_INSTANCE, input);
        }

        public static i0 parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (i0) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static i0 parseFrom(n42 input) throws IOException {
            return (i0) mq6.V(DEFAULT_INSTANCE, input);
        }

        public static i0 parseFrom(n42 input, q75 extensionRegistry) throws IOException {
            return (i0) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
        }
    }

    public interface j extends oca {
        String getName();

        vi1 getNameBytes();

        int getNumber();

        k getOptions();

        boolean hasName();

        boolean hasNumber();

        boolean hasOptions();
    }

    public interface j0 extends mq6.f<i0, i0.a> {
        boolean getDeprecated();

        o getFeatures();

        i0.b getIdempotencyLevel();

        u0 getUninterpretedOption(int index);

        int getUninterpretedOptionCount();

        List<u0> getUninterpretedOptionList();

        boolean hasDeprecated();

        boolean hasFeatures();

        boolean hasIdempotencyLevel();
    }

    public static final class k extends mq6.e<k, a> implements l {
        public static final int DEBUG_REDACT_FIELD_NUMBER = 3;
        private static final k DEFAULT_INSTANCE;
        public static final int DEPRECATED_FIELD_NUMBER = 1;
        public static final int FEATURES_FIELD_NUMBER = 2;
        public static final int FEATURE_SUPPORT_FIELD_NUMBER = 4;
        private static volatile z0c<k> PARSER = null;
        public static final int UNINTERPRETED_OPTION_FIELD_NUMBER = 999;
        private int bitField0_;
        private boolean debugRedact_;
        private boolean deprecated_;
        private u.f featureSupport_;
        private o features_;
        private byte memoizedIsInitialized = 2;
        private bx7.l<u0> uninterpretedOption_ = mq6.w();

        public static final class a extends mq6.d<k, a> implements l {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllUninterpretedOption(Iterable<? extends u0> values) {
                e();
                ((k) this.b).addAllUninterpretedOption(values);
                return this;
            }

            public a addUninterpretedOption(u0 value) {
                e();
                ((k) this.b).addUninterpretedOption(value);
                return this;
            }

            public a clearDebugRedact() {
                e();
                ((k) this.b).clearDebugRedact();
                return this;
            }

            public a clearDeprecated() {
                e();
                ((k) this.b).clearDeprecated();
                return this;
            }

            public a clearFeatureSupport() {
                e();
                ((k) this.b).clearFeatureSupport();
                return this;
            }

            public a clearFeatures() {
                e();
                ((k) this.b).clearFeatures();
                return this;
            }

            public a clearUninterpretedOption() {
                e();
                ((k) this.b).clearUninterpretedOption();
                return this;
            }

            @Override // l04.l
            public boolean getDebugRedact() {
                return ((k) this.b).getDebugRedact();
            }

            @Override // l04.l
            public boolean getDeprecated() {
                return ((k) this.b).getDeprecated();
            }

            @Override // l04.l
            public u.f getFeatureSupport() {
                return ((k) this.b).getFeatureSupport();
            }

            @Override // l04.l
            public o getFeatures() {
                return ((k) this.b).getFeatures();
            }

            @Override // l04.l
            public u0 getUninterpretedOption(int index) {
                return ((k) this.b).getUninterpretedOption(index);
            }

            @Override // l04.l
            public int getUninterpretedOptionCount() {
                return ((k) this.b).getUninterpretedOptionCount();
            }

            @Override // l04.l
            public List<u0> getUninterpretedOptionList() {
                return Collections.unmodifiableList(((k) this.b).getUninterpretedOptionList());
            }

            @Override // l04.l
            public boolean hasDebugRedact() {
                return ((k) this.b).hasDebugRedact();
            }

            @Override // l04.l
            public boolean hasDeprecated() {
                return ((k) this.b).hasDeprecated();
            }

            @Override // l04.l
            public boolean hasFeatureSupport() {
                return ((k) this.b).hasFeatureSupport();
            }

            @Override // l04.l
            public boolean hasFeatures() {
                return ((k) this.b).hasFeatures();
            }

            public a mergeFeatureSupport(u.f value) {
                e();
                ((k) this.b).mergeFeatureSupport(value);
                return this;
            }

            public a mergeFeatures(o value) {
                e();
                ((k) this.b).mergeFeatures(value);
                return this;
            }

            public a removeUninterpretedOption(int index) {
                e();
                ((k) this.b).removeUninterpretedOption(index);
                return this;
            }

            public a setDebugRedact(boolean value) {
                e();
                ((k) this.b).setDebugRedact(value);
                return this;
            }

            public a setDeprecated(boolean value) {
                e();
                ((k) this.b).setDeprecated(value);
                return this;
            }

            public a setFeatureSupport(u.f value) {
                e();
                ((k) this.b).setFeatureSupport(value);
                return this;
            }

            public a setFeatures(o value) {
                e();
                ((k) this.b).setFeatures(value);
                return this;
            }

            public a setUninterpretedOption(int index, u0 value) {
                e();
                ((k) this.b).setUninterpretedOption(index, value);
                return this;
            }

            private a() {
                super(k.DEFAULT_INSTANCE);
            }

            public a addUninterpretedOption(int index, u0 value) {
                e();
                ((k) this.b).addUninterpretedOption(index, value);
                return this;
            }

            public a setFeatureSupport(u.f.a builderForValue) {
                e();
                ((k) this.b).setFeatureSupport(builderForValue.build());
                return this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a setFeatures(o.a builderForValue) {
                e();
                ((k) this.b).setFeatures((o) builderForValue.build());
                return this;
            }

            public a setUninterpretedOption(int index, u0.a builderForValue) {
                e();
                ((k) this.b).setUninterpretedOption(index, builderForValue.build());
                return this;
            }

            public a addUninterpretedOption(u0.a builderForValue) {
                e();
                ((k) this.b).addUninterpretedOption(builderForValue.build());
                return this;
            }

            public a addUninterpretedOption(int index, u0.a builderForValue) {
                e();
                ((k) this.b).addUninterpretedOption(index, builderForValue.build());
                return this;
            }
        }

        static {
            k kVar = new k();
            DEFAULT_INSTANCE = kVar;
            mq6.g0(k.class, kVar);
        }

        private k() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllUninterpretedOption(Iterable<? extends u0> values) {
            ensureUninterpretedOptionIsMutable();
            d3.a(values, this.uninterpretedOption_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addUninterpretedOption(u0 value) {
            value.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDebugRedact() {
            this.bitField0_ &= -5;
            this.debugRedact_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDeprecated() {
            this.bitField0_ &= -2;
            this.deprecated_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFeatureSupport() {
            this.featureSupport_ = null;
            this.bitField0_ &= -9;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFeatures() {
            this.features_ = null;
            this.bitField0_ &= -3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUninterpretedOption() {
            this.uninterpretedOption_ = mq6.w();
        }

        private void ensureUninterpretedOptionIsMutable() {
            bx7.l<u0> lVar = this.uninterpretedOption_;
            if (lVar.isModifiable()) {
                return;
            }
            this.uninterpretedOption_ = mq6.O(lVar);
        }

        public static k getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeFeatureSupport(u.f value) {
            value.getClass();
            u.f fVar = this.featureSupport_;
            if (fVar == null || fVar == u.f.getDefaultInstance()) {
                this.featureSupport_ = value;
            } else {
                this.featureSupport_ = u.f.newBuilder(this.featureSupport_).mergeFrom(value).buildPartial();
            }
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public void mergeFeatures(o value) {
            value.getClass();
            o oVar = this.features_;
            if (oVar == null || oVar == o.getDefaultInstance()) {
                this.features_ = value;
            } else {
                this.features_ = ((o.a) o.newBuilder(this.features_).mergeFrom(value)).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.m();
        }

        public static k parseDelimitedFrom(InputStream input) throws IOException {
            return (k) mq6.R(DEFAULT_INSTANCE, input);
        }

        public static k parseFrom(ByteBuffer data) throws i18 {
            return (k) mq6.Z(DEFAULT_INSTANCE, data);
        }

        public static z0c<k> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeUninterpretedOption(int index) {
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDebugRedact(boolean value) {
            this.bitField0_ |= 4;
            this.debugRedact_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeprecated(boolean value) {
            this.bitField0_ |= 1;
            this.deprecated_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFeatureSupport(u.f value) {
            value.getClass();
            this.featureSupport_ = value;
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFeatures(o value) {
            value.getClass();
            this.features_ = value;
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUninterpretedOption(int index, u0 value) {
            value.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.set(index, value);
        }

        @Override // l04.l
        public boolean getDebugRedact() {
            return this.debugRedact_;
        }

        @Override // l04.l
        public boolean getDeprecated() {
            return this.deprecated_;
        }

        @Override // l04.l
        public u.f getFeatureSupport() {
            u.f fVar = this.featureSupport_;
            return fVar == null ? u.f.getDefaultInstance() : fVar;
        }

        @Override // l04.l
        public o getFeatures() {
            o oVar = this.features_;
            return oVar == null ? o.getDefaultInstance() : oVar;
        }

        @Override // l04.l
        public u0 getUninterpretedOption(int index) {
            return this.uninterpretedOption_.get(index);
        }

        @Override // l04.l
        public int getUninterpretedOptionCount() {
            return this.uninterpretedOption_.size();
        }

        @Override // l04.l
        public List<u0> getUninterpretedOptionList() {
            return this.uninterpretedOption_;
        }

        public v0 getUninterpretedOptionOrBuilder(int index) {
            return this.uninterpretedOption_.get(index);
        }

        public List<? extends v0> getUninterpretedOptionOrBuilderList() {
            return this.uninterpretedOption_;
        }

        @Override // l04.l
        public boolean hasDebugRedact() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // l04.l
        public boolean hasDeprecated() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // l04.l
        public boolean hasFeatureSupport() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // l04.l
        public boolean hasFeatures() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // defpackage.mq6
        public final Object q(mq6.i method, Object arg0, Object arg1) {
            a aVar = null;
            switch (a.a[method.ordinal()]) {
                case 1:
                    return new k();
                case 2:
                    return new a(aVar);
                case 3:
                    return mq6.P(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001ϧ\u0005\u0000\u0001\u0002\u0001ဇ\u0000\u0002ᐉ\u0001\u0003ဇ\u0002\u0004ဉ\u0003ϧЛ", new Object[]{"bitField0_", "deprecated_", "features_", "debugRedact_", "featureSupport_", "uninterpretedOption_", u0.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    z0c<k> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (k.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a newBuilder(k prototype) {
            return (a) DEFAULT_INSTANCE.n(prototype);
        }

        public static k parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (k) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static k parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
            return (k) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static k parseFrom(vi1 data) throws i18 {
            return (k) mq6.T(DEFAULT_INSTANCE, data);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addUninterpretedOption(int index, u0 value) {
            value.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.add(index, value);
        }

        public static k parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
            return (k) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static k parseFrom(byte[] data) throws i18 {
            return (k) mq6.b0(DEFAULT_INSTANCE, data);
        }

        public static k parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
            return (k) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static k parseFrom(InputStream input) throws IOException {
            return (k) mq6.X(DEFAULT_INSTANCE, input);
        }

        public static k parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (k) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static k parseFrom(n42 input) throws IOException {
            return (k) mq6.V(DEFAULT_INSTANCE, input);
        }

        public static k parseFrom(n42 input, q75 extensionRegistry) throws IOException {
            return (k) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
        }
    }

    public static final class k0 extends mq6<k0, a> implements l0 {
        private static final k0 DEFAULT_INSTANCE;
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int OPTIONS_FIELD_NUMBER = 2;
        private static volatile z0c<k0> PARSER;
        private int bitField0_;
        private byte memoizedIsInitialized = 2;
        private String name_ = "";
        private m0 options_;

        public static final class a extends mq6.b<k0, a> implements l0 {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a clearName() {
                e();
                ((k0) this.b).clearName();
                return this;
            }

            public a clearOptions() {
                e();
                ((k0) this.b).clearOptions();
                return this;
            }

            @Override // l04.l0
            public String getName() {
                return ((k0) this.b).getName();
            }

            @Override // l04.l0
            public vi1 getNameBytes() {
                return ((k0) this.b).getNameBytes();
            }

            @Override // l04.l0
            public m0 getOptions() {
                return ((k0) this.b).getOptions();
            }

            @Override // l04.l0
            public boolean hasName() {
                return ((k0) this.b).hasName();
            }

            @Override // l04.l0
            public boolean hasOptions() {
                return ((k0) this.b).hasOptions();
            }

            public a mergeOptions(m0 value) {
                e();
                ((k0) this.b).mergeOptions(value);
                return this;
            }

            public a setName(String value) {
                e();
                ((k0) this.b).setName(value);
                return this;
            }

            public a setNameBytes(vi1 value) {
                e();
                ((k0) this.b).setNameBytes(value);
                return this;
            }

            public a setOptions(m0 value) {
                e();
                ((k0) this.b).setOptions(value);
                return this;
            }

            private a() {
                super(k0.DEFAULT_INSTANCE);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a setOptions(m0.a builderForValue) {
                e();
                ((k0) this.b).setOptions((m0) builderForValue.build());
                return this;
            }
        }

        static {
            k0 k0Var = new k0();
            DEFAULT_INSTANCE = k0Var;
            mq6.g0(k0.class, k0Var);
        }

        private k0() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearName() {
            this.bitField0_ &= -2;
            this.name_ = getDefaultInstance().getName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOptions() {
            this.options_ = null;
            this.bitField0_ &= -3;
        }

        public static k0 getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public void mergeOptions(m0 value) {
            value.getClass();
            m0 m0Var = this.options_;
            if (m0Var == null || m0Var == m0.getDefaultInstance()) {
                this.options_ = value;
            } else {
                this.options_ = ((m0.a) m0.newBuilder(this.options_).mergeFrom(value)).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.m();
        }

        public static k0 parseDelimitedFrom(InputStream input) throws IOException {
            return (k0) mq6.R(DEFAULT_INSTANCE, input);
        }

        public static k0 parseFrom(ByteBuffer data) throws i18 {
            return (k0) mq6.Z(DEFAULT_INSTANCE, data);
        }

        public static z0c<k0> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setName(String value) {
            value.getClass();
            this.bitField0_ |= 1;
            this.name_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNameBytes(vi1 value) {
            this.name_ = value.toStringUtf8();
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOptions(m0 value) {
            value.getClass();
            this.options_ = value;
            this.bitField0_ |= 2;
        }

        @Override // l04.l0
        public String getName() {
            return this.name_;
        }

        @Override // l04.l0
        public vi1 getNameBytes() {
            return vi1.copyFromUtf8(this.name_);
        }

        @Override // l04.l0
        public m0 getOptions() {
            m0 m0Var = this.options_;
            return m0Var == null ? m0.getDefaultInstance() : m0Var;
        }

        @Override // l04.l0
        public boolean hasName() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // l04.l0
        public boolean hasOptions() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // defpackage.mq6
        public final Object q(mq6.i method, Object arg0, Object arg1) {
            a aVar = null;
            switch (a.a[method.ordinal()]) {
                case 1:
                    return new k0();
                case 2:
                    return new a(aVar);
                case 3:
                    return mq6.P(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ဈ\u0000\u0002ᐉ\u0001", new Object[]{"bitField0_", "name_", "options_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    z0c<k0> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (k0.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static a newBuilder(k0 prototype) {
            return DEFAULT_INSTANCE.n(prototype);
        }

        public static k0 parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (k0) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static k0 parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
            return (k0) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static k0 parseFrom(vi1 data) throws i18 {
            return (k0) mq6.T(DEFAULT_INSTANCE, data);
        }

        public static k0 parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
            return (k0) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static k0 parseFrom(byte[] data) throws i18 {
            return (k0) mq6.b0(DEFAULT_INSTANCE, data);
        }

        public static k0 parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
            return (k0) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static k0 parseFrom(InputStream input) throws IOException {
            return (k0) mq6.X(DEFAULT_INSTANCE, input);
        }

        public static k0 parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (k0) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static k0 parseFrom(n42 input) throws IOException {
            return (k0) mq6.V(DEFAULT_INSTANCE, input);
        }

        public static k0 parseFrom(n42 input, q75 extensionRegistry) throws IOException {
            return (k0) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
        }
    }

    public interface l extends mq6.f<k, k.a> {
        boolean getDebugRedact();

        boolean getDeprecated();

        u.f getFeatureSupport();

        o getFeatures();

        u0 getUninterpretedOption(int index);

        int getUninterpretedOptionCount();

        List<u0> getUninterpretedOptionList();

        boolean hasDebugRedact();

        boolean hasDeprecated();

        boolean hasFeatureSupport();

        boolean hasFeatures();
    }

    public interface l0 extends oca {
        String getName();

        vi1 getNameBytes();

        m0 getOptions();

        boolean hasName();

        boolean hasOptions();
    }

    public static final class m extends mq6.e<m, a> implements n {
        public static final int DECLARATION_FIELD_NUMBER = 2;
        private static final m DEFAULT_INSTANCE;
        public static final int FEATURES_FIELD_NUMBER = 50;
        private static volatile z0c<m> PARSER = null;
        public static final int UNINTERPRETED_OPTION_FIELD_NUMBER = 999;
        public static final int VERIFICATION_FIELD_NUMBER = 3;
        private int bitField0_;
        private o features_;
        private byte memoizedIsInitialized = 2;
        private bx7.l<u0> uninterpretedOption_ = mq6.w();
        private bx7.l<b> declaration_ = mq6.w();
        private int verification_ = 1;

        public static final class a extends mq6.d<m, a> implements n {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllDeclaration(Iterable<? extends b> values) {
                e();
                ((m) this.b).addAllDeclaration(values);
                return this;
            }

            public a addAllUninterpretedOption(Iterable<? extends u0> values) {
                e();
                ((m) this.b).addAllUninterpretedOption(values);
                return this;
            }

            public a addDeclaration(b value) {
                e();
                ((m) this.b).addDeclaration(value);
                return this;
            }

            public a addUninterpretedOption(u0 value) {
                e();
                ((m) this.b).addUninterpretedOption(value);
                return this;
            }

            public a clearDeclaration() {
                e();
                ((m) this.b).clearDeclaration();
                return this;
            }

            public a clearFeatures() {
                e();
                ((m) this.b).clearFeatures();
                return this;
            }

            public a clearUninterpretedOption() {
                e();
                ((m) this.b).clearUninterpretedOption();
                return this;
            }

            public a clearVerification() {
                e();
                ((m) this.b).clearVerification();
                return this;
            }

            @Override // l04.n
            public b getDeclaration(int index) {
                return ((m) this.b).getDeclaration(index);
            }

            @Override // l04.n
            public int getDeclarationCount() {
                return ((m) this.b).getDeclarationCount();
            }

            @Override // l04.n
            public List<b> getDeclarationList() {
                return Collections.unmodifiableList(((m) this.b).getDeclarationList());
            }

            @Override // l04.n
            public o getFeatures() {
                return ((m) this.b).getFeatures();
            }

            @Override // l04.n
            public u0 getUninterpretedOption(int index) {
                return ((m) this.b).getUninterpretedOption(index);
            }

            @Override // l04.n
            public int getUninterpretedOptionCount() {
                return ((m) this.b).getUninterpretedOptionCount();
            }

            @Override // l04.n
            public List<u0> getUninterpretedOptionList() {
                return Collections.unmodifiableList(((m) this.b).getUninterpretedOptionList());
            }

            @Override // l04.n
            public d getVerification() {
                return ((m) this.b).getVerification();
            }

            @Override // l04.n
            public boolean hasFeatures() {
                return ((m) this.b).hasFeatures();
            }

            @Override // l04.n
            public boolean hasVerification() {
                return ((m) this.b).hasVerification();
            }

            public a mergeFeatures(o value) {
                e();
                ((m) this.b).mergeFeatures(value);
                return this;
            }

            public a removeDeclaration(int index) {
                e();
                ((m) this.b).removeDeclaration(index);
                return this;
            }

            public a removeUninterpretedOption(int index) {
                e();
                ((m) this.b).removeUninterpretedOption(index);
                return this;
            }

            public a setDeclaration(int index, b value) {
                e();
                ((m) this.b).setDeclaration(index, value);
                return this;
            }

            public a setFeatures(o value) {
                e();
                ((m) this.b).setFeatures(value);
                return this;
            }

            public a setUninterpretedOption(int index, u0 value) {
                e();
                ((m) this.b).setUninterpretedOption(index, value);
                return this;
            }

            public a setVerification(d value) {
                e();
                ((m) this.b).setVerification(value);
                return this;
            }

            private a() {
                super(m.DEFAULT_INSTANCE);
            }

            public a addDeclaration(int index, b value) {
                e();
                ((m) this.b).addDeclaration(index, value);
                return this;
            }

            public a addUninterpretedOption(int index, u0 value) {
                e();
                ((m) this.b).addUninterpretedOption(index, value);
                return this;
            }

            public a setDeclaration(int index, b.a builderForValue) {
                e();
                ((m) this.b).setDeclaration(index, builderForValue.build());
                return this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a setFeatures(o.a builderForValue) {
                e();
                ((m) this.b).setFeatures((o) builderForValue.build());
                return this;
            }

            public a setUninterpretedOption(int index, u0.a builderForValue) {
                e();
                ((m) this.b).setUninterpretedOption(index, builderForValue.build());
                return this;
            }

            public a addDeclaration(b.a builderForValue) {
                e();
                ((m) this.b).addDeclaration(builderForValue.build());
                return this;
            }

            public a addUninterpretedOption(u0.a builderForValue) {
                e();
                ((m) this.b).addUninterpretedOption(builderForValue.build());
                return this;
            }

            public a addDeclaration(int index, b.a builderForValue) {
                e();
                ((m) this.b).addDeclaration(index, builderForValue.build());
                return this;
            }

            public a addUninterpretedOption(int index, u0.a builderForValue) {
                e();
                ((m) this.b).addUninterpretedOption(index, builderForValue.build());
                return this;
            }
        }

        public static final class b extends mq6<b, a> implements c {
            private static final b DEFAULT_INSTANCE;
            public static final int FULL_NAME_FIELD_NUMBER = 2;
            public static final int NUMBER_FIELD_NUMBER = 1;
            private static volatile z0c<b> PARSER = null;
            public static final int REPEATED_FIELD_NUMBER = 6;
            public static final int RESERVED_FIELD_NUMBER = 5;
            public static final int TYPE_FIELD_NUMBER = 3;
            private int bitField0_;
            private int number_;
            private boolean repeated_;
            private boolean reserved_;
            private String fullName_ = "";
            private String type_ = "";

            public static final class a extends mq6.b<b, a> implements c {
                public /* synthetic */ a(a aVar) {
                    this();
                }

                public a clearFullName() {
                    e();
                    ((b) this.b).clearFullName();
                    return this;
                }

                public a clearNumber() {
                    e();
                    ((b) this.b).clearNumber();
                    return this;
                }

                public a clearRepeated() {
                    e();
                    ((b) this.b).clearRepeated();
                    return this;
                }

                public a clearReserved() {
                    e();
                    ((b) this.b).clearReserved();
                    return this;
                }

                public a clearType() {
                    e();
                    ((b) this.b).clearType();
                    return this;
                }

                @Override // l04.m.c
                public String getFullName() {
                    return ((b) this.b).getFullName();
                }

                @Override // l04.m.c
                public vi1 getFullNameBytes() {
                    return ((b) this.b).getFullNameBytes();
                }

                @Override // l04.m.c
                public int getNumber() {
                    return ((b) this.b).getNumber();
                }

                @Override // l04.m.c
                public boolean getRepeated() {
                    return ((b) this.b).getRepeated();
                }

                @Override // l04.m.c
                public boolean getReserved() {
                    return ((b) this.b).getReserved();
                }

                @Override // l04.m.c
                public String getType() {
                    return ((b) this.b).getType();
                }

                @Override // l04.m.c
                public vi1 getTypeBytes() {
                    return ((b) this.b).getTypeBytes();
                }

                @Override // l04.m.c
                public boolean hasFullName() {
                    return ((b) this.b).hasFullName();
                }

                @Override // l04.m.c
                public boolean hasNumber() {
                    return ((b) this.b).hasNumber();
                }

                @Override // l04.m.c
                public boolean hasRepeated() {
                    return ((b) this.b).hasRepeated();
                }

                @Override // l04.m.c
                public boolean hasReserved() {
                    return ((b) this.b).hasReserved();
                }

                @Override // l04.m.c
                public boolean hasType() {
                    return ((b) this.b).hasType();
                }

                public a setFullName(String value) {
                    e();
                    ((b) this.b).setFullName(value);
                    return this;
                }

                public a setFullNameBytes(vi1 value) {
                    e();
                    ((b) this.b).setFullNameBytes(value);
                    return this;
                }

                public a setNumber(int value) {
                    e();
                    ((b) this.b).setNumber(value);
                    return this;
                }

                public a setRepeated(boolean value) {
                    e();
                    ((b) this.b).setRepeated(value);
                    return this;
                }

                public a setReserved(boolean value) {
                    e();
                    ((b) this.b).setReserved(value);
                    return this;
                }

                public a setType(String value) {
                    e();
                    ((b) this.b).setType(value);
                    return this;
                }

                public a setTypeBytes(vi1 value) {
                    e();
                    ((b) this.b).setTypeBytes(value);
                    return this;
                }

                private a() {
                    super(b.DEFAULT_INSTANCE);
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
            public void clearFullName() {
                this.bitField0_ &= -3;
                this.fullName_ = getDefaultInstance().getFullName();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearNumber() {
                this.bitField0_ &= -2;
                this.number_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearRepeated() {
                this.bitField0_ &= -17;
                this.repeated_ = false;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearReserved() {
                this.bitField0_ &= -9;
                this.reserved_ = false;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearType() {
                this.bitField0_ &= -5;
                this.type_ = getDefaultInstance().getType();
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
            public void setFullName(String value) {
                value.getClass();
                this.bitField0_ |= 2;
                this.fullName_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setFullNameBytes(vi1 value) {
                this.fullName_ = value.toStringUtf8();
                this.bitField0_ |= 2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setNumber(int value) {
                this.bitField0_ |= 1;
                this.number_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setRepeated(boolean value) {
                this.bitField0_ |= 16;
                this.repeated_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setReserved(boolean value) {
                this.bitField0_ |= 8;
                this.reserved_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setType(String value) {
                value.getClass();
                this.bitField0_ |= 4;
                this.type_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setTypeBytes(vi1 value) {
                this.type_ = value.toStringUtf8();
                this.bitField0_ |= 4;
            }

            @Override // l04.m.c
            public String getFullName() {
                return this.fullName_;
            }

            @Override // l04.m.c
            public vi1 getFullNameBytes() {
                return vi1.copyFromUtf8(this.fullName_);
            }

            @Override // l04.m.c
            public int getNumber() {
                return this.number_;
            }

            @Override // l04.m.c
            public boolean getRepeated() {
                return this.repeated_;
            }

            @Override // l04.m.c
            public boolean getReserved() {
                return this.reserved_;
            }

            @Override // l04.m.c
            public String getType() {
                return this.type_;
            }

            @Override // l04.m.c
            public vi1 getTypeBytes() {
                return vi1.copyFromUtf8(this.type_);
            }

            @Override // l04.m.c
            public boolean hasFullName() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // l04.m.c
            public boolean hasNumber() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // l04.m.c
            public boolean hasRepeated() {
                return (this.bitField0_ & 16) != 0;
            }

            @Override // l04.m.c
            public boolean hasReserved() {
                return (this.bitField0_ & 8) != 0;
            }

            @Override // l04.m.c
            public boolean hasType() {
                return (this.bitField0_ & 4) != 0;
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
                        return mq6.P(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0005ဇ\u0003\u0006ဇ\u0004", new Object[]{"bitField0_", "number_", "fullName_", "type_", "reserved_", "repeated_"});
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
            String getFullName();

            vi1 getFullNameBytes();

            int getNumber();

            boolean getRepeated();

            boolean getReserved();

            String getType();

            vi1 getTypeBytes();

            boolean hasFullName();

            boolean hasNumber();

            boolean hasRepeated();

            boolean hasReserved();

            boolean hasType();
        }

        public enum d implements bx7.c {
            DECLARATION(0),
            UNVERIFIED(1);

            public static final int d = 0;
            public static final int e = 1;
            public static final bx7.d<d> f = new a();
            public final int a;

            public class a implements bx7.d<d> {
                @Override // bx7.d
                public d findValueByNumber(int number) {
                    return d.forNumber(number);
                }
            }

            public static final class b implements bx7.e {
                public static final bx7.e a = new b();

                private b() {
                }

                @Override // bx7.e
                public boolean isInRange(int number) {
                    return d.forNumber(number) != null;
                }
            }

            d(int value) {
                this.a = value;
            }

            public static d forNumber(int value) {
                if (value == 0) {
                    return DECLARATION;
                }
                if (value != 1) {
                    return null;
                }
                return UNVERIFIED;
            }

            public static bx7.d<d> internalGetValueMap() {
                return f;
            }

            public static bx7.e internalGetVerifier() {
                return b.a;
            }

            @Override // bx7.c
            public final int getNumber() {
                return this.a;
            }

            @Deprecated
            public static d valueOf(int value) {
                return forNumber(value);
            }
        }

        static {
            m mVar = new m();
            DEFAULT_INSTANCE = mVar;
            mq6.g0(m.class, mVar);
        }

        private m() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllDeclaration(Iterable<? extends b> values) {
            ensureDeclarationIsMutable();
            d3.a(values, this.declaration_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllUninterpretedOption(Iterable<? extends u0> values) {
            ensureUninterpretedOptionIsMutable();
            d3.a(values, this.uninterpretedOption_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addDeclaration(b value) {
            value.getClass();
            ensureDeclarationIsMutable();
            this.declaration_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addUninterpretedOption(u0 value) {
            value.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDeclaration() {
            this.declaration_ = mq6.w();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFeatures() {
            this.features_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUninterpretedOption() {
            this.uninterpretedOption_ = mq6.w();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearVerification() {
            this.bitField0_ &= -3;
            this.verification_ = 1;
        }

        private void ensureDeclarationIsMutable() {
            bx7.l<b> lVar = this.declaration_;
            if (lVar.isModifiable()) {
                return;
            }
            this.declaration_ = mq6.O(lVar);
        }

        private void ensureUninterpretedOptionIsMutable() {
            bx7.l<u0> lVar = this.uninterpretedOption_;
            if (lVar.isModifiable()) {
                return;
            }
            this.uninterpretedOption_ = mq6.O(lVar);
        }

        public static m getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public void mergeFeatures(o value) {
            value.getClass();
            o oVar = this.features_;
            if (oVar == null || oVar == o.getDefaultInstance()) {
                this.features_ = value;
            } else {
                this.features_ = ((o.a) o.newBuilder(this.features_).mergeFrom(value)).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.m();
        }

        public static m parseDelimitedFrom(InputStream input) throws IOException {
            return (m) mq6.R(DEFAULT_INSTANCE, input);
        }

        public static m parseFrom(ByteBuffer data) throws i18 {
            return (m) mq6.Z(DEFAULT_INSTANCE, data);
        }

        public static z0c<m> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeDeclaration(int index) {
            ensureDeclarationIsMutable();
            this.declaration_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeUninterpretedOption(int index) {
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeclaration(int index, b value) {
            value.getClass();
            ensureDeclarationIsMutable();
            this.declaration_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFeatures(o value) {
            value.getClass();
            this.features_ = value;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUninterpretedOption(int index, u0 value) {
            value.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVerification(d value) {
            this.verification_ = value.getNumber();
            this.bitField0_ |= 2;
        }

        @Override // l04.n
        public b getDeclaration(int index) {
            return this.declaration_.get(index);
        }

        @Override // l04.n
        public int getDeclarationCount() {
            return this.declaration_.size();
        }

        @Override // l04.n
        public List<b> getDeclarationList() {
            return this.declaration_;
        }

        public c getDeclarationOrBuilder(int index) {
            return this.declaration_.get(index);
        }

        public List<? extends c> getDeclarationOrBuilderList() {
            return this.declaration_;
        }

        @Override // l04.n
        public o getFeatures() {
            o oVar = this.features_;
            return oVar == null ? o.getDefaultInstance() : oVar;
        }

        @Override // l04.n
        public u0 getUninterpretedOption(int index) {
            return this.uninterpretedOption_.get(index);
        }

        @Override // l04.n
        public int getUninterpretedOptionCount() {
            return this.uninterpretedOption_.size();
        }

        @Override // l04.n
        public List<u0> getUninterpretedOptionList() {
            return this.uninterpretedOption_;
        }

        public v0 getUninterpretedOptionOrBuilder(int index) {
            return this.uninterpretedOption_.get(index);
        }

        public List<? extends v0> getUninterpretedOptionOrBuilderList() {
            return this.uninterpretedOption_;
        }

        @Override // l04.n
        public d getVerification() {
            d dVarForNumber = d.forNumber(this.verification_);
            return dVarForNumber == null ? d.UNVERIFIED : dVarForNumber;
        }

        @Override // l04.n
        public boolean hasFeatures() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // l04.n
        public boolean hasVerification() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // defpackage.mq6
        public final Object q(mq6.i method, Object arg0, Object arg1) {
            a aVar = null;
            switch (a.a[method.ordinal()]) {
                case 1:
                    return new m();
                case 2:
                    return new a(aVar);
                case 3:
                    return mq6.P(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0002ϧ\u0004\u0000\u0002\u0002\u0002\u001b\u0003᠌\u00012ᐉ\u0000ϧЛ", new Object[]{"bitField0_", "declaration_", b.class, "verification_", d.internalGetVerifier(), "features_", "uninterpretedOption_", u0.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    z0c<m> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (m.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a newBuilder(m prototype) {
            return (a) DEFAULT_INSTANCE.n(prototype);
        }

        public static m parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (m) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static m parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
            return (m) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static m parseFrom(vi1 data) throws i18 {
            return (m) mq6.T(DEFAULT_INSTANCE, data);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addDeclaration(int index, b value) {
            value.getClass();
            ensureDeclarationIsMutable();
            this.declaration_.add(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addUninterpretedOption(int index, u0 value) {
            value.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.add(index, value);
        }

        public static m parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
            return (m) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static m parseFrom(byte[] data) throws i18 {
            return (m) mq6.b0(DEFAULT_INSTANCE, data);
        }

        public static m parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
            return (m) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static m parseFrom(InputStream input) throws IOException {
            return (m) mq6.X(DEFAULT_INSTANCE, input);
        }

        public static m parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (m) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static m parseFrom(n42 input) throws IOException {
            return (m) mq6.V(DEFAULT_INSTANCE, input);
        }

        public static m parseFrom(n42 input, q75 extensionRegistry) throws IOException {
            return (m) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
        }
    }

    public static final class m0 extends mq6.e<m0, a> implements n0 {
        private static final m0 DEFAULT_INSTANCE;
        public static final int FEATURES_FIELD_NUMBER = 1;
        private static volatile z0c<m0> PARSER = null;
        public static final int UNINTERPRETED_OPTION_FIELD_NUMBER = 999;
        private int bitField0_;
        private o features_;
        private byte memoizedIsInitialized = 2;
        private bx7.l<u0> uninterpretedOption_ = mq6.w();

        public static final class a extends mq6.d<m0, a> implements n0 {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllUninterpretedOption(Iterable<? extends u0> values) {
                e();
                ((m0) this.b).addAllUninterpretedOption(values);
                return this;
            }

            public a addUninterpretedOption(u0 value) {
                e();
                ((m0) this.b).addUninterpretedOption(value);
                return this;
            }

            public a clearFeatures() {
                e();
                ((m0) this.b).clearFeatures();
                return this;
            }

            public a clearUninterpretedOption() {
                e();
                ((m0) this.b).clearUninterpretedOption();
                return this;
            }

            @Override // l04.n0
            public o getFeatures() {
                return ((m0) this.b).getFeatures();
            }

            @Override // l04.n0
            public u0 getUninterpretedOption(int index) {
                return ((m0) this.b).getUninterpretedOption(index);
            }

            @Override // l04.n0
            public int getUninterpretedOptionCount() {
                return ((m0) this.b).getUninterpretedOptionCount();
            }

            @Override // l04.n0
            public List<u0> getUninterpretedOptionList() {
                return Collections.unmodifiableList(((m0) this.b).getUninterpretedOptionList());
            }

            @Override // l04.n0
            public boolean hasFeatures() {
                return ((m0) this.b).hasFeatures();
            }

            public a mergeFeatures(o value) {
                e();
                ((m0) this.b).mergeFeatures(value);
                return this;
            }

            public a removeUninterpretedOption(int index) {
                e();
                ((m0) this.b).removeUninterpretedOption(index);
                return this;
            }

            public a setFeatures(o value) {
                e();
                ((m0) this.b).setFeatures(value);
                return this;
            }

            public a setUninterpretedOption(int index, u0 value) {
                e();
                ((m0) this.b).setUninterpretedOption(index, value);
                return this;
            }

            private a() {
                super(m0.DEFAULT_INSTANCE);
            }

            public a addUninterpretedOption(int index, u0 value) {
                e();
                ((m0) this.b).addUninterpretedOption(index, value);
                return this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a setFeatures(o.a builderForValue) {
                e();
                ((m0) this.b).setFeatures((o) builderForValue.build());
                return this;
            }

            public a setUninterpretedOption(int index, u0.a builderForValue) {
                e();
                ((m0) this.b).setUninterpretedOption(index, builderForValue.build());
                return this;
            }

            public a addUninterpretedOption(u0.a builderForValue) {
                e();
                ((m0) this.b).addUninterpretedOption(builderForValue.build());
                return this;
            }

            public a addUninterpretedOption(int index, u0.a builderForValue) {
                e();
                ((m0) this.b).addUninterpretedOption(index, builderForValue.build());
                return this;
            }
        }

        static {
            m0 m0Var = new m0();
            DEFAULT_INSTANCE = m0Var;
            mq6.g0(m0.class, m0Var);
        }

        private m0() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllUninterpretedOption(Iterable<? extends u0> values) {
            ensureUninterpretedOptionIsMutable();
            d3.a(values, this.uninterpretedOption_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addUninterpretedOption(u0 value) {
            value.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFeatures() {
            this.features_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUninterpretedOption() {
            this.uninterpretedOption_ = mq6.w();
        }

        private void ensureUninterpretedOptionIsMutable() {
            bx7.l<u0> lVar = this.uninterpretedOption_;
            if (lVar.isModifiable()) {
                return;
            }
            this.uninterpretedOption_ = mq6.O(lVar);
        }

        public static m0 getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public void mergeFeatures(o value) {
            value.getClass();
            o oVar = this.features_;
            if (oVar == null || oVar == o.getDefaultInstance()) {
                this.features_ = value;
            } else {
                this.features_ = ((o.a) o.newBuilder(this.features_).mergeFrom(value)).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.m();
        }

        public static m0 parseDelimitedFrom(InputStream input) throws IOException {
            return (m0) mq6.R(DEFAULT_INSTANCE, input);
        }

        public static m0 parseFrom(ByteBuffer data) throws i18 {
            return (m0) mq6.Z(DEFAULT_INSTANCE, data);
        }

        public static z0c<m0> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeUninterpretedOption(int index) {
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFeatures(o value) {
            value.getClass();
            this.features_ = value;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUninterpretedOption(int index, u0 value) {
            value.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.set(index, value);
        }

        @Override // l04.n0
        public o getFeatures() {
            o oVar = this.features_;
            return oVar == null ? o.getDefaultInstance() : oVar;
        }

        @Override // l04.n0
        public u0 getUninterpretedOption(int index) {
            return this.uninterpretedOption_.get(index);
        }

        @Override // l04.n0
        public int getUninterpretedOptionCount() {
            return this.uninterpretedOption_.size();
        }

        @Override // l04.n0
        public List<u0> getUninterpretedOptionList() {
            return this.uninterpretedOption_;
        }

        public v0 getUninterpretedOptionOrBuilder(int index) {
            return this.uninterpretedOption_.get(index);
        }

        public List<? extends v0> getUninterpretedOptionOrBuilderList() {
            return this.uninterpretedOption_;
        }

        @Override // l04.n0
        public boolean hasFeatures() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // defpackage.mq6
        public final Object q(mq6.i method, Object arg0, Object arg1) {
            a aVar = null;
            switch (a.a[method.ordinal()]) {
                case 1:
                    return new m0();
                case 2:
                    return new a(aVar);
                case 3:
                    return mq6.P(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001ϧ\u0002\u0000\u0001\u0002\u0001ᐉ\u0000ϧЛ", new Object[]{"bitField0_", "features_", "uninterpretedOption_", u0.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    z0c<m0> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (m0.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a newBuilder(m0 prototype) {
            return (a) DEFAULT_INSTANCE.n(prototype);
        }

        public static m0 parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (m0) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static m0 parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
            return (m0) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static m0 parseFrom(vi1 data) throws i18 {
            return (m0) mq6.T(DEFAULT_INSTANCE, data);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addUninterpretedOption(int index, u0 value) {
            value.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.add(index, value);
        }

        public static m0 parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
            return (m0) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static m0 parseFrom(byte[] data) throws i18 {
            return (m0) mq6.b0(DEFAULT_INSTANCE, data);
        }

        public static m0 parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
            return (m0) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static m0 parseFrom(InputStream input) throws IOException {
            return (m0) mq6.X(DEFAULT_INSTANCE, input);
        }

        public static m0 parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (m0) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static m0 parseFrom(n42 input) throws IOException {
            return (m0) mq6.V(DEFAULT_INSTANCE, input);
        }

        public static m0 parseFrom(n42 input, q75 extensionRegistry) throws IOException {
            return (m0) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
        }
    }

    public interface n extends mq6.f<m, m.a> {
        m.b getDeclaration(int index);

        int getDeclarationCount();

        List<m.b> getDeclarationList();

        o getFeatures();

        u0 getUninterpretedOption(int index);

        int getUninterpretedOptionCount();

        List<u0> getUninterpretedOptionList();

        m.d getVerification();

        boolean hasFeatures();

        boolean hasVerification();
    }

    public interface n0 extends mq6.f<m0, m0.a> {
        o getFeatures();

        u0 getUninterpretedOption(int index);

        int getUninterpretedOptionCount();

        List<u0> getUninterpretedOptionList();

        boolean hasFeatures();
    }

    public static final class o extends mq6.e<o, a> implements r {
        private static final o DEFAULT_INSTANCE;
        public static final int ENUM_TYPE_FIELD_NUMBER = 2;
        public static final int FIELD_PRESENCE_FIELD_NUMBER = 1;
        public static final int JSON_FORMAT_FIELD_NUMBER = 6;
        public static final int MESSAGE_ENCODING_FIELD_NUMBER = 5;
        private static volatile z0c<o> PARSER = null;
        public static final int REPEATED_FIELD_ENCODING_FIELD_NUMBER = 3;
        public static final int UTF8_VALIDATION_FIELD_NUMBER = 4;
        private int bitField0_;
        private int enumType_;
        private int fieldPresence_;
        private int jsonFormat_;
        private byte memoizedIsInitialized = 2;
        private int messageEncoding_;
        private int repeatedFieldEncoding_;
        private int utf8Validation_;

        public static final class a extends mq6.d<o, a> implements r {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a clearEnumType() {
                e();
                ((o) this.b).clearEnumType();
                return this;
            }

            public a clearFieldPresence() {
                e();
                ((o) this.b).clearFieldPresence();
                return this;
            }

            public a clearJsonFormat() {
                e();
                ((o) this.b).clearJsonFormat();
                return this;
            }

            public a clearMessageEncoding() {
                e();
                ((o) this.b).clearMessageEncoding();
                return this;
            }

            public a clearRepeatedFieldEncoding() {
                e();
                ((o) this.b).clearRepeatedFieldEncoding();
                return this;
            }

            public a clearUtf8Validation() {
                e();
                ((o) this.b).clearUtf8Validation();
                return this;
            }

            @Override // l04.r
            public b getEnumType() {
                return ((o) this.b).getEnumType();
            }

            @Override // l04.r
            public c getFieldPresence() {
                return ((o) this.b).getFieldPresence();
            }

            @Override // l04.r
            public d getJsonFormat() {
                return ((o) this.b).getJsonFormat();
            }

            @Override // l04.r
            public e getMessageEncoding() {
                return ((o) this.b).getMessageEncoding();
            }

            @Override // l04.r
            public f getRepeatedFieldEncoding() {
                return ((o) this.b).getRepeatedFieldEncoding();
            }

            @Override // l04.r
            public g getUtf8Validation() {
                return ((o) this.b).getUtf8Validation();
            }

            @Override // l04.r
            public boolean hasEnumType() {
                return ((o) this.b).hasEnumType();
            }

            @Override // l04.r
            public boolean hasFieldPresence() {
                return ((o) this.b).hasFieldPresence();
            }

            @Override // l04.r
            public boolean hasJsonFormat() {
                return ((o) this.b).hasJsonFormat();
            }

            @Override // l04.r
            public boolean hasMessageEncoding() {
                return ((o) this.b).hasMessageEncoding();
            }

            @Override // l04.r
            public boolean hasRepeatedFieldEncoding() {
                return ((o) this.b).hasRepeatedFieldEncoding();
            }

            @Override // l04.r
            public boolean hasUtf8Validation() {
                return ((o) this.b).hasUtf8Validation();
            }

            public a setEnumType(b value) {
                e();
                ((o) this.b).setEnumType(value);
                return this;
            }

            public a setFieldPresence(c value) {
                e();
                ((o) this.b).setFieldPresence(value);
                return this;
            }

            public a setJsonFormat(d value) {
                e();
                ((o) this.b).setJsonFormat(value);
                return this;
            }

            public a setMessageEncoding(e value) {
                e();
                ((o) this.b).setMessageEncoding(value);
                return this;
            }

            public a setRepeatedFieldEncoding(f value) {
                e();
                ((o) this.b).setRepeatedFieldEncoding(value);
                return this;
            }

            public a setUtf8Validation(g value) {
                e();
                ((o) this.b).setUtf8Validation(value);
                return this;
            }

            private a() {
                super(o.DEFAULT_INSTANCE);
            }
        }

        public enum b implements bx7.c {
            ENUM_TYPE_UNKNOWN(0),
            OPEN(1),
            CLOSED(2);

            public static final bx7.d<b> C = new a();
            public static final int e = 0;
            public static final int f = 1;
            public static final int m = 2;
            public final int a;

            public class a implements bx7.d<b> {
                @Override // bx7.d
                public b findValueByNumber(int number) {
                    return b.forNumber(number);
                }
            }

            /* JADX INFO: renamed from: l04$o$b$b, reason: collision with other inner class name */
            public static final class C0494b implements bx7.e {
                public static final bx7.e a = new C0494b();

                private C0494b() {
                }

                @Override // bx7.e
                public boolean isInRange(int number) {
                    return b.forNumber(number) != null;
                }
            }

            b(int value) {
                this.a = value;
            }

            public static b forNumber(int value) {
                if (value == 0) {
                    return ENUM_TYPE_UNKNOWN;
                }
                if (value == 1) {
                    return OPEN;
                }
                if (value != 2) {
                    return null;
                }
                return CLOSED;
            }

            public static bx7.d<b> internalGetValueMap() {
                return C;
            }

            public static bx7.e internalGetVerifier() {
                return C0494b.a;
            }

            @Override // bx7.c
            public final int getNumber() {
                return this.a;
            }

            @Deprecated
            public static b valueOf(int value) {
                return forNumber(value);
            }
        }

        public enum c implements bx7.c {
            FIELD_PRESENCE_UNKNOWN(0),
            EXPLICIT(1),
            IMPLICIT(2),
            LEGACY_REQUIRED(3);

            public static final int C = 2;
            public static final int F = 3;
            public static final bx7.d<c> H = new a();
            public static final int f = 0;
            public static final int m = 1;
            public final int a;

            public class a implements bx7.d<c> {
                @Override // bx7.d
                public c findValueByNumber(int number) {
                    return c.forNumber(number);
                }
            }

            public static final class b implements bx7.e {
                public static final bx7.e a = new b();

                private b() {
                }

                @Override // bx7.e
                public boolean isInRange(int number) {
                    return c.forNumber(number) != null;
                }
            }

            c(int value) {
                this.a = value;
            }

            public static c forNumber(int value) {
                if (value == 0) {
                    return FIELD_PRESENCE_UNKNOWN;
                }
                if (value == 1) {
                    return EXPLICIT;
                }
                if (value == 2) {
                    return IMPLICIT;
                }
                if (value != 3) {
                    return null;
                }
                return LEGACY_REQUIRED;
            }

            public static bx7.d<c> internalGetValueMap() {
                return H;
            }

            public static bx7.e internalGetVerifier() {
                return b.a;
            }

            @Override // bx7.c
            public final int getNumber() {
                return this.a;
            }

            @Deprecated
            public static c valueOf(int value) {
                return forNumber(value);
            }
        }

        public enum d implements bx7.c {
            JSON_FORMAT_UNKNOWN(0),
            ALLOW(1),
            LEGACY_BEST_EFFORT(2);

            public static final bx7.d<d> C = new a();
            public static final int e = 0;
            public static final int f = 1;
            public static final int m = 2;
            public final int a;

            public class a implements bx7.d<d> {
                @Override // bx7.d
                public d findValueByNumber(int number) {
                    return d.forNumber(number);
                }
            }

            public static final class b implements bx7.e {
                public static final bx7.e a = new b();

                private b() {
                }

                @Override // bx7.e
                public boolean isInRange(int number) {
                    return d.forNumber(number) != null;
                }
            }

            d(int value) {
                this.a = value;
            }

            public static d forNumber(int value) {
                if (value == 0) {
                    return JSON_FORMAT_UNKNOWN;
                }
                if (value == 1) {
                    return ALLOW;
                }
                if (value != 2) {
                    return null;
                }
                return LEGACY_BEST_EFFORT;
            }

            public static bx7.d<d> internalGetValueMap() {
                return C;
            }

            public static bx7.e internalGetVerifier() {
                return b.a;
            }

            @Override // bx7.c
            public final int getNumber() {
                return this.a;
            }

            @Deprecated
            public static d valueOf(int value) {
                return forNumber(value);
            }
        }

        public enum e implements bx7.c {
            MESSAGE_ENCODING_UNKNOWN(0),
            LENGTH_PREFIXED(1),
            DELIMITED(2);

            public static final bx7.d<e> C = new a();
            public static final int e = 0;
            public static final int f = 1;
            public static final int m = 2;
            public final int a;

            public class a implements bx7.d<e> {
                @Override // bx7.d
                public e findValueByNumber(int number) {
                    return e.forNumber(number);
                }
            }

            public static final class b implements bx7.e {
                public static final bx7.e a = new b();

                private b() {
                }

                @Override // bx7.e
                public boolean isInRange(int number) {
                    return e.forNumber(number) != null;
                }
            }

            e(int value) {
                this.a = value;
            }

            public static e forNumber(int value) {
                if (value == 0) {
                    return MESSAGE_ENCODING_UNKNOWN;
                }
                if (value == 1) {
                    return LENGTH_PREFIXED;
                }
                if (value != 2) {
                    return null;
                }
                return DELIMITED;
            }

            public static bx7.d<e> internalGetValueMap() {
                return C;
            }

            public static bx7.e internalGetVerifier() {
                return b.a;
            }

            @Override // bx7.c
            public final int getNumber() {
                return this.a;
            }

            @Deprecated
            public static e valueOf(int value) {
                return forNumber(value);
            }
        }

        public enum f implements bx7.c {
            REPEATED_FIELD_ENCODING_UNKNOWN(0),
            PACKED(1),
            EXPANDED(2);

            public static final bx7.d<f> C = new a();
            public static final int e = 0;
            public static final int f = 1;
            public static final int m = 2;
            public final int a;

            public class a implements bx7.d<f> {
                @Override // bx7.d
                public f findValueByNumber(int number) {
                    return f.forNumber(number);
                }
            }

            public static final class b implements bx7.e {
                public static final bx7.e a = new b();

                private b() {
                }

                @Override // bx7.e
                public boolean isInRange(int number) {
                    return f.forNumber(number) != null;
                }
            }

            f(int value) {
                this.a = value;
            }

            public static f forNumber(int value) {
                if (value == 0) {
                    return REPEATED_FIELD_ENCODING_UNKNOWN;
                }
                if (value == 1) {
                    return PACKED;
                }
                if (value != 2) {
                    return null;
                }
                return EXPANDED;
            }

            public static bx7.d<f> internalGetValueMap() {
                return C;
            }

            public static bx7.e internalGetVerifier() {
                return b.a;
            }

            @Override // bx7.c
            public final int getNumber() {
                return this.a;
            }

            @Deprecated
            public static f valueOf(int value) {
                return forNumber(value);
            }
        }

        public enum g implements bx7.c {
            UTF8_VALIDATION_UNKNOWN(0),
            VERIFY(2),
            NONE(3);

            public static final bx7.d<g> C = new a();
            public static final int e = 0;
            public static final int f = 2;
            public static final int m = 3;
            public final int a;

            public class a implements bx7.d<g> {
                @Override // bx7.d
                public g findValueByNumber(int number) {
                    return g.forNumber(number);
                }
            }

            public static final class b implements bx7.e {
                public static final bx7.e a = new b();

                private b() {
                }

                @Override // bx7.e
                public boolean isInRange(int number) {
                    return g.forNumber(number) != null;
                }
            }

            g(int value) {
                this.a = value;
            }

            public static g forNumber(int value) {
                if (value == 0) {
                    return UTF8_VALIDATION_UNKNOWN;
                }
                if (value == 2) {
                    return VERIFY;
                }
                if (value != 3) {
                    return null;
                }
                return NONE;
            }

            public static bx7.d<g> internalGetValueMap() {
                return C;
            }

            public static bx7.e internalGetVerifier() {
                return b.a;
            }

            @Override // bx7.c
            public final int getNumber() {
                return this.a;
            }

            @Deprecated
            public static g valueOf(int value) {
                return forNumber(value);
            }
        }

        static {
            o oVar = new o();
            DEFAULT_INSTANCE = oVar;
            mq6.g0(o.class, oVar);
        }

        private o() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEnumType() {
            this.bitField0_ &= -3;
            this.enumType_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFieldPresence() {
            this.bitField0_ &= -2;
            this.fieldPresence_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearJsonFormat() {
            this.bitField0_ &= -33;
            this.jsonFormat_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMessageEncoding() {
            this.bitField0_ &= -17;
            this.messageEncoding_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRepeatedFieldEncoding() {
            this.bitField0_ &= -5;
            this.repeatedFieldEncoding_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUtf8Validation() {
            this.bitField0_ &= -9;
            this.utf8Validation_ = 0;
        }

        public static o getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.m();
        }

        public static o parseDelimitedFrom(InputStream input) throws IOException {
            return (o) mq6.R(DEFAULT_INSTANCE, input);
        }

        public static o parseFrom(ByteBuffer data) throws i18 {
            return (o) mq6.Z(DEFAULT_INSTANCE, data);
        }

        public static z0c<o> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEnumType(b value) {
            this.enumType_ = value.getNumber();
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFieldPresence(c value) {
            this.fieldPresence_ = value.getNumber();
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setJsonFormat(d value) {
            this.jsonFormat_ = value.getNumber();
            this.bitField0_ |= 32;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMessageEncoding(e value) {
            this.messageEncoding_ = value.getNumber();
            this.bitField0_ |= 16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRepeatedFieldEncoding(f value) {
            this.repeatedFieldEncoding_ = value.getNumber();
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUtf8Validation(g value) {
            this.utf8Validation_ = value.getNumber();
            this.bitField0_ |= 8;
        }

        @Override // l04.r
        public b getEnumType() {
            b bVarForNumber = b.forNumber(this.enumType_);
            return bVarForNumber == null ? b.ENUM_TYPE_UNKNOWN : bVarForNumber;
        }

        @Override // l04.r
        public c getFieldPresence() {
            c cVarForNumber = c.forNumber(this.fieldPresence_);
            return cVarForNumber == null ? c.FIELD_PRESENCE_UNKNOWN : cVarForNumber;
        }

        @Override // l04.r
        public d getJsonFormat() {
            d dVarForNumber = d.forNumber(this.jsonFormat_);
            return dVarForNumber == null ? d.JSON_FORMAT_UNKNOWN : dVarForNumber;
        }

        @Override // l04.r
        public e getMessageEncoding() {
            e eVarForNumber = e.forNumber(this.messageEncoding_);
            return eVarForNumber == null ? e.MESSAGE_ENCODING_UNKNOWN : eVarForNumber;
        }

        @Override // l04.r
        public f getRepeatedFieldEncoding() {
            f fVarForNumber = f.forNumber(this.repeatedFieldEncoding_);
            return fVarForNumber == null ? f.REPEATED_FIELD_ENCODING_UNKNOWN : fVarForNumber;
        }

        @Override // l04.r
        public g getUtf8Validation() {
            g gVarForNumber = g.forNumber(this.utf8Validation_);
            return gVarForNumber == null ? g.UTF8_VALIDATION_UNKNOWN : gVarForNumber;
        }

        @Override // l04.r
        public boolean hasEnumType() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // l04.r
        public boolean hasFieldPresence() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // l04.r
        public boolean hasJsonFormat() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // l04.r
        public boolean hasMessageEncoding() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // l04.r
        public boolean hasRepeatedFieldEncoding() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // l04.r
        public boolean hasUtf8Validation() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // defpackage.mq6
        public final Object q(mq6.i method, Object arg0, Object arg1) {
            a aVar = null;
            switch (a.a[method.ordinal()]) {
                case 1:
                    return new o();
                case 2:
                    return new a(aVar);
                case 3:
                    return mq6.P(DEFAULT_INSTANCE, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004᠌\u0003\u0005᠌\u0004\u0006᠌\u0005", new Object[]{"bitField0_", "fieldPresence_", c.internalGetVerifier(), "enumType_", b.internalGetVerifier(), "repeatedFieldEncoding_", f.internalGetVerifier(), "utf8Validation_", g.internalGetVerifier(), "messageEncoding_", e.internalGetVerifier(), "jsonFormat_", d.internalGetVerifier()});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    z0c<o> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (o.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a newBuilder(o prototype) {
            return (a) DEFAULT_INSTANCE.n(prototype);
        }

        public static o parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (o) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static o parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
            return (o) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static o parseFrom(vi1 data) throws i18 {
            return (o) mq6.T(DEFAULT_INSTANCE, data);
        }

        public static o parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
            return (o) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static o parseFrom(byte[] data) throws i18 {
            return (o) mq6.b0(DEFAULT_INSTANCE, data);
        }

        public static o parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
            return (o) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static o parseFrom(InputStream input) throws IOException {
            return (o) mq6.X(DEFAULT_INSTANCE, input);
        }

        public static o parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (o) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static o parseFrom(n42 input) throws IOException {
            return (o) mq6.V(DEFAULT_INSTANCE, input);
        }

        public static o parseFrom(n42 input, q75 extensionRegistry) throws IOException {
            return (o) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
        }
    }

    public static final class o0 extends mq6<o0, a> implements p0 {
        private static final o0 DEFAULT_INSTANCE;
        public static final int METHOD_FIELD_NUMBER = 2;
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int OPTIONS_FIELD_NUMBER = 3;
        private static volatile z0c<o0> PARSER;
        private int bitField0_;
        private q0 options_;
        private byte memoizedIsInitialized = 2;
        private String name_ = "";
        private bx7.l<g0> method_ = mq6.w();

        public static final class a extends mq6.b<o0, a> implements p0 {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllMethod(Iterable<? extends g0> values) {
                e();
                ((o0) this.b).addAllMethod(values);
                return this;
            }

            public a addMethod(g0 value) {
                e();
                ((o0) this.b).addMethod(value);
                return this;
            }

            public a clearMethod() {
                e();
                ((o0) this.b).clearMethod();
                return this;
            }

            public a clearName() {
                e();
                ((o0) this.b).clearName();
                return this;
            }

            public a clearOptions() {
                e();
                ((o0) this.b).clearOptions();
                return this;
            }

            @Override // l04.p0
            public g0 getMethod(int index) {
                return ((o0) this.b).getMethod(index);
            }

            @Override // l04.p0
            public int getMethodCount() {
                return ((o0) this.b).getMethodCount();
            }

            @Override // l04.p0
            public List<g0> getMethodList() {
                return Collections.unmodifiableList(((o0) this.b).getMethodList());
            }

            @Override // l04.p0
            public String getName() {
                return ((o0) this.b).getName();
            }

            @Override // l04.p0
            public vi1 getNameBytes() {
                return ((o0) this.b).getNameBytes();
            }

            @Override // l04.p0
            public q0 getOptions() {
                return ((o0) this.b).getOptions();
            }

            @Override // l04.p0
            public boolean hasName() {
                return ((o0) this.b).hasName();
            }

            @Override // l04.p0
            public boolean hasOptions() {
                return ((o0) this.b).hasOptions();
            }

            public a mergeOptions(q0 value) {
                e();
                ((o0) this.b).mergeOptions(value);
                return this;
            }

            public a removeMethod(int index) {
                e();
                ((o0) this.b).removeMethod(index);
                return this;
            }

            public a setMethod(int index, g0 value) {
                e();
                ((o0) this.b).setMethod(index, value);
                return this;
            }

            public a setName(String value) {
                e();
                ((o0) this.b).setName(value);
                return this;
            }

            public a setNameBytes(vi1 value) {
                e();
                ((o0) this.b).setNameBytes(value);
                return this;
            }

            public a setOptions(q0 value) {
                e();
                ((o0) this.b).setOptions(value);
                return this;
            }

            private a() {
                super(o0.DEFAULT_INSTANCE);
            }

            public a addMethod(int index, g0 value) {
                e();
                ((o0) this.b).addMethod(index, value);
                return this;
            }

            public a setMethod(int index, g0.a builderForValue) {
                e();
                ((o0) this.b).setMethod(index, builderForValue.build());
                return this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a setOptions(q0.a builderForValue) {
                e();
                ((o0) this.b).setOptions((q0) builderForValue.build());
                return this;
            }

            public a addMethod(g0.a builderForValue) {
                e();
                ((o0) this.b).addMethod(builderForValue.build());
                return this;
            }

            public a addMethod(int index, g0.a builderForValue) {
                e();
                ((o0) this.b).addMethod(index, builderForValue.build());
                return this;
            }
        }

        static {
            o0 o0Var = new o0();
            DEFAULT_INSTANCE = o0Var;
            mq6.g0(o0.class, o0Var);
        }

        private o0() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllMethod(Iterable<? extends g0> values) {
            ensureMethodIsMutable();
            d3.a(values, this.method_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addMethod(g0 value) {
            value.getClass();
            ensureMethodIsMutable();
            this.method_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMethod() {
            this.method_ = mq6.w();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearName() {
            this.bitField0_ &= -2;
            this.name_ = getDefaultInstance().getName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOptions() {
            this.options_ = null;
            this.bitField0_ &= -3;
        }

        private void ensureMethodIsMutable() {
            bx7.l<g0> lVar = this.method_;
            if (lVar.isModifiable()) {
                return;
            }
            this.method_ = mq6.O(lVar);
        }

        public static o0 getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public void mergeOptions(q0 value) {
            value.getClass();
            q0 q0Var = this.options_;
            if (q0Var == null || q0Var == q0.getDefaultInstance()) {
                this.options_ = value;
            } else {
                this.options_ = ((q0.a) q0.newBuilder(this.options_).mergeFrom(value)).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.m();
        }

        public static o0 parseDelimitedFrom(InputStream input) throws IOException {
            return (o0) mq6.R(DEFAULT_INSTANCE, input);
        }

        public static o0 parseFrom(ByteBuffer data) throws i18 {
            return (o0) mq6.Z(DEFAULT_INSTANCE, data);
        }

        public static z0c<o0> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeMethod(int index) {
            ensureMethodIsMutable();
            this.method_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMethod(int index, g0 value) {
            value.getClass();
            ensureMethodIsMutable();
            this.method_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setName(String value) {
            value.getClass();
            this.bitField0_ |= 1;
            this.name_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNameBytes(vi1 value) {
            this.name_ = value.toStringUtf8();
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOptions(q0 value) {
            value.getClass();
            this.options_ = value;
            this.bitField0_ |= 2;
        }

        @Override // l04.p0
        public g0 getMethod(int index) {
            return this.method_.get(index);
        }

        @Override // l04.p0
        public int getMethodCount() {
            return this.method_.size();
        }

        @Override // l04.p0
        public List<g0> getMethodList() {
            return this.method_;
        }

        public h0 getMethodOrBuilder(int index) {
            return this.method_.get(index);
        }

        public List<? extends h0> getMethodOrBuilderList() {
            return this.method_;
        }

        @Override // l04.p0
        public String getName() {
            return this.name_;
        }

        @Override // l04.p0
        public vi1 getNameBytes() {
            return vi1.copyFromUtf8(this.name_);
        }

        @Override // l04.p0
        public q0 getOptions() {
            q0 q0Var = this.options_;
            return q0Var == null ? q0.getDefaultInstance() : q0Var;
        }

        @Override // l04.p0
        public boolean hasName() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // l04.p0
        public boolean hasOptions() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // defpackage.mq6
        public final Object q(mq6.i method, Object arg0, Object arg1) {
            a aVar = null;
            switch (a.a[method.ordinal()]) {
                case 1:
                    return new o0();
                case 2:
                    return new a(aVar);
                case 3:
                    return mq6.P(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0002\u0001ဈ\u0000\u0002Л\u0003ᐉ\u0001", new Object[]{"bitField0_", "name_", "method_", g0.class, "options_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    z0c<o0> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (o0.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static a newBuilder(o0 prototype) {
            return DEFAULT_INSTANCE.n(prototype);
        }

        public static o0 parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (o0) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static o0 parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
            return (o0) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static o0 parseFrom(vi1 data) throws i18 {
            return (o0) mq6.T(DEFAULT_INSTANCE, data);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addMethod(int index, g0 value) {
            value.getClass();
            ensureMethodIsMutable();
            this.method_.add(index, value);
        }

        public static o0 parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
            return (o0) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static o0 parseFrom(byte[] data) throws i18 {
            return (o0) mq6.b0(DEFAULT_INSTANCE, data);
        }

        public static o0 parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
            return (o0) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static o0 parseFrom(InputStream input) throws IOException {
            return (o0) mq6.X(DEFAULT_INSTANCE, input);
        }

        public static o0 parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (o0) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static o0 parseFrom(n42 input) throws IOException {
            return (o0) mq6.V(DEFAULT_INSTANCE, input);
        }

        public static o0 parseFrom(n42 input, q75 extensionRegistry) throws IOException {
            return (o0) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
        }
    }

    public static final class p extends mq6<p, a> implements q {
        public static final int DEFAULTS_FIELD_NUMBER = 1;
        private static final p DEFAULT_INSTANCE;
        public static final int MAXIMUM_EDITION_FIELD_NUMBER = 5;
        public static final int MINIMUM_EDITION_FIELD_NUMBER = 4;
        private static volatile z0c<p> PARSER;
        private int bitField0_;
        private int maximumEdition_;
        private int minimumEdition_;
        private byte memoizedIsInitialized = 2;
        private bx7.l<b> defaults_ = mq6.w();

        public static final class a extends mq6.b<p, a> implements q {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllDefaults(Iterable<? extends b> values) {
                e();
                ((p) this.b).addAllDefaults(values);
                return this;
            }

            public a addDefaults(b value) {
                e();
                ((p) this.b).addDefaults(value);
                return this;
            }

            public a clearDefaults() {
                e();
                ((p) this.b).clearDefaults();
                return this;
            }

            public a clearMaximumEdition() {
                e();
                ((p) this.b).clearMaximumEdition();
                return this;
            }

            public a clearMinimumEdition() {
                e();
                ((p) this.b).clearMinimumEdition();
                return this;
            }

            @Override // l04.q
            public b getDefaults(int index) {
                return ((p) this.b).getDefaults(index);
            }

            @Override // l04.q
            public int getDefaultsCount() {
                return ((p) this.b).getDefaultsCount();
            }

            @Override // l04.q
            public List<b> getDefaultsList() {
                return Collections.unmodifiableList(((p) this.b).getDefaultsList());
            }

            @Override // l04.q
            public d getMaximumEdition() {
                return ((p) this.b).getMaximumEdition();
            }

            @Override // l04.q
            public d getMinimumEdition() {
                return ((p) this.b).getMinimumEdition();
            }

            @Override // l04.q
            public boolean hasMaximumEdition() {
                return ((p) this.b).hasMaximumEdition();
            }

            @Override // l04.q
            public boolean hasMinimumEdition() {
                return ((p) this.b).hasMinimumEdition();
            }

            public a removeDefaults(int index) {
                e();
                ((p) this.b).removeDefaults(index);
                return this;
            }

            public a setDefaults(int index, b value) {
                e();
                ((p) this.b).setDefaults(index, value);
                return this;
            }

            public a setMaximumEdition(d value) {
                e();
                ((p) this.b).setMaximumEdition(value);
                return this;
            }

            public a setMinimumEdition(d value) {
                e();
                ((p) this.b).setMinimumEdition(value);
                return this;
            }

            private a() {
                super(p.DEFAULT_INSTANCE);
            }

            public a addDefaults(int index, b value) {
                e();
                ((p) this.b).addDefaults(index, value);
                return this;
            }

            public a setDefaults(int index, b.a builderForValue) {
                e();
                ((p) this.b).setDefaults(index, builderForValue.build());
                return this;
            }

            public a addDefaults(b.a builderForValue) {
                e();
                ((p) this.b).addDefaults(builderForValue.build());
                return this;
            }

            public a addDefaults(int index, b.a builderForValue) {
                e();
                ((p) this.b).addDefaults(index, builderForValue.build());
                return this;
            }
        }

        public static final class b extends mq6<b, a> implements c {
            private static final b DEFAULT_INSTANCE;
            public static final int EDITION_FIELD_NUMBER = 3;
            public static final int FIXED_FEATURES_FIELD_NUMBER = 5;
            public static final int OVERRIDABLE_FEATURES_FIELD_NUMBER = 4;
            private static volatile z0c<b> PARSER;
            private int bitField0_;
            private int edition_;
            private o fixedFeatures_;
            private byte memoizedIsInitialized = 2;
            private o overridableFeatures_;

            public static final class a extends mq6.b<b, a> implements c {
                public /* synthetic */ a(a aVar) {
                    this();
                }

                public a clearEdition() {
                    e();
                    ((b) this.b).clearEdition();
                    return this;
                }

                public a clearFixedFeatures() {
                    e();
                    ((b) this.b).clearFixedFeatures();
                    return this;
                }

                public a clearOverridableFeatures() {
                    e();
                    ((b) this.b).clearOverridableFeatures();
                    return this;
                }

                @Override // l04.p.c
                public d getEdition() {
                    return ((b) this.b).getEdition();
                }

                @Override // l04.p.c
                public o getFixedFeatures() {
                    return ((b) this.b).getFixedFeatures();
                }

                @Override // l04.p.c
                public o getOverridableFeatures() {
                    return ((b) this.b).getOverridableFeatures();
                }

                @Override // l04.p.c
                public boolean hasEdition() {
                    return ((b) this.b).hasEdition();
                }

                @Override // l04.p.c
                public boolean hasFixedFeatures() {
                    return ((b) this.b).hasFixedFeatures();
                }

                @Override // l04.p.c
                public boolean hasOverridableFeatures() {
                    return ((b) this.b).hasOverridableFeatures();
                }

                public a mergeFixedFeatures(o value) {
                    e();
                    ((b) this.b).mergeFixedFeatures(value);
                    return this;
                }

                public a mergeOverridableFeatures(o value) {
                    e();
                    ((b) this.b).mergeOverridableFeatures(value);
                    return this;
                }

                public a setEdition(d value) {
                    e();
                    ((b) this.b).setEdition(value);
                    return this;
                }

                public a setFixedFeatures(o value) {
                    e();
                    ((b) this.b).setFixedFeatures(value);
                    return this;
                }

                public a setOverridableFeatures(o value) {
                    e();
                    ((b) this.b).setOverridableFeatures(value);
                    return this;
                }

                private a() {
                    super(b.DEFAULT_INSTANCE);
                }

                /* JADX WARN: Multi-variable type inference failed */
                public a setFixedFeatures(o.a builderForValue) {
                    e();
                    ((b) this.b).setFixedFeatures((o) builderForValue.build());
                    return this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public a setOverridableFeatures(o.a builderForValue) {
                    e();
                    ((b) this.b).setOverridableFeatures((o) builderForValue.build());
                    return this;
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
            public void clearEdition() {
                this.bitField0_ &= -2;
                this.edition_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearFixedFeatures() {
                this.fixedFeatures_ = null;
                this.bitField0_ &= -5;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearOverridableFeatures() {
                this.overridableFeatures_ = null;
                this.bitField0_ &= -3;
            }

            public static b getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Multi-variable type inference failed */
            public void mergeFixedFeatures(o value) {
                value.getClass();
                o oVar = this.fixedFeatures_;
                if (oVar == null || oVar == o.getDefaultInstance()) {
                    this.fixedFeatures_ = value;
                } else {
                    this.fixedFeatures_ = ((o.a) o.newBuilder(this.fixedFeatures_).mergeFrom(value)).buildPartial();
                }
                this.bitField0_ |= 4;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Multi-variable type inference failed */
            public void mergeOverridableFeatures(o value) {
                value.getClass();
                o oVar = this.overridableFeatures_;
                if (oVar == null || oVar == o.getDefaultInstance()) {
                    this.overridableFeatures_ = value;
                } else {
                    this.overridableFeatures_ = ((o.a) o.newBuilder(this.overridableFeatures_).mergeFrom(value)).buildPartial();
                }
                this.bitField0_ |= 2;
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
            public void setEdition(d value) {
                this.edition_ = value.getNumber();
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setFixedFeatures(o value) {
                value.getClass();
                this.fixedFeatures_ = value;
                this.bitField0_ |= 4;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setOverridableFeatures(o value) {
                value.getClass();
                this.overridableFeatures_ = value;
                this.bitField0_ |= 2;
            }

            @Override // l04.p.c
            public d getEdition() {
                d dVarForNumber = d.forNumber(this.edition_);
                return dVarForNumber == null ? d.EDITION_UNKNOWN : dVarForNumber;
            }

            @Override // l04.p.c
            public o getFixedFeatures() {
                o oVar = this.fixedFeatures_;
                return oVar == null ? o.getDefaultInstance() : oVar;
            }

            @Override // l04.p.c
            public o getOverridableFeatures() {
                o oVar = this.overridableFeatures_;
                return oVar == null ? o.getDefaultInstance() : oVar;
            }

            @Override // l04.p.c
            public boolean hasEdition() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // l04.p.c
            public boolean hasFixedFeatures() {
                return (this.bitField0_ & 4) != 0;
            }

            @Override // l04.p.c
            public boolean hasOverridableFeatures() {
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
                        return mq6.P(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0003\u0005\u0003\u0000\u0000\u0002\u0003᠌\u0000\u0004ᐉ\u0001\u0005ᐉ\u0002", new Object[]{"bitField0_", "edition_", d.internalGetVerifier(), "overridableFeatures_", "fixedFeatures_"});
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
                        return Byte.valueOf(this.memoizedIsInitialized);
                    case 7:
                        this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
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
            d getEdition();

            o getFixedFeatures();

            o getOverridableFeatures();

            boolean hasEdition();

            boolean hasFixedFeatures();

            boolean hasOverridableFeatures();
        }

        static {
            p pVar = new p();
            DEFAULT_INSTANCE = pVar;
            mq6.g0(p.class, pVar);
        }

        private p() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllDefaults(Iterable<? extends b> values) {
            ensureDefaultsIsMutable();
            d3.a(values, this.defaults_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addDefaults(b value) {
            value.getClass();
            ensureDefaultsIsMutable();
            this.defaults_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDefaults() {
            this.defaults_ = mq6.w();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMaximumEdition() {
            this.bitField0_ &= -3;
            this.maximumEdition_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMinimumEdition() {
            this.bitField0_ &= -2;
            this.minimumEdition_ = 0;
        }

        private void ensureDefaultsIsMutable() {
            bx7.l<b> lVar = this.defaults_;
            if (lVar.isModifiable()) {
                return;
            }
            this.defaults_ = mq6.O(lVar);
        }

        public static p getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.m();
        }

        public static p parseDelimitedFrom(InputStream input) throws IOException {
            return (p) mq6.R(DEFAULT_INSTANCE, input);
        }

        public static p parseFrom(ByteBuffer data) throws i18 {
            return (p) mq6.Z(DEFAULT_INSTANCE, data);
        }

        public static z0c<p> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeDefaults(int index) {
            ensureDefaultsIsMutable();
            this.defaults_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDefaults(int index, b value) {
            value.getClass();
            ensureDefaultsIsMutable();
            this.defaults_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMaximumEdition(d value) {
            this.maximumEdition_ = value.getNumber();
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMinimumEdition(d value) {
            this.minimumEdition_ = value.getNumber();
            this.bitField0_ |= 1;
        }

        @Override // l04.q
        public b getDefaults(int index) {
            return this.defaults_.get(index);
        }

        @Override // l04.q
        public int getDefaultsCount() {
            return this.defaults_.size();
        }

        @Override // l04.q
        public List<b> getDefaultsList() {
            return this.defaults_;
        }

        public c getDefaultsOrBuilder(int index) {
            return this.defaults_.get(index);
        }

        public List<? extends c> getDefaultsOrBuilderList() {
            return this.defaults_;
        }

        @Override // l04.q
        public d getMaximumEdition() {
            d dVarForNumber = d.forNumber(this.maximumEdition_);
            return dVarForNumber == null ? d.EDITION_UNKNOWN : dVarForNumber;
        }

        @Override // l04.q
        public d getMinimumEdition() {
            d dVarForNumber = d.forNumber(this.minimumEdition_);
            return dVarForNumber == null ? d.EDITION_UNKNOWN : dVarForNumber;
        }

        @Override // l04.q
        public boolean hasMaximumEdition() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // l04.q
        public boolean hasMinimumEdition() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // defpackage.mq6
        public final Object q(mq6.i method, Object arg0, Object arg1) {
            a aVar = null;
            switch (a.a[method.ordinal()]) {
                case 1:
                    return new p();
                case 2:
                    return new a(aVar);
                case 3:
                    return mq6.P(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0005\u0003\u0000\u0001\u0001\u0001Л\u0004᠌\u0000\u0005᠌\u0001", new Object[]{"bitField0_", "defaults_", b.class, "minimumEdition_", d.internalGetVerifier(), "maximumEdition_", d.internalGetVerifier()});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    z0c<p> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (p.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static a newBuilder(p prototype) {
            return DEFAULT_INSTANCE.n(prototype);
        }

        public static p parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (p) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static p parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
            return (p) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static p parseFrom(vi1 data) throws i18 {
            return (p) mq6.T(DEFAULT_INSTANCE, data);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addDefaults(int index, b value) {
            value.getClass();
            ensureDefaultsIsMutable();
            this.defaults_.add(index, value);
        }

        public static p parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
            return (p) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static p parseFrom(byte[] data) throws i18 {
            return (p) mq6.b0(DEFAULT_INSTANCE, data);
        }

        public static p parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
            return (p) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static p parseFrom(InputStream input) throws IOException {
            return (p) mq6.X(DEFAULT_INSTANCE, input);
        }

        public static p parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (p) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static p parseFrom(n42 input) throws IOException {
            return (p) mq6.V(DEFAULT_INSTANCE, input);
        }

        public static p parseFrom(n42 input, q75 extensionRegistry) throws IOException {
            return (p) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
        }
    }

    public interface p0 extends oca {
        g0 getMethod(int index);

        int getMethodCount();

        List<g0> getMethodList();

        String getName();

        vi1 getNameBytes();

        q0 getOptions();

        boolean hasName();

        boolean hasOptions();
    }

    public interface q extends oca {
        p.b getDefaults(int index);

        int getDefaultsCount();

        List<p.b> getDefaultsList();

        d getMaximumEdition();

        d getMinimumEdition();

        boolean hasMaximumEdition();

        boolean hasMinimumEdition();
    }

    public static final class q0 extends mq6.e<q0, a> implements r0 {
        private static final q0 DEFAULT_INSTANCE;
        public static final int DEPRECATED_FIELD_NUMBER = 33;
        public static final int FEATURES_FIELD_NUMBER = 34;
        private static volatile z0c<q0> PARSER = null;
        public static final int UNINTERPRETED_OPTION_FIELD_NUMBER = 999;
        private int bitField0_;
        private boolean deprecated_;
        private o features_;
        private byte memoizedIsInitialized = 2;
        private bx7.l<u0> uninterpretedOption_ = mq6.w();

        public static final class a extends mq6.d<q0, a> implements r0 {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllUninterpretedOption(Iterable<? extends u0> values) {
                e();
                ((q0) this.b).addAllUninterpretedOption(values);
                return this;
            }

            public a addUninterpretedOption(u0 value) {
                e();
                ((q0) this.b).addUninterpretedOption(value);
                return this;
            }

            public a clearDeprecated() {
                e();
                ((q0) this.b).clearDeprecated();
                return this;
            }

            public a clearFeatures() {
                e();
                ((q0) this.b).clearFeatures();
                return this;
            }

            public a clearUninterpretedOption() {
                e();
                ((q0) this.b).clearUninterpretedOption();
                return this;
            }

            @Override // l04.r0
            public boolean getDeprecated() {
                return ((q0) this.b).getDeprecated();
            }

            @Override // l04.r0
            public o getFeatures() {
                return ((q0) this.b).getFeatures();
            }

            @Override // l04.r0
            public u0 getUninterpretedOption(int index) {
                return ((q0) this.b).getUninterpretedOption(index);
            }

            @Override // l04.r0
            public int getUninterpretedOptionCount() {
                return ((q0) this.b).getUninterpretedOptionCount();
            }

            @Override // l04.r0
            public List<u0> getUninterpretedOptionList() {
                return Collections.unmodifiableList(((q0) this.b).getUninterpretedOptionList());
            }

            @Override // l04.r0
            public boolean hasDeprecated() {
                return ((q0) this.b).hasDeprecated();
            }

            @Override // l04.r0
            public boolean hasFeatures() {
                return ((q0) this.b).hasFeatures();
            }

            public a mergeFeatures(o value) {
                e();
                ((q0) this.b).mergeFeatures(value);
                return this;
            }

            public a removeUninterpretedOption(int index) {
                e();
                ((q0) this.b).removeUninterpretedOption(index);
                return this;
            }

            public a setDeprecated(boolean value) {
                e();
                ((q0) this.b).setDeprecated(value);
                return this;
            }

            public a setFeatures(o value) {
                e();
                ((q0) this.b).setFeatures(value);
                return this;
            }

            public a setUninterpretedOption(int index, u0 value) {
                e();
                ((q0) this.b).setUninterpretedOption(index, value);
                return this;
            }

            private a() {
                super(q0.DEFAULT_INSTANCE);
            }

            public a addUninterpretedOption(int index, u0 value) {
                e();
                ((q0) this.b).addUninterpretedOption(index, value);
                return this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a setFeatures(o.a builderForValue) {
                e();
                ((q0) this.b).setFeatures((o) builderForValue.build());
                return this;
            }

            public a setUninterpretedOption(int index, u0.a builderForValue) {
                e();
                ((q0) this.b).setUninterpretedOption(index, builderForValue.build());
                return this;
            }

            public a addUninterpretedOption(u0.a builderForValue) {
                e();
                ((q0) this.b).addUninterpretedOption(builderForValue.build());
                return this;
            }

            public a addUninterpretedOption(int index, u0.a builderForValue) {
                e();
                ((q0) this.b).addUninterpretedOption(index, builderForValue.build());
                return this;
            }
        }

        static {
            q0 q0Var = new q0();
            DEFAULT_INSTANCE = q0Var;
            mq6.g0(q0.class, q0Var);
        }

        private q0() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllUninterpretedOption(Iterable<? extends u0> values) {
            ensureUninterpretedOptionIsMutable();
            d3.a(values, this.uninterpretedOption_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addUninterpretedOption(u0 value) {
            value.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDeprecated() {
            this.bitField0_ &= -3;
            this.deprecated_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFeatures() {
            this.features_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUninterpretedOption() {
            this.uninterpretedOption_ = mq6.w();
        }

        private void ensureUninterpretedOptionIsMutable() {
            bx7.l<u0> lVar = this.uninterpretedOption_;
            if (lVar.isModifiable()) {
                return;
            }
            this.uninterpretedOption_ = mq6.O(lVar);
        }

        public static q0 getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public void mergeFeatures(o value) {
            value.getClass();
            o oVar = this.features_;
            if (oVar == null || oVar == o.getDefaultInstance()) {
                this.features_ = value;
            } else {
                this.features_ = ((o.a) o.newBuilder(this.features_).mergeFrom(value)).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.m();
        }

        public static q0 parseDelimitedFrom(InputStream input) throws IOException {
            return (q0) mq6.R(DEFAULT_INSTANCE, input);
        }

        public static q0 parseFrom(ByteBuffer data) throws i18 {
            return (q0) mq6.Z(DEFAULT_INSTANCE, data);
        }

        public static z0c<q0> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeUninterpretedOption(int index) {
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeprecated(boolean value) {
            this.bitField0_ |= 2;
            this.deprecated_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFeatures(o value) {
            value.getClass();
            this.features_ = value;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUninterpretedOption(int index, u0 value) {
            value.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.set(index, value);
        }

        @Override // l04.r0
        public boolean getDeprecated() {
            return this.deprecated_;
        }

        @Override // l04.r0
        public o getFeatures() {
            o oVar = this.features_;
            return oVar == null ? o.getDefaultInstance() : oVar;
        }

        @Override // l04.r0
        public u0 getUninterpretedOption(int index) {
            return this.uninterpretedOption_.get(index);
        }

        @Override // l04.r0
        public int getUninterpretedOptionCount() {
            return this.uninterpretedOption_.size();
        }

        @Override // l04.r0
        public List<u0> getUninterpretedOptionList() {
            return this.uninterpretedOption_;
        }

        public v0 getUninterpretedOptionOrBuilder(int index) {
            return this.uninterpretedOption_.get(index);
        }

        public List<? extends v0> getUninterpretedOptionOrBuilderList() {
            return this.uninterpretedOption_;
        }

        @Override // l04.r0
        public boolean hasDeprecated() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // l04.r0
        public boolean hasFeatures() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // defpackage.mq6
        public final Object q(mq6.i method, Object arg0, Object arg1) {
            a aVar = null;
            switch (a.a[method.ordinal()]) {
                case 1:
                    return new q0();
                case 2:
                    return new a(aVar);
                case 3:
                    return mq6.P(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001!ϧ\u0003\u0000\u0001\u0002!ဇ\u0001\"ᐉ\u0000ϧЛ", new Object[]{"bitField0_", "deprecated_", "features_", "uninterpretedOption_", u0.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    z0c<q0> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (q0.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a newBuilder(q0 prototype) {
            return (a) DEFAULT_INSTANCE.n(prototype);
        }

        public static q0 parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (q0) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static q0 parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
            return (q0) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static q0 parseFrom(vi1 data) throws i18 {
            return (q0) mq6.T(DEFAULT_INSTANCE, data);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addUninterpretedOption(int index, u0 value) {
            value.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.add(index, value);
        }

        public static q0 parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
            return (q0) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static q0 parseFrom(byte[] data) throws i18 {
            return (q0) mq6.b0(DEFAULT_INSTANCE, data);
        }

        public static q0 parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
            return (q0) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static q0 parseFrom(InputStream input) throws IOException {
            return (q0) mq6.X(DEFAULT_INSTANCE, input);
        }

        public static q0 parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (q0) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static q0 parseFrom(n42 input) throws IOException {
            return (q0) mq6.V(DEFAULT_INSTANCE, input);
        }

        public static q0 parseFrom(n42 input, q75 extensionRegistry) throws IOException {
            return (q0) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
        }
    }

    public interface r extends mq6.f<o, o.a> {
        o.b getEnumType();

        o.c getFieldPresence();

        o.d getJsonFormat();

        o.e getMessageEncoding();

        o.f getRepeatedFieldEncoding();

        o.g getUtf8Validation();

        boolean hasEnumType();

        boolean hasFieldPresence();

        boolean hasJsonFormat();

        boolean hasMessageEncoding();

        boolean hasRepeatedFieldEncoding();

        boolean hasUtf8Validation();
    }

    public interface r0 extends mq6.f<q0, q0.a> {
        boolean getDeprecated();

        o getFeatures();

        u0 getUninterpretedOption(int index);

        int getUninterpretedOptionCount();

        List<u0> getUninterpretedOptionList();

        boolean hasDeprecated();

        boolean hasFeatures();
    }

    public static final class s extends mq6<s, a> implements t {
        private static final s DEFAULT_INSTANCE;
        public static final int DEFAULT_VALUE_FIELD_NUMBER = 7;
        public static final int EXTENDEE_FIELD_NUMBER = 2;
        public static final int JSON_NAME_FIELD_NUMBER = 10;
        public static final int LABEL_FIELD_NUMBER = 4;
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int NUMBER_FIELD_NUMBER = 3;
        public static final int ONEOF_INDEX_FIELD_NUMBER = 9;
        public static final int OPTIONS_FIELD_NUMBER = 8;
        private static volatile z0c<s> PARSER = null;
        public static final int PROTO3_OPTIONAL_FIELD_NUMBER = 17;
        public static final int TYPE_FIELD_NUMBER = 5;
        public static final int TYPE_NAME_FIELD_NUMBER = 6;
        private int bitField0_;
        private int number_;
        private int oneofIndex_;
        private u options_;
        private boolean proto3Optional_;
        private byte memoizedIsInitialized = 2;
        private String name_ = "";
        private int label_ = 1;
        private int type_ = 1;
        private String typeName_ = "";
        private String extendee_ = "";
        private String defaultValue_ = "";
        private String jsonName_ = "";

        public static final class a extends mq6.b<s, a> implements t {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a clearDefaultValue() {
                e();
                ((s) this.b).clearDefaultValue();
                return this;
            }

            public a clearExtendee() {
                e();
                ((s) this.b).clearExtendee();
                return this;
            }

            public a clearJsonName() {
                e();
                ((s) this.b).clearJsonName();
                return this;
            }

            public a clearLabel() {
                e();
                ((s) this.b).clearLabel();
                return this;
            }

            public a clearName() {
                e();
                ((s) this.b).clearName();
                return this;
            }

            public a clearNumber() {
                e();
                ((s) this.b).clearNumber();
                return this;
            }

            public a clearOneofIndex() {
                e();
                ((s) this.b).clearOneofIndex();
                return this;
            }

            public a clearOptions() {
                e();
                ((s) this.b).clearOptions();
                return this;
            }

            public a clearProto3Optional() {
                e();
                ((s) this.b).clearProto3Optional();
                return this;
            }

            public a clearType() {
                e();
                ((s) this.b).clearType();
                return this;
            }

            public a clearTypeName() {
                e();
                ((s) this.b).clearTypeName();
                return this;
            }

            @Override // l04.t
            public String getDefaultValue() {
                return ((s) this.b).getDefaultValue();
            }

            @Override // l04.t
            public vi1 getDefaultValueBytes() {
                return ((s) this.b).getDefaultValueBytes();
            }

            @Override // l04.t
            public String getExtendee() {
                return ((s) this.b).getExtendee();
            }

            @Override // l04.t
            public vi1 getExtendeeBytes() {
                return ((s) this.b).getExtendeeBytes();
            }

            @Override // l04.t
            public String getJsonName() {
                return ((s) this.b).getJsonName();
            }

            @Override // l04.t
            public vi1 getJsonNameBytes() {
                return ((s) this.b).getJsonNameBytes();
            }

            @Override // l04.t
            public b getLabel() {
                return ((s) this.b).getLabel();
            }

            @Override // l04.t
            public String getName() {
                return ((s) this.b).getName();
            }

            @Override // l04.t
            public vi1 getNameBytes() {
                return ((s) this.b).getNameBytes();
            }

            @Override // l04.t
            public int getNumber() {
                return ((s) this.b).getNumber();
            }

            @Override // l04.t
            public int getOneofIndex() {
                return ((s) this.b).getOneofIndex();
            }

            @Override // l04.t
            public u getOptions() {
                return ((s) this.b).getOptions();
            }

            @Override // l04.t
            public boolean getProto3Optional() {
                return ((s) this.b).getProto3Optional();
            }

            @Override // l04.t
            public c getType() {
                return ((s) this.b).getType();
            }

            @Override // l04.t
            public String getTypeName() {
                return ((s) this.b).getTypeName();
            }

            @Override // l04.t
            public vi1 getTypeNameBytes() {
                return ((s) this.b).getTypeNameBytes();
            }

            @Override // l04.t
            public boolean hasDefaultValue() {
                return ((s) this.b).hasDefaultValue();
            }

            @Override // l04.t
            public boolean hasExtendee() {
                return ((s) this.b).hasExtendee();
            }

            @Override // l04.t
            public boolean hasJsonName() {
                return ((s) this.b).hasJsonName();
            }

            @Override // l04.t
            public boolean hasLabel() {
                return ((s) this.b).hasLabel();
            }

            @Override // l04.t
            public boolean hasName() {
                return ((s) this.b).hasName();
            }

            @Override // l04.t
            public boolean hasNumber() {
                return ((s) this.b).hasNumber();
            }

            @Override // l04.t
            public boolean hasOneofIndex() {
                return ((s) this.b).hasOneofIndex();
            }

            @Override // l04.t
            public boolean hasOptions() {
                return ((s) this.b).hasOptions();
            }

            @Override // l04.t
            public boolean hasProto3Optional() {
                return ((s) this.b).hasProto3Optional();
            }

            @Override // l04.t
            public boolean hasType() {
                return ((s) this.b).hasType();
            }

            @Override // l04.t
            public boolean hasTypeName() {
                return ((s) this.b).hasTypeName();
            }

            public a mergeOptions(u value) {
                e();
                ((s) this.b).mergeOptions(value);
                return this;
            }

            public a setDefaultValue(String value) {
                e();
                ((s) this.b).setDefaultValue(value);
                return this;
            }

            public a setDefaultValueBytes(vi1 value) {
                e();
                ((s) this.b).setDefaultValueBytes(value);
                return this;
            }

            public a setExtendee(String value) {
                e();
                ((s) this.b).setExtendee(value);
                return this;
            }

            public a setExtendeeBytes(vi1 value) {
                e();
                ((s) this.b).setExtendeeBytes(value);
                return this;
            }

            public a setJsonName(String value) {
                e();
                ((s) this.b).setJsonName(value);
                return this;
            }

            public a setJsonNameBytes(vi1 value) {
                e();
                ((s) this.b).setJsonNameBytes(value);
                return this;
            }

            public a setLabel(b value) {
                e();
                ((s) this.b).setLabel(value);
                return this;
            }

            public a setName(String value) {
                e();
                ((s) this.b).setName(value);
                return this;
            }

            public a setNameBytes(vi1 value) {
                e();
                ((s) this.b).setNameBytes(value);
                return this;
            }

            public a setNumber(int value) {
                e();
                ((s) this.b).setNumber(value);
                return this;
            }

            public a setOneofIndex(int value) {
                e();
                ((s) this.b).setOneofIndex(value);
                return this;
            }

            public a setOptions(u value) {
                e();
                ((s) this.b).setOptions(value);
                return this;
            }

            public a setProto3Optional(boolean value) {
                e();
                ((s) this.b).setProto3Optional(value);
                return this;
            }

            public a setType(c value) {
                e();
                ((s) this.b).setType(value);
                return this;
            }

            public a setTypeName(String value) {
                e();
                ((s) this.b).setTypeName(value);
                return this;
            }

            public a setTypeNameBytes(vi1 value) {
                e();
                ((s) this.b).setTypeNameBytes(value);
                return this;
            }

            private a() {
                super(s.DEFAULT_INSTANCE);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a setOptions(u.b builderForValue) {
                e();
                ((s) this.b).setOptions((u) builderForValue.build());
                return this;
            }
        }

        public enum b implements bx7.c {
            LABEL_OPTIONAL(1),
            LABEL_REPEATED(3),
            LABEL_REQUIRED(2);

            public static final bx7.d<b> C = new a();
            public static final int e = 1;
            public static final int f = 3;
            public static final int m = 2;
            public final int a;

            public class a implements bx7.d<b> {
                @Override // bx7.d
                public b findValueByNumber(int number) {
                    return b.forNumber(number);
                }
            }

            /* JADX INFO: renamed from: l04$s$b$b, reason: collision with other inner class name */
            public static final class C0495b implements bx7.e {
                public static final bx7.e a = new C0495b();

                private C0495b() {
                }

                @Override // bx7.e
                public boolean isInRange(int number) {
                    return b.forNumber(number) != null;
                }
            }

            b(int value) {
                this.a = value;
            }

            public static b forNumber(int value) {
                if (value == 1) {
                    return LABEL_OPTIONAL;
                }
                if (value == 2) {
                    return LABEL_REQUIRED;
                }
                if (value != 3) {
                    return null;
                }
                return LABEL_REPEATED;
            }

            public static bx7.d<b> internalGetValueMap() {
                return C;
            }

            public static bx7.e internalGetVerifier() {
                return C0495b.a;
            }

            @Override // bx7.c
            public final int getNumber() {
                return this.a;
            }

            @Deprecated
            public static b valueOf(int value) {
                return forNumber(value);
            }
        }

        public enum c implements bx7.c {
            TYPE_DOUBLE(1),
            TYPE_FLOAT(2),
            TYPE_INT64(3),
            TYPE_UINT64(4),
            TYPE_INT32(5),
            TYPE_FIXED64(6),
            TYPE_FIXED32(7),
            TYPE_BOOL(8),
            TYPE_STRING(9),
            TYPE_GROUP(10),
            TYPE_MESSAGE(11),
            TYPE_BYTES(12),
            TYPE_UINT32(13),
            TYPE_ENUM(14),
            TYPE_SFIXED32(15),
            TYPE_SFIXED64(16),
            TYPE_SINT32(17),
            TYPE_SINT64(18);

            public static final bx7.d<c> A1 = new a();
            public static final int i1 = 1;
            public static final int j1 = 2;
            public static final int k1 = 3;
            public static final int l1 = 4;
            public static final int m1 = 5;
            public static final int n1 = 6;
            public static final int o1 = 7;
            public static final int p1 = 8;
            public static final int q1 = 9;
            public static final int r1 = 10;
            public static final int s1 = 11;
            public static final int t1 = 12;
            public static final int u1 = 13;
            public static final int v1 = 14;
            public static final int w1 = 15;
            public static final int x1 = 16;
            public static final int y1 = 17;
            public static final int z1 = 18;
            public final int a;

            public class a implements bx7.d<c> {
                @Override // bx7.d
                public c findValueByNumber(int number) {
                    return c.forNumber(number);
                }
            }

            public static final class b implements bx7.e {
                public static final bx7.e a = new b();

                private b() {
                }

                @Override // bx7.e
                public boolean isInRange(int number) {
                    return c.forNumber(number) != null;
                }
            }

            c(int value) {
                this.a = value;
            }

            public static c forNumber(int value) {
                switch (value) {
                    case 1:
                        return TYPE_DOUBLE;
                    case 2:
                        return TYPE_FLOAT;
                    case 3:
                        return TYPE_INT64;
                    case 4:
                        return TYPE_UINT64;
                    case 5:
                        return TYPE_INT32;
                    case 6:
                        return TYPE_FIXED64;
                    case 7:
                        return TYPE_FIXED32;
                    case 8:
                        return TYPE_BOOL;
                    case 9:
                        return TYPE_STRING;
                    case 10:
                        return TYPE_GROUP;
                    case 11:
                        return TYPE_MESSAGE;
                    case 12:
                        return TYPE_BYTES;
                    case 13:
                        return TYPE_UINT32;
                    case 14:
                        return TYPE_ENUM;
                    case 15:
                        return TYPE_SFIXED32;
                    case 16:
                        return TYPE_SFIXED64;
                    case 17:
                        return TYPE_SINT32;
                    case 18:
                        return TYPE_SINT64;
                    default:
                        return null;
                }
            }

            public static bx7.d<c> internalGetValueMap() {
                return A1;
            }

            public static bx7.e internalGetVerifier() {
                return b.a;
            }

            @Override // bx7.c
            public final int getNumber() {
                return this.a;
            }

            @Deprecated
            public static c valueOf(int value) {
                return forNumber(value);
            }
        }

        static {
            s sVar = new s();
            DEFAULT_INSTANCE = sVar;
            mq6.g0(s.class, sVar);
        }

        private s() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDefaultValue() {
            this.bitField0_ &= -65;
            this.defaultValue_ = getDefaultInstance().getDefaultValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExtendee() {
            this.bitField0_ &= -33;
            this.extendee_ = getDefaultInstance().getExtendee();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearJsonName() {
            this.bitField0_ &= -257;
            this.jsonName_ = getDefaultInstance().getJsonName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLabel() {
            this.bitField0_ &= -5;
            this.label_ = 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearName() {
            this.bitField0_ &= -2;
            this.name_ = getDefaultInstance().getName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearNumber() {
            this.bitField0_ &= -3;
            this.number_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOneofIndex() {
            this.bitField0_ &= -129;
            this.oneofIndex_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOptions() {
            this.options_ = null;
            this.bitField0_ &= -513;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearProto3Optional() {
            this.bitField0_ &= -1025;
            this.proto3Optional_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearType() {
            this.bitField0_ &= -9;
            this.type_ = 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTypeName() {
            this.bitField0_ &= -17;
            this.typeName_ = getDefaultInstance().getTypeName();
        }

        public static s getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public void mergeOptions(u value) {
            value.getClass();
            u uVar = this.options_;
            if (uVar == null || uVar == u.getDefaultInstance()) {
                this.options_ = value;
            } else {
                this.options_ = ((u.b) u.newBuilder(this.options_).mergeFrom(value)).buildPartial();
            }
            this.bitField0_ |= 512;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.m();
        }

        public static s parseDelimitedFrom(InputStream input) throws IOException {
            return (s) mq6.R(DEFAULT_INSTANCE, input);
        }

        public static s parseFrom(ByteBuffer data) throws i18 {
            return (s) mq6.Z(DEFAULT_INSTANCE, data);
        }

        public static z0c<s> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDefaultValue(String value) {
            value.getClass();
            this.bitField0_ |= 64;
            this.defaultValue_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDefaultValueBytes(vi1 value) {
            this.defaultValue_ = value.toStringUtf8();
            this.bitField0_ |= 64;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExtendee(String value) {
            value.getClass();
            this.bitField0_ |= 32;
            this.extendee_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExtendeeBytes(vi1 value) {
            this.extendee_ = value.toStringUtf8();
            this.bitField0_ |= 32;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setJsonName(String value) {
            value.getClass();
            this.bitField0_ |= 256;
            this.jsonName_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setJsonNameBytes(vi1 value) {
            this.jsonName_ = value.toStringUtf8();
            this.bitField0_ |= 256;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLabel(b value) {
            this.label_ = value.getNumber();
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setName(String value) {
            value.getClass();
            this.bitField0_ |= 1;
            this.name_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNameBytes(vi1 value) {
            this.name_ = value.toStringUtf8();
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNumber(int value) {
            this.bitField0_ |= 2;
            this.number_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOneofIndex(int value) {
            this.bitField0_ |= 128;
            this.oneofIndex_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOptions(u value) {
            value.getClass();
            this.options_ = value;
            this.bitField0_ |= 512;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProto3Optional(boolean value) {
            this.bitField0_ |= 1024;
            this.proto3Optional_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setType(c value) {
            this.type_ = value.getNumber();
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTypeName(String value) {
            value.getClass();
            this.bitField0_ |= 16;
            this.typeName_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTypeNameBytes(vi1 value) {
            this.typeName_ = value.toStringUtf8();
            this.bitField0_ |= 16;
        }

        @Override // l04.t
        public String getDefaultValue() {
            return this.defaultValue_;
        }

        @Override // l04.t
        public vi1 getDefaultValueBytes() {
            return vi1.copyFromUtf8(this.defaultValue_);
        }

        @Override // l04.t
        public String getExtendee() {
            return this.extendee_;
        }

        @Override // l04.t
        public vi1 getExtendeeBytes() {
            return vi1.copyFromUtf8(this.extendee_);
        }

        @Override // l04.t
        public String getJsonName() {
            return this.jsonName_;
        }

        @Override // l04.t
        public vi1 getJsonNameBytes() {
            return vi1.copyFromUtf8(this.jsonName_);
        }

        @Override // l04.t
        public b getLabel() {
            b bVarForNumber = b.forNumber(this.label_);
            return bVarForNumber == null ? b.LABEL_OPTIONAL : bVarForNumber;
        }

        @Override // l04.t
        public String getName() {
            return this.name_;
        }

        @Override // l04.t
        public vi1 getNameBytes() {
            return vi1.copyFromUtf8(this.name_);
        }

        @Override // l04.t
        public int getNumber() {
            return this.number_;
        }

        @Override // l04.t
        public int getOneofIndex() {
            return this.oneofIndex_;
        }

        @Override // l04.t
        public u getOptions() {
            u uVar = this.options_;
            return uVar == null ? u.getDefaultInstance() : uVar;
        }

        @Override // l04.t
        public boolean getProto3Optional() {
            return this.proto3Optional_;
        }

        @Override // l04.t
        public c getType() {
            c cVarForNumber = c.forNumber(this.type_);
            return cVarForNumber == null ? c.TYPE_DOUBLE : cVarForNumber;
        }

        @Override // l04.t
        public String getTypeName() {
            return this.typeName_;
        }

        @Override // l04.t
        public vi1 getTypeNameBytes() {
            return vi1.copyFromUtf8(this.typeName_);
        }

        @Override // l04.t
        public boolean hasDefaultValue() {
            return (this.bitField0_ & 64) != 0;
        }

        @Override // l04.t
        public boolean hasExtendee() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // l04.t
        public boolean hasJsonName() {
            return (this.bitField0_ & 256) != 0;
        }

        @Override // l04.t
        public boolean hasLabel() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // l04.t
        public boolean hasName() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // l04.t
        public boolean hasNumber() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // l04.t
        public boolean hasOneofIndex() {
            return (this.bitField0_ & 128) != 0;
        }

        @Override // l04.t
        public boolean hasOptions() {
            return (this.bitField0_ & 512) != 0;
        }

        @Override // l04.t
        public boolean hasProto3Optional() {
            return (this.bitField0_ & 1024) != 0;
        }

        @Override // l04.t
        public boolean hasType() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // l04.t
        public boolean hasTypeName() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // defpackage.mq6
        public final Object q(mq6.i method, Object arg0, Object arg1) {
            a aVar = null;
            switch (a.a[method.ordinal()]) {
                case 1:
                    return new s();
                case 2:
                    return new a(aVar);
                case 3:
                    return mq6.P(DEFAULT_INSTANCE, "\u0001\u000b\u0000\u0001\u0001\u0011\u000b\u0000\u0000\u0001\u0001ဈ\u0000\u0002ဈ\u0005\u0003င\u0001\u0004᠌\u0002\u0005᠌\u0003\u0006ဈ\u0004\u0007ဈ\u0006\bᐉ\t\tင\u0007\nဈ\b\u0011ဇ\n", new Object[]{"bitField0_", "name_", "extendee_", "number_", "label_", b.internalGetVerifier(), "type_", c.internalGetVerifier(), "typeName_", "defaultValue_", "options_", "oneofIndex_", "jsonName_", "proto3Optional_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    z0c<s> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (s.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static a newBuilder(s prototype) {
            return DEFAULT_INSTANCE.n(prototype);
        }

        public static s parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (s) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static s parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
            return (s) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static s parseFrom(vi1 data) throws i18 {
            return (s) mq6.T(DEFAULT_INSTANCE, data);
        }

        public static s parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
            return (s) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static s parseFrom(byte[] data) throws i18 {
            return (s) mq6.b0(DEFAULT_INSTANCE, data);
        }

        public static s parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
            return (s) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static s parseFrom(InputStream input) throws IOException {
            return (s) mq6.X(DEFAULT_INSTANCE, input);
        }

        public static s parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (s) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static s parseFrom(n42 input) throws IOException {
            return (s) mq6.V(DEFAULT_INSTANCE, input);
        }

        public static s parseFrom(n42 input, q75 extensionRegistry) throws IOException {
            return (s) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
        }
    }

    public static final class s0 extends mq6<s0, a> implements t0 {
        private static final s0 DEFAULT_INSTANCE;
        public static final int LOCATION_FIELD_NUMBER = 1;
        private static volatile z0c<s0> PARSER;
        private bx7.l<b> location_ = mq6.w();

        public static final class a extends mq6.b<s0, a> implements t0 {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllLocation(Iterable<? extends b> values) {
                e();
                ((s0) this.b).addAllLocation(values);
                return this;
            }

            public a addLocation(b value) {
                e();
                ((s0) this.b).addLocation(value);
                return this;
            }

            public a clearLocation() {
                e();
                ((s0) this.b).clearLocation();
                return this;
            }

            @Override // l04.t0
            public b getLocation(int index) {
                return ((s0) this.b).getLocation(index);
            }

            @Override // l04.t0
            public int getLocationCount() {
                return ((s0) this.b).getLocationCount();
            }

            @Override // l04.t0
            public List<b> getLocationList() {
                return Collections.unmodifiableList(((s0) this.b).getLocationList());
            }

            public a removeLocation(int index) {
                e();
                ((s0) this.b).removeLocation(index);
                return this;
            }

            public a setLocation(int index, b value) {
                e();
                ((s0) this.b).setLocation(index, value);
                return this;
            }

            private a() {
                super(s0.DEFAULT_INSTANCE);
            }

            public a addLocation(int index, b value) {
                e();
                ((s0) this.b).addLocation(index, value);
                return this;
            }

            public a setLocation(int index, b.a builderForValue) {
                e();
                ((s0) this.b).setLocation(index, builderForValue.build());
                return this;
            }

            public a addLocation(b.a builderForValue) {
                e();
                ((s0) this.b).addLocation(builderForValue.build());
                return this;
            }

            public a addLocation(int index, b.a builderForValue) {
                e();
                ((s0) this.b).addLocation(index, builderForValue.build());
                return this;
            }
        }

        public static final class b extends mq6<b, a> implements c {
            private static final b DEFAULT_INSTANCE;
            public static final int LEADING_COMMENTS_FIELD_NUMBER = 3;
            public static final int LEADING_DETACHED_COMMENTS_FIELD_NUMBER = 6;
            private static volatile z0c<b> PARSER = null;
            public static final int PATH_FIELD_NUMBER = 1;
            public static final int SPAN_FIELD_NUMBER = 2;
            public static final int TRAILING_COMMENTS_FIELD_NUMBER = 4;
            private int bitField0_;
            private int pathMemoizedSerializedSize = -1;
            private int spanMemoizedSerializedSize = -1;
            private bx7.g path_ = mq6.u();
            private bx7.g span_ = mq6.u();
            private String leadingComments_ = "";
            private String trailingComments_ = "";
            private bx7.l<String> leadingDetachedComments_ = mq6.w();

            public static final class a extends mq6.b<b, a> implements c {
                public /* synthetic */ a(a aVar) {
                    this();
                }

                public a addAllLeadingDetachedComments(Iterable<String> values) {
                    e();
                    ((b) this.b).addAllLeadingDetachedComments(values);
                    return this;
                }

                public a addAllPath(Iterable<? extends Integer> values) {
                    e();
                    ((b) this.b).addAllPath(values);
                    return this;
                }

                public a addAllSpan(Iterable<? extends Integer> values) {
                    e();
                    ((b) this.b).addAllSpan(values);
                    return this;
                }

                public a addLeadingDetachedComments(String value) {
                    e();
                    ((b) this.b).addLeadingDetachedComments(value);
                    return this;
                }

                public a addLeadingDetachedCommentsBytes(vi1 value) {
                    e();
                    ((b) this.b).addLeadingDetachedCommentsBytes(value);
                    return this;
                }

                public a addPath(int value) {
                    e();
                    ((b) this.b).addPath(value);
                    return this;
                }

                public a addSpan(int value) {
                    e();
                    ((b) this.b).addSpan(value);
                    return this;
                }

                public a clearLeadingComments() {
                    e();
                    ((b) this.b).clearLeadingComments();
                    return this;
                }

                public a clearLeadingDetachedComments() {
                    e();
                    ((b) this.b).clearLeadingDetachedComments();
                    return this;
                }

                public a clearPath() {
                    e();
                    ((b) this.b).clearPath();
                    return this;
                }

                public a clearSpan() {
                    e();
                    ((b) this.b).clearSpan();
                    return this;
                }

                public a clearTrailingComments() {
                    e();
                    ((b) this.b).clearTrailingComments();
                    return this;
                }

                @Override // l04.s0.c
                public String getLeadingComments() {
                    return ((b) this.b).getLeadingComments();
                }

                @Override // l04.s0.c
                public vi1 getLeadingCommentsBytes() {
                    return ((b) this.b).getLeadingCommentsBytes();
                }

                @Override // l04.s0.c
                public String getLeadingDetachedComments(int index) {
                    return ((b) this.b).getLeadingDetachedComments(index);
                }

                @Override // l04.s0.c
                public vi1 getLeadingDetachedCommentsBytes(int index) {
                    return ((b) this.b).getLeadingDetachedCommentsBytes(index);
                }

                @Override // l04.s0.c
                public int getLeadingDetachedCommentsCount() {
                    return ((b) this.b).getLeadingDetachedCommentsCount();
                }

                @Override // l04.s0.c
                public List<String> getLeadingDetachedCommentsList() {
                    return Collections.unmodifiableList(((b) this.b).getLeadingDetachedCommentsList());
                }

                @Override // l04.s0.c
                public int getPath(int index) {
                    return ((b) this.b).getPath(index);
                }

                @Override // l04.s0.c
                public int getPathCount() {
                    return ((b) this.b).getPathCount();
                }

                @Override // l04.s0.c
                public List<Integer> getPathList() {
                    return Collections.unmodifiableList(((b) this.b).getPathList());
                }

                @Override // l04.s0.c
                public int getSpan(int index) {
                    return ((b) this.b).getSpan(index);
                }

                @Override // l04.s0.c
                public int getSpanCount() {
                    return ((b) this.b).getSpanCount();
                }

                @Override // l04.s0.c
                public List<Integer> getSpanList() {
                    return Collections.unmodifiableList(((b) this.b).getSpanList());
                }

                @Override // l04.s0.c
                public String getTrailingComments() {
                    return ((b) this.b).getTrailingComments();
                }

                @Override // l04.s0.c
                public vi1 getTrailingCommentsBytes() {
                    return ((b) this.b).getTrailingCommentsBytes();
                }

                @Override // l04.s0.c
                public boolean hasLeadingComments() {
                    return ((b) this.b).hasLeadingComments();
                }

                @Override // l04.s0.c
                public boolean hasTrailingComments() {
                    return ((b) this.b).hasTrailingComments();
                }

                public a setLeadingComments(String value) {
                    e();
                    ((b) this.b).setLeadingComments(value);
                    return this;
                }

                public a setLeadingCommentsBytes(vi1 value) {
                    e();
                    ((b) this.b).setLeadingCommentsBytes(value);
                    return this;
                }

                public a setLeadingDetachedComments(int index, String value) {
                    e();
                    ((b) this.b).setLeadingDetachedComments(index, value);
                    return this;
                }

                public a setPath(int index, int value) {
                    e();
                    ((b) this.b).setPath(index, value);
                    return this;
                }

                public a setSpan(int index, int value) {
                    e();
                    ((b) this.b).setSpan(index, value);
                    return this;
                }

                public a setTrailingComments(String value) {
                    e();
                    ((b) this.b).setTrailingComments(value);
                    return this;
                }

                public a setTrailingCommentsBytes(vi1 value) {
                    e();
                    ((b) this.b).setTrailingCommentsBytes(value);
                    return this;
                }

                private a() {
                    super(b.DEFAULT_INSTANCE);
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
            public void addAllLeadingDetachedComments(Iterable<String> values) {
                ensureLeadingDetachedCommentsIsMutable();
                d3.a(values, this.leadingDetachedComments_);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void addAllPath(Iterable<? extends Integer> values) {
                ensurePathIsMutable();
                d3.a(values, this.path_);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void addAllSpan(Iterable<? extends Integer> values) {
                ensureSpanIsMutable();
                d3.a(values, this.span_);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void addLeadingDetachedComments(String value) {
                value.getClass();
                ensureLeadingDetachedCommentsIsMutable();
                this.leadingDetachedComments_.add(value);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void addLeadingDetachedCommentsBytes(vi1 value) {
                ensureLeadingDetachedCommentsIsMutable();
                this.leadingDetachedComments_.add(value.toStringUtf8());
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void addPath(int value) {
                ensurePathIsMutable();
                this.path_.addInt(value);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void addSpan(int value) {
                ensureSpanIsMutable();
                this.span_.addInt(value);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearLeadingComments() {
                this.bitField0_ &= -2;
                this.leadingComments_ = getDefaultInstance().getLeadingComments();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearLeadingDetachedComments() {
                this.leadingDetachedComments_ = mq6.w();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearPath() {
                this.path_ = mq6.u();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearSpan() {
                this.span_ = mq6.u();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearTrailingComments() {
                this.bitField0_ &= -3;
                this.trailingComments_ = getDefaultInstance().getTrailingComments();
            }

            private void ensureLeadingDetachedCommentsIsMutable() {
                bx7.l<String> lVar = this.leadingDetachedComments_;
                if (lVar.isModifiable()) {
                    return;
                }
                this.leadingDetachedComments_ = mq6.O(lVar);
            }

            private void ensurePathIsMutable() {
                bx7.g gVar = this.path_;
                if (gVar.isModifiable()) {
                    return;
                }
                this.path_ = mq6.M(gVar);
            }

            private void ensureSpanIsMutable() {
                bx7.g gVar = this.span_;
                if (gVar.isModifiable()) {
                    return;
                }
                this.span_ = mq6.M(gVar);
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
            public void setLeadingComments(String value) {
                value.getClass();
                this.bitField0_ |= 1;
                this.leadingComments_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setLeadingCommentsBytes(vi1 value) {
                this.leadingComments_ = value.toStringUtf8();
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setLeadingDetachedComments(int index, String value) {
                value.getClass();
                ensureLeadingDetachedCommentsIsMutable();
                this.leadingDetachedComments_.set(index, value);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setPath(int index, int value) {
                ensurePathIsMutable();
                this.path_.setInt(index, value);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setSpan(int index, int value) {
                ensureSpanIsMutable();
                this.span_.setInt(index, value);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setTrailingComments(String value) {
                value.getClass();
                this.bitField0_ |= 2;
                this.trailingComments_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setTrailingCommentsBytes(vi1 value) {
                this.trailingComments_ = value.toStringUtf8();
                this.bitField0_ |= 2;
            }

            @Override // l04.s0.c
            public String getLeadingComments() {
                return this.leadingComments_;
            }

            @Override // l04.s0.c
            public vi1 getLeadingCommentsBytes() {
                return vi1.copyFromUtf8(this.leadingComments_);
            }

            @Override // l04.s0.c
            public String getLeadingDetachedComments(int index) {
                return this.leadingDetachedComments_.get(index);
            }

            @Override // l04.s0.c
            public vi1 getLeadingDetachedCommentsBytes(int index) {
                return vi1.copyFromUtf8(this.leadingDetachedComments_.get(index));
            }

            @Override // l04.s0.c
            public int getLeadingDetachedCommentsCount() {
                return this.leadingDetachedComments_.size();
            }

            @Override // l04.s0.c
            public List<String> getLeadingDetachedCommentsList() {
                return this.leadingDetachedComments_;
            }

            @Override // l04.s0.c
            public int getPath(int index) {
                return this.path_.getInt(index);
            }

            @Override // l04.s0.c
            public int getPathCount() {
                return this.path_.size();
            }

            @Override // l04.s0.c
            public List<Integer> getPathList() {
                return this.path_;
            }

            @Override // l04.s0.c
            public int getSpan(int index) {
                return this.span_.getInt(index);
            }

            @Override // l04.s0.c
            public int getSpanCount() {
                return this.span_.size();
            }

            @Override // l04.s0.c
            public List<Integer> getSpanList() {
                return this.span_;
            }

            @Override // l04.s0.c
            public String getTrailingComments() {
                return this.trailingComments_;
            }

            @Override // l04.s0.c
            public vi1 getTrailingCommentsBytes() {
                return vi1.copyFromUtf8(this.trailingComments_);
            }

            @Override // l04.s0.c
            public boolean hasLeadingComments() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // l04.s0.c
            public boolean hasTrailingComments() {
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
                        return mq6.P(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0003\u0000\u0001'\u0002'\u0003ဈ\u0000\u0004ဈ\u0001\u0006\u001a", new Object[]{"bitField0_", "path_", "span_", "leadingComments_", "trailingComments_", "leadingDetachedComments_"});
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
            String getLeadingComments();

            vi1 getLeadingCommentsBytes();

            String getLeadingDetachedComments(int index);

            vi1 getLeadingDetachedCommentsBytes(int index);

            int getLeadingDetachedCommentsCount();

            List<String> getLeadingDetachedCommentsList();

            int getPath(int index);

            int getPathCount();

            List<Integer> getPathList();

            int getSpan(int index);

            int getSpanCount();

            List<Integer> getSpanList();

            String getTrailingComments();

            vi1 getTrailingCommentsBytes();

            boolean hasLeadingComments();

            boolean hasTrailingComments();
        }

        static {
            s0 s0Var = new s0();
            DEFAULT_INSTANCE = s0Var;
            mq6.g0(s0.class, s0Var);
        }

        private s0() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllLocation(Iterable<? extends b> values) {
            ensureLocationIsMutable();
            d3.a(values, this.location_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addLocation(b value) {
            value.getClass();
            ensureLocationIsMutable();
            this.location_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLocation() {
            this.location_ = mq6.w();
        }

        private void ensureLocationIsMutable() {
            bx7.l<b> lVar = this.location_;
            if (lVar.isModifiable()) {
                return;
            }
            this.location_ = mq6.O(lVar);
        }

        public static s0 getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.m();
        }

        public static s0 parseDelimitedFrom(InputStream input) throws IOException {
            return (s0) mq6.R(DEFAULT_INSTANCE, input);
        }

        public static s0 parseFrom(ByteBuffer data) throws i18 {
            return (s0) mq6.Z(DEFAULT_INSTANCE, data);
        }

        public static z0c<s0> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeLocation(int index) {
            ensureLocationIsMutable();
            this.location_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLocation(int index, b value) {
            value.getClass();
            ensureLocationIsMutable();
            this.location_.set(index, value);
        }

        @Override // l04.t0
        public b getLocation(int index) {
            return this.location_.get(index);
        }

        @Override // l04.t0
        public int getLocationCount() {
            return this.location_.size();
        }

        @Override // l04.t0
        public List<b> getLocationList() {
            return this.location_;
        }

        public c getLocationOrBuilder(int index) {
            return this.location_.get(index);
        }

        public List<? extends c> getLocationOrBuilderList() {
            return this.location_;
        }

        @Override // defpackage.mq6
        public final Object q(mq6.i method, Object arg0, Object arg1) {
            a aVar = null;
            switch (a.a[method.ordinal()]) {
                case 1:
                    return new s0();
                case 2:
                    return new a(aVar);
                case 3:
                    return mq6.P(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"location_", b.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    z0c<s0> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (s0.class) {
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

        public static a newBuilder(s0 prototype) {
            return DEFAULT_INSTANCE.n(prototype);
        }

        public static s0 parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (s0) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static s0 parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
            return (s0) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static s0 parseFrom(vi1 data) throws i18 {
            return (s0) mq6.T(DEFAULT_INSTANCE, data);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addLocation(int index, b value) {
            value.getClass();
            ensureLocationIsMutable();
            this.location_.add(index, value);
        }

        public static s0 parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
            return (s0) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static s0 parseFrom(byte[] data) throws i18 {
            return (s0) mq6.b0(DEFAULT_INSTANCE, data);
        }

        public static s0 parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
            return (s0) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static s0 parseFrom(InputStream input) throws IOException {
            return (s0) mq6.X(DEFAULT_INSTANCE, input);
        }

        public static s0 parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (s0) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static s0 parseFrom(n42 input) throws IOException {
            return (s0) mq6.V(DEFAULT_INSTANCE, input);
        }

        public static s0 parseFrom(n42 input, q75 extensionRegistry) throws IOException {
            return (s0) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
        }
    }

    public interface t extends oca {
        String getDefaultValue();

        vi1 getDefaultValueBytes();

        String getExtendee();

        vi1 getExtendeeBytes();

        String getJsonName();

        vi1 getJsonNameBytes();

        s.b getLabel();

        String getName();

        vi1 getNameBytes();

        int getNumber();

        int getOneofIndex();

        u getOptions();

        boolean getProto3Optional();

        s.c getType();

        String getTypeName();

        vi1 getTypeNameBytes();

        boolean hasDefaultValue();

        boolean hasExtendee();

        boolean hasJsonName();

        boolean hasLabel();

        boolean hasName();

        boolean hasNumber();

        boolean hasOneofIndex();

        boolean hasOptions();

        boolean hasProto3Optional();

        boolean hasType();

        boolean hasTypeName();
    }

    public interface t0 extends oca {
        s0.b getLocation(int index);

        int getLocationCount();

        List<s0.b> getLocationList();
    }

    public static final class u extends mq6.e<u, b> implements v {
        public static final int CTYPE_FIELD_NUMBER = 1;
        public static final int DEBUG_REDACT_FIELD_NUMBER = 16;
        private static final u DEFAULT_INSTANCE;
        public static final int DEPRECATED_FIELD_NUMBER = 3;
        public static final int EDITION_DEFAULTS_FIELD_NUMBER = 20;
        public static final int FEATURES_FIELD_NUMBER = 21;
        public static final int FEATURE_SUPPORT_FIELD_NUMBER = 22;
        public static final int JSTYPE_FIELD_NUMBER = 6;
        public static final int LAZY_FIELD_NUMBER = 5;
        public static final int PACKED_FIELD_NUMBER = 2;
        private static volatile z0c<u> PARSER = null;
        public static final int RETENTION_FIELD_NUMBER = 17;
        public static final int TARGETS_FIELD_NUMBER = 19;
        public static final int UNINTERPRETED_OPTION_FIELD_NUMBER = 999;
        public static final int UNVERIFIED_LAZY_FIELD_NUMBER = 15;
        public static final int WEAK_FIELD_NUMBER = 10;
        private static final bx7.h.a<j> targets_converter_ = new a();
        private int bitField0_;
        private int ctype_;
        private boolean debugRedact_;
        private boolean deprecated_;
        private f featureSupport_;
        private o features_;
        private int jstype_;
        private boolean lazy_;
        private boolean packed_;
        private int retention_;
        private boolean unverifiedLazy_;
        private boolean weak_;
        private byte memoizedIsInitialized = 2;
        private bx7.g targets_ = mq6.u();
        private bx7.l<d> editionDefaults_ = mq6.w();
        private bx7.l<u0> uninterpretedOption_ = mq6.w();

        public class a implements bx7.h.a<j> {
            @Override // bx7.h.a
            public j convert(int from) {
                j jVarForNumber = j.forNumber(from);
                return jVarForNumber == null ? j.TARGET_TYPE_UNKNOWN : jVarForNumber;
            }
        }

        public static final class b extends mq6.d<u, b> implements v {
            public /* synthetic */ b(a aVar) {
                this();
            }

            public b addAllEditionDefaults(Iterable<? extends d> values) {
                e();
                ((u) this.b).addAllEditionDefaults(values);
                return this;
            }

            public b addAllTargets(Iterable<? extends j> values) {
                e();
                ((u) this.b).addAllTargets(values);
                return this;
            }

            public b addAllUninterpretedOption(Iterable<? extends u0> values) {
                e();
                ((u) this.b).addAllUninterpretedOption(values);
                return this;
            }

            public b addEditionDefaults(d value) {
                e();
                ((u) this.b).addEditionDefaults(value);
                return this;
            }

            public b addTargets(j value) {
                e();
                ((u) this.b).addTargets(value);
                return this;
            }

            public b addUninterpretedOption(u0 value) {
                e();
                ((u) this.b).addUninterpretedOption(value);
                return this;
            }

            public b clearCtype() {
                e();
                ((u) this.b).clearCtype();
                return this;
            }

            public b clearDebugRedact() {
                e();
                ((u) this.b).clearDebugRedact();
                return this;
            }

            public b clearDeprecated() {
                e();
                ((u) this.b).clearDeprecated();
                return this;
            }

            public b clearEditionDefaults() {
                e();
                ((u) this.b).clearEditionDefaults();
                return this;
            }

            public b clearFeatureSupport() {
                e();
                ((u) this.b).clearFeatureSupport();
                return this;
            }

            public b clearFeatures() {
                e();
                ((u) this.b).clearFeatures();
                return this;
            }

            public b clearJstype() {
                e();
                ((u) this.b).clearJstype();
                return this;
            }

            public b clearLazy() {
                e();
                ((u) this.b).clearLazy();
                return this;
            }

            public b clearPacked() {
                e();
                ((u) this.b).clearPacked();
                return this;
            }

            public b clearRetention() {
                e();
                ((u) this.b).clearRetention();
                return this;
            }

            public b clearTargets() {
                e();
                ((u) this.b).clearTargets();
                return this;
            }

            public b clearUninterpretedOption() {
                e();
                ((u) this.b).clearUninterpretedOption();
                return this;
            }

            public b clearUnverifiedLazy() {
                e();
                ((u) this.b).clearUnverifiedLazy();
                return this;
            }

            public b clearWeak() {
                e();
                ((u) this.b).clearWeak();
                return this;
            }

            @Override // l04.v
            public c getCtype() {
                return ((u) this.b).getCtype();
            }

            @Override // l04.v
            public boolean getDebugRedact() {
                return ((u) this.b).getDebugRedact();
            }

            @Override // l04.v
            public boolean getDeprecated() {
                return ((u) this.b).getDeprecated();
            }

            @Override // l04.v
            public d getEditionDefaults(int index) {
                return ((u) this.b).getEditionDefaults(index);
            }

            @Override // l04.v
            public int getEditionDefaultsCount() {
                return ((u) this.b).getEditionDefaultsCount();
            }

            @Override // l04.v
            public List<d> getEditionDefaultsList() {
                return Collections.unmodifiableList(((u) this.b).getEditionDefaultsList());
            }

            @Override // l04.v
            public f getFeatureSupport() {
                return ((u) this.b).getFeatureSupport();
            }

            @Override // l04.v
            public o getFeatures() {
                return ((u) this.b).getFeatures();
            }

            @Override // l04.v
            public h getJstype() {
                return ((u) this.b).getJstype();
            }

            @Override // l04.v
            public boolean getLazy() {
                return ((u) this.b).getLazy();
            }

            @Override // l04.v
            public boolean getPacked() {
                return ((u) this.b).getPacked();
            }

            @Override // l04.v
            public i getRetention() {
                return ((u) this.b).getRetention();
            }

            @Override // l04.v
            public j getTargets(int index) {
                return ((u) this.b).getTargets(index);
            }

            @Override // l04.v
            public int getTargetsCount() {
                return ((u) this.b).getTargetsCount();
            }

            @Override // l04.v
            public List<j> getTargetsList() {
                return ((u) this.b).getTargetsList();
            }

            @Override // l04.v
            public u0 getUninterpretedOption(int index) {
                return ((u) this.b).getUninterpretedOption(index);
            }

            @Override // l04.v
            public int getUninterpretedOptionCount() {
                return ((u) this.b).getUninterpretedOptionCount();
            }

            @Override // l04.v
            public List<u0> getUninterpretedOptionList() {
                return Collections.unmodifiableList(((u) this.b).getUninterpretedOptionList());
            }

            @Override // l04.v
            public boolean getUnverifiedLazy() {
                return ((u) this.b).getUnverifiedLazy();
            }

            @Override // l04.v
            public boolean getWeak() {
                return ((u) this.b).getWeak();
            }

            @Override // l04.v
            public boolean hasCtype() {
                return ((u) this.b).hasCtype();
            }

            @Override // l04.v
            public boolean hasDebugRedact() {
                return ((u) this.b).hasDebugRedact();
            }

            @Override // l04.v
            public boolean hasDeprecated() {
                return ((u) this.b).hasDeprecated();
            }

            @Override // l04.v
            public boolean hasFeatureSupport() {
                return ((u) this.b).hasFeatureSupport();
            }

            @Override // l04.v
            public boolean hasFeatures() {
                return ((u) this.b).hasFeatures();
            }

            @Override // l04.v
            public boolean hasJstype() {
                return ((u) this.b).hasJstype();
            }

            @Override // l04.v
            public boolean hasLazy() {
                return ((u) this.b).hasLazy();
            }

            @Override // l04.v
            public boolean hasPacked() {
                return ((u) this.b).hasPacked();
            }

            @Override // l04.v
            public boolean hasRetention() {
                return ((u) this.b).hasRetention();
            }

            @Override // l04.v
            public boolean hasUnverifiedLazy() {
                return ((u) this.b).hasUnverifiedLazy();
            }

            @Override // l04.v
            public boolean hasWeak() {
                return ((u) this.b).hasWeak();
            }

            public b mergeFeatureSupport(f value) {
                e();
                ((u) this.b).mergeFeatureSupport(value);
                return this;
            }

            public b mergeFeatures(o value) {
                e();
                ((u) this.b).mergeFeatures(value);
                return this;
            }

            public b removeEditionDefaults(int index) {
                e();
                ((u) this.b).removeEditionDefaults(index);
                return this;
            }

            public b removeUninterpretedOption(int index) {
                e();
                ((u) this.b).removeUninterpretedOption(index);
                return this;
            }

            public b setCtype(c value) {
                e();
                ((u) this.b).setCtype(value);
                return this;
            }

            public b setDebugRedact(boolean value) {
                e();
                ((u) this.b).setDebugRedact(value);
                return this;
            }

            public b setDeprecated(boolean value) {
                e();
                ((u) this.b).setDeprecated(value);
                return this;
            }

            public b setEditionDefaults(int index, d value) {
                e();
                ((u) this.b).setEditionDefaults(index, value);
                return this;
            }

            public b setFeatureSupport(f value) {
                e();
                ((u) this.b).setFeatureSupport(value);
                return this;
            }

            public b setFeatures(o value) {
                e();
                ((u) this.b).setFeatures(value);
                return this;
            }

            public b setJstype(h value) {
                e();
                ((u) this.b).setJstype(value);
                return this;
            }

            public b setLazy(boolean value) {
                e();
                ((u) this.b).setLazy(value);
                return this;
            }

            public b setPacked(boolean value) {
                e();
                ((u) this.b).setPacked(value);
                return this;
            }

            public b setRetention(i value) {
                e();
                ((u) this.b).setRetention(value);
                return this;
            }

            public b setTargets(int index, j value) {
                e();
                ((u) this.b).setTargets(index, value);
                return this;
            }

            public b setUninterpretedOption(int index, u0 value) {
                e();
                ((u) this.b).setUninterpretedOption(index, value);
                return this;
            }

            public b setUnverifiedLazy(boolean value) {
                e();
                ((u) this.b).setUnverifiedLazy(value);
                return this;
            }

            public b setWeak(boolean value) {
                e();
                ((u) this.b).setWeak(value);
                return this;
            }

            private b() {
                super(u.DEFAULT_INSTANCE);
            }

            public b addEditionDefaults(int index, d value) {
                e();
                ((u) this.b).addEditionDefaults(index, value);
                return this;
            }

            public b addUninterpretedOption(int index, u0 value) {
                e();
                ((u) this.b).addUninterpretedOption(index, value);
                return this;
            }

            public b setEditionDefaults(int index, d.a builderForValue) {
                e();
                ((u) this.b).setEditionDefaults(index, builderForValue.build());
                return this;
            }

            public b setFeatureSupport(f.a builderForValue) {
                e();
                ((u) this.b).setFeatureSupport(builderForValue.build());
                return this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public b setFeatures(o.a builderForValue) {
                e();
                ((u) this.b).setFeatures((o) builderForValue.build());
                return this;
            }

            public b setUninterpretedOption(int index, u0.a builderForValue) {
                e();
                ((u) this.b).setUninterpretedOption(index, builderForValue.build());
                return this;
            }

            public b addEditionDefaults(d.a builderForValue) {
                e();
                ((u) this.b).addEditionDefaults(builderForValue.build());
                return this;
            }

            public b addUninterpretedOption(u0.a builderForValue) {
                e();
                ((u) this.b).addUninterpretedOption(builderForValue.build());
                return this;
            }

            public b addEditionDefaults(int index, d.a builderForValue) {
                e();
                ((u) this.b).addEditionDefaults(index, builderForValue.build());
                return this;
            }

            public b addUninterpretedOption(int index, u0.a builderForValue) {
                e();
                ((u) this.b).addUninterpretedOption(index, builderForValue.build());
                return this;
            }
        }

        public enum c implements bx7.c {
            STRING(0),
            CORD(1),
            STRING_PIECE(2);

            public static final bx7.d<c> C = new a();
            public static final int e = 0;
            public static final int f = 1;
            public static final int m = 2;
            public final int a;

            public class a implements bx7.d<c> {
                @Override // bx7.d
                public c findValueByNumber(int number) {
                    return c.forNumber(number);
                }
            }

            public static final class b implements bx7.e {
                public static final bx7.e a = new b();

                private b() {
                }

                @Override // bx7.e
                public boolean isInRange(int number) {
                    return c.forNumber(number) != null;
                }
            }

            c(int value) {
                this.a = value;
            }

            public static c forNumber(int value) {
                if (value == 0) {
                    return STRING;
                }
                if (value == 1) {
                    return CORD;
                }
                if (value != 2) {
                    return null;
                }
                return STRING_PIECE;
            }

            public static bx7.d<c> internalGetValueMap() {
                return C;
            }

            public static bx7.e internalGetVerifier() {
                return b.a;
            }

            @Override // bx7.c
            public final int getNumber() {
                return this.a;
            }

            @Deprecated
            public static c valueOf(int value) {
                return forNumber(value);
            }
        }

        public static final class d extends mq6<d, a> implements e {
            private static final d DEFAULT_INSTANCE;
            public static final int EDITION_FIELD_NUMBER = 3;
            private static volatile z0c<d> PARSER = null;
            public static final int VALUE_FIELD_NUMBER = 2;
            private int bitField0_;
            private int edition_;
            private String value_ = "";

            public static final class a extends mq6.b<d, a> implements e {
                public /* synthetic */ a(a aVar) {
                    this();
                }

                public a clearEdition() {
                    e();
                    ((d) this.b).clearEdition();
                    return this;
                }

                public a clearValue() {
                    e();
                    ((d) this.b).clearValue();
                    return this;
                }

                @Override // l04.u.e
                public d getEdition() {
                    return ((d) this.b).getEdition();
                }

                @Override // l04.u.e
                public String getValue() {
                    return ((d) this.b).getValue();
                }

                @Override // l04.u.e
                public vi1 getValueBytes() {
                    return ((d) this.b).getValueBytes();
                }

                @Override // l04.u.e
                public boolean hasEdition() {
                    return ((d) this.b).hasEdition();
                }

                @Override // l04.u.e
                public boolean hasValue() {
                    return ((d) this.b).hasValue();
                }

                public a setEdition(d value) {
                    e();
                    ((d) this.b).setEdition(value);
                    return this;
                }

                public a setValue(String value) {
                    e();
                    ((d) this.b).setValue(value);
                    return this;
                }

                public a setValueBytes(vi1 value) {
                    e();
                    ((d) this.b).setValueBytes(value);
                    return this;
                }

                private a() {
                    super(d.DEFAULT_INSTANCE);
                }
            }

            static {
                d dVar = new d();
                DEFAULT_INSTANCE = dVar;
                mq6.g0(d.class, dVar);
            }

            private d() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearEdition() {
                this.bitField0_ &= -2;
                this.edition_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearValue() {
                this.bitField0_ &= -3;
                this.value_ = getDefaultInstance().getValue();
            }

            public static d getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.m();
            }

            public static d parseDelimitedFrom(InputStream input) throws IOException {
                return (d) mq6.R(DEFAULT_INSTANCE, input);
            }

            public static d parseFrom(ByteBuffer data) throws i18 {
                return (d) mq6.Z(DEFAULT_INSTANCE, data);
            }

            public static z0c<d> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setEdition(d value) {
                this.edition_ = value.getNumber();
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setValue(String value) {
                value.getClass();
                this.bitField0_ |= 2;
                this.value_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setValueBytes(vi1 value) {
                this.value_ = value.toStringUtf8();
                this.bitField0_ |= 2;
            }

            @Override // l04.u.e
            public d getEdition() {
                d dVarForNumber = d.forNumber(this.edition_);
                return dVarForNumber == null ? d.EDITION_UNKNOWN : dVarForNumber;
            }

            @Override // l04.u.e
            public String getValue() {
                return this.value_;
            }

            @Override // l04.u.e
            public vi1 getValueBytes() {
                return vi1.copyFromUtf8(this.value_);
            }

            @Override // l04.u.e
            public boolean hasEdition() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // l04.u.e
            public boolean hasValue() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // defpackage.mq6
            public final Object q(mq6.i method, Object arg0, Object arg1) {
                a aVar = null;
                switch (a.a[method.ordinal()]) {
                    case 1:
                        return new d();
                    case 2:
                        return new a(aVar);
                    case 3:
                        return mq6.P(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0000\u0002ဈ\u0001\u0003᠌\u0000", new Object[]{"bitField0_", "value_", "edition_", d.internalGetVerifier()});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        z0c<d> cVar = PARSER;
                        if (cVar == null) {
                            synchronized (d.class) {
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

            public static a newBuilder(d prototype) {
                return DEFAULT_INSTANCE.n(prototype);
            }

            public static d parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
                return (d) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static d parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
                return (d) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static d parseFrom(vi1 data) throws i18 {
                return (d) mq6.T(DEFAULT_INSTANCE, data);
            }

            public static d parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
                return (d) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static d parseFrom(byte[] data) throws i18 {
                return (d) mq6.b0(DEFAULT_INSTANCE, data);
            }

            public static d parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
                return (d) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static d parseFrom(InputStream input) throws IOException {
                return (d) mq6.X(DEFAULT_INSTANCE, input);
            }

            public static d parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
                return (d) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static d parseFrom(n42 input) throws IOException {
                return (d) mq6.V(DEFAULT_INSTANCE, input);
            }

            public static d parseFrom(n42 input, q75 extensionRegistry) throws IOException {
                return (d) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
            }
        }

        public interface e extends oca {
            d getEdition();

            String getValue();

            vi1 getValueBytes();

            boolean hasEdition();

            boolean hasValue();
        }

        public static final class f extends mq6<f, a> implements g {
            private static final f DEFAULT_INSTANCE;
            public static final int DEPRECATION_WARNING_FIELD_NUMBER = 3;
            public static final int EDITION_DEPRECATED_FIELD_NUMBER = 2;
            public static final int EDITION_INTRODUCED_FIELD_NUMBER = 1;
            public static final int EDITION_REMOVED_FIELD_NUMBER = 4;
            private static volatile z0c<f> PARSER;
            private int bitField0_;
            private String deprecationWarning_ = "";
            private int editionDeprecated_;
            private int editionIntroduced_;
            private int editionRemoved_;

            public static final class a extends mq6.b<f, a> implements g {
                public /* synthetic */ a(a aVar) {
                    this();
                }

                public a clearDeprecationWarning() {
                    e();
                    ((f) this.b).clearDeprecationWarning();
                    return this;
                }

                public a clearEditionDeprecated() {
                    e();
                    ((f) this.b).clearEditionDeprecated();
                    return this;
                }

                public a clearEditionIntroduced() {
                    e();
                    ((f) this.b).clearEditionIntroduced();
                    return this;
                }

                public a clearEditionRemoved() {
                    e();
                    ((f) this.b).clearEditionRemoved();
                    return this;
                }

                @Override // l04.u.g
                public String getDeprecationWarning() {
                    return ((f) this.b).getDeprecationWarning();
                }

                @Override // l04.u.g
                public vi1 getDeprecationWarningBytes() {
                    return ((f) this.b).getDeprecationWarningBytes();
                }

                @Override // l04.u.g
                public d getEditionDeprecated() {
                    return ((f) this.b).getEditionDeprecated();
                }

                @Override // l04.u.g
                public d getEditionIntroduced() {
                    return ((f) this.b).getEditionIntroduced();
                }

                @Override // l04.u.g
                public d getEditionRemoved() {
                    return ((f) this.b).getEditionRemoved();
                }

                @Override // l04.u.g
                public boolean hasDeprecationWarning() {
                    return ((f) this.b).hasDeprecationWarning();
                }

                @Override // l04.u.g
                public boolean hasEditionDeprecated() {
                    return ((f) this.b).hasEditionDeprecated();
                }

                @Override // l04.u.g
                public boolean hasEditionIntroduced() {
                    return ((f) this.b).hasEditionIntroduced();
                }

                @Override // l04.u.g
                public boolean hasEditionRemoved() {
                    return ((f) this.b).hasEditionRemoved();
                }

                public a setDeprecationWarning(String value) {
                    e();
                    ((f) this.b).setDeprecationWarning(value);
                    return this;
                }

                public a setDeprecationWarningBytes(vi1 value) {
                    e();
                    ((f) this.b).setDeprecationWarningBytes(value);
                    return this;
                }

                public a setEditionDeprecated(d value) {
                    e();
                    ((f) this.b).setEditionDeprecated(value);
                    return this;
                }

                public a setEditionIntroduced(d value) {
                    e();
                    ((f) this.b).setEditionIntroduced(value);
                    return this;
                }

                public a setEditionRemoved(d value) {
                    e();
                    ((f) this.b).setEditionRemoved(value);
                    return this;
                }

                private a() {
                    super(f.DEFAULT_INSTANCE);
                }
            }

            static {
                f fVar = new f();
                DEFAULT_INSTANCE = fVar;
                mq6.g0(f.class, fVar);
            }

            private f() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearDeprecationWarning() {
                this.bitField0_ &= -5;
                this.deprecationWarning_ = getDefaultInstance().getDeprecationWarning();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearEditionDeprecated() {
                this.bitField0_ &= -3;
                this.editionDeprecated_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearEditionIntroduced() {
                this.bitField0_ &= -2;
                this.editionIntroduced_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearEditionRemoved() {
                this.bitField0_ &= -9;
                this.editionRemoved_ = 0;
            }

            public static f getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.m();
            }

            public static f parseDelimitedFrom(InputStream input) throws IOException {
                return (f) mq6.R(DEFAULT_INSTANCE, input);
            }

            public static f parseFrom(ByteBuffer data) throws i18 {
                return (f) mq6.Z(DEFAULT_INSTANCE, data);
            }

            public static z0c<f> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setDeprecationWarning(String value) {
                value.getClass();
                this.bitField0_ |= 4;
                this.deprecationWarning_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setDeprecationWarningBytes(vi1 value) {
                this.deprecationWarning_ = value.toStringUtf8();
                this.bitField0_ |= 4;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setEditionDeprecated(d value) {
                this.editionDeprecated_ = value.getNumber();
                this.bitField0_ |= 2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setEditionIntroduced(d value) {
                this.editionIntroduced_ = value.getNumber();
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setEditionRemoved(d value) {
                this.editionRemoved_ = value.getNumber();
                this.bitField0_ |= 8;
            }

            @Override // l04.u.g
            public String getDeprecationWarning() {
                return this.deprecationWarning_;
            }

            @Override // l04.u.g
            public vi1 getDeprecationWarningBytes() {
                return vi1.copyFromUtf8(this.deprecationWarning_);
            }

            @Override // l04.u.g
            public d getEditionDeprecated() {
                d dVarForNumber = d.forNumber(this.editionDeprecated_);
                return dVarForNumber == null ? d.EDITION_UNKNOWN : dVarForNumber;
            }

            @Override // l04.u.g
            public d getEditionIntroduced() {
                d dVarForNumber = d.forNumber(this.editionIntroduced_);
                return dVarForNumber == null ? d.EDITION_UNKNOWN : dVarForNumber;
            }

            @Override // l04.u.g
            public d getEditionRemoved() {
                d dVarForNumber = d.forNumber(this.editionRemoved_);
                return dVarForNumber == null ? d.EDITION_UNKNOWN : dVarForNumber;
            }

            @Override // l04.u.g
            public boolean hasDeprecationWarning() {
                return (this.bitField0_ & 4) != 0;
            }

            @Override // l04.u.g
            public boolean hasEditionDeprecated() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // l04.u.g
            public boolean hasEditionIntroduced() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // l04.u.g
            public boolean hasEditionRemoved() {
                return (this.bitField0_ & 8) != 0;
            }

            @Override // defpackage.mq6
            public final Object q(mq6.i method, Object arg0, Object arg1) {
                a aVar = null;
                switch (a.a[method.ordinal()]) {
                    case 1:
                        return new f();
                    case 2:
                        return new a(aVar);
                    case 3:
                        return mq6.P(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003ဈ\u0002\u0004᠌\u0003", new Object[]{"bitField0_", "editionIntroduced_", d.internalGetVerifier(), "editionDeprecated_", d.internalGetVerifier(), "deprecationWarning_", "editionRemoved_", d.internalGetVerifier()});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        z0c<f> cVar = PARSER;
                        if (cVar == null) {
                            synchronized (f.class) {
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

            public static a newBuilder(f prototype) {
                return DEFAULT_INSTANCE.n(prototype);
            }

            public static f parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
                return (f) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static f parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
                return (f) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static f parseFrom(vi1 data) throws i18 {
                return (f) mq6.T(DEFAULT_INSTANCE, data);
            }

            public static f parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
                return (f) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static f parseFrom(byte[] data) throws i18 {
                return (f) mq6.b0(DEFAULT_INSTANCE, data);
            }

            public static f parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
                return (f) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static f parseFrom(InputStream input) throws IOException {
                return (f) mq6.X(DEFAULT_INSTANCE, input);
            }

            public static f parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
                return (f) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static f parseFrom(n42 input) throws IOException {
                return (f) mq6.V(DEFAULT_INSTANCE, input);
            }

            public static f parseFrom(n42 input, q75 extensionRegistry) throws IOException {
                return (f) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
            }
        }

        public interface g extends oca {
            String getDeprecationWarning();

            vi1 getDeprecationWarningBytes();

            d getEditionDeprecated();

            d getEditionIntroduced();

            d getEditionRemoved();

            boolean hasDeprecationWarning();

            boolean hasEditionDeprecated();

            boolean hasEditionIntroduced();

            boolean hasEditionRemoved();
        }

        public enum h implements bx7.c {
            JS_NORMAL(0),
            JS_STRING(1),
            JS_NUMBER(2);

            public static final bx7.d<h> C = new a();
            public static final int e = 0;
            public static final int f = 1;
            public static final int m = 2;
            public final int a;

            public class a implements bx7.d<h> {
                @Override // bx7.d
                public h findValueByNumber(int number) {
                    return h.forNumber(number);
                }
            }

            public static final class b implements bx7.e {
                public static final bx7.e a = new b();

                private b() {
                }

                @Override // bx7.e
                public boolean isInRange(int number) {
                    return h.forNumber(number) != null;
                }
            }

            h(int value) {
                this.a = value;
            }

            public static h forNumber(int value) {
                if (value == 0) {
                    return JS_NORMAL;
                }
                if (value == 1) {
                    return JS_STRING;
                }
                if (value != 2) {
                    return null;
                }
                return JS_NUMBER;
            }

            public static bx7.d<h> internalGetValueMap() {
                return C;
            }

            public static bx7.e internalGetVerifier() {
                return b.a;
            }

            @Override // bx7.c
            public final int getNumber() {
                return this.a;
            }

            @Deprecated
            public static h valueOf(int value) {
                return forNumber(value);
            }
        }

        public enum i implements bx7.c {
            RETENTION_UNKNOWN(0),
            RETENTION_RUNTIME(1),
            RETENTION_SOURCE(2);

            public static final bx7.d<i> C = new a();
            public static final int e = 0;
            public static final int f = 1;
            public static final int m = 2;
            public final int a;

            public class a implements bx7.d<i> {
                @Override // bx7.d
                public i findValueByNumber(int number) {
                    return i.forNumber(number);
                }
            }

            public static final class b implements bx7.e {
                public static final bx7.e a = new b();

                private b() {
                }

                @Override // bx7.e
                public boolean isInRange(int number) {
                    return i.forNumber(number) != null;
                }
            }

            i(int value) {
                this.a = value;
            }

            public static i forNumber(int value) {
                if (value == 0) {
                    return RETENTION_UNKNOWN;
                }
                if (value == 1) {
                    return RETENTION_RUNTIME;
                }
                if (value != 2) {
                    return null;
                }
                return RETENTION_SOURCE;
            }

            public static bx7.d<i> internalGetValueMap() {
                return C;
            }

            public static bx7.e internalGetVerifier() {
                return b.a;
            }

            @Override // bx7.c
            public final int getNumber() {
                return this.a;
            }

            @Deprecated
            public static i valueOf(int value) {
                return forNumber(value);
            }
        }

        public enum j implements bx7.c {
            TARGET_TYPE_UNKNOWN(0),
            TARGET_TYPE_FILE(1),
            TARGET_TYPE_EXTENSION_RANGE(2),
            TARGET_TYPE_MESSAGE(3),
            TARGET_TYPE_FIELD(4),
            TARGET_TYPE_ONEOF(5),
            TARGET_TYPE_ENUM(6),
            TARGET_TYPE_ENUM_ENTRY(7),
            TARGET_TYPE_SERVICE(8),
            TARGET_TYPE_METHOD(9);

            public static final int M = 0;
            public static final int N = 1;
            public static final int Q = 2;
            public static final int X = 3;
            public static final int Y = 4;
            public static final int Z = 5;
            public static final int g1 = 6;
            public static final int h1 = 7;
            public static final int i1 = 8;
            public static final int j1 = 9;
            public static final bx7.d<j> k1 = new a();
            public final int a;

            public class a implements bx7.d<j> {
                @Override // bx7.d
                public j findValueByNumber(int number) {
                    return j.forNumber(number);
                }
            }

            public static final class b implements bx7.e {
                public static final bx7.e a = new b();

                private b() {
                }

                @Override // bx7.e
                public boolean isInRange(int number) {
                    return j.forNumber(number) != null;
                }
            }

            j(int value) {
                this.a = value;
            }

            public static j forNumber(int value) {
                switch (value) {
                    case 0:
                        return TARGET_TYPE_UNKNOWN;
                    case 1:
                        return TARGET_TYPE_FILE;
                    case 2:
                        return TARGET_TYPE_EXTENSION_RANGE;
                    case 3:
                        return TARGET_TYPE_MESSAGE;
                    case 4:
                        return TARGET_TYPE_FIELD;
                    case 5:
                        return TARGET_TYPE_ONEOF;
                    case 6:
                        return TARGET_TYPE_ENUM;
                    case 7:
                        return TARGET_TYPE_ENUM_ENTRY;
                    case 8:
                        return TARGET_TYPE_SERVICE;
                    case 9:
                        return TARGET_TYPE_METHOD;
                    default:
                        return null;
                }
            }

            public static bx7.d<j> internalGetValueMap() {
                return k1;
            }

            public static bx7.e internalGetVerifier() {
                return b.a;
            }

            @Override // bx7.c
            public final int getNumber() {
                return this.a;
            }

            @Deprecated
            public static j valueOf(int value) {
                return forNumber(value);
            }
        }

        static {
            u uVar = new u();
            DEFAULT_INSTANCE = uVar;
            mq6.g0(u.class, uVar);
        }

        private u() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllEditionDefaults(Iterable<? extends d> values) {
            ensureEditionDefaultsIsMutable();
            d3.a(values, this.editionDefaults_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllTargets(Iterable<? extends j> values) {
            ensureTargetsIsMutable();
            Iterator<? extends j> it = values.iterator();
            while (it.hasNext()) {
                this.targets_.addInt(it.next().getNumber());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllUninterpretedOption(Iterable<? extends u0> values) {
            ensureUninterpretedOptionIsMutable();
            d3.a(values, this.uninterpretedOption_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addEditionDefaults(d value) {
            value.getClass();
            ensureEditionDefaultsIsMutable();
            this.editionDefaults_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addTargets(j value) {
            value.getClass();
            ensureTargetsIsMutable();
            this.targets_.addInt(value.getNumber());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addUninterpretedOption(u0 value) {
            value.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCtype() {
            this.bitField0_ &= -2;
            this.ctype_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDebugRedact() {
            this.bitField0_ &= -129;
            this.debugRedact_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDeprecated() {
            this.bitField0_ &= -33;
            this.deprecated_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEditionDefaults() {
            this.editionDefaults_ = mq6.w();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFeatureSupport() {
            this.featureSupport_ = null;
            this.bitField0_ &= -1025;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFeatures() {
            this.features_ = null;
            this.bitField0_ &= -513;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearJstype() {
            this.bitField0_ &= -5;
            this.jstype_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLazy() {
            this.bitField0_ &= -9;
            this.lazy_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPacked() {
            this.bitField0_ &= -3;
            this.packed_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRetention() {
            this.bitField0_ &= -257;
            this.retention_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTargets() {
            this.targets_ = mq6.u();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUninterpretedOption() {
            this.uninterpretedOption_ = mq6.w();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUnverifiedLazy() {
            this.bitField0_ &= -17;
            this.unverifiedLazy_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWeak() {
            this.bitField0_ &= -65;
            this.weak_ = false;
        }

        private void ensureEditionDefaultsIsMutable() {
            bx7.l<d> lVar = this.editionDefaults_;
            if (lVar.isModifiable()) {
                return;
            }
            this.editionDefaults_ = mq6.O(lVar);
        }

        private void ensureTargetsIsMutable() {
            bx7.g gVar = this.targets_;
            if (gVar.isModifiable()) {
                return;
            }
            this.targets_ = mq6.M(gVar);
        }

        private void ensureUninterpretedOptionIsMutable() {
            bx7.l<u0> lVar = this.uninterpretedOption_;
            if (lVar.isModifiable()) {
                return;
            }
            this.uninterpretedOption_ = mq6.O(lVar);
        }

        public static u getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeFeatureSupport(f value) {
            value.getClass();
            f fVar = this.featureSupport_;
            if (fVar == null || fVar == f.getDefaultInstance()) {
                this.featureSupport_ = value;
            } else {
                this.featureSupport_ = f.newBuilder(this.featureSupport_).mergeFrom(value).buildPartial();
            }
            this.bitField0_ |= 1024;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public void mergeFeatures(o value) {
            value.getClass();
            o oVar = this.features_;
            if (oVar == null || oVar == o.getDefaultInstance()) {
                this.features_ = value;
            } else {
                this.features_ = ((o.a) o.newBuilder(this.features_).mergeFrom(value)).buildPartial();
            }
            this.bitField0_ |= 512;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static b newBuilder() {
            return (b) DEFAULT_INSTANCE.m();
        }

        public static u parseDelimitedFrom(InputStream input) throws IOException {
            return (u) mq6.R(DEFAULT_INSTANCE, input);
        }

        public static u parseFrom(ByteBuffer data) throws i18 {
            return (u) mq6.Z(DEFAULT_INSTANCE, data);
        }

        public static z0c<u> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeEditionDefaults(int index) {
            ensureEditionDefaultsIsMutable();
            this.editionDefaults_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeUninterpretedOption(int index) {
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCtype(c value) {
            this.ctype_ = value.getNumber();
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDebugRedact(boolean value) {
            this.bitField0_ |= 128;
            this.debugRedact_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeprecated(boolean value) {
            this.bitField0_ |= 32;
            this.deprecated_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEditionDefaults(int index, d value) {
            value.getClass();
            ensureEditionDefaultsIsMutable();
            this.editionDefaults_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFeatureSupport(f value) {
            value.getClass();
            this.featureSupport_ = value;
            this.bitField0_ |= 1024;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFeatures(o value) {
            value.getClass();
            this.features_ = value;
            this.bitField0_ |= 512;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setJstype(h value) {
            this.jstype_ = value.getNumber();
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLazy(boolean value) {
            this.bitField0_ |= 8;
            this.lazy_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPacked(boolean value) {
            this.bitField0_ |= 2;
            this.packed_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRetention(i value) {
            this.retention_ = value.getNumber();
            this.bitField0_ |= 256;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTargets(int index, j value) {
            value.getClass();
            ensureTargetsIsMutable();
            this.targets_.setInt(index, value.getNumber());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUninterpretedOption(int index, u0 value) {
            value.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUnverifiedLazy(boolean value) {
            this.bitField0_ |= 16;
            this.unverifiedLazy_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWeak(boolean value) {
            this.bitField0_ |= 64;
            this.weak_ = value;
        }

        @Override // l04.v
        public c getCtype() {
            c cVarForNumber = c.forNumber(this.ctype_);
            return cVarForNumber == null ? c.STRING : cVarForNumber;
        }

        @Override // l04.v
        public boolean getDebugRedact() {
            return this.debugRedact_;
        }

        @Override // l04.v
        public boolean getDeprecated() {
            return this.deprecated_;
        }

        @Override // l04.v
        public d getEditionDefaults(int index) {
            return this.editionDefaults_.get(index);
        }

        @Override // l04.v
        public int getEditionDefaultsCount() {
            return this.editionDefaults_.size();
        }

        @Override // l04.v
        public List<d> getEditionDefaultsList() {
            return this.editionDefaults_;
        }

        public e getEditionDefaultsOrBuilder(int index) {
            return this.editionDefaults_.get(index);
        }

        public List<? extends e> getEditionDefaultsOrBuilderList() {
            return this.editionDefaults_;
        }

        @Override // l04.v
        public f getFeatureSupport() {
            f fVar = this.featureSupport_;
            return fVar == null ? f.getDefaultInstance() : fVar;
        }

        @Override // l04.v
        public o getFeatures() {
            o oVar = this.features_;
            return oVar == null ? o.getDefaultInstance() : oVar;
        }

        @Override // l04.v
        public h getJstype() {
            h hVarForNumber = h.forNumber(this.jstype_);
            return hVarForNumber == null ? h.JS_NORMAL : hVarForNumber;
        }

        @Override // l04.v
        public boolean getLazy() {
            return this.lazy_;
        }

        @Override // l04.v
        public boolean getPacked() {
            return this.packed_;
        }

        @Override // l04.v
        public i getRetention() {
            i iVarForNumber = i.forNumber(this.retention_);
            return iVarForNumber == null ? i.RETENTION_UNKNOWN : iVarForNumber;
        }

        @Override // l04.v
        public j getTargets(int index) {
            j jVarForNumber = j.forNumber(this.targets_.getInt(index));
            return jVarForNumber == null ? j.TARGET_TYPE_UNKNOWN : jVarForNumber;
        }

        @Override // l04.v
        public int getTargetsCount() {
            return this.targets_.size();
        }

        @Override // l04.v
        public List<j> getTargetsList() {
            return new bx7.h(this.targets_, targets_converter_);
        }

        @Override // l04.v
        public u0 getUninterpretedOption(int index) {
            return this.uninterpretedOption_.get(index);
        }

        @Override // l04.v
        public int getUninterpretedOptionCount() {
            return this.uninterpretedOption_.size();
        }

        @Override // l04.v
        public List<u0> getUninterpretedOptionList() {
            return this.uninterpretedOption_;
        }

        public v0 getUninterpretedOptionOrBuilder(int index) {
            return this.uninterpretedOption_.get(index);
        }

        public List<? extends v0> getUninterpretedOptionOrBuilderList() {
            return this.uninterpretedOption_;
        }

        @Override // l04.v
        public boolean getUnverifiedLazy() {
            return this.unverifiedLazy_;
        }

        @Override // l04.v
        public boolean getWeak() {
            return this.weak_;
        }

        @Override // l04.v
        public boolean hasCtype() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // l04.v
        public boolean hasDebugRedact() {
            return (this.bitField0_ & 128) != 0;
        }

        @Override // l04.v
        public boolean hasDeprecated() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // l04.v
        public boolean hasFeatureSupport() {
            return (this.bitField0_ & 1024) != 0;
        }

        @Override // l04.v
        public boolean hasFeatures() {
            return (this.bitField0_ & 512) != 0;
        }

        @Override // l04.v
        public boolean hasJstype() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // l04.v
        public boolean hasLazy() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // l04.v
        public boolean hasPacked() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // l04.v
        public boolean hasRetention() {
            return (this.bitField0_ & 256) != 0;
        }

        @Override // l04.v
        public boolean hasUnverifiedLazy() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // l04.v
        public boolean hasWeak() {
            return (this.bitField0_ & 64) != 0;
        }

        @Override // defpackage.mq6
        public final Object q(mq6.i method, Object arg0, Object arg1) {
            a aVar = null;
            switch (a.a[method.ordinal()]) {
                case 1:
                    return new u();
                case 2:
                    return new b(aVar);
                case 3:
                    return mq6.P(DEFAULT_INSTANCE, "\u0001\u000e\u0000\u0001\u0001ϧ\u000e\u0000\u0003\u0002\u0001᠌\u0000\u0002ဇ\u0001\u0003ဇ\u0005\u0005ဇ\u0003\u0006᠌\u0002\nဇ\u0006\u000fဇ\u0004\u0010ဇ\u0007\u0011᠌\b\u0013ࠞ\u0014\u001b\u0015ᐉ\t\u0016ဉ\nϧЛ", new Object[]{"bitField0_", "ctype_", c.internalGetVerifier(), "packed_", "deprecated_", "lazy_", "jstype_", h.internalGetVerifier(), "weak_", "unverifiedLazy_", "debugRedact_", "retention_", i.internalGetVerifier(), "targets_", j.internalGetVerifier(), "editionDefaults_", d.class, "features_", "featureSupport_", "uninterpretedOption_", u0.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    z0c<u> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (u.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static b newBuilder(u prototype) {
            return (b) DEFAULT_INSTANCE.n(prototype);
        }

        public static u parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (u) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static u parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
            return (u) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static u parseFrom(vi1 data) throws i18 {
            return (u) mq6.T(DEFAULT_INSTANCE, data);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addEditionDefaults(int index, d value) {
            value.getClass();
            ensureEditionDefaultsIsMutable();
            this.editionDefaults_.add(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addUninterpretedOption(int index, u0 value) {
            value.getClass();
            ensureUninterpretedOptionIsMutable();
            this.uninterpretedOption_.add(index, value);
        }

        public static u parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
            return (u) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static u parseFrom(byte[] data) throws i18 {
            return (u) mq6.b0(DEFAULT_INSTANCE, data);
        }

        public static u parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
            return (u) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static u parseFrom(InputStream input) throws IOException {
            return (u) mq6.X(DEFAULT_INSTANCE, input);
        }

        public static u parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (u) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static u parseFrom(n42 input) throws IOException {
            return (u) mq6.V(DEFAULT_INSTANCE, input);
        }

        public static u parseFrom(n42 input, q75 extensionRegistry) throws IOException {
            return (u) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
        }
    }

    public static final class u0 extends mq6<u0, a> implements v0 {
        public static final int AGGREGATE_VALUE_FIELD_NUMBER = 8;
        private static final u0 DEFAULT_INSTANCE;
        public static final int DOUBLE_VALUE_FIELD_NUMBER = 6;
        public static final int IDENTIFIER_VALUE_FIELD_NUMBER = 3;
        public static final int NAME_FIELD_NUMBER = 2;
        public static final int NEGATIVE_INT_VALUE_FIELD_NUMBER = 5;
        private static volatile z0c<u0> PARSER = null;
        public static final int POSITIVE_INT_VALUE_FIELD_NUMBER = 4;
        public static final int STRING_VALUE_FIELD_NUMBER = 7;
        private int bitField0_;
        private double doubleValue_;
        private long negativeIntValue_;
        private long positiveIntValue_;
        private byte memoizedIsInitialized = 2;
        private bx7.l<b> name_ = mq6.w();
        private String identifierValue_ = "";
        private vi1 stringValue_ = vi1.e;
        private String aggregateValue_ = "";

        public static final class a extends mq6.b<u0, a> implements v0 {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllName(Iterable<? extends b> values) {
                e();
                ((u0) this.b).addAllName(values);
                return this;
            }

            public a addName(b value) {
                e();
                ((u0) this.b).addName(value);
                return this;
            }

            public a clearAggregateValue() {
                e();
                ((u0) this.b).clearAggregateValue();
                return this;
            }

            public a clearDoubleValue() {
                e();
                ((u0) this.b).clearDoubleValue();
                return this;
            }

            public a clearIdentifierValue() {
                e();
                ((u0) this.b).clearIdentifierValue();
                return this;
            }

            public a clearName() {
                e();
                ((u0) this.b).clearName();
                return this;
            }

            public a clearNegativeIntValue() {
                e();
                ((u0) this.b).clearNegativeIntValue();
                return this;
            }

            public a clearPositiveIntValue() {
                e();
                ((u0) this.b).clearPositiveIntValue();
                return this;
            }

            public a clearStringValue() {
                e();
                ((u0) this.b).clearStringValue();
                return this;
            }

            @Override // l04.v0
            public String getAggregateValue() {
                return ((u0) this.b).getAggregateValue();
            }

            @Override // l04.v0
            public vi1 getAggregateValueBytes() {
                return ((u0) this.b).getAggregateValueBytes();
            }

            @Override // l04.v0
            public double getDoubleValue() {
                return ((u0) this.b).getDoubleValue();
            }

            @Override // l04.v0
            public String getIdentifierValue() {
                return ((u0) this.b).getIdentifierValue();
            }

            @Override // l04.v0
            public vi1 getIdentifierValueBytes() {
                return ((u0) this.b).getIdentifierValueBytes();
            }

            @Override // l04.v0
            public b getName(int index) {
                return ((u0) this.b).getName(index);
            }

            @Override // l04.v0
            public int getNameCount() {
                return ((u0) this.b).getNameCount();
            }

            @Override // l04.v0
            public List<b> getNameList() {
                return Collections.unmodifiableList(((u0) this.b).getNameList());
            }

            @Override // l04.v0
            public long getNegativeIntValue() {
                return ((u0) this.b).getNegativeIntValue();
            }

            @Override // l04.v0
            public long getPositiveIntValue() {
                return ((u0) this.b).getPositiveIntValue();
            }

            @Override // l04.v0
            public vi1 getStringValue() {
                return ((u0) this.b).getStringValue();
            }

            @Override // l04.v0
            public boolean hasAggregateValue() {
                return ((u0) this.b).hasAggregateValue();
            }

            @Override // l04.v0
            public boolean hasDoubleValue() {
                return ((u0) this.b).hasDoubleValue();
            }

            @Override // l04.v0
            public boolean hasIdentifierValue() {
                return ((u0) this.b).hasIdentifierValue();
            }

            @Override // l04.v0
            public boolean hasNegativeIntValue() {
                return ((u0) this.b).hasNegativeIntValue();
            }

            @Override // l04.v0
            public boolean hasPositiveIntValue() {
                return ((u0) this.b).hasPositiveIntValue();
            }

            @Override // l04.v0
            public boolean hasStringValue() {
                return ((u0) this.b).hasStringValue();
            }

            public a removeName(int index) {
                e();
                ((u0) this.b).removeName(index);
                return this;
            }

            public a setAggregateValue(String value) {
                e();
                ((u0) this.b).setAggregateValue(value);
                return this;
            }

            public a setAggregateValueBytes(vi1 value) {
                e();
                ((u0) this.b).setAggregateValueBytes(value);
                return this;
            }

            public a setDoubleValue(double value) {
                e();
                ((u0) this.b).setDoubleValue(value);
                return this;
            }

            public a setIdentifierValue(String value) {
                e();
                ((u0) this.b).setIdentifierValue(value);
                return this;
            }

            public a setIdentifierValueBytes(vi1 value) {
                e();
                ((u0) this.b).setIdentifierValueBytes(value);
                return this;
            }

            public a setName(int index, b value) {
                e();
                ((u0) this.b).setName(index, value);
                return this;
            }

            public a setNegativeIntValue(long value) {
                e();
                ((u0) this.b).setNegativeIntValue(value);
                return this;
            }

            public a setPositiveIntValue(long value) {
                e();
                ((u0) this.b).setPositiveIntValue(value);
                return this;
            }

            public a setStringValue(vi1 value) {
                e();
                ((u0) this.b).setStringValue(value);
                return this;
            }

            private a() {
                super(u0.DEFAULT_INSTANCE);
            }

            public a addName(int index, b value) {
                e();
                ((u0) this.b).addName(index, value);
                return this;
            }

            public a setName(int index, b.a builderForValue) {
                e();
                ((u0) this.b).setName(index, builderForValue.build());
                return this;
            }

            public a addName(b.a builderForValue) {
                e();
                ((u0) this.b).addName(builderForValue.build());
                return this;
            }

            public a addName(int index, b.a builderForValue) {
                e();
                ((u0) this.b).addName(index, builderForValue.build());
                return this;
            }
        }

        public static final class b extends mq6<b, a> implements c {
            private static final b DEFAULT_INSTANCE;
            public static final int IS_EXTENSION_FIELD_NUMBER = 2;
            public static final int NAME_PART_FIELD_NUMBER = 1;
            private static volatile z0c<b> PARSER;
            private int bitField0_;
            private boolean isExtension_;
            private byte memoizedIsInitialized = 2;
            private String namePart_ = "";

            public static final class a extends mq6.b<b, a> implements c {
                public /* synthetic */ a(a aVar) {
                    this();
                }

                public a clearIsExtension() {
                    e();
                    ((b) this.b).clearIsExtension();
                    return this;
                }

                public a clearNamePart() {
                    e();
                    ((b) this.b).clearNamePart();
                    return this;
                }

                @Override // l04.u0.c
                public boolean getIsExtension() {
                    return ((b) this.b).getIsExtension();
                }

                @Override // l04.u0.c
                public String getNamePart() {
                    return ((b) this.b).getNamePart();
                }

                @Override // l04.u0.c
                public vi1 getNamePartBytes() {
                    return ((b) this.b).getNamePartBytes();
                }

                @Override // l04.u0.c
                public boolean hasIsExtension() {
                    return ((b) this.b).hasIsExtension();
                }

                @Override // l04.u0.c
                public boolean hasNamePart() {
                    return ((b) this.b).hasNamePart();
                }

                public a setIsExtension(boolean value) {
                    e();
                    ((b) this.b).setIsExtension(value);
                    return this;
                }

                public a setNamePart(String value) {
                    e();
                    ((b) this.b).setNamePart(value);
                    return this;
                }

                public a setNamePartBytes(vi1 value) {
                    e();
                    ((b) this.b).setNamePartBytes(value);
                    return this;
                }

                private a() {
                    super(b.DEFAULT_INSTANCE);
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
            public void clearIsExtension() {
                this.bitField0_ &= -3;
                this.isExtension_ = false;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearNamePart() {
                this.bitField0_ &= -2;
                this.namePart_ = getDefaultInstance().getNamePart();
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
            public void setIsExtension(boolean value) {
                this.bitField0_ |= 2;
                this.isExtension_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setNamePart(String value) {
                value.getClass();
                this.bitField0_ |= 1;
                this.namePart_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setNamePartBytes(vi1 value) {
                this.namePart_ = value.toStringUtf8();
                this.bitField0_ |= 1;
            }

            @Override // l04.u0.c
            public boolean getIsExtension() {
                return this.isExtension_;
            }

            @Override // l04.u0.c
            public String getNamePart() {
                return this.namePart_;
            }

            @Override // l04.u0.c
            public vi1 getNamePartBytes() {
                return vi1.copyFromUtf8(this.namePart_);
            }

            @Override // l04.u0.c
            public boolean hasIsExtension() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // l04.u0.c
            public boolean hasNamePart() {
                return (this.bitField0_ & 1) != 0;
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
                        return mq6.P(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔈ\u0000\u0002ᔇ\u0001", new Object[]{"bitField0_", "namePart_", "isExtension_"});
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
                        return Byte.valueOf(this.memoizedIsInitialized);
                    case 7:
                        this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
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
            boolean getIsExtension();

            String getNamePart();

            vi1 getNamePartBytes();

            boolean hasIsExtension();

            boolean hasNamePart();
        }

        static {
            u0 u0Var = new u0();
            DEFAULT_INSTANCE = u0Var;
            mq6.g0(u0.class, u0Var);
        }

        private u0() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllName(Iterable<? extends b> values) {
            ensureNameIsMutable();
            d3.a(values, this.name_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addName(b value) {
            value.getClass();
            ensureNameIsMutable();
            this.name_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAggregateValue() {
            this.bitField0_ &= -33;
            this.aggregateValue_ = getDefaultInstance().getAggregateValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDoubleValue() {
            this.bitField0_ &= -9;
            this.doubleValue_ = 0.0d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIdentifierValue() {
            this.bitField0_ &= -2;
            this.identifierValue_ = getDefaultInstance().getIdentifierValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearName() {
            this.name_ = mq6.w();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearNegativeIntValue() {
            this.bitField0_ &= -5;
            this.negativeIntValue_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPositiveIntValue() {
            this.bitField0_ &= -3;
            this.positiveIntValue_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStringValue() {
            this.bitField0_ &= -17;
            this.stringValue_ = getDefaultInstance().getStringValue();
        }

        private void ensureNameIsMutable() {
            bx7.l<b> lVar = this.name_;
            if (lVar.isModifiable()) {
                return;
            }
            this.name_ = mq6.O(lVar);
        }

        public static u0 getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.m();
        }

        public static u0 parseDelimitedFrom(InputStream input) throws IOException {
            return (u0) mq6.R(DEFAULT_INSTANCE, input);
        }

        public static u0 parseFrom(ByteBuffer data) throws i18 {
            return (u0) mq6.Z(DEFAULT_INSTANCE, data);
        }

        public static z0c<u0> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeName(int index) {
            ensureNameIsMutable();
            this.name_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAggregateValue(String value) {
            value.getClass();
            this.bitField0_ |= 32;
            this.aggregateValue_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAggregateValueBytes(vi1 value) {
            this.aggregateValue_ = value.toStringUtf8();
            this.bitField0_ |= 32;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDoubleValue(double value) {
            this.bitField0_ |= 8;
            this.doubleValue_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIdentifierValue(String value) {
            value.getClass();
            this.bitField0_ |= 1;
            this.identifierValue_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIdentifierValueBytes(vi1 value) {
            this.identifierValue_ = value.toStringUtf8();
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setName(int index, b value) {
            value.getClass();
            ensureNameIsMutable();
            this.name_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNegativeIntValue(long value) {
            this.bitField0_ |= 4;
            this.negativeIntValue_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPositiveIntValue(long value) {
            this.bitField0_ |= 2;
            this.positiveIntValue_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStringValue(vi1 value) {
            value.getClass();
            this.bitField0_ |= 16;
            this.stringValue_ = value;
        }

        @Override // l04.v0
        public String getAggregateValue() {
            return this.aggregateValue_;
        }

        @Override // l04.v0
        public vi1 getAggregateValueBytes() {
            return vi1.copyFromUtf8(this.aggregateValue_);
        }

        @Override // l04.v0
        public double getDoubleValue() {
            return this.doubleValue_;
        }

        @Override // l04.v0
        public String getIdentifierValue() {
            return this.identifierValue_;
        }

        @Override // l04.v0
        public vi1 getIdentifierValueBytes() {
            return vi1.copyFromUtf8(this.identifierValue_);
        }

        @Override // l04.v0
        public b getName(int index) {
            return this.name_.get(index);
        }

        @Override // l04.v0
        public int getNameCount() {
            return this.name_.size();
        }

        @Override // l04.v0
        public List<b> getNameList() {
            return this.name_;
        }

        public c getNameOrBuilder(int index) {
            return this.name_.get(index);
        }

        public List<? extends c> getNameOrBuilderList() {
            return this.name_;
        }

        @Override // l04.v0
        public long getNegativeIntValue() {
            return this.negativeIntValue_;
        }

        @Override // l04.v0
        public long getPositiveIntValue() {
            return this.positiveIntValue_;
        }

        @Override // l04.v0
        public vi1 getStringValue() {
            return this.stringValue_;
        }

        @Override // l04.v0
        public boolean hasAggregateValue() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // l04.v0
        public boolean hasDoubleValue() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // l04.v0
        public boolean hasIdentifierValue() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // l04.v0
        public boolean hasNegativeIntValue() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // l04.v0
        public boolean hasPositiveIntValue() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // l04.v0
        public boolean hasStringValue() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // defpackage.mq6
        public final Object q(mq6.i method, Object arg0, Object arg1) {
            a aVar = null;
            switch (a.a[method.ordinal()]) {
                case 1:
                    return new u0();
                case 2:
                    return new a(aVar);
                case 3:
                    return mq6.P(DEFAULT_INSTANCE, "\u0001\u0007\u0000\u0001\u0002\b\u0007\u0000\u0001\u0001\u0002Л\u0003ဈ\u0000\u0004ဃ\u0001\u0005ဂ\u0002\u0006က\u0003\u0007ည\u0004\bဈ\u0005", new Object[]{"bitField0_", "name_", b.class, "identifierValue_", "positiveIntValue_", "negativeIntValue_", "doubleValue_", "stringValue_", "aggregateValue_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    z0c<u0> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (u0.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static a newBuilder(u0 prototype) {
            return DEFAULT_INSTANCE.n(prototype);
        }

        public static u0 parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (u0) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static u0 parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
            return (u0) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static u0 parseFrom(vi1 data) throws i18 {
            return (u0) mq6.T(DEFAULT_INSTANCE, data);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addName(int index, b value) {
            value.getClass();
            ensureNameIsMutable();
            this.name_.add(index, value);
        }

        public static u0 parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
            return (u0) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static u0 parseFrom(byte[] data) throws i18 {
            return (u0) mq6.b0(DEFAULT_INSTANCE, data);
        }

        public static u0 parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
            return (u0) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static u0 parseFrom(InputStream input) throws IOException {
            return (u0) mq6.X(DEFAULT_INSTANCE, input);
        }

        public static u0 parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (u0) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static u0 parseFrom(n42 input) throws IOException {
            return (u0) mq6.V(DEFAULT_INSTANCE, input);
        }

        public static u0 parseFrom(n42 input, q75 extensionRegistry) throws IOException {
            return (u0) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
        }
    }

    public interface v extends mq6.f<u, u.b> {
        u.c getCtype();

        boolean getDebugRedact();

        boolean getDeprecated();

        u.d getEditionDefaults(int index);

        int getEditionDefaultsCount();

        List<u.d> getEditionDefaultsList();

        u.f getFeatureSupport();

        o getFeatures();

        u.h getJstype();

        boolean getLazy();

        boolean getPacked();

        u.i getRetention();

        u.j getTargets(int index);

        int getTargetsCount();

        List<u.j> getTargetsList();

        u0 getUninterpretedOption(int index);

        int getUninterpretedOptionCount();

        List<u0> getUninterpretedOptionList();

        boolean getUnverifiedLazy();

        boolean getWeak();

        boolean hasCtype();

        boolean hasDebugRedact();

        boolean hasDeprecated();

        boolean hasFeatureSupport();

        boolean hasFeatures();

        boolean hasJstype();

        boolean hasLazy();

        boolean hasPacked();

        boolean hasRetention();

        boolean hasUnverifiedLazy();

        boolean hasWeak();
    }

    public interface v0 extends oca {
        String getAggregateValue();

        vi1 getAggregateValueBytes();

        double getDoubleValue();

        String getIdentifierValue();

        vi1 getIdentifierValueBytes();

        u0.b getName(int index);

        int getNameCount();

        List<u0.b> getNameList();

        long getNegativeIntValue();

        long getPositiveIntValue();

        vi1 getStringValue();

        boolean hasAggregateValue();

        boolean hasDoubleValue();

        boolean hasIdentifierValue();

        boolean hasNegativeIntValue();

        boolean hasPositiveIntValue();

        boolean hasStringValue();
    }

    public static final class w extends mq6<w, a> implements x {
        private static final w DEFAULT_INSTANCE;
        public static final int DEPENDENCY_FIELD_NUMBER = 3;
        public static final int EDITION_FIELD_NUMBER = 14;
        public static final int ENUM_TYPE_FIELD_NUMBER = 5;
        public static final int EXTENSION_FIELD_NUMBER = 7;
        public static final int MESSAGE_TYPE_FIELD_NUMBER = 4;
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int OPTIONS_FIELD_NUMBER = 8;
        public static final int PACKAGE_FIELD_NUMBER = 2;
        private static volatile z0c<w> PARSER = null;
        public static final int PUBLIC_DEPENDENCY_FIELD_NUMBER = 10;
        public static final int SERVICE_FIELD_NUMBER = 6;
        public static final int SOURCE_CODE_INFO_FIELD_NUMBER = 9;
        public static final int SYNTAX_FIELD_NUMBER = 12;
        public static final int WEAK_DEPENDENCY_FIELD_NUMBER = 11;
        private int bitField0_;
        private int edition_;
        private a0 options_;
        private s0 sourceCodeInfo_;
        private byte memoizedIsInitialized = 2;
        private String name_ = "";
        private String package_ = "";
        private bx7.l<String> dependency_ = mq6.w();
        private bx7.g publicDependency_ = mq6.u();
        private bx7.g weakDependency_ = mq6.u();
        private bx7.l<b> messageType_ = mq6.w();
        private bx7.l<e> enumType_ = mq6.w();
        private bx7.l<o0> service_ = mq6.w();
        private bx7.l<s> extension_ = mq6.w();
        private String syntax_ = "";

        public static final class a extends mq6.b<w, a> implements x {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllDependency(Iterable<String> values) {
                e();
                ((w) this.b).addAllDependency(values);
                return this;
            }

            public a addAllEnumType(Iterable<? extends e> values) {
                e();
                ((w) this.b).addAllEnumType(values);
                return this;
            }

            public a addAllExtension(Iterable<? extends s> values) {
                e();
                ((w) this.b).addAllExtension(values);
                return this;
            }

            public a addAllMessageType(Iterable<? extends b> values) {
                e();
                ((w) this.b).addAllMessageType(values);
                return this;
            }

            public a addAllPublicDependency(Iterable<? extends Integer> values) {
                e();
                ((w) this.b).addAllPublicDependency(values);
                return this;
            }

            public a addAllService(Iterable<? extends o0> values) {
                e();
                ((w) this.b).addAllService(values);
                return this;
            }

            public a addAllWeakDependency(Iterable<? extends Integer> values) {
                e();
                ((w) this.b).addAllWeakDependency(values);
                return this;
            }

            public a addDependency(String value) {
                e();
                ((w) this.b).addDependency(value);
                return this;
            }

            public a addDependencyBytes(vi1 value) {
                e();
                ((w) this.b).addDependencyBytes(value);
                return this;
            }

            public a addEnumType(e value) {
                e();
                ((w) this.b).addEnumType(value);
                return this;
            }

            public a addExtension(s value) {
                e();
                ((w) this.b).addExtension(value);
                return this;
            }

            public a addMessageType(b value) {
                e();
                ((w) this.b).addMessageType(value);
                return this;
            }

            public a addPublicDependency(int value) {
                e();
                ((w) this.b).addPublicDependency(value);
                return this;
            }

            public a addService(o0 value) {
                e();
                ((w) this.b).addService(value);
                return this;
            }

            public a addWeakDependency(int value) {
                e();
                ((w) this.b).addWeakDependency(value);
                return this;
            }

            public a clearDependency() {
                e();
                ((w) this.b).clearDependency();
                return this;
            }

            public a clearEdition() {
                e();
                ((w) this.b).clearEdition();
                return this;
            }

            public a clearEnumType() {
                e();
                ((w) this.b).clearEnumType();
                return this;
            }

            public a clearExtension() {
                e();
                ((w) this.b).clearExtension();
                return this;
            }

            public a clearMessageType() {
                e();
                ((w) this.b).clearMessageType();
                return this;
            }

            public a clearName() {
                e();
                ((w) this.b).clearName();
                return this;
            }

            public a clearOptions() {
                e();
                ((w) this.b).clearOptions();
                return this;
            }

            public a clearPackage() {
                e();
                ((w) this.b).clearPackage();
                return this;
            }

            public a clearPublicDependency() {
                e();
                ((w) this.b).clearPublicDependency();
                return this;
            }

            public a clearService() {
                e();
                ((w) this.b).clearService();
                return this;
            }

            public a clearSourceCodeInfo() {
                e();
                ((w) this.b).clearSourceCodeInfo();
                return this;
            }

            public a clearSyntax() {
                e();
                ((w) this.b).clearSyntax();
                return this;
            }

            public a clearWeakDependency() {
                e();
                ((w) this.b).clearWeakDependency();
                return this;
            }

            @Override // l04.x
            public String getDependency(int index) {
                return ((w) this.b).getDependency(index);
            }

            @Override // l04.x
            public vi1 getDependencyBytes(int index) {
                return ((w) this.b).getDependencyBytes(index);
            }

            @Override // l04.x
            public int getDependencyCount() {
                return ((w) this.b).getDependencyCount();
            }

            @Override // l04.x
            public List<String> getDependencyList() {
                return Collections.unmodifiableList(((w) this.b).getDependencyList());
            }

            @Override // l04.x
            public d getEdition() {
                return ((w) this.b).getEdition();
            }

            @Override // l04.x
            public e getEnumType(int index) {
                return ((w) this.b).getEnumType(index);
            }

            @Override // l04.x
            public int getEnumTypeCount() {
                return ((w) this.b).getEnumTypeCount();
            }

            @Override // l04.x
            public List<e> getEnumTypeList() {
                return Collections.unmodifiableList(((w) this.b).getEnumTypeList());
            }

            @Override // l04.x
            public s getExtension(int index) {
                return ((w) this.b).getExtension(index);
            }

            @Override // l04.x
            public int getExtensionCount() {
                return ((w) this.b).getExtensionCount();
            }

            @Override // l04.x
            public List<s> getExtensionList() {
                return Collections.unmodifiableList(((w) this.b).getExtensionList());
            }

            @Override // l04.x
            public b getMessageType(int index) {
                return ((w) this.b).getMessageType(index);
            }

            @Override // l04.x
            public int getMessageTypeCount() {
                return ((w) this.b).getMessageTypeCount();
            }

            @Override // l04.x
            public List<b> getMessageTypeList() {
                return Collections.unmodifiableList(((w) this.b).getMessageTypeList());
            }

            @Override // l04.x
            public String getName() {
                return ((w) this.b).getName();
            }

            @Override // l04.x
            public vi1 getNameBytes() {
                return ((w) this.b).getNameBytes();
            }

            @Override // l04.x
            public a0 getOptions() {
                return ((w) this.b).getOptions();
            }

            @Override // l04.x
            public String getPackage() {
                return ((w) this.b).getPackage();
            }

            @Override // l04.x
            public vi1 getPackageBytes() {
                return ((w) this.b).getPackageBytes();
            }

            @Override // l04.x
            public int getPublicDependency(int index) {
                return ((w) this.b).getPublicDependency(index);
            }

            @Override // l04.x
            public int getPublicDependencyCount() {
                return ((w) this.b).getPublicDependencyCount();
            }

            @Override // l04.x
            public List<Integer> getPublicDependencyList() {
                return Collections.unmodifiableList(((w) this.b).getPublicDependencyList());
            }

            @Override // l04.x
            public o0 getService(int index) {
                return ((w) this.b).getService(index);
            }

            @Override // l04.x
            public int getServiceCount() {
                return ((w) this.b).getServiceCount();
            }

            @Override // l04.x
            public List<o0> getServiceList() {
                return Collections.unmodifiableList(((w) this.b).getServiceList());
            }

            @Override // l04.x
            public s0 getSourceCodeInfo() {
                return ((w) this.b).getSourceCodeInfo();
            }

            @Override // l04.x
            public String getSyntax() {
                return ((w) this.b).getSyntax();
            }

            @Override // l04.x
            public vi1 getSyntaxBytes() {
                return ((w) this.b).getSyntaxBytes();
            }

            @Override // l04.x
            public int getWeakDependency(int index) {
                return ((w) this.b).getWeakDependency(index);
            }

            @Override // l04.x
            public int getWeakDependencyCount() {
                return ((w) this.b).getWeakDependencyCount();
            }

            @Override // l04.x
            public List<Integer> getWeakDependencyList() {
                return Collections.unmodifiableList(((w) this.b).getWeakDependencyList());
            }

            @Override // l04.x
            public boolean hasEdition() {
                return ((w) this.b).hasEdition();
            }

            @Override // l04.x
            public boolean hasName() {
                return ((w) this.b).hasName();
            }

            @Override // l04.x
            public boolean hasOptions() {
                return ((w) this.b).hasOptions();
            }

            @Override // l04.x
            public boolean hasPackage() {
                return ((w) this.b).hasPackage();
            }

            @Override // l04.x
            public boolean hasSourceCodeInfo() {
                return ((w) this.b).hasSourceCodeInfo();
            }

            @Override // l04.x
            public boolean hasSyntax() {
                return ((w) this.b).hasSyntax();
            }

            public a mergeOptions(a0 value) {
                e();
                ((w) this.b).mergeOptions(value);
                return this;
            }

            public a mergeSourceCodeInfo(s0 value) {
                e();
                ((w) this.b).mergeSourceCodeInfo(value);
                return this;
            }

            public a removeEnumType(int index) {
                e();
                ((w) this.b).removeEnumType(index);
                return this;
            }

            public a removeExtension(int index) {
                e();
                ((w) this.b).removeExtension(index);
                return this;
            }

            public a removeMessageType(int index) {
                e();
                ((w) this.b).removeMessageType(index);
                return this;
            }

            public a removeService(int index) {
                e();
                ((w) this.b).removeService(index);
                return this;
            }

            public a setDependency(int index, String value) {
                e();
                ((w) this.b).setDependency(index, value);
                return this;
            }

            public a setEdition(d value) {
                e();
                ((w) this.b).setEdition(value);
                return this;
            }

            public a setEnumType(int index, e value) {
                e();
                ((w) this.b).setEnumType(index, value);
                return this;
            }

            public a setExtension(int index, s value) {
                e();
                ((w) this.b).setExtension(index, value);
                return this;
            }

            public a setMessageType(int index, b value) {
                e();
                ((w) this.b).setMessageType(index, value);
                return this;
            }

            public a setName(String value) {
                e();
                ((w) this.b).setName(value);
                return this;
            }

            public a setNameBytes(vi1 value) {
                e();
                ((w) this.b).setNameBytes(value);
                return this;
            }

            public a setOptions(a0 value) {
                e();
                ((w) this.b).setOptions(value);
                return this;
            }

            public a setPackage(String value) {
                e();
                ((w) this.b).setPackage(value);
                return this;
            }

            public a setPackageBytes(vi1 value) {
                e();
                ((w) this.b).setPackageBytes(value);
                return this;
            }

            public a setPublicDependency(int index, int value) {
                e();
                ((w) this.b).setPublicDependency(index, value);
                return this;
            }

            public a setService(int index, o0 value) {
                e();
                ((w) this.b).setService(index, value);
                return this;
            }

            public a setSourceCodeInfo(s0 value) {
                e();
                ((w) this.b).setSourceCodeInfo(value);
                return this;
            }

            public a setSyntax(String value) {
                e();
                ((w) this.b).setSyntax(value);
                return this;
            }

            public a setSyntaxBytes(vi1 value) {
                e();
                ((w) this.b).setSyntaxBytes(value);
                return this;
            }

            public a setWeakDependency(int index, int value) {
                e();
                ((w) this.b).setWeakDependency(index, value);
                return this;
            }

            private a() {
                super(w.DEFAULT_INSTANCE);
            }

            public a addEnumType(int index, e value) {
                e();
                ((w) this.b).addEnumType(index, value);
                return this;
            }

            public a addExtension(int index, s value) {
                e();
                ((w) this.b).addExtension(index, value);
                return this;
            }

            public a addMessageType(int index, b value) {
                e();
                ((w) this.b).addMessageType(index, value);
                return this;
            }

            public a addService(int index, o0 value) {
                e();
                ((w) this.b).addService(index, value);
                return this;
            }

            public a setEnumType(int index, e.a builderForValue) {
                e();
                ((w) this.b).setEnumType(index, builderForValue.build());
                return this;
            }

            public a setExtension(int index, s.a builderForValue) {
                e();
                ((w) this.b).setExtension(index, builderForValue.build());
                return this;
            }

            public a setMessageType(int index, b.a builderForValue) {
                e();
                ((w) this.b).setMessageType(index, builderForValue.build());
                return this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a setOptions(a0.a builderForValue) {
                e();
                ((w) this.b).setOptions((a0) builderForValue.build());
                return this;
            }

            public a setService(int index, o0.a builderForValue) {
                e();
                ((w) this.b).setService(index, builderForValue.build());
                return this;
            }

            public a setSourceCodeInfo(s0.a builderForValue) {
                e();
                ((w) this.b).setSourceCodeInfo(builderForValue.build());
                return this;
            }

            public a addEnumType(e.a builderForValue) {
                e();
                ((w) this.b).addEnumType(builderForValue.build());
                return this;
            }

            public a addExtension(s.a builderForValue) {
                e();
                ((w) this.b).addExtension(builderForValue.build());
                return this;
            }

            public a addMessageType(b.a builderForValue) {
                e();
                ((w) this.b).addMessageType(builderForValue.build());
                return this;
            }

            public a addService(o0.a builderForValue) {
                e();
                ((w) this.b).addService(builderForValue.build());
                return this;
            }

            public a addEnumType(int index, e.a builderForValue) {
                e();
                ((w) this.b).addEnumType(index, builderForValue.build());
                return this;
            }

            public a addExtension(int index, s.a builderForValue) {
                e();
                ((w) this.b).addExtension(index, builderForValue.build());
                return this;
            }

            public a addMessageType(int index, b.a builderForValue) {
                e();
                ((w) this.b).addMessageType(index, builderForValue.build());
                return this;
            }

            public a addService(int index, o0.a builderForValue) {
                e();
                ((w) this.b).addService(index, builderForValue.build());
                return this;
            }
        }

        static {
            w wVar = new w();
            DEFAULT_INSTANCE = wVar;
            mq6.g0(w.class, wVar);
        }

        private w() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllDependency(Iterable<String> values) {
            ensureDependencyIsMutable();
            d3.a(values, this.dependency_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllEnumType(Iterable<? extends e> values) {
            ensureEnumTypeIsMutable();
            d3.a(values, this.enumType_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllExtension(Iterable<? extends s> values) {
            ensureExtensionIsMutable();
            d3.a(values, this.extension_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllMessageType(Iterable<? extends b> values) {
            ensureMessageTypeIsMutable();
            d3.a(values, this.messageType_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllPublicDependency(Iterable<? extends Integer> values) {
            ensurePublicDependencyIsMutable();
            d3.a(values, this.publicDependency_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllService(Iterable<? extends o0> values) {
            ensureServiceIsMutable();
            d3.a(values, this.service_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllWeakDependency(Iterable<? extends Integer> values) {
            ensureWeakDependencyIsMutable();
            d3.a(values, this.weakDependency_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addDependency(String value) {
            value.getClass();
            ensureDependencyIsMutable();
            this.dependency_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addDependencyBytes(vi1 value) {
            ensureDependencyIsMutable();
            this.dependency_.add(value.toStringUtf8());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addEnumType(e value) {
            value.getClass();
            ensureEnumTypeIsMutable();
            this.enumType_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addExtension(s value) {
            value.getClass();
            ensureExtensionIsMutable();
            this.extension_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addMessageType(b value) {
            value.getClass();
            ensureMessageTypeIsMutable();
            this.messageType_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addPublicDependency(int value) {
            ensurePublicDependencyIsMutable();
            this.publicDependency_.addInt(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addService(o0 value) {
            value.getClass();
            ensureServiceIsMutable();
            this.service_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addWeakDependency(int value) {
            ensureWeakDependencyIsMutable();
            this.weakDependency_.addInt(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDependency() {
            this.dependency_ = mq6.w();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEdition() {
            this.bitField0_ &= -33;
            this.edition_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEnumType() {
            this.enumType_ = mq6.w();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExtension() {
            this.extension_ = mq6.w();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMessageType() {
            this.messageType_ = mq6.w();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearName() {
            this.bitField0_ &= -2;
            this.name_ = getDefaultInstance().getName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOptions() {
            this.options_ = null;
            this.bitField0_ &= -5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPackage() {
            this.bitField0_ &= -3;
            this.package_ = getDefaultInstance().getPackage();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPublicDependency() {
            this.publicDependency_ = mq6.u();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearService() {
            this.service_ = mq6.w();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSourceCodeInfo() {
            this.sourceCodeInfo_ = null;
            this.bitField0_ &= -9;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSyntax() {
            this.bitField0_ &= -17;
            this.syntax_ = getDefaultInstance().getSyntax();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWeakDependency() {
            this.weakDependency_ = mq6.u();
        }

        private void ensureDependencyIsMutable() {
            bx7.l<String> lVar = this.dependency_;
            if (lVar.isModifiable()) {
                return;
            }
            this.dependency_ = mq6.O(lVar);
        }

        private void ensureEnumTypeIsMutable() {
            bx7.l<e> lVar = this.enumType_;
            if (lVar.isModifiable()) {
                return;
            }
            this.enumType_ = mq6.O(lVar);
        }

        private void ensureExtensionIsMutable() {
            bx7.l<s> lVar = this.extension_;
            if (lVar.isModifiable()) {
                return;
            }
            this.extension_ = mq6.O(lVar);
        }

        private void ensureMessageTypeIsMutable() {
            bx7.l<b> lVar = this.messageType_;
            if (lVar.isModifiable()) {
                return;
            }
            this.messageType_ = mq6.O(lVar);
        }

        private void ensurePublicDependencyIsMutable() {
            bx7.g gVar = this.publicDependency_;
            if (gVar.isModifiable()) {
                return;
            }
            this.publicDependency_ = mq6.M(gVar);
        }

        private void ensureServiceIsMutable() {
            bx7.l<o0> lVar = this.service_;
            if (lVar.isModifiable()) {
                return;
            }
            this.service_ = mq6.O(lVar);
        }

        private void ensureWeakDependencyIsMutable() {
            bx7.g gVar = this.weakDependency_;
            if (gVar.isModifiable()) {
                return;
            }
            this.weakDependency_ = mq6.M(gVar);
        }

        public static w getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public void mergeOptions(a0 value) {
            value.getClass();
            a0 a0Var = this.options_;
            if (a0Var == null || a0Var == a0.getDefaultInstance()) {
                this.options_ = value;
            } else {
                this.options_ = ((a0.a) a0.newBuilder(this.options_).mergeFrom(value)).buildPartial();
            }
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSourceCodeInfo(s0 value) {
            value.getClass();
            s0 s0Var = this.sourceCodeInfo_;
            if (s0Var == null || s0Var == s0.getDefaultInstance()) {
                this.sourceCodeInfo_ = value;
            } else {
                this.sourceCodeInfo_ = s0.newBuilder(this.sourceCodeInfo_).mergeFrom(value).buildPartial();
            }
            this.bitField0_ |= 8;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.m();
        }

        public static w parseDelimitedFrom(InputStream input) throws IOException {
            return (w) mq6.R(DEFAULT_INSTANCE, input);
        }

        public static w parseFrom(ByteBuffer data) throws i18 {
            return (w) mq6.Z(DEFAULT_INSTANCE, data);
        }

        public static z0c<w> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeEnumType(int index) {
            ensureEnumTypeIsMutable();
            this.enumType_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeExtension(int index) {
            ensureExtensionIsMutable();
            this.extension_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeMessageType(int index) {
            ensureMessageTypeIsMutable();
            this.messageType_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeService(int index) {
            ensureServiceIsMutable();
            this.service_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDependency(int index, String value) {
            value.getClass();
            ensureDependencyIsMutable();
            this.dependency_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEdition(d value) {
            this.edition_ = value.getNumber();
            this.bitField0_ |= 32;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEnumType(int index, e value) {
            value.getClass();
            ensureEnumTypeIsMutable();
            this.enumType_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExtension(int index, s value) {
            value.getClass();
            ensureExtensionIsMutable();
            this.extension_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMessageType(int index, b value) {
            value.getClass();
            ensureMessageTypeIsMutable();
            this.messageType_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setName(String value) {
            value.getClass();
            this.bitField0_ |= 1;
            this.name_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNameBytes(vi1 value) {
            this.name_ = value.toStringUtf8();
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOptions(a0 value) {
            value.getClass();
            this.options_ = value;
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPackage(String value) {
            value.getClass();
            this.bitField0_ |= 2;
            this.package_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPackageBytes(vi1 value) {
            this.package_ = value.toStringUtf8();
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPublicDependency(int index, int value) {
            ensurePublicDependencyIsMutable();
            this.publicDependency_.setInt(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setService(int index, o0 value) {
            value.getClass();
            ensureServiceIsMutable();
            this.service_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSourceCodeInfo(s0 value) {
            value.getClass();
            this.sourceCodeInfo_ = value;
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSyntax(String value) {
            value.getClass();
            this.bitField0_ |= 16;
            this.syntax_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSyntaxBytes(vi1 value) {
            this.syntax_ = value.toStringUtf8();
            this.bitField0_ |= 16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWeakDependency(int index, int value) {
            ensureWeakDependencyIsMutable();
            this.weakDependency_.setInt(index, value);
        }

        @Override // l04.x
        public String getDependency(int index) {
            return this.dependency_.get(index);
        }

        @Override // l04.x
        public vi1 getDependencyBytes(int index) {
            return vi1.copyFromUtf8(this.dependency_.get(index));
        }

        @Override // l04.x
        public int getDependencyCount() {
            return this.dependency_.size();
        }

        @Override // l04.x
        public List<String> getDependencyList() {
            return this.dependency_;
        }

        @Override // l04.x
        public d getEdition() {
            d dVarForNumber = d.forNumber(this.edition_);
            return dVarForNumber == null ? d.EDITION_UNKNOWN : dVarForNumber;
        }

        @Override // l04.x
        public e getEnumType(int index) {
            return this.enumType_.get(index);
        }

        @Override // l04.x
        public int getEnumTypeCount() {
            return this.enumType_.size();
        }

        @Override // l04.x
        public List<e> getEnumTypeList() {
            return this.enumType_;
        }

        public f getEnumTypeOrBuilder(int index) {
            return this.enumType_.get(index);
        }

        public List<? extends f> getEnumTypeOrBuilderList() {
            return this.enumType_;
        }

        @Override // l04.x
        public s getExtension(int index) {
            return this.extension_.get(index);
        }

        @Override // l04.x
        public int getExtensionCount() {
            return this.extension_.size();
        }

        @Override // l04.x
        public List<s> getExtensionList() {
            return this.extension_;
        }

        public t getExtensionOrBuilder(int index) {
            return this.extension_.get(index);
        }

        public List<? extends t> getExtensionOrBuilderList() {
            return this.extension_;
        }

        @Override // l04.x
        public b getMessageType(int index) {
            return this.messageType_.get(index);
        }

        @Override // l04.x
        public int getMessageTypeCount() {
            return this.messageType_.size();
        }

        @Override // l04.x
        public List<b> getMessageTypeList() {
            return this.messageType_;
        }

        public c getMessageTypeOrBuilder(int index) {
            return this.messageType_.get(index);
        }

        public List<? extends c> getMessageTypeOrBuilderList() {
            return this.messageType_;
        }

        @Override // l04.x
        public String getName() {
            return this.name_;
        }

        @Override // l04.x
        public vi1 getNameBytes() {
            return vi1.copyFromUtf8(this.name_);
        }

        @Override // l04.x
        public a0 getOptions() {
            a0 a0Var = this.options_;
            return a0Var == null ? a0.getDefaultInstance() : a0Var;
        }

        @Override // l04.x
        public String getPackage() {
            return this.package_;
        }

        @Override // l04.x
        public vi1 getPackageBytes() {
            return vi1.copyFromUtf8(this.package_);
        }

        @Override // l04.x
        public int getPublicDependency(int index) {
            return this.publicDependency_.getInt(index);
        }

        @Override // l04.x
        public int getPublicDependencyCount() {
            return this.publicDependency_.size();
        }

        @Override // l04.x
        public List<Integer> getPublicDependencyList() {
            return this.publicDependency_;
        }

        @Override // l04.x
        public o0 getService(int index) {
            return this.service_.get(index);
        }

        @Override // l04.x
        public int getServiceCount() {
            return this.service_.size();
        }

        @Override // l04.x
        public List<o0> getServiceList() {
            return this.service_;
        }

        public p0 getServiceOrBuilder(int index) {
            return this.service_.get(index);
        }

        public List<? extends p0> getServiceOrBuilderList() {
            return this.service_;
        }

        @Override // l04.x
        public s0 getSourceCodeInfo() {
            s0 s0Var = this.sourceCodeInfo_;
            return s0Var == null ? s0.getDefaultInstance() : s0Var;
        }

        @Override // l04.x
        public String getSyntax() {
            return this.syntax_;
        }

        @Override // l04.x
        public vi1 getSyntaxBytes() {
            return vi1.copyFromUtf8(this.syntax_);
        }

        @Override // l04.x
        public int getWeakDependency(int index) {
            return this.weakDependency_.getInt(index);
        }

        @Override // l04.x
        public int getWeakDependencyCount() {
            return this.weakDependency_.size();
        }

        @Override // l04.x
        public List<Integer> getWeakDependencyList() {
            return this.weakDependency_;
        }

        @Override // l04.x
        public boolean hasEdition() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // l04.x
        public boolean hasName() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // l04.x
        public boolean hasOptions() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // l04.x
        public boolean hasPackage() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // l04.x
        public boolean hasSourceCodeInfo() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // l04.x
        public boolean hasSyntax() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // defpackage.mq6
        public final Object q(mq6.i method, Object arg0, Object arg1) {
            a aVar = null;
            switch (a.a[method.ordinal()]) {
                case 1:
                    return new w();
                case 2:
                    return new a(aVar);
                case 3:
                    return mq6.P(DEFAULT_INSTANCE, "\u0001\r\u0000\u0001\u0001\u000e\r\u0000\u0007\u0005\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004Л\u0005Л\u0006Л\u0007Л\bᐉ\u0002\tဉ\u0003\n\u0016\u000b\u0016\fဈ\u0004\u000e᠌\u0005", new Object[]{"bitField0_", "name_", "package_", "dependency_", "messageType_", b.class, "enumType_", e.class, "service_", o0.class, "extension_", s.class, "options_", "sourceCodeInfo_", "publicDependency_", "weakDependency_", "syntax_", "edition_", d.internalGetVerifier()});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    z0c<w> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (w.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static a newBuilder(w prototype) {
            return DEFAULT_INSTANCE.n(prototype);
        }

        public static w parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (w) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static w parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
            return (w) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static w parseFrom(vi1 data) throws i18 {
            return (w) mq6.T(DEFAULT_INSTANCE, data);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addEnumType(int index, e value) {
            value.getClass();
            ensureEnumTypeIsMutable();
            this.enumType_.add(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addExtension(int index, s value) {
            value.getClass();
            ensureExtensionIsMutable();
            this.extension_.add(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addMessageType(int index, b value) {
            value.getClass();
            ensureMessageTypeIsMutable();
            this.messageType_.add(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addService(int index, o0 value) {
            value.getClass();
            ensureServiceIsMutable();
            this.service_.add(index, value);
        }

        public static w parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
            return (w) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static w parseFrom(byte[] data) throws i18 {
            return (w) mq6.b0(DEFAULT_INSTANCE, data);
        }

        public static w parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
            return (w) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static w parseFrom(InputStream input) throws IOException {
            return (w) mq6.X(DEFAULT_INSTANCE, input);
        }

        public static w parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (w) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static w parseFrom(n42 input) throws IOException {
            return (w) mq6.V(DEFAULT_INSTANCE, input);
        }

        public static w parseFrom(n42 input, q75 extensionRegistry) throws IOException {
            return (w) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
        }
    }

    public interface x extends oca {
        String getDependency(int index);

        vi1 getDependencyBytes(int index);

        int getDependencyCount();

        List<String> getDependencyList();

        d getEdition();

        e getEnumType(int index);

        int getEnumTypeCount();

        List<e> getEnumTypeList();

        s getExtension(int index);

        int getExtensionCount();

        List<s> getExtensionList();

        b getMessageType(int index);

        int getMessageTypeCount();

        List<b> getMessageTypeList();

        String getName();

        vi1 getNameBytes();

        a0 getOptions();

        String getPackage();

        vi1 getPackageBytes();

        int getPublicDependency(int index);

        int getPublicDependencyCount();

        List<Integer> getPublicDependencyList();

        o0 getService(int index);

        int getServiceCount();

        List<o0> getServiceList();

        s0 getSourceCodeInfo();

        String getSyntax();

        vi1 getSyntaxBytes();

        int getWeakDependency(int index);

        int getWeakDependencyCount();

        List<Integer> getWeakDependencyList();

        boolean hasEdition();

        boolean hasName();

        boolean hasOptions();

        boolean hasPackage();

        boolean hasSourceCodeInfo();

        boolean hasSyntax();
    }

    public static final class y extends mq6<y, a> implements z {
        private static final y DEFAULT_INSTANCE;
        public static final int FILE_FIELD_NUMBER = 1;
        private static volatile z0c<y> PARSER;
        private byte memoizedIsInitialized = 2;
        private bx7.l<w> file_ = mq6.w();

        public static final class a extends mq6.b<y, a> implements z {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllFile(Iterable<? extends w> values) {
                e();
                ((y) this.b).addAllFile(values);
                return this;
            }

            public a addFile(w value) {
                e();
                ((y) this.b).addFile(value);
                return this;
            }

            public a clearFile() {
                e();
                ((y) this.b).clearFile();
                return this;
            }

            @Override // l04.z
            public w getFile(int index) {
                return ((y) this.b).getFile(index);
            }

            @Override // l04.z
            public int getFileCount() {
                return ((y) this.b).getFileCount();
            }

            @Override // l04.z
            public List<w> getFileList() {
                return Collections.unmodifiableList(((y) this.b).getFileList());
            }

            public a removeFile(int index) {
                e();
                ((y) this.b).removeFile(index);
                return this;
            }

            public a setFile(int index, w value) {
                e();
                ((y) this.b).setFile(index, value);
                return this;
            }

            private a() {
                super(y.DEFAULT_INSTANCE);
            }

            public a addFile(int index, w value) {
                e();
                ((y) this.b).addFile(index, value);
                return this;
            }

            public a setFile(int index, w.a builderForValue) {
                e();
                ((y) this.b).setFile(index, builderForValue.build());
                return this;
            }

            public a addFile(w.a builderForValue) {
                e();
                ((y) this.b).addFile(builderForValue.build());
                return this;
            }

            public a addFile(int index, w.a builderForValue) {
                e();
                ((y) this.b).addFile(index, builderForValue.build());
                return this;
            }
        }

        static {
            y yVar = new y();
            DEFAULT_INSTANCE = yVar;
            mq6.g0(y.class, yVar);
        }

        private y() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllFile(Iterable<? extends w> values) {
            ensureFileIsMutable();
            d3.a(values, this.file_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addFile(w value) {
            value.getClass();
            ensureFileIsMutable();
            this.file_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFile() {
            this.file_ = mq6.w();
        }

        private void ensureFileIsMutable() {
            bx7.l<w> lVar = this.file_;
            if (lVar.isModifiable()) {
                return;
            }
            this.file_ = mq6.O(lVar);
        }

        public static y getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.m();
        }

        public static y parseDelimitedFrom(InputStream input) throws IOException {
            return (y) mq6.R(DEFAULT_INSTANCE, input);
        }

        public static y parseFrom(ByteBuffer data) throws i18 {
            return (y) mq6.Z(DEFAULT_INSTANCE, data);
        }

        public static z0c<y> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeFile(int index) {
            ensureFileIsMutable();
            this.file_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFile(int index, w value) {
            value.getClass();
            ensureFileIsMutable();
            this.file_.set(index, value);
        }

        @Override // l04.z
        public w getFile(int index) {
            return this.file_.get(index);
        }

        @Override // l04.z
        public int getFileCount() {
            return this.file_.size();
        }

        @Override // l04.z
        public List<w> getFileList() {
            return this.file_;
        }

        public x getFileOrBuilder(int index) {
            return this.file_.get(index);
        }

        public List<? extends x> getFileOrBuilderList() {
            return this.file_;
        }

        @Override // defpackage.mq6
        public final Object q(mq6.i method, Object arg0, Object arg1) {
            a aVar = null;
            switch (a.a[method.ordinal()]) {
                case 1:
                    return new y();
                case 2:
                    return new a(aVar);
                case 3:
                    return mq6.P(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001Л", new Object[]{"file_", w.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    z0c<y> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (y.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static a newBuilder(y prototype) {
            return DEFAULT_INSTANCE.n(prototype);
        }

        public static y parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (y) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static y parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
            return (y) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static y parseFrom(vi1 data) throws i18 {
            return (y) mq6.T(DEFAULT_INSTANCE, data);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addFile(int index, w value) {
            value.getClass();
            ensureFileIsMutable();
            this.file_.add(index, value);
        }

        public static y parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
            return (y) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static y parseFrom(byte[] data) throws i18 {
            return (y) mq6.b0(DEFAULT_INSTANCE, data);
        }

        public static y parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
            return (y) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static y parseFrom(InputStream input) throws IOException {
            return (y) mq6.X(DEFAULT_INSTANCE, input);
        }

        public static y parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
            return (y) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static y parseFrom(n42 input) throws IOException {
            return (y) mq6.V(DEFAULT_INSTANCE, input);
        }

        public static y parseFrom(n42 input, q75 extensionRegistry) throws IOException {
            return (y) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
        }
    }

    public interface z extends oca {
        w getFile(int index);

        int getFileCount();

        List<w> getFileList();
    }

    private l04() {
    }

    public static void registerAllExtensions(q75 registry) {
    }
}
