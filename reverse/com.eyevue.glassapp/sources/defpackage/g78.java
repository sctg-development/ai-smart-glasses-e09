package defpackage;

import java.io.IOException;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@d17
@vp4
public class g78 {
    public final String a;

    public class a extends g78 {
        public final /* synthetic */ String b;
        public final /* synthetic */ g78 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(final g78 this$0, g78 prototype, final String val$nullText) {
            super(prototype, null);
            this.b = val$nullText;
            this.c = this$0;
        }

        @Override // defpackage.g78
        public CharSequence b(@tv1 Object part) {
            return part == null ? this.b : this.c.b(part);
        }

        @Override // defpackage.g78
        public g78 skipNulls() {
            throw new UnsupportedOperationException("already specified useForNull");
        }

        @Override // defpackage.g78
        public g78 useForNull(String nullText) {
            throw new UnsupportedOperationException("already specified useForNull");
        }
    }

    public class b extends g78 {
        public b(g78 prototype) {
            super(prototype, null);
        }

        @Override // defpackage.g78
        public <A extends Appendable> A appendTo(A appendable, Iterator<? extends Object> parts) throws IOException {
            bqc.checkNotNull(appendable, "appendable");
            bqc.checkNotNull(parts, "parts");
            while (parts.hasNext()) {
                Object next = parts.next();
                if (next != null) {
                    appendable.append(g78.this.b(next));
                    break;
                }
            }
            while (parts.hasNext()) {
                Object next2 = parts.next();
                if (next2 != null) {
                    appendable.append(g78.this.a);
                    appendable.append(g78.this.b(next2));
                }
            }
            return appendable;
        }

        @Override // defpackage.g78
        public g78 useForNull(String nullText) {
            throw new UnsupportedOperationException("already specified skipNulls");
        }

        @Override // defpackage.g78
        public d withKeyValueSeparator(String kvs) {
            throw new UnsupportedOperationException("can't use .skipNulls() with maps");
        }
    }

    public class c extends AbstractList<Object> {
        public final /* synthetic */ Object[] a;
        public final /* synthetic */ Object b;
        public final /* synthetic */ Object c;

        public c(final Object[] val$rest, final Object val$first, final Object val$second) {
            this.a = val$rest;
            this.b = val$first;
            this.c = val$second;
        }

        @Override // java.util.AbstractList, java.util.List
        @tv1
        public Object get(int index) {
            if (index != 0) {
                return index != 1 ? this.a[index - 2] : this.c;
            }
            return this.b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.a.length + 2;
        }
    }

    public static final class d {
        public final g78 a;
        public final String b;

        public /* synthetic */ d(g78 g78Var, String str, a aVar) {
            this(g78Var, str);
        }

        @vn1
        public <A extends Appendable> A appendTo(A a, Map<?, ?> map) throws IOException {
            return (A) appendTo(a, map.entrySet());
        }

        public String join(Map<?, ?> map) {
            return join(map.entrySet());
        }

        public d useForNull(String nullText) {
            return new d(this.a.useForNull(nullText), this.b);
        }

        private d(g78 joiner, String keyValueSeparator) {
            this.a = joiner;
            this.b = (String) bqc.checkNotNull(keyValueSeparator);
        }

        @vn1
        public StringBuilder appendTo(StringBuilder builder, Map<?, ?> map) {
            return appendTo(builder, (Iterable<? extends Map.Entry<?, ?>>) map.entrySet());
        }

        public String join(Iterable<? extends Map.Entry<?, ?>> entries) {
            return join(entries.iterator());
        }

        @vn1
        public <A extends Appendable> A appendTo(A a, Iterable<? extends Map.Entry<?, ?>> iterable) throws IOException {
            return (A) appendTo(a, iterable.iterator());
        }

        public String join(Iterator<? extends Map.Entry<?, ?>> entries) {
            return appendTo(new StringBuilder(), entries).toString();
        }

