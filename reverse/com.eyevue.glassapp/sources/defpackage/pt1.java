package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nCharDirectionality.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CharDirectionality.kt\nkotlin/text/CharDirectionality\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,124:1\n1202#2,2:125\n1230#2,4:127\n*S KotlinDebug\n*F\n+ 1 CharDirectionality.kt\nkotlin/text/CharDirectionality\n*L\n118#1:125,2\n118#1:127,4\n*E\n"})
public enum pt1 {
    UNDEFINED(-1),
    LEFT_TO_RIGHT(0),
    RIGHT_TO_LEFT(1),
    RIGHT_TO_LEFT_ARABIC(2),
    EUROPEAN_NUMBER(3),
    EUROPEAN_NUMBER_SEPARATOR(4),
    EUROPEAN_NUMBER_TERMINATOR(5),
    ARABIC_NUMBER(6),
    COMMON_NUMBER_SEPARATOR(7),
    NONSPACING_MARK(8),
    BOUNDARY_NEUTRAL(9),
    PARAGRAPH_SEPARATOR(10),
    SEGMENT_SEPARATOR(11),
    WHITESPACE(12),
    OTHER_NEUTRALS(13),
    LEFT_TO_RIGHT_EMBEDDING(14),
    LEFT_TO_RIGHT_OVERRIDE(15),
    RIGHT_TO_LEFT_EMBEDDING(16),
    RIGHT_TO_LEFT_OVERRIDE(17),
    POP_DIRECTIONAL_FORMAT(18);

    public final int a;
    public static final /* synthetic */ qv4 n1 = sv4.enumEntries(values());

    @dza
    public static final a b = new a(null);

    @dza
    public static final kk8<Map<Integer, pt1>> c = mm8.lazy(new dm6() { // from class: ot1
        @Override // defpackage.dm6
        public final Object invoke() {
            return pt1.directionalityMap_delegate$lambda$1();
        }
    });

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private final Map<Integer, pt1> getDirectionalityMap() {
            return (Map) pt1.c.getValue();
        }

        @dza
        public final pt1 valueOf(int i) {
            pt1 pt1Var = getDirectionalityMap().get(Integer.valueOf(i));
            if (pt1Var != null) {
                return pt1Var;
            }
            throw new IllegalArgumentException("Directionality #" + i + " is not defined.");
        }

        private a() {
        }
    }

    pt1(int i) {
        this.a = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map directionalityMap_delegate$lambda$1() {
        qv4<pt1> entries = getEntries();
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(u82.collectionSizeOrDefault(entries, 10)), 16));
        for (pt1 pt1Var : entries) {
            linkedHashMap.put(Integer.valueOf(pt1Var.a), pt1Var);
        }
        return linkedHashMap;
    }

    @dza
    public static qv4<pt1> getEntries() {
        return n1;
    }

    public final int getValue() {
        return this.a;
    }
}
