package defpackage;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nScopeMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScopeMap.kt\nandroidx/compose/runtime/collection/ScopeMap\n+ 2 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 3 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 6 ScatterSet.kt\nandroidx/collection/MutableScatterSet\n*L\n1#1,194:1\n77#1,5:240\n85#1,4:272\n874#2,18:195\n1047#2:276\n1049#2:290\n1050#2,3:318\n1053#2:327\n1047#2:328\n1049#2,4:342\n1053#2:352\n267#3,4:213\n237#3,7:217\n248#3,3:225\n251#3,2:229\n272#3,2:231\n254#3,6:233\n274#3:239\n267#3,4:245\n237#3,7:249\n248#3,3:257\n251#3,2:261\n272#3,2:263\n254#3,6:265\n274#3:271\n237#3,7:293\n248#3,3:301\n251#3,2:305\n254#3,6:311\n1810#4:224\n1672#4:228\n1810#4:256\n1672#4:260\n1810#4:283\n1672#4:287\n1810#4:300\n1672#4:304\n1810#4:335\n1672#4:339\n1810#4:363\n1672#4:367\n363#5,6:277\n373#5,3:284\n376#5,2:288\n379#5,6:321\n363#5,6:329\n373#5,3:336\n376#5,2:340\n379#5,6:346\n391#5,4:353\n363#5,6:357\n373#5,3:364\n376#5,2:368\n396#5,2:370\n379#5,6:372\n398#5:378\n842#6,2:291\n845#6,4:307\n849#6:317\n*S KotlinDebug\n*F\n+ 1 ScopeMap.kt\nandroidx/compose/runtime/collection/ScopeMap\n*L\n91#1:240,5\n91#1:272,4\n37#1:195,18\n138#1:276\n138#1:290\n138#1:318,3\n138#1:327\n159#1:328\n159#1:342,4\n159#1:352\n81#1:213,4\n81#1:217,7\n81#1:225,3\n81#1:229,2\n81#1:231,2\n81#1:233,6\n81#1:239\n91#1:245,4\n91#1:249,7\n91#1:257,3\n91#1:261,2\n91#1:263,2\n91#1:265,6\n91#1:271\n143#1:293,7\n143#1:301,3\n143#1:305,2\n143#1:311,6\n81#1:224\n81#1:228\n91#1:256\n91#1:260\n138#1:283\n138#1:287\n143#1:300\n143#1:304\n159#1:335\n159#1:339\n180#1:363\n180#1:367\n138#1:277,6\n138#1:284,3\n138#1:288,2\n138#1:321,6\n159#1:329,6\n159#1:336,3\n159#1:340,2\n159#1:346,6\n180#1:353,4\n180#1:357,6\n180#1:364,3\n180#1:368,2\n180#1:370,2\n180#1:372,6\n180#1:378\n143#1:291,2\n143#1:307,4\n143#1:317\n*E\n"})
public final class e8e<Key, Scope> {
    public static final int b = 8;

    @dza
    public final cqa<Object, Object> a = n5e.mutableScatterMapOf();

