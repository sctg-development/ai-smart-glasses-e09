package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
@d17(emulated = true)
@vp4
public final class dcf {
    public final ut1 a;
    public final boolean b;
    public final h c;
    public final int d;

    public class a implements h {
        public final /* synthetic */ ut1 a;

        /* JADX INFO: renamed from: dcf$a$a, reason: collision with other inner class name */
        public class C0318a extends g {
            public C0318a(dcf splitter, CharSequence toSplit) {
                super(splitter, toSplit);
            }

            @Override // dcf.g
            public int separatorEnd(int separatorPosition) {
                return separatorPosition + 1;
            }

            @Override // dcf.g
            public int separatorStart(int start) {
                return a.this.a.indexIn(this.c, start);
            }
        }

        public a(final ut1 val$separatorMatcher) {
            this.a = val$separatorMatcher;
        }

        @Override // dcf.h
        public g iterator(dcf splitter, final CharSequence toSplit) {
            return new C0318a(splitter, toSplit);
        }
    }

    public class b implements h {
        public final /* synthetic */ String a;

        public class a extends g {
            public a(dcf splitter, CharSequence toSplit) {
                super(splitter, toSplit);
            }

            @Override // dcf.g
            public int separatorEnd(int separatorPosition) {
                return separatorPosition + b.this.a.length();
            }

            @Override // dcf.g
            public int separatorStart(int start) {
                int length = b.this.a.length();
                int length2 = this.c.length() - length;
                while (start <= length2) {
                    for (int i = 0; i < length; i++) {
                        if (this.c.charAt(i + start) != b.this.a.charAt(i)) {
                            start++;
                        }
                    }
                    return start;
                }
                return -1;
            }
        }

        public b(final String val$separator) {
            this.a = val$separator;
        }

        @Override // dcf.h
        public g iterator(dcf splitter, CharSequence toSplit) {
            return new a(splitter, toSplit);
        }
    }

    public class c implements h {
        public final /* synthetic */ lc2 a;

        public class a extends g {
            public final /* synthetic */ kc2 C;
            public final /* synthetic */ c F;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(final c this$0, dcf splitter, CharSequence toSplit, final kc2 val$matcher) {
                super(splitter, toSplit);
                this.C = val$matcher;
                this.F = this$0;
            }

            @Override // dcf.g
            public int separatorEnd(int separatorPosition) {
                return this.C.end();
            }

            @Override // dcf.g
            public int separatorStart(int start) {
                if (this.C.find(start)) {
                    return this.C.start();
                }
                return -1;
            }
        }

        public c(final lc2 val$separatorPattern) {
            this.a = val$separatorPattern;
        }

        @Override // dcf.h
        public g iterator(final dcf splitter, CharSequence toSplit) {
            return new a(this, splitter, toSplit, this.a.matcher(toSplit));
        }
    }

    public class d implements h {
        public final /* synthetic */ int a;

        public class a extends g {
            public a(dcf splitter, CharSequence toSplit) {
                super(splitter, toSplit);
            }

            @Override // dcf.g
            public int separatorEnd(int separatorPosition) {
                return separatorPosition;
            }

            @Override // dcf.g
            public int separatorStart(int start) {
                int i = start + d.this.a;
                if (i < this.c.length()) {
                    return i;
                }
                return -1;
            }
        }

        public d(final int val$length) {
            this.a = val$length;
        }

        @Override // dcf.h
        public g iterator(final dcf splitter, CharSequence toSplit) {
            return new a(splitter, toSplit);
        }
    }

    public class e implements Iterable<String> {
        public final /* synthetic */ CharSequence a;
        public final /* synthetic */ dcf b;

        public e(final dcf this$0, final CharSequence val$sequence) {
            this.a = val$sequence;
            this.b = this$0;
        }

        @Override // java.lang.Iterable
        public Iterator<String> iterator() {
            return this.b.splittingIterator(this.a);
        }

        public String toString() {
            g78 g78VarOn = g78.on(", ");
            StringBuilder sb = new StringBuilder();
            sb.append(g2.k);
            StringBuilder sbAppendTo = g78VarOn.appendTo(sb, (Iterable<? extends Object>) this);
            sbAppendTo.append(g2.l);
            return sbAppendTo.toString();
        }
    }

    public static final class f {
        public static final String c = "Chunk [%s] is not a valid entry";
        public final dcf a;
        public final dcf b;

        public /* synthetic */ f(dcf dcfVar, dcf dcfVar2, a aVar) {
            this(dcfVar, dcfVar2);
        }

        public Map<String, String> split(CharSequence sequence) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (String str : this.a.split(sequence)) {
                Iterator itSplittingIterator = this.b.splittingIterator(str);
                bqc.checkArgument(itSplittingIterator.hasNext(), c, str);
                String str2 = (String) itSplittingIterator.next();
                bqc.checkArgument(!linkedHashMap.containsKey(str2), "Duplicate key [%s] found.", str2);
                bqc.checkArgument(itSplittingIterator.hasNext(), c, str);
                linkedHashMap.put(str2, (String) itSplittingIterator.next());
                bqc.checkArgument(!itSplittingIterator.hasNext(), c, str);
            }
            return Collections.unmodifiableMap(linkedHashMap);
        }

