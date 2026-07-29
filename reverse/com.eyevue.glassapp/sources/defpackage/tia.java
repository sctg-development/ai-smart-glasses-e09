package defpackage;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@d17
@vp4
public final class tia {

    public static final class b {
        public final String a;
        public final C0696b b;
        public C0696b c;
        public boolean d;
        public boolean e;

        public static final class a extends C0696b {
            private a() {
            }
        }

        /* JADX INFO: renamed from: tia$b$b, reason: collision with other inner class name */
        public static class C0696b {

            @tv1
            public String a;

            @tv1
            public Object b;

            @tv1
            public C0696b c;
        }

        private C0696b addHolder() {
            C0696b c0696b = new C0696b();
            this.c.c = c0696b;
            this.c = c0696b;
            return c0696b;
        }

        private a addUnconditionalHolder() {
            a aVar = new a();
            this.c.c = aVar;
            this.c = aVar;
            return aVar;
        }

        private static boolean isEmpty(Object value) {
            if (value instanceof CharSequence) {
                return ((CharSequence) value).length() == 0;
            }
            if (value instanceof Collection) {
                return ((Collection) value).isEmpty();
            }
            if (value instanceof Map) {
                return ((Map) value).isEmpty();
            }
            if (value instanceof cqb) {
                return !((cqb) value).isPresent();
            }
            return value.getClass().isArray() && Array.getLength(value) == 0;
        }

        @vn1
        public b add(String name, @tv1 Object value) {
            return addHolder(name, value);
        }

        @vn1
        public b addValue(@tv1 Object value) {
            return addHolder(value);
        }

        @vn1
        public b omitNullValues() {
            this.d = true;
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0030  */
        /* JADX WARN: Code duplicated, block: B:14:0x0037  */
        /* JADX WARN: Code duplicated, block: B:16:0x0041  */
        /* JADX WARN: Code duplicated, block: B:19:0x005d  */
        public String toString() {
            String str;
            boolean z = this.d;
            boolean z2 = this.e;
            StringBuilder sb = new StringBuilder(32);
            sb.append(this.a);
            sb.append('{');
            String str2 = "";
            for (C0696b c0696b = this.b.c; c0696b != null; c0696b = c0696b.c) {
                Object obj = c0696b.b;
                if (c0696b instanceof a) {
                    sb.append(str2);
                    str = c0696b.a;
                    if (str != null) {
                        sb.append(str);
                        sb.append('=');
                    }
                    if (obj == null && obj.getClass().isArray()) {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    } else {
                        sb.append(obj);
                    }
                    str2 = ", ";
                } else if (obj == null) {
                    if (!z) {
                        sb.append(str2);
                        str = c0696b.a;
                        if (str != null) {
                            sb.append(str);
                            sb.append('=');
                        }
                        if (obj == null) {
                            sb.append(obj);
                        } else {
                            sb.append(obj);
                        }
                        str2 = ", ";
                    }
                } else if (!z2 || !isEmpty(obj)) {
                    sb.append(str2);
                    str = c0696b.a;
                    if (str != null) {
                        sb.append(str);
                        sb.append('=');
                    }
                    if (obj == null) {
                        sb.append(obj);
                    } else {
                        sb.append(obj);
                    }
                    str2 = ", ";
                }
            }
            sb.append('}');
            return sb.toString();
        }

        private b(String className) {
            C0696b c0696b = new C0696b();
            this.b = c0696b;
            this.c = c0696b;
            this.d = false;
            this.e = false;
            this.a = (String) bqc.checkNotNull(className);
        }

        @vn1
        public b add(String name, boolean value) {
            return addUnconditionalHolder(name, String.valueOf(value));
        }

        @vn1
        public b addValue(boolean value) {
            return addUnconditionalHolder(String.valueOf(value));
        }

        @vn1
        private b addHolder(@tv1 Object value) {
            addHolder().b = value;
            return this;
        }

        @vn1
        private b addUnconditionalHolder(Object value) {
            addUnconditionalHolder().b = value;
            return this;
        }

        @vn1
        public b add(String name, char value) {
            return addUnconditionalHolder(name, String.valueOf(value));
        }

        @vn1
        public b addValue(char value) {
            return addUnconditionalHolder(String.valueOf(value));
        }

        @vn1
        public b add(String name, double value) {
            return addUnconditionalHolder(name, String.valueOf(value));
        }

        @vn1
        public b addValue(double value) {
            return addUnconditionalHolder(String.valueOf(value));
        }

        @vn1
        private b addHolder(String name, @tv1 Object value) {
            C0696b c0696bAddHolder = addHolder();
            c0696bAddHolder.b = value;
            c0696bAddHolder.a = (String) bqc.checkNotNull(name);
            return this;
        }

        @vn1
        private b addUnconditionalHolder(String name, Object value) {
            a aVarAddUnconditionalHolder = addUnconditionalHolder();
            aVarAddUnconditionalHolder.b = value;
            aVarAddUnconditionalHolder.a = (String) bqc.checkNotNull(name);
            return this;
        }

        @vn1
        public b add(String name, float value) {
            return addUnconditionalHolder(name, String.valueOf(value));
        }

        @vn1
        public b addValue(float value) {
            return addUnconditionalHolder(String.valueOf(value));
        }

        @vn1
        public b add(String name, int value) {
            return addUnconditionalHolder(name, String.valueOf(value));
        }

        @vn1
        public b addValue(int value) {
            return addUnconditionalHolder(String.valueOf(value));
        }

        @vn1
        public b add(String name, long value) {
            return addUnconditionalHolder(name, String.valueOf(value));
        }

        @vn1
        public b addValue(long value) {
            return addUnconditionalHolder(String.valueOf(value));
        }
    }

    private tia() {
    }

    public static <T> T firstNonNull(@tv1 T first, @tv1 T second) {
        if (first != null) {
            return first;
        }
        if (second != null) {
            return second;
        }
        throw new NullPointerException("Both parameters are null");
    }

    public static b toStringHelper(Object self) {
        return new b(self.getClass().getSimpleName());
    }

    public static b toStringHelper(Class<?> clazz) {
        return new b(clazz.getSimpleName());
    }

    public static b toStringHelper(String className) {
        return new b(className);
    }
}