    public final void add(@dza Key key, @dza Scope scope) {
        cqa<Object, Object> cqaVar = this.a;
        int iFindInsertIndex = cqaVar.findInsertIndex(key);
        boolean z = iFindInsertIndex < 0;
        Object obj = z ? null : cqaVar.c[iFindInsertIndex];
        if (obj != null) {
            if (obj instanceof eqa) {
                t08.checkNotNull(obj, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.add$lambda$0>");
                ((eqa) obj).add(scope);
            } else if (obj != scope) {
                eqa eqaVar = new eqa(0, 1, null);
                t08.checkNotNull(obj, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.add$lambda$0");
                eqaVar.add(obj);
                eqaVar.add(scope);
                scope = (Scope) eqaVar;
            }
            scope = (Scope) obj;
        }
        if (!z) {
            cqaVar.c[iFindInsertIndex] = scope;
            return;
        }
        int i = ~iFindInsertIndex;
        cqaVar.b[i] = key;
        cqaVar.c[i] = scope;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x005f A[LOOP:0: B:9:0x0020->B:21:0x005f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x006f A[SYNTHETIC] */
    public final boolean anyScopeOf(@dza Key key, @dza gm6<? super Scope, Boolean> gm6Var) {
        Object obj = getMap().get(key);
        if (obj != null) {
            if (obj instanceof eqa) {
                eqa eqaVar = (eqa) obj;
                Object[] objArr = eqaVar.b;
                long[] jArr = eqaVar.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128 && gm6Var.invoke(objArr[(i << 3) + i3]).booleanValue()) {
                                    return true;
                                }
                                j >>= 8;
                            }
                            if (i2 == 8) {
                                if (i != length) {
                                    i++;
                                }
                            }
                        } else if (i != length) {
                            i++;
                        }
                    }
                }
            } else if (gm6Var.invoke(obj).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x006d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x006f A[LOOP:0: B:5:0x0016->B:19:0x006f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:22:0x0072 A[EDGE_INSN: B:22:0x0072->B:20:0x0072 BREAK  A[LOOP:0: B:5:0x0016->B:19:0x006f], SYNTHETIC] */
    @dza
    public final Map<Key, Set<Scope>> asMap() {
        Set setMutableSetOf;
        HashMap map = new HashMap();
        cqa<Object, Object> cqaVar = this.a;
        Object[] objArr = cqaVar.b;
        Object[] objArr2 = cqaVar.c;
        long[] jArr = cqaVar.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            Object obj = objArr[i4];
                            Object obj2 = objArr2[i4];
                            t08.checkNotNull(obj, "null cannot be cast to non-null type Key of androidx.compose.runtime.collection.ScopeMap.asMap$lambda$4");
                            if (obj2 instanceof eqa) {
                                t08.checkNotNull(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.asMap$lambda$4>");
                                setMutableSetOf = ((eqa) obj2).asSet();
                            } else {
                                t08.checkNotNull(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.asMap$lambda$4");
                                setMutableSetOf = vne.mutableSetOf(obj2);
                            }
                            map.put(obj, setMutableSetOf);
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return map;
    }

    public final void clear() {
        this.a.clear();
    }

    public final boolean contains(@dza Key key) {
        return this.a.containsKey(key);
    }

    public final void forEachScopeOf(@dza Key key, @dza gm6<? super Scope, u1h> gm6Var) {
        Object obj = getMap().get(key);
        if (obj == null) {
            return;
        }
        if (!(obj instanceof eqa)) {
            gm6Var.invoke(obj);
            return;
        }
        eqa eqaVar = (eqa) obj;
        Object[] objArr = eqaVar.b;
        long[] jArr = eqaVar.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        gm6Var.invoke(objArr[(i << 3) + i3]);
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    @dza
    public final cqa<Object, Object> getMap() {
        return this.a;
    }

    public final int getSize() {
        return this.a.getSize();
    }

    public final boolean remove(@dza Key key, @dza Scope scope) {
        Object obj = this.a.get(key);
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof eqa)) {
            if (!t08.areEqual(obj, scope)) {
                return false;
            }
            this.a.remove(key);
            return true;
        }
        eqa eqaVar = (eqa) obj;
        boolean zRemove = eqaVar.remove(scope);
        if (zRemove && eqaVar.isEmpty()) {
            this.a.remove(key);
        }
        return zRemove;
    }

    public final void removeScope(@dza Scope scope) {
        boolean zIsEmpty;
        cqa<Object, Object> cqaVar = this.a;
        long[] jArr = cqaVar.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj = cqaVar.b[i4];
                        Object obj2 = cqaVar.c[i4];
                        if (obj2 instanceof eqa) {
                            t08.checkNotNull(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScope$lambda$3>");
                            eqa eqaVar = (eqa) obj2;
                            eqaVar.remove(scope);
                            zIsEmpty = eqaVar.isEmpty();
                        } else {
                            zIsEmpty = obj2 == scope;
                        }
                        if (zIsEmpty) {
                            cqaVar.removeValueAt(i4);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void removeScopeIf(@dza gm6<? super Scope, Boolean> gm6Var) {
        long[] jArr;
        int i;
        int i2;
        int i3;
        long j;
        int i4;
        boolean zBooleanValue;
        int i5;
        cqa<Object, Object> map = getMap();
        long[] jArr2 = map.a;
        int length = jArr2.length - 2;
        if (length < 0) {
            return;
        }
        int i6 = 0;
        while (true) {
            long j2 = jArr2[i6];
            char c = 7;
            long j3 = -9187201950435737472L;
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i7 = 8;
                int i8 = 8 - ((~(i6 - length)) >>> 31);
                int i9 = 0;
                while (i9 < i8) {
                    if ((j2 & 255) < 128) {
                        int i10 = (i6 << 3) + i9;
                        Object obj = map.b[i10];
                        Object obj2 = map.c[i10];
                        if (obj2 instanceof eqa) {
                            t08.checkNotNull(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>");
                            eqa eqaVar = (eqa) obj2;
                            Object[] objArr = eqaVar.b;
                            long[] jArr3 = eqaVar.a;
                            int length2 = jArr3.length - 2;
                            if (length2 >= 0) {
                                int i11 = 0;
                                while (true) {
                                    long j4 = jArr3[i11];
                                    i3 = i8;
                                    long[] jArr4 = jArr3;
                                    j = -9187201950435737472L;
                                    if ((((~j4) << c) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i12 = 8 - ((~(i11 - length2)) >>> 31);
                                        int i13 = 0;
                                        while (i13 < i12) {
                                            if ((j4 & 255) < 128) {
                                                int i14 = (i11 << 3) + i13;
                                                i5 = i6;
                                                if (gm6Var.invoke(objArr[i14]).booleanValue()) {
                                                    eqaVar.removeElementAt(i14);
                                                }
                                            } else {
                                                i5 = i6;
                                            }
                                            j4 >>= 8;
                                            i13++;
                                            i6 = i5;
                                        }
                                        i2 = i6;
                                        if (i12 != 8) {
                                            break;
                                        }
                                    } else {
                                        i2 = i6;
                                    }
                                    if (i11 == length2) {
                                        break;
                                    }
                                    i11++;
                                    i8 = i3;
                                    jArr3 = jArr4;
                                    i6 = i2;
                                    c = 7;
                                }
                            } else {
                                i2 = i6;
                                i3 = i8;
                                j = -9187201950435737472L;
                            }
                            zBooleanValue = eqaVar.isEmpty();
                        } else {
                            i2 = i6;
                            i3 = i8;
                            j = j3;
                            t08.checkNotNull(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                            zBooleanValue = gm6Var.invoke(obj2).booleanValue();
                        }
                        if (zBooleanValue) {
                            map.removeValueAt(i10);
                        }
                        i4 = 8;
                    } else {
                        jArr2 = jArr2;
                        length = length;
                        i2 = i6;
                        i3 = i8;
                        j = j3;
                        i4 = i7;
                    }
                    j2 >>= i4;
                    i9++;
                    i7 = i4;
                    j3 = j;
                    jArr2 = jArr2;
                    length = length;
                    i8 = i3;
                    i6 = i2;
                    c = 7;
                }
                jArr = jArr2;
                int i15 = length;
                int i16 = i6;
                if (i8 != i7) {
                    return;
                }
                length = i15;
                i = i16;
            } else {
                jArr = jArr2;
                i = i6;
            }
            if (i == length) {
                return;
            }
            i6 = i + 1;
            jArr2 = jArr;
        }
    }

    public final void set(@dza Key key, @dza Scope scope) {
        this.a.set(key, scope);
    }
}