        private f(dcf outerSplitter, dcf entrySplitter) {
            this.a = outerSplitter;
            this.b = (dcf) bqc.checkNotNull(entrySplitter);
        }
    }

    public static abstract class g extends c2<String> {
        public final CharSequence c;
        public final ut1 d;
        public final boolean e;
        public int f = 0;
        public int m;

        public g(dcf splitter, CharSequence toSplit) {
            this.d = splitter.a;
            this.e = splitter.b;
            this.m = splitter.d;
            this.c = toSplit;
        }

        @Override // defpackage.c2
        @tv1
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public String a() {
            int i = this.f;
            while (true) {
                int i2 = this.f;
                if (i2 == -1) {
                    return b();
                }
                int iSeparatorStart = separatorStart(i2);
                if (iSeparatorStart == -1) {
                    iSeparatorStart = this.c.length();
                    this.f = -1;
                } else {
                    this.f = separatorEnd(iSeparatorStart);
                }
                int i3 = this.f;
                if (i3 == i) {
                    int i4 = i3 + 1;
                    this.f = i4;
                    if (i4 > this.c.length()) {
                        this.f = -1;
                    }
                } else {
                    while (i < iSeparatorStart && this.d.matches(this.c.charAt(i))) {
                        i++;
                    }
                    while (iSeparatorStart > i && this.d.matches(this.c.charAt(iSeparatorStart - 1))) {
                        iSeparatorStart--;
                    }
                    if (!this.e || i != iSeparatorStart) {
                        int i5 = this.m;
                        if (i5 == 1) {
                            iSeparatorStart = this.c.length();
                            this.f = -1;
                            while (iSeparatorStart > i && this.d.matches(this.c.charAt(iSeparatorStart - 1))) {
                                iSeparatorStart--;
                            }
                        } else {
                            this.m = i5 - 1;
                        }
                        return this.c.subSequence(i, iSeparatorStart).toString();
                    }
                    i = this.f;
                }
            }
        }

        public abstract int separatorEnd(int separatorPosition);

        public abstract int separatorStart(int start);
    }

    public interface h {
        Iterator<String> iterator(dcf splitter, CharSequence toSplit);
    }

    private dcf(h strategy) {
        this(strategy, false, ut1.none(), Integer.MAX_VALUE);
    }

    public static dcf e(final lc2 separatorPattern) {
        bqc.checkArgument(!separatorPattern.matcher("").matches(), "The pattern may not match the empty string: %s", separatorPattern);
        return new dcf(new c(separatorPattern));
    }

    public static dcf fixedLength(final int length) {
        bqc.checkArgument(length > 0, "The length may not be less than 1");
        return new dcf(new d(length));
    }

    public static dcf on(char separator) {
        return on(ut1.is(separator));
    }

    @g17
    public static dcf onPattern(String separatorPattern) {
        return e(pfc.a(separatorPattern));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Iterator<String> splittingIterator(CharSequence sequence) {
        return this.c.iterator(this, sequence);
    }

    public dcf limit(int maxItems) {
        bqc.checkArgument(maxItems > 0, "must be greater than zero: %s", maxItems);
        return new dcf(this.c, this.b, this.a, maxItems);
    }

    public dcf omitEmptyStrings() {
        return new dcf(this.c, true, this.a, this.d);
    }

    public Iterable<String> split(final CharSequence sequence) {
        bqc.checkNotNull(sequence);
        return new e(this, sequence);
    }

    public List<String> splitToList(CharSequence sequence) {
        bqc.checkNotNull(sequence);
        Iterator<String> itSplittingIterator = splittingIterator(sequence);
        ArrayList arrayList = new ArrayList();
        while (itSplittingIterator.hasNext()) {
            arrayList.add(itSplittingIterator.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public dcf trimResults() {
        return trimResults(ut1.whitespace());
    }

    public f withKeyValueSeparator(String separator) {
        return withKeyValueSeparator(on(separator));
    }

    private dcf(h strategy, boolean omitEmptyStrings, ut1 trimmer, int limit) {
        this.c = strategy;
        this.b = omitEmptyStrings;
        this.a = trimmer;
        this.d = limit;
    }

    public static dcf on(final ut1 separatorMatcher) {
        bqc.checkNotNull(separatorMatcher);
        return new dcf(new a(separatorMatcher));
    }

    public dcf trimResults(ut1 trimmer) {
        bqc.checkNotNull(trimmer);
        return new dcf(this.c, this.b, trimmer, this.d);
    }

    public f withKeyValueSeparator(char separator) {
        return withKeyValueSeparator(on(separator));
    }

    public f withKeyValueSeparator(dcf keyValueSplitter) {
        return new f(this, keyValueSplitter, null);
    }

    public static dcf on(final String separator) {
        bqc.checkArgument(separator.length() != 0, "The separator may not be the empty string.");
        if (separator.length() == 1) {
            return on(separator.charAt(0));
        }
        return new dcf(new b(separator));
    }

    @g17
    public static dcf on(Pattern separatorPattern) {
        return e(new p68(separatorPattern));
    }
}