        @vn1
        public <A extends Appendable> A appendTo(A appendable, Iterator<? extends Map.Entry<?, ?>> parts) throws IOException {
            bqc.checkNotNull(appendable);
            if (parts.hasNext()) {
                Map.Entry<?, ?> next = parts.next();
                appendable.append(this.a.b(next.getKey()));
                appendable.append(this.b);
                appendable.append(this.a.b(next.getValue()));
                while (parts.hasNext()) {
                    appendable.append(this.a.a);
                    Map.Entry<?, ?> next2 = parts.next();
                    appendable.append(this.a.b(next2.getKey()));
                    appendable.append(this.b);
                    appendable.append(this.a.b(next2.getValue()));
                }
            }
            return appendable;
        }

        @vn1
        public StringBuilder appendTo(StringBuilder builder, Iterable<? extends Map.Entry<?, ?>> entries) {
            return appendTo(builder, entries.iterator());
        }

        @vn1
        public StringBuilder appendTo(StringBuilder builder, Iterator<? extends Map.Entry<?, ?>> entries) {
            try {
                appendTo(builder, entries);
                return builder;
            } catch (IOException e) {
                throw new AssertionError(e);
            }
        }
    }

    public /* synthetic */ g78(g78 g78Var, a aVar) {
        this(g78Var);
    }

    private static Iterable<Object> iterable(@tv1 Object first, @tv1 Object second, Object[] rest) {
        bqc.checkNotNull(rest);
        return new c(rest, first, second);
    }

    public static g78 on(String separator) {
        return new g78(separator);
    }

    @vn1
    public <A extends Appendable> A appendTo(A a2, Iterable<? extends Object> iterable) throws IOException {
        return (A) appendTo(a2, iterable.iterator());
    }

    public CharSequence b(@tv1 Object part) {
        Objects.requireNonNull(part);
        return part instanceof CharSequence ? (CharSequence) part : part.toString();
    }

    public final String join(Iterable<? extends Object> parts) {
        return join(parts.iterator());
    }

    public g78 skipNulls() {
        return new b(this);
    }

    public g78 useForNull(String nullText) {
        bqc.checkNotNull(nullText);
        return new a(this, this, nullText);
    }

    public d withKeyValueSeparator(char keyValueSeparator) {
        return withKeyValueSeparator(String.valueOf(keyValueSeparator));
    }

    private g78(String separator) {
        this.a = (String) bqc.checkNotNull(separator);
    }

    public static g78 on(char separator) {
        return new g78(String.valueOf(separator));
    }

    @vn1
    public <A extends Appendable> A appendTo(A appendable, Iterator<? extends Object> parts) throws IOException {
        bqc.checkNotNull(appendable);
        if (parts.hasNext()) {
            appendable.append(b(parts.next()));
            while (parts.hasNext()) {
                appendable.append(this.a);
                appendable.append(b(parts.next()));
            }
        }
        return appendable;
    }

    public final String join(Iterator<? extends Object> parts) {
        return appendTo(new StringBuilder(), parts).toString();
    }

    public d withKeyValueSeparator(String keyValueSeparator) {
        return new d(this, keyValueSeparator, null);
    }

    public final String join(Object[] parts) {
        return join(Arrays.asList(parts));
    }

    private g78(g78 prototype) {
        this.a = prototype.a;
    }

    public final String join(@tv1 Object first, @tv1 Object second, Object... rest) {
        return join(iterable(first, second, rest));
    }

    @vn1
    public final <A extends Appendable> A appendTo(A a2, Object[] objArr) throws IOException {
        return (A) appendTo(a2, Arrays.asList(objArr));
    }

    @vn1
    public final <A extends Appendable> A appendTo(A a2, @tv1 Object obj, @tv1 Object obj2, Object... objArr) throws IOException {
        return (A) appendTo(a2, iterable(obj, obj2, objArr));
    }

    @vn1
    public final StringBuilder appendTo(StringBuilder builder, Iterable<? extends Object> parts) {
        return appendTo(builder, parts.iterator());
    }

    @vn1
    public final StringBuilder appendTo(StringBuilder builder, Iterator<? extends Object> parts) {
        try {
            appendTo(builder, parts);
            return builder;
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    @vn1
    public final StringBuilder appendTo(StringBuilder builder, Object[] parts) {
        return appendTo(builder, (Iterable<? extends Object>) Arrays.asList(parts));
    }

    @vn1
    public final StringBuilder appendTo(StringBuilder builder, @tv1 Object first, @tv1 Object second, Object... rest) {
        return appendTo(builder, iterable(first, second, rest));
    }
}
