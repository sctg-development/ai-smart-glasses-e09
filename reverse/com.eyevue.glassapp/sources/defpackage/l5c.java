package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Composer.kt\nandroidx/compose/runtime/Pending\n+ 2 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 3 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,4582:1\n33#2,7:4583\n408#3,3:4590\n354#3,6:4593\n364#3,3:4600\n367#3,2:4604\n412#3,2:4606\n370#3,6:4608\n414#3:4614\n408#3,3:4615\n354#3,6:4618\n364#3,3:4625\n367#3,2:4629\n412#3,2:4631\n370#3,6:4633\n414#3:4639\n408#3,3:4640\n354#3,6:4643\n364#3,3:4650\n367#3,2:4654\n412#3,2:4656\n370#3,6:4658\n414#3:4664\n408#3,3:4665\n354#3,6:4668\n364#3,3:4675\n367#3,2:4679\n412#3,2:4681\n370#3,6:4683\n414#3:4689\n408#3,3:4690\n354#3,6:4693\n364#3,3:4700\n367#3,2:4704\n412#3,2:4706\n370#3,6:4708\n414#3:4714\n1810#4:4599\n1672#4:4603\n1810#4:4624\n1672#4:4628\n1810#4:4649\n1672#4:4653\n1810#4:4674\n1672#4:4678\n1810#4:4699\n1672#4:4703\n*S KotlinDebug\n*F\n+ 1 Composer.kt\nandroidx/compose/runtime/Pending\n*L\n124#1:4583,7\n171#1:4590,3\n171#1:4593,6\n171#1:4600,3\n171#1:4604,2\n171#1:4606,2\n171#1:4608,6\n171#1:4614\n177#1:4615,3\n177#1:4618,6\n177#1:4625,3\n177#1:4629,2\n177#1:4631,2\n177#1:4633,6\n177#1:4639\n187#1:4640,3\n187#1:4643,6\n187#1:4650,3\n187#1:4654,2\n187#1:4656,2\n187#1:4658,6\n187#1:4664\n193#1:4665,3\n193#1:4668,6\n193#1:4675,3\n193#1:4679,2\n193#1:4681,2\n193#1:4683,6\n193#1:4689\n213#1:4690,3\n213#1:4693,6\n213#1:4700,3\n213#1:4704,2\n213#1:4706,2\n213#1:4708,6\n213#1:4714\n171#1:4599\n171#1:4603\n177#1:4624\n177#1:4628\n187#1:4649\n187#1:4653\n193#1:4674\n193#1:4678\n213#1:4699\n213#1:4703\n*E\n"})
public final class l5c {

    @dza
    public final List<ee8> a;
    public final int b;
    public int c;

    @dza
    public final List<ee8> d;

    @dza
    public final soa<az6> e;

    @dza
    public final kk8 f;

    public static final class a extends ah8 implements dm6<dqa<Object, ee8>> {
        public a() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ dqa<Object, ee8> invoke() {
            return dqa.m1468boximpl(m3046invokeSAeQiB4());
        }

        @dza
        /* JADX INFO: renamed from: invoke-SAeQiB4, reason: not valid java name */
        public final cqa<Object, Object> m3046invokeSAeQiB4() {
            cqa<Object, Object> cqaVarMultiMap = qm2.multiMap(l5c.this.getKeyInfos().size());
            l5c l5cVar = l5c.this;
            int size = l5cVar.getKeyInfos().size();
            for (int i = 0; i < size; i++) {
                ee8 ee8Var = l5cVar.getKeyInfos().get(i);
                dqa.m1474putimpl(cqaVarMultiMap, qm2.getJoinedKey(ee8Var), ee8Var);
            }
            return cqaVarMultiMap;
        }
    }

