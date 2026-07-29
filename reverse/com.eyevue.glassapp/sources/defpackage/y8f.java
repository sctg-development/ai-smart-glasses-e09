package defpackage;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public final class y8f {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static abstract class b {
        public static final b a = new a("NEXT_LOWER", 0);
        public static final b b = new C0793b("NEXT_HIGHER", 1);
        public static final b c = new c("INVERTED_INSERTION_INDEX", 2);
        public static final /* synthetic */ b[] d = $values();

        public final enum a extends b {
            public a(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // y8f.b
            public int resultIndex(int higherIndex) {
                return higherIndex - 1;
            }
        }

        /* JADX INFO: renamed from: y8f$b$b, reason: collision with other inner class name */
        public final enum C0793b extends b {
            public C0793b(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // y8f.b
            public int resultIndex(int higherIndex) {
                return higherIndex;
            }
        }

        public final enum c extends b {
            public c(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // y8f.b
            public int resultIndex(int higherIndex) {
                return ~higherIndex;
            }
        }

        private static /* synthetic */ b[] $values() {
            return new b[]{a, b, c};
        }

        private b(String $enum$name, int $enum$ordinal) {
            super($enum$name, $enum$ordinal);
        }

        public static b valueOf(String name) {
            return (b) Enum.valueOf(b.class, name);
        }

        public static b[] values() {
            return (b[]) d.clone();
        }

        public abstract int resultIndex(int higherIndex);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static abstract class c {
        public static final c a = new a("ANY_PRESENT", 0);
        public static final c b = new b("LAST_PRESENT", 1);
        public static final c c = new C0794c("FIRST_PRESENT", 2);
        public static final c d = new d("FIRST_AFTER", 3);
        public static final c e = new e("LAST_BEFORE", 4);
        public static final /* synthetic */ c[] f = $values();

        public final enum a extends c {
            public a(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // y8f.c
            public <E> int resultIndex(Comparator<? super E> comparator, @kzb E key, List<? extends E> list, int foundIndex) {
                return foundIndex;
            }
        }

        public final enum b extends c {
            public b(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // y8f.c
            public <E> int resultIndex(Comparator<? super E> comparator, @kzb E e, List<? extends E> list, int i) {
                int size = list.size() - 1;
                while (i < size) {
                    int i2 = ((i + size) + 1) >>> 1;
                    if (comparator.compare(list.get(i2), e) > 0) {
                        size = i2 - 1;
                    } else {
                        i = i2;
                    }
                }
                return i;
            }
        }

        /* JADX INFO: renamed from: y8f$c$c, reason: collision with other inner class name */
        public final enum C0794c extends c {
            public C0794c(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // y8f.c
            public <E> int resultIndex(Comparator<? super E> comparator, @kzb E e, List<? extends E> list, int i) {
                int i2 = 0;
                while (i2 < i) {
                    int i3 = (i2 + i) >>> 1;
                    if (comparator.compare(list.get(i3), e) < 0) {
                        i2 = i3 + 1;
                    } else {
                        i = i3;
                    }
                }
                return i2;
            }
        }

        public final enum d extends c {
            public d(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // y8f.c
            public <E> int resultIndex(Comparator<? super E> comparator, @kzb E key, List<? extends E> list, int foundIndex) {
                return c.b.resultIndex(comparator, key, list, foundIndex) + 1;
            }
        }

        public final enum e extends c {
            public e(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // y8f.c
            public <E> int resultIndex(Comparator<? super E> comparator, @kzb E key, List<? extends E> list, int foundIndex) {
                return c.c.resultIndex(comparator, key, list, foundIndex) - 1;
            }
        }

        private static /* synthetic */ c[] $values() {
            return new c[]{a, b, c, d, e};
        }

        private c(String $enum$name, int $enum$ordinal) {
            super($enum$name, $enum$ordinal);
        }

        public static c valueOf(String name) {
            return (c) Enum.valueOf(c.class, name);
        }

        public static c[] values() {
            return (c[]) f.clone();
        }

        public abstract <E> int resultIndex(Comparator<? super E> comparator, @kzb E key, List<? extends E> list, int foundIndex);
    }

    private y8f() {
    }

    public static <E extends Comparable> int binarySearch(List<? extends E> list, E e, c presentBehavior, b absentBehavior) {
        bqc.checkNotNull(e);
        return binarySearch(list, e, wqb.natural(), presentBehavior, absentBehavior);
    }

    public static <E, K extends Comparable> int binarySearch(List<E> list, bn6<? super E, K> keyFunction, K key, c presentBehavior, b absentBehavior) {
        bqc.checkNotNull(key);
        return binarySearch(list, keyFunction, key, wqb.natural(), presentBehavior, absentBehavior);
    }

    public static <E, K> int binarySearch(List<E> list, bn6<? super E, K> keyFunction, @kzb K key, Comparator<? super K> keyComparator, c presentBehavior, b absentBehavior) {
        return binarySearch((List<? extends K>) dy8.transform(list, keyFunction), key, keyComparator, presentBehavior, absentBehavior);
    }

    public static <E> int binarySearch(List<? extends E> list, @kzb E e, Comparator<? super E> comparator, c cVar, b bVar) {
        bqc.checkNotNull(comparator);
        bqc.checkNotNull(list);
        bqc.checkNotNull(cVar);
        bqc.checkNotNull(bVar);
        if (!(list instanceof RandomAccess)) {
            list = new ArrayList(list);
        }
        int size = list.size() - 1;
        int i = 0;
        while (i <= size) {
            int i2 = (i + size) >>> 1;
            int iCompare = comparator.compare(e, list.get(i2));
            if (iCompare < 0) {
                size = i2 - 1;
            } else {
                if (iCompare <= 0) {
                    return i + cVar.resultIndex(comparator, e, list.subList(i, size + 1), i2 - i);
                }
                i = i2 + 1;
            }
        }
        return bVar.resultIndex(i);
    }
}
