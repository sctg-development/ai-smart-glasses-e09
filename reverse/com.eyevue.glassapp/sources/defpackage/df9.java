package defpackage;

import androidx.compose.foundation.gestures.a;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/MapDraggableAnchors\n+ 2 ObjectFloatMap.kt\nandroidx/collection/ObjectFloatMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1225:1\n401#2,4:1226\n373#2,6:1230\n383#2,3:1237\n386#2,2:1241\n406#2,2:1243\n389#2,6:1245\n408#2:1251\n401#2,4:1252\n373#2,6:1256\n383#2,3:1263\n386#2,2:1267\n406#2,2:1269\n389#2,6:1271\n408#2:1277\n401#2,4:1278\n373#2,6:1282\n383#2,3:1289\n386#2,2:1293\n406#2,2:1295\n389#2,6:1297\n408#2:1303\n1810#3:1236\n1672#3:1240\n1810#3:1262\n1672#3:1266\n1810#3:1288\n1672#3:1292\n*S KotlinDebug\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/MapDraggableAnchors\n*L\n1147#1:1226,4\n1147#1:1230,6\n1147#1:1237,3\n1147#1:1241,2\n1147#1:1243,2\n1147#1:1245,6\n1147#1:1251\n1163#1:1252,4\n1163#1:1256,6\n1163#1:1263,3\n1163#1:1267,2\n1163#1:1269,2\n1163#1:1271,6\n1163#1:1277\n1193#1:1278,4\n1193#1:1282,6\n1193#1:1289,3\n1193#1:1293,2\n1193#1:1295,2\n1193#1:1297,6\n1193#1:1303\n1147#1:1236\n1147#1:1240\n1163#1:1262\n1163#1:1266\n1193#1:1288\n1193#1:1292\n*E\n"})
public final class df9<T> implements fh4<T> {

    @dza
    public final b3b<T> a;

    public df9(@dza b3b<T> b3bVar) {
        this.a = b3bVar;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0052 A[DONT_INVERT, PHI: r5 r6
      0x0052: PHI (r5v3 T) = (r5v2 T), (r5v4 T) binds: [B:6:0x0022, B:15:0x0050] A[DONT_GENERATE, DONT_INLINE]
      0x0052: PHI (r6v2 float) = (r6v1 float), (r6v3 float) binds: [B:6:0x0022, B:15:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:17:0x0054 A[LOOP:0: B:5:0x0014->B:17:0x0054, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:20:0x0057 A[EDGE_INSN: B:20:0x0057->B:18:0x0057 BREAK  A[LOOP:0: B:5:0x0014->B:17:0x0054], SYNTHETIC] */
    @Override // defpackage.fh4
    @k1b
    public T closestAnchor(float f) {
        b3b<T> b3bVar = this.a;
        Object[] objArr = b3bVar.b;
        float[] fArr = b3bVar.c;
        long[] jArr = b3bVar.a;
        int length = jArr.length - 2;
        T t = null;
        if (length >= 0) {
            float f2 = Float.POSITIVE_INFINITY;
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
                            float fAbs = Math.abs(f - fArr[i4]);
                            if (fAbs <= f2) {
                                f2 = fAbs;
                                t = (T) obj;
                            }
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
        return t;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof df9) {
            return t08.areEqual(this.a, ((df9) obj).a);
        }
        return false;
    }

    @Override // defpackage.fh4
    public void forEach(@dza wm6<? super T, ? super Float, u1h> wm6Var) {
        b3b<T> b3bVar = this.a;
        Object[] objArr = b3bVar.b;
        float[] fArr = b3bVar.c;
        long[] jArr = b3bVar.a;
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
                        wm6Var.invoke(objArr[i4], Float.valueOf(fArr[i4]));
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

    @Override // defpackage.fh4
    public int getSize() {
        return this.a.getSize();
    }

    @Override // defpackage.fh4
    public boolean hasAnchorFor(T t) {
        return this.a.containsKey(t);
    }

    public int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // defpackage.fh4
    public float maxAnchor() {
        return a.maxValueOrNaN(this.a);
    }

    @Override // defpackage.fh4
    public float minAnchor() {
        return a.minValueOrNaN(this.a);
    }

    @Override // defpackage.fh4
    public float positionOf(T t) {
        return this.a.getOrDefault(t, Float.NaN);
    }

    @dza
    public String toString() {
        return "MapDraggableAnchors(" + this.a + ')';
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005c A[DONT_INVERT, PHI: r5 r9
      0x005c: PHI (r5v3 T) = (r5v2 T), (r5v4 T) binds: [B:6:0x0023, B:22:0x005a] A[DONT_GENERATE, DONT_INLINE]
      0x005c: PHI (r9v2 float) = (r9v1 float), (r9v3 float) binds: [B:6:0x0023, B:22:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x005e A[LOOP:0: B:5:0x0015->B:24:0x005e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x0061 A[EDGE_INSN: B:27:0x0061->B:25:0x0061 BREAK  A[LOOP:0: B:5:0x0015->B:24:0x005e], SYNTHETIC] */
    @Override // defpackage.fh4
    @k1b
    public T closestAnchor(float f, boolean z) {
        b3b<T> b3bVar = this.a;
        Object[] objArr = b3bVar.b;
        float[] fArr = b3bVar.c;
        long[] jArr = b3bVar.a;
        int length = jArr.length - 2;
        T t = null;
        if (length >= 0) {
            float f2 = Float.POSITIVE_INFINITY;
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
                            float f3 = fArr[i4];
                            float f4 = z ? f3 - f : f - f3;
                            if (f4 < 0.0f) {
                                f4 = Float.POSITIVE_INFINITY;
                            }
                            if (f4 <= f2) {
                                f2 = f4;
                                t = (T) obj;
                            }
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
        return t;
    }
}
