package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nChildLayerDependenciesTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChildLayerDependenciesTracker.kt\nandroidx/compose/ui/graphics/layer/ChildLayerDependenciesTracker\n+ 2 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/graphics/InlineClassHelperKt\n*L\n1#1,117:1\n267#2,4:118\n237#2,7:122\n248#2,3:130\n251#2,2:134\n272#2,2:136\n254#2,6:138\n274#2:144\n267#2,4:152\n237#2,7:156\n248#2,3:164\n251#2,2:168\n272#2,2:170\n254#2,6:172\n274#2:178\n1810#3:129\n1672#3:133\n1810#3:163\n1672#3:167\n33#4,7:145\n*S KotlinDebug\n*F\n+ 1 ChildLayerDependenciesTracker.kt\nandroidx/compose/ui/graphics/layer/ChildLayerDependenciesTracker\n*L\n63#1:118,4\n63#1:122,7\n63#1:130,3\n63#1:134,2\n63#1:136,2\n63#1:138,6\n63#1:144\n112#1:152,4\n112#1:156,7\n112#1:164,3\n112#1:168,2\n112#1:170,2\n112#1:172,6\n112#1:178\n63#1:129\n63#1:133\n112#1:163\n112#1:167\n73#1:145,7\n*E\n"})
public final class vw1 {

    @k1b
    public gx6 a;

    @k1b
    public gx6 b;

    @k1b
    public eqa<gx6> c;

    @k1b
    public eqa<gx6> d;
    public boolean e;

    public final boolean onDependencyAdded(@dza gx6 gx6Var) {
        if (!this.e) {
            np7.throwIllegalArgumentException("Only add dependencies during a tracking");
        }
        eqa<gx6> eqaVar = this.c;
        if (eqaVar != null) {
            t08.checkNotNull(eqaVar);
            eqaVar.add(gx6Var);
        } else if (this.a != null) {
            eqa<gx6> eqaVarMutableScatterSetOf = p5e.mutableScatterSetOf();
            gx6 gx6Var2 = this.a;
            t08.checkNotNull(gx6Var2);
            eqaVarMutableScatterSetOf.add(gx6Var2);
            eqaVarMutableScatterSetOf.add(gx6Var);
            this.c = eqaVarMutableScatterSetOf;
            this.a = null;
        } else {
            this.a = gx6Var;
        }
        eqa<gx6> eqaVar2 = this.d;
        if (eqaVar2 != null) {
            t08.checkNotNull(eqaVar2);
            return !eqaVar2.remove(gx6Var);
        }
        if (this.b != gx6Var) {
            return true;
        }
        this.b = null;
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0058 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x005a A[LOOP:0: B:11:0x0025->B:21:0x005a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x005d A[EDGE_INSN: B:25:0x005d->B:22:0x005d BREAK  A[LOOP:0: B:11:0x0025->B:21:0x005a], SYNTHETIC] */
    public final void removeDependencies(@dza gm6<? super gx6, u1h> gm6Var) {
        gx6 gx6Var = this.a;
        if (gx6Var != null) {
            gm6Var.invoke(gx6Var);
            this.a = null;
        }
        eqa eqaVar = this.c;
        if (eqaVar != null) {
            Object[] objArr = eqaVar.b;
            long[] jArr = eqaVar.a;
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
                                gm6Var.invoke(objArr[(i << 3) + i3]);
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        } else if (i != length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
            eqaVar.clear();
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0087 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0089 A[LOOP:0: B:20:0x0054->B:30:0x0089, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x008c A[EDGE_INSN: B:34:0x008c->B:31:0x008c BREAK  A[LOOP:0: B:20:0x0054->B:30:0x0089], SYNTHETIC] */
    public final void withTracking(@dza gm6<? super gx6, u1h> gm6Var, @dza dm6<u1h> dm6Var) {
        this.b = this.a;
        eqa eqaVar = this.c;
        if (eqaVar != null && eqaVar.isNotEmpty()) {
            eqa eqaVarMutableScatterSetOf = this.d;
            if (eqaVarMutableScatterSetOf == null) {
                eqaVarMutableScatterSetOf = p5e.mutableScatterSetOf();
                this.d = eqaVarMutableScatterSetOf;
            }
            eqaVarMutableScatterSetOf.addAll(eqaVar);
            eqaVar.clear();
        }
        this.e = true;
        dm6Var.invoke();
        this.e = false;
        gx6 gx6Var = this.b;
        if (gx6Var != null) {
            gm6Var.invoke(gx6Var);
        }
        eqa eqaVar2 = this.d;
        if (eqaVar2 == null || !eqaVar2.isNotEmpty()) {
            return;
        }
        Object[] objArr = eqaVar2.b;
        long[] jArr = eqaVar2.a;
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
                            gm6Var.invoke(objArr[(i << 3) + i3]);
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    } else if (i != length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        eqaVar2.clear();
    }
}
