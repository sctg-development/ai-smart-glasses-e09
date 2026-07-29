package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nArrays.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Arrays.kt\nkotlin/collections/ArraysKt__ArraysKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,165:1\n1#2:166\n*E\n"})
public class p70 extends o70 {
    /* JADX WARN: Multi-variable type inference failed */
    @fb8(name = "contentDeepEquals")
    @nxe(version = "1.3")
    @o1d
    public static final <T> boolean contentDeepEquals(@k1b T[] tArr, @k1b T[] tArr2) {
        if (tArr == tArr2) {
            return true;
        }
        if (tArr == 0 || tArr2 == 0 || tArr.length != tArr2.length) {
            return false;
        }
        int length = tArr.length;
        for (int i = 0; i < length; i++) {
            Object[] objArr = tArr[i];
            Object[] objArr2 = tArr2[i];
            if (objArr != objArr2) {
                if (objArr == 0 || objArr2 == 0) {
                    return false;
                }
                if ((objArr instanceof Object[]) && (objArr2 instanceof Object[])) {
                    if (!contentDeepEquals(objArr, objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof byte[]) && (objArr2 instanceof byte[])) {
                    if (!Arrays.equals((byte[]) objArr, (byte[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof short[]) && (objArr2 instanceof short[])) {
                    if (!Arrays.equals((short[]) objArr, (short[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof int[]) && (objArr2 instanceof int[])) {
                    if (!Arrays.equals((int[]) objArr, (int[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof long[]) && (objArr2 instanceof long[])) {
                    if (!Arrays.equals((long[]) objArr, (long[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof float[]) && (objArr2 instanceof float[])) {
                    if (!Arrays.equals((float[]) objArr, (float[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof double[]) && (objArr2 instanceof double[])) {
                    if (!Arrays.equals((double[]) objArr, (double[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof char[]) && (objArr2 instanceof char[])) {
                    if (!Arrays.equals((char[]) objArr, (char[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof boolean[]) && (objArr2 instanceof boolean[])) {
                    if (!Arrays.equals((boolean[]) objArr, (boolean[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof bxg) && (objArr2 instanceof bxg)) {
                    if (!zwg.m5731contentEqualskV0jMPg(((bxg) objArr).m968unboximpl(), ((bxg) objArr2).m968unboximpl())) {
                        return false;
                    }
                } else if ((objArr instanceof dzg) && (objArr2 instanceof dzg)) {
                    if (!zwg.m5729contentEqualsFGO6Aew(((dzg) objArr).m1515unboximpl(), ((dzg) objArr2).m1515unboximpl())) {
                        return false;
                    }
                } else if ((objArr instanceof zxg) && (objArr2 instanceof zxg)) {
                    if (!zwg.m5730contentEqualsKJPZfPQ(((zxg) objArr).m6353unboximpl(), ((zxg) objArr2).m6353unboximpl())) {
                        return false;
                    }
                } else if ((objArr instanceof jyg) && (objArr2 instanceof jyg)) {
                    if (!zwg.m5732contentEqualslec5QzE(((jyg) objArr).m2524unboximpl(), ((jyg) objArr2).m2524unboximpl())) {
                        return false;
                    }
                } else if (!t08.areEqual(objArr, objArr2)) {
                    return false;
                }
            }
        }
        return true;
    }

    @dza
    @fb8(name = "contentDeepToString")
    @nxe(version = "1.3")
    @o1d
    public static final <T> String contentDeepToString(@k1b T[] tArr) {
        if (tArr == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder((y6d.coerceAtMost(tArr.length, 429496729) * 5) + 2);
        contentDeepToStringInternal$ArraysKt__ArraysKt(tArr, sb, new ArrayList());
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final <T> void contentDeepToStringInternal$ArraysKt__ArraysKt(T[] tArr, StringBuilder sb, List<Object[]> list) {
        if (list.contains(tArr)) {
            sb.append("[...]");
            return;
        }
        list.add(tArr);
        sb.append(g2.k);
        int length = tArr.length;
        for (int i = 0; i < length; i++) {
            if (i != 0) {
                sb.append(", ");
            }
            Object[] objArr = tArr[i];
            if (objArr == 0) {
                sb.append("null");
            } else if (objArr instanceof Object[]) {
                contentDeepToStringInternal$ArraysKt__ArraysKt(objArr, sb, list);
                u1h u1hVar = u1h.a;
            } else if (objArr instanceof byte[]) {
                String string = Arrays.toString((byte[]) objArr);
                t08.checkNotNullExpressionValue(string, "toString(...)");
                sb.append(string);
            } else if (objArr instanceof short[]) {
                String string2 = Arrays.toString((short[]) objArr);
                t08.checkNotNullExpressionValue(string2, "toString(...)");
                sb.append(string2);
            } else if (objArr instanceof int[]) {
                String string3 = Arrays.toString((int[]) objArr);
                t08.checkNotNullExpressionValue(string3, "toString(...)");
                sb.append(string3);
            } else if (objArr instanceof long[]) {
                String string4 = Arrays.toString((long[]) objArr);
                t08.checkNotNullExpressionValue(string4, "toString(...)");
                sb.append(string4);
            } else if (objArr instanceof float[]) {
                String string5 = Arrays.toString((float[]) objArr);
                t08.checkNotNullExpressionValue(string5, "toString(...)");
                sb.append(string5);
            } else if (objArr instanceof double[]) {
                String string6 = Arrays.toString((double[]) objArr);
                t08.checkNotNullExpressionValue(string6, "toString(...)");
                sb.append(string6);
            } else if (objArr instanceof char[]) {
                String string7 = Arrays.toString((char[]) objArr);
                t08.checkNotNullExpressionValue(string7, "toString(...)");
                sb.append(string7);
            } else if (objArr instanceof boolean[]) {
                String string8 = Arrays.toString((boolean[]) objArr);
                t08.checkNotNullExpressionValue(string8, "toString(...)");
                sb.append(string8);
            } else if (objArr instanceof bxg) {
                sb.append(zwg.m5737contentToString2csIQuQ(((bxg) objArr).m968unboximpl()));
            } else if (objArr instanceof dzg) {
                sb.append(zwg.m5739contentToStringd6D3K8(((dzg) objArr).m1515unboximpl()));
            } else if (objArr instanceof zxg) {
                sb.append(zwg.m5738contentToStringXUkPCBk(((zxg) objArr).m6353unboximpl()));
            } else if (objArr instanceof jyg) {
                sb.append(zwg.m5740contentToStringuLth9ew(((jyg) objArr).m2524unboximpl()));
            } else {
                sb.append(objArr.toString());
            }
        }
        sb.append(g2.l);
        list.remove(t82.getLastIndex(list));
    }

    @dza
    public static final <T> List<T> flatten(@dza T[][] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        int length = 0;
        for (T[] tArr2 : tArr) {
            length += tArr2.length;
        }
        ArrayList arrayList = new ArrayList(length);
        for (T[] tArr3 : tArr) {
            y82.addAll(arrayList, tArr3);
        }
        return arrayList;
    }

    /* JADX WARN: Incorrect types in method signature: <C:[Ljava/lang/Object;:TR;R:Ljava/lang/Object;>(TC;Ldm6<+TR;>;)TR; */
    @bq7
    @nxe(version = "1.3")
    private static final Object ifEmpty(Object[] objArr, dm6 dm6Var) {
        t08.checkNotNullParameter(dm6Var, "defaultValue");
        return objArr.length == 0 ? dm6Var.invoke() : objArr;
    }

    @bq7
    @nxe(version = "1.3")
    private static final boolean isNullOrEmpty(Object[] objArr) {
        return objArr == null || objArr.length == 0;
    }

    @dza
    public static final <T, R> zvb<List<T>, List<R>> unzip(@dza zvb<? extends T, ? extends R>[] zvbVarArr) {
        t08.checkNotNullParameter(zvbVarArr, "<this>");
        ArrayList arrayList = new ArrayList(zvbVarArr.length);
        ArrayList arrayList2 = new ArrayList(zvbVarArr.length);
        for (zvb<? extends T, ? extends R> zvbVar : zvbVarArr) {
            arrayList.add(zvbVar.getFirst());
            arrayList2.add(zvbVar.getSecond());
        }
        return rtg.to(arrayList, arrayList2);
    }
}