    public l5c(@dza List<ee8> list, int i) {
        this.a = list;
        this.b = i;
        if (!(i >= 0)) {
            gqc.throwIllegalArgumentException("Invalid start index");
        }
        this.d = new ArrayList();
        soa<az6> soaVar = new soa<>(0, 1, null);
        int size = list.size();
        int nodes = 0;
        for (int i2 = 0; i2 < size; i2++) {
            ee8 ee8Var = this.a.get(i2);
            soaVar.set(ee8Var.getLocation(), new az6(i2, nodes, ee8Var.getNodes()));
            nodes += ee8Var.getNodes();
        }
        this.e = soaVar;
        this.f = mm8.lazy(new a());
    }

    public final int getGroupIndex() {
        return this.c;
    }

    @dza
    public final List<ee8> getKeyInfos() {
        return this.a;
    }

    @dza
    /* JADX INFO: renamed from: getKeyMap-SAeQiB4, reason: not valid java name */
    public final cqa<Object, Object> m3045getKeyMapSAeQiB4() {
        return ((dqa) this.f.getValue()).m1476unboximpl();
    }

    @k1b
    public final ee8 getNext(int i, @k1b Object obj) {
        return (ee8) dqa.m1473popimpl(m3045getKeyMapSAeQiB4(), obj != null ? new f78(Integer.valueOf(i), obj) : Integer.valueOf(i));
    }

    public final int getStartIndex() {
        return this.b;
    }

    @dza
    public final List<ee8> getUsed() {
        return this.d;
    }

    public final int nodePositionOf(@dza ee8 ee8Var) {
        az6 az6Var = this.e.get(ee8Var.getLocation());
        if (az6Var != null) {
            return az6Var.getNodeIndex();
        }
        return -1;
    }

    public final boolean recordUsed(@dza ee8 ee8Var) {
        return this.d.add(ee8Var);
    }

    public final void registerInsert(@dza ee8 ee8Var, int i) {
        this.e.set(ee8Var.getLocation(), new az6(-1, i, 0));
    }

    public final void registerMoveNode(int i, int i2, int i3) {
        char c = 7;
        long j = -9187201950435737472L;
        if (i > i2) {
            soa<az6> soaVar = this.e;
            Object[] objArr = soaVar.c;
            long[] jArr = soaVar.a;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i4 = 0;
            while (true) {
                long j2 = jArr[i4];
                if ((((~j2) << 7) & j2 & j) != j) {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((j2 & 255) < 128) {
                            az6 az6Var = (az6) objArr[(i4 << 3) + i6];
                            int nodeIndex = az6Var.getNodeIndex();
                            if (i <= nodeIndex && nodeIndex < i + i3) {
                                az6Var.setNodeIndex((nodeIndex - i) + i2);
                            } else if (i2 <= nodeIndex && nodeIndex < i) {
                                az6Var.setNodeIndex(nodeIndex + i3);
                            }
                        }
                        j2 >>= 8;
                    }
                    if (i5 != 8) {
                        return;
                    }
                }
                if (i4 == length) {
                    return;
                }
                i4++;
                j = -9187201950435737472L;
            }
        } else {
            if (i2 <= i) {
                return;
            }
            soa<az6> soaVar2 = this.e;
            Object[] objArr2 = soaVar2.c;
            long[] jArr2 = soaVar2.a;
            int length2 = jArr2.length - 2;
            if (length2 < 0) {
                return;
            }
            int i7 = 0;
            while (true) {
                long j3 = jArr2[i7];
                if ((((~j3) << c) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i8 = 8 - ((~(i7 - length2)) >>> 31);
                    for (int i9 = 0; i9 < i8; i9++) {
                        if ((j3 & 255) < 128) {
                            az6 az6Var2 = (az6) objArr2[(i7 << 3) + i9];
                            int nodeIndex2 = az6Var2.getNodeIndex();
                            if (i <= nodeIndex2 && nodeIndex2 < i + i3) {
                                az6Var2.setNodeIndex((nodeIndex2 - i) + i2);
                            } else if (i + 1 <= nodeIndex2 && nodeIndex2 < i2) {
                                az6Var2.setNodeIndex(nodeIndex2 - i3);
                            }
                        }
                        j3 >>= 8;
                    }
                    if (i8 != 8) {
                        return;
                    }
                }
                if (i7 == length2) {
                    return;
                }
                i7++;
                c = 7;
            }
        }
    }

