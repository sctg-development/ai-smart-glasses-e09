package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class rrc {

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
        private static volatile z0c<b> PARSER = null;
        public static final int PREFERENCES_FIELD_NUMBER = 1;
        private mf9<String, f> preferences_ = mf9.emptyMapField();

        public static final class a extends mq6.b<b, a> implements c {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a clearPreferences() {
                e();
                ((b) this.b).getMutablePreferencesMap().clear();
                return this;
            }

            @Override // rrc.c
            public boolean containsPreferences(String str) {
                str.getClass();
                return ((b) this.b).getPreferencesMap().containsKey(str);
            }

            @Override // rrc.c
            @Deprecated
            public Map<String, f> getPreferences() {
                return getPreferencesMap();
            }

            @Override // rrc.c
            public int getPreferencesCount() {
                return ((b) this.b).getPreferencesMap().size();
            }

            @Override // rrc.c
            public Map<String, f> getPreferencesMap() {
                return Collections.unmodifiableMap(((b) this.b).getPreferencesMap());
            }

            @Override // rrc.c
            public f getPreferencesOrDefault(String str, f fVar) {
                str.getClass();
                Map<String, f> preferencesMap = ((b) this.b).getPreferencesMap();
                return preferencesMap.containsKey(str) ? preferencesMap.get(str) : fVar;
            }

            @Override // rrc.c
            public f getPreferencesOrThrow(String str) {
                str.getClass();
                Map<String, f> preferencesMap = ((b) this.b).getPreferencesMap();
                if (preferencesMap.containsKey(str)) {
                    return preferencesMap.get(str);
                }
                throw new IllegalArgumentException();
            }

            public a putAllPreferences(Map<String, f> map) {
                e();
                ((b) this.b).getMutablePreferencesMap().putAll(map);
                return this;
            }

            public a putPreferences(String str, f fVar) {
                str.getClass();
                fVar.getClass();
                e();
                ((b) this.b).getMutablePreferencesMap().put(str, fVar);
                return this;
            }

            public a removePreferences(String str) {
                str.getClass();
                e();
                ((b) this.b).getMutablePreferencesMap().remove(str);
                return this;
            }

            private a() {
                super(b.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: renamed from: rrc$b$b, reason: collision with other inner class name */
        public static final class C0631b {
            public static final gf9<String, f> a = gf9.newDefaultInstance(jwh.b.L, "", jwh.b.N, f.getDefaultInstance());

            private C0631b() {
            }
        }

        static {
            b bVar = new b();
            DEFAULT_INSTANCE = bVar;
            mq6.g0(b.class, bVar);
        }

        private b() {
        }

        public static b getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Map<String, f> getMutablePreferencesMap() {
            return internalGetMutablePreferences();
        }

        private mf9<String, f> internalGetMutablePreferences() {
            if (!this.preferences_.isMutable()) {
                this.preferences_ = this.preferences_.mutableCopy();
            }
            return this.preferences_;
        }

        private mf9<String, f> internalGetPreferences() {
            return this.preferences_;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.m();
        }

        public static b parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (b) mq6.R(DEFAULT_INSTANCE, inputStream);
        }

        public static b parseFrom(ByteBuffer byteBuffer) throws i18 {
            return (b) mq6.Z(DEFAULT_INSTANCE, byteBuffer);
        }

        public static z0c<b> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        @Override // rrc.c
        public boolean containsPreferences(String str) {
            str.getClass();
            return internalGetPreferences().containsKey(str);
        }

        @Override // rrc.c
        @Deprecated
        public Map<String, f> getPreferences() {
            return getPreferencesMap();
        }

        @Override // rrc.c
        public int getPreferencesCount() {
            return internalGetPreferences().size();
        }

        @Override // rrc.c
        public Map<String, f> getPreferencesMap() {
            return Collections.unmodifiableMap(internalGetPreferences());
        }

        @Override // rrc.c
        public f getPreferencesOrDefault(String str, f fVar) {
            str.getClass();
            mf9<String, f> mf9VarInternalGetPreferences = internalGetPreferences();
            return mf9VarInternalGetPreferences.containsKey(str) ? mf9VarInternalGetPreferences.get(str) : fVar;
        }

        @Override // rrc.c
        public f getPreferencesOrThrow(String str) {
            str.getClass();
            mf9<String, f> mf9VarInternalGetPreferences = internalGetPreferences();
            if (mf9VarInternalGetPreferences.containsKey(str)) {
                return mf9VarInternalGetPreferences.get(str);
            }
            throw new IllegalArgumentException();
        }

        @Override // defpackage.mq6
        public final Object q(mq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new b();
                case 2:
                    return new a(aVar);
                case 3:
                    return mq6.P(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", C0631b.a});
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

        public static a newBuilder(b bVar) {
            return DEFAULT_INSTANCE.n(bVar);
        }

        public static b parseDelimitedFrom(InputStream inputStream, q75 q75Var) throws IOException {
            return (b) mq6.S(DEFAULT_INSTANCE, inputStream, q75Var);
        }

        public static b parseFrom(ByteBuffer byteBuffer, q75 q75Var) throws i18 {
            return (b) mq6.a0(DEFAULT_INSTANCE, byteBuffer, q75Var);
        }

        public static b parseFrom(vi1 vi1Var) throws i18 {
            return (b) mq6.T(DEFAULT_INSTANCE, vi1Var);
        }

        public static b parseFrom(vi1 vi1Var, q75 q75Var) throws i18 {
            return (b) mq6.U(DEFAULT_INSTANCE, vi1Var, q75Var);
        }

        public static b parseFrom(byte[] bArr) throws i18 {
            return (b) mq6.b0(DEFAULT_INSTANCE, bArr);
        }

        public static b parseFrom(byte[] bArr, q75 q75Var) throws i18 {
            return (b) mq6.c0(DEFAULT_INSTANCE, bArr, q75Var);
        }

        public static b parseFrom(InputStream inputStream) throws IOException {
            return (b) mq6.X(DEFAULT_INSTANCE, inputStream);
        }

        public static b parseFrom(InputStream inputStream, q75 q75Var) throws IOException {
            return (b) mq6.Y(DEFAULT_INSTANCE, inputStream, q75Var);
        }

        public static b parseFrom(n42 n42Var) throws IOException {
            return (b) mq6.V(DEFAULT_INSTANCE, n42Var);
        }

        public static b parseFrom(n42 n42Var, q75 q75Var) throws IOException {
            return (b) mq6.W(DEFAULT_INSTANCE, n42Var, q75Var);
        }
    }

    public interface c extends oca {
        boolean containsPreferences(String str);

        @Deprecated
        Map<String, f> getPreferences();

        int getPreferencesCount();

        Map<String, f> getPreferencesMap();

        f getPreferencesOrDefault(String str, f fVar);

        f getPreferencesOrThrow(String str);
    }

    public static final class d extends mq6<d, a> implements e {
        private static final d DEFAULT_INSTANCE;
        private static volatile z0c<d> PARSER = null;
        public static final int STRINGS_FIELD_NUMBER = 1;
        private bx7.l<String> strings_ = mq6.w();

        public static final class a extends mq6.b<d, a> implements e {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllStrings(Iterable<String> iterable) {
                e();
                ((d) this.b).addAllStrings(iterable);
                return this;
            }

            public a addStrings(String str) {
                e();
                ((d) this.b).addStrings(str);
                return this;
            }

            public a addStringsBytes(vi1 vi1Var) {
                e();
                ((d) this.b).addStringsBytes(vi1Var);
                return this;
            }

            public a clearStrings() {
                e();
                ((d) this.b).clearStrings();
                return this;
            }

            @Override // rrc.e
            public String getStrings(int i) {
                return ((d) this.b).getStrings(i);
            }

            @Override // rrc.e
            public vi1 getStringsBytes(int i) {
                return ((d) this.b).getStringsBytes(i);
            }

            @Override // rrc.e
            public int getStringsCount() {
                return ((d) this.b).getStringsCount();
            }

            @Override // rrc.e
            public List<String> getStringsList() {
                return Collections.unmodifiableList(((d) this.b).getStringsList());
            }

            public a setStrings(int i, String str) {
                e();
                ((d) this.b).setStrings(i, str);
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
        public void addAllStrings(Iterable<String> iterable) {
            ensureStringsIsMutable();
            d3.a(iterable, this.strings_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addStrings(String str) {
            str.getClass();
            ensureStringsIsMutable();
            this.strings_.add(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addStringsBytes(vi1 vi1Var) {
            ensureStringsIsMutable();
            this.strings_.add(vi1Var.toStringUtf8());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStrings() {
            this.strings_ = mq6.w();
        }

        private void ensureStringsIsMutable() {
            bx7.l<String> lVar = this.strings_;
            if (lVar.isModifiable()) {
                return;
            }
            this.strings_ = mq6.O(lVar);
        }

        public static d getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.m();
        }

        public static d parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (d) mq6.R(DEFAULT_INSTANCE, inputStream);
        }

        public static d parseFrom(ByteBuffer byteBuffer) throws i18 {
            return (d) mq6.Z(DEFAULT_INSTANCE, byteBuffer);
        }

        public static z0c<d> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStrings(int i, String str) {
            str.getClass();
            ensureStringsIsMutable();
            this.strings_.set(i, str);
        }

        @Override // rrc.e
        public String getStrings(int i) {
            return this.strings_.get(i);
        }

        @Override // rrc.e
        public vi1 getStringsBytes(int i) {
            return vi1.copyFromUtf8(this.strings_.get(i));
        }

        @Override // rrc.e
        public int getStringsCount() {
            return this.strings_.size();
        }

        @Override // rrc.e
        public List<String> getStringsList() {
            return this.strings_;
        }

        @Override // defpackage.mq6
        public final Object q(mq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new d();
                case 2:
                    return new a(aVar);
                case 3:
                    return mq6.P(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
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

        public static a newBuilder(d dVar) {
            return DEFAULT_INSTANCE.n(dVar);
        }

        public static d parseDelimitedFrom(InputStream inputStream, q75 q75Var) throws IOException {
            return (d) mq6.S(DEFAULT_INSTANCE, inputStream, q75Var);
        }

        public static d parseFrom(ByteBuffer byteBuffer, q75 q75Var) throws i18 {
            return (d) mq6.a0(DEFAULT_INSTANCE, byteBuffer, q75Var);
        }

        public static d parseFrom(vi1 vi1Var) throws i18 {
            return (d) mq6.T(DEFAULT_INSTANCE, vi1Var);
        }

        public static d parseFrom(vi1 vi1Var, q75 q75Var) throws i18 {
            return (d) mq6.U(DEFAULT_INSTANCE, vi1Var, q75Var);
        }

        public static d parseFrom(byte[] bArr) throws i18 {
            return (d) mq6.b0(DEFAULT_INSTANCE, bArr);
        }

        public static d parseFrom(byte[] bArr, q75 q75Var) throws i18 {
            return (d) mq6.c0(DEFAULT_INSTANCE, bArr, q75Var);
        }

        public static d parseFrom(InputStream inputStream) throws IOException {
            return (d) mq6.X(DEFAULT_INSTANCE, inputStream);
        }

        public static d parseFrom(InputStream inputStream, q75 q75Var) throws IOException {
            return (d) mq6.Y(DEFAULT_INSTANCE, inputStream, q75Var);
        }

        public static d parseFrom(n42 n42Var) throws IOException {
            return (d) mq6.V(DEFAULT_INSTANCE, n42Var);
        }

        public static d parseFrom(n42 n42Var, q75 q75Var) throws IOException {
            return (d) mq6.W(DEFAULT_INSTANCE, n42Var, q75Var);
        }
    }

    public interface e extends oca {
        String getStrings(int i);

        vi1 getStringsBytes(int i);

        int getStringsCount();

        List<String> getStringsList();
    }

    public static final class f extends mq6<f, a> implements g {
        public static final int BOOLEAN_FIELD_NUMBER = 1;
        public static final int BYTES_FIELD_NUMBER = 8;
        private static final f DEFAULT_INSTANCE;
        public static final int DOUBLE_FIELD_NUMBER = 7;
        public static final int FLOAT_FIELD_NUMBER = 2;
        public static final int INTEGER_FIELD_NUMBER = 3;
        public static final int LONG_FIELD_NUMBER = 4;
        private static volatile z0c<f> PARSER = null;
        public static final int STRING_FIELD_NUMBER = 5;
        public static final int STRING_SET_FIELD_NUMBER = 6;
        private int valueCase_ = 0;
        private Object value_;

        public static final class a extends mq6.b<f, a> implements g {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a clearBoolean() {
                e();
                ((f) this.b).clearBoolean();
                return this;
            }

            public a clearBytes() {
                e();
                ((f) this.b).clearBytes();
                return this;
            }

            public a clearDouble() {
                e();
                ((f) this.b).clearDouble();
                return this;
            }

            public a clearFloat() {
                e();
                ((f) this.b).clearFloat();
                return this;
            }

            public a clearInteger() {
                e();
                ((f) this.b).clearInteger();
                return this;
            }

            public a clearLong() {
                e();
                ((f) this.b).clearLong();
                return this;
            }

            public a clearString() {
                e();
                ((f) this.b).clearString();
                return this;
            }

            public a clearStringSet() {
                e();
                ((f) this.b).clearStringSet();
                return this;
            }

            public a clearValue() {
                e();
                ((f) this.b).clearValue();
                return this;
            }

            @Override // rrc.g
            public boolean getBoolean() {
                return ((f) this.b).getBoolean();
            }

            @Override // rrc.g
            public vi1 getBytes() {
                return ((f) this.b).getBytes();
            }

            @Override // rrc.g
            public double getDouble() {
                return ((f) this.b).getDouble();
            }

            @Override // rrc.g
            public float getFloat() {
                return ((f) this.b).getFloat();
            }

            @Override // rrc.g
            public int getInteger() {
                return ((f) this.b).getInteger();
            }

            @Override // rrc.g
            public long getLong() {
                return ((f) this.b).getLong();
            }

            @Override // rrc.g
            public String getString() {
                return ((f) this.b).getString();
            }

            @Override // rrc.g
            public vi1 getStringBytes() {
                return ((f) this.b).getStringBytes();
            }

            @Override // rrc.g
            public d getStringSet() {
                return ((f) this.b).getStringSet();
            }

            @Override // rrc.g
            public b getValueCase() {
                return ((f) this.b).getValueCase();
            }

            @Override // rrc.g
            public boolean hasBoolean() {
                return ((f) this.b).hasBoolean();
            }

            @Override // rrc.g
            public boolean hasBytes() {
                return ((f) this.b).hasBytes();
            }

            @Override // rrc.g
            public boolean hasDouble() {
                return ((f) this.b).hasDouble();
            }

            @Override // rrc.g
            public boolean hasFloat() {
                return ((f) this.b).hasFloat();
            }

            @Override // rrc.g
            public boolean hasInteger() {
                return ((f) this.b).hasInteger();
            }

            @Override // rrc.g
            public boolean hasLong() {
                return ((f) this.b).hasLong();
            }

            @Override // rrc.g
            public boolean hasString() {
                return ((f) this.b).hasString();
            }

            @Override // rrc.g
            public boolean hasStringSet() {
                return ((f) this.b).hasStringSet();
            }

            public a mergeStringSet(d dVar) {
                e();
                ((f) this.b).mergeStringSet(dVar);
                return this;
            }

            public a setBoolean(boolean z) {
                e();
                ((f) this.b).setBoolean(z);
                return this;
            }

            public a setBytes(vi1 vi1Var) {
                e();
                ((f) this.b).setBytes(vi1Var);
                return this;
            }

            public a setDouble(double d) {
                e();
                ((f) this.b).setDouble(d);
                return this;
            }

            public a setFloat(float f) {
                e();
                ((f) this.b).setFloat(f);
                return this;
            }

            public a setInteger(int i) {
                e();
                ((f) this.b).setInteger(i);
                return this;
            }

            public a setLong(long j) {
                e();
                ((f) this.b).setLong(j);
                return this;
            }

            public a setString(String str) {
                e();
                ((f) this.b).setString(str);
                return this;
            }

            public a setStringBytes(vi1 vi1Var) {
                e();
                ((f) this.b).setStringBytes(vi1Var);
                return this;
            }

            public a setStringSet(d dVar) {
                e();
                ((f) this.b).setStringSet(dVar);
                return this;
            }

            private a() {
                super(f.DEFAULT_INSTANCE);
            }

            public a setStringSet(d.a aVar) {
                e();
                ((f) this.b).setStringSet(aVar.build());
                return this;
            }
        }

        public enum b {
            BOOLEAN(1),
            FLOAT(2),
            INTEGER(3),
            LONG(4),
            STRING(5),
            STRING_SET(6),
            DOUBLE(7),
            BYTES(8),
            VALUE_NOT_SET(0);

            public final int a;

            b(int i) {
                this.a = i;
            }

            public static b forNumber(int i) {
                switch (i) {
                    case 0:
                        return VALUE_NOT_SET;
                    case 1:
                        return BOOLEAN;
                    case 2:
                        return FLOAT;
                    case 3:
                        return INTEGER;
                    case 4:
                        return LONG;
                    case 5:
                        return STRING;
                    case 6:
                        return STRING_SET;
                    case 7:
                        return DOUBLE;
                    case 8:
                        return BYTES;
                    default:
                        return null;
                }
            }

            public int getNumber() {
                return this.a;
            }

            @Deprecated
            public static b valueOf(int i) {
                return forNumber(i);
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
        public void clearBoolean() {
            if (this.valueCase_ == 1) {
                this.valueCase_ = 0;
                this.value_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBytes() {
            if (this.valueCase_ == 8) {
                this.valueCase_ = 0;
                this.value_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDouble() {
            if (this.valueCase_ == 7) {
                this.valueCase_ = 0;
                this.value_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFloat() {
            if (this.valueCase_ == 2) {
                this.valueCase_ = 0;
                this.value_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearInteger() {
            if (this.valueCase_ == 3) {
                this.valueCase_ = 0;
                this.value_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLong() {
            if (this.valueCase_ == 4) {
                this.valueCase_ = 0;
                this.value_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearString() {
            if (this.valueCase_ == 5) {
                this.valueCase_ = 0;
                this.value_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStringSet() {
            if (this.valueCase_ == 6) {
                this.valueCase_ = 0;
                this.value_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearValue() {
            this.valueCase_ = 0;
            this.value_ = null;
        }

        public static f getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeStringSet(d dVar) {
            dVar.getClass();
            if (this.valueCase_ != 6 || this.value_ == d.getDefaultInstance()) {
                this.value_ = dVar;
            } else {
                this.value_ = d.newBuilder((d) this.value_).mergeFrom(dVar).buildPartial();
            }
            this.valueCase_ = 6;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.m();
        }

        public static f parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (f) mq6.R(DEFAULT_INSTANCE, inputStream);
        }

        public static f parseFrom(ByteBuffer byteBuffer) throws i18 {
            return (f) mq6.Z(DEFAULT_INSTANCE, byteBuffer);
        }

        public static z0c<f> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBoolean(boolean z) {
            this.valueCase_ = 1;
            this.value_ = Boolean.valueOf(z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBytes(vi1 vi1Var) {
            vi1Var.getClass();
            this.valueCase_ = 8;
            this.value_ = vi1Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDouble(double d) {
            this.valueCase_ = 7;
            this.value_ = Double.valueOf(d);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFloat(float f) {
            this.valueCase_ = 2;
            this.value_ = Float.valueOf(f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setInteger(int i) {
            this.valueCase_ = 3;
            this.value_ = Integer.valueOf(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLong(long j) {
            this.valueCase_ = 4;
            this.value_ = Long.valueOf(j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setString(String str) {
            str.getClass();
            this.valueCase_ = 5;
            this.value_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStringBytes(vi1 vi1Var) {
            this.value_ = vi1Var.toStringUtf8();
            this.valueCase_ = 5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStringSet(d dVar) {
            dVar.getClass();
            this.value_ = dVar;
            this.valueCase_ = 6;
        }

        @Override // rrc.g
        public boolean getBoolean() {
            if (this.valueCase_ == 1) {
                return ((Boolean) this.value_).booleanValue();
            }
            return false;
        }

        @Override // rrc.g
        public vi1 getBytes() {
            return this.valueCase_ == 8 ? (vi1) this.value_ : vi1.e;
        }

        @Override // rrc.g
        public double getDouble() {
            if (this.valueCase_ == 7) {
                return ((Double) this.value_).doubleValue();
            }
            return 0.0d;
        }

        @Override // rrc.g
        public float getFloat() {
            if (this.valueCase_ == 2) {
                return ((Float) this.value_).floatValue();
            }
            return 0.0f;
        }

        @Override // rrc.g
        public int getInteger() {
            if (this.valueCase_ == 3) {
                return ((Integer) this.value_).intValue();
            }
            return 0;
        }

        @Override // rrc.g
        public long getLong() {
            if (this.valueCase_ == 4) {
                return ((Long) this.value_).longValue();
            }
            return 0L;
        }

        @Override // rrc.g
        public String getString() {
            return this.valueCase_ == 5 ? (String) this.value_ : "";
        }

        @Override // rrc.g
        public vi1 getStringBytes() {
            return vi1.copyFromUtf8(this.valueCase_ == 5 ? (String) this.value_ : "");
        }

        @Override // rrc.g
        public d getStringSet() {
            return this.valueCase_ == 6 ? (d) this.value_ : d.getDefaultInstance();
        }

        @Override // rrc.g
        public b getValueCase() {
            return b.forNumber(this.valueCase_);
        }

        @Override // rrc.g
        public boolean hasBoolean() {
            return this.valueCase_ == 1;
        }

        @Override // rrc.g
        public boolean hasBytes() {
            return this.valueCase_ == 8;
        }

        @Override // rrc.g
        public boolean hasDouble() {
            return this.valueCase_ == 7;
        }

        @Override // rrc.g
        public boolean hasFloat() {
            return this.valueCase_ == 2;
        }

        @Override // rrc.g
        public boolean hasInteger() {
            return this.valueCase_ == 3;
        }

        @Override // rrc.g
        public boolean hasLong() {
            return this.valueCase_ == 4;
        }

        @Override // rrc.g
        public boolean hasString() {
            return this.valueCase_ == 5;
        }

        @Override // rrc.g
        public boolean hasStringSet() {
            return this.valueCase_ == 6;
        }

        @Override // defpackage.mq6
        public final Object q(mq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new f();
                case 2:
                    return new a(aVar);
                case 3:
                    return mq6.P(DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", d.class});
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

        public static a newBuilder(f fVar) {
            return DEFAULT_INSTANCE.n(fVar);
        }

        public static f parseDelimitedFrom(InputStream inputStream, q75 q75Var) throws IOException {
            return (f) mq6.S(DEFAULT_INSTANCE, inputStream, q75Var);
        }

        public static f parseFrom(ByteBuffer byteBuffer, q75 q75Var) throws i18 {
            return (f) mq6.a0(DEFAULT_INSTANCE, byteBuffer, q75Var);
        }

        public static f parseFrom(vi1 vi1Var) throws i18 {
            return (f) mq6.T(DEFAULT_INSTANCE, vi1Var);
        }

        public static f parseFrom(vi1 vi1Var, q75 q75Var) throws i18 {
            return (f) mq6.U(DEFAULT_INSTANCE, vi1Var, q75Var);
        }

        public static f parseFrom(byte[] bArr) throws i18 {
            return (f) mq6.b0(DEFAULT_INSTANCE, bArr);
        }

        public static f parseFrom(byte[] bArr, q75 q75Var) throws i18 {
            return (f) mq6.c0(DEFAULT_INSTANCE, bArr, q75Var);
        }

        public static f parseFrom(InputStream inputStream) throws IOException {
            return (f) mq6.X(DEFAULT_INSTANCE, inputStream);
        }

        public static f parseFrom(InputStream inputStream, q75 q75Var) throws IOException {
            return (f) mq6.Y(DEFAULT_INSTANCE, inputStream, q75Var);
        }

        public static f parseFrom(n42 n42Var) throws IOException {
            return (f) mq6.V(DEFAULT_INSTANCE, n42Var);
        }

        public static f parseFrom(n42 n42Var, q75 q75Var) throws IOException {
            return (f) mq6.W(DEFAULT_INSTANCE, n42Var, q75Var);
        }
    }

    public interface g extends oca {
        boolean getBoolean();

        vi1 getBytes();

        double getDouble();

        float getFloat();

        int getInteger();

        long getLong();

        String getString();

        vi1 getStringBytes();

        d getStringSet();

        f.b getValueCase();

        boolean hasBoolean();

        boolean hasBytes();

        boolean hasDouble();

        boolean hasFloat();

        boolean hasInteger();

        boolean hasLong();

        boolean hasString();

        boolean hasStringSet();
    }

    private rrc() {
    }

    public static void registerAllExtensions(q75 q75Var) {
    }
}