    public final void registerMoveSlot(int i, int i2) {
        char c = 7;
        long j = -9187201950435737472L;
        if (i > i2) {
            soa<az6> soaVar = this.e;
            Object[] objArr = soaVar.c;
            long[] jArr = soaVar.a;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                long j2 = jArr[i3];
                if ((((~j2) << 7) & j2 & j) != j) {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((j2 & 255) < 128) {
                            az6 az6Var = (az6) objArr[(i3 << 3) + i5];
                            int slotIndex = az6Var.getSlotIndex();
                            if (slotIndex == i) {
                                az6Var.setSlotIndex(i2);
                            } else if (i2 <= slotIndex && slotIndex < i) {
                                az6Var.setSlotIndex(slotIndex + 1);
                            }
                        }
                        j2 >>= 8;
                    }
                    if (i4 != 8) {
                        return;
                    }
                }
                if (i3 == length) {
                    return;
                }
                i3++;
                j = -9187201950435737472L;
            }
        } else {
            if (i2 <= i) {
                return;
            }
            soa<az6> soaVar2 = this.e;
            Object[] objArr2 = soaVar2.c;
            long[] jArr2 = soaVar2.a;
            int length2 = jArr2.length - 2;
            if (length2 < 0) {
                return;
            }
            int i6 = 0;
            while (true) {
                long j3 = jArr2[i6];
                if ((((~j3) << c) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i7 = 8 - ((~(i6 - length2)) >>> 31);
                    for (int i8 = 0; i8 < i7; i8++) {
                        if ((j3 & 255) < 128) {
                            az6 az6Var2 = (az6) objArr2[(i6 << 3) + i8];
                            int slotIndex2 = az6Var2.getSlotIndex();
                            if (slotIndex2 == i) {
                                az6Var2.setSlotIndex(i2);
                            } else if (i + 1 <= slotIndex2 && slotIndex2 < i2) {
                                az6Var2.setSlotIndex(slotIndex2 - 1);
                            }
                        }
                        j3 >>= 8;
                    }
                    if (i7 != 8) {
                        return;
                    }
                }
                if (i6 == length2) {
                    return;
                }
                i6++;
                c = 7;
            }
        }
    }

    public final void setGroupIndex(int i) {
        this.c = i;
    }

    public final int slotPositionOf(@dza ee8 ee8Var) {
        az6 az6Var = this.e.get(ee8Var.getLocation());
        if (az6Var != null) {
            return az6Var.getSlotIndex();
        }
        return -1;
    }

    public final boolean updateNodeCount(int i, int i2) {
        int nodeIndex;
        az6 az6Var = this.e.get(i);
        if (az6Var == null) {
            return false;
        }
        int nodeIndex2 = az6Var.getNodeIndex();
        int nodeCount = i2 - az6Var.getNodeCount();
        az6Var.setNodeCount(i2);
        if (nodeCount == 0) {
            return true;
        }
        soa<az6> soaVar = this.e;
        Object[] objArr = soaVar.c;
        long[] jArr = soaVar.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i3 = 0;
        while (true) {
            long j = jArr[i3];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8 - ((~(i3 - length)) >>> 31);
                for (int i5 = 0; i5 < i4; i5++) {
                    if ((255 & j) < 128) {
                        az6 az6Var2 = (az6) objArr[(i3 << 3) + i5];
                        if (az6Var2.getNodeIndex() >= nodeIndex2 && !t08.areEqual(az6Var2, az6Var) && (nodeIndex = az6Var2.getNodeIndex() + nodeCount) >= 0) {
                            az6Var2.setNodeIndex(nodeIndex);
                        }
                    }
                    j >>= 8;
                }
                if (i4 != 8) {
                    return true;
                }
            }
            if (i3 == length) {
                return true;
            }
            i3++;
        }
    }

    public final int updatedNodeCountOf(@dza ee8 ee8Var) {
        az6 az6Var = this.e.get(ee8Var.getLocation());
        return az6Var != null ? az6Var.getNodeCount() : ee8Var.getNodes();
    }
}
