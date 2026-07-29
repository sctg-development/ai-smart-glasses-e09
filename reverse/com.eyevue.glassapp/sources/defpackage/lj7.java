package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nImageVector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageVector.kt\nandroidx/compose/ui/graphics/vector/ImageVectorKt\n+ 2 Vector.kt\nandroidx/compose/ui/graphics/vector/VectorKt\n*L\n1#1,783:1\n72#2,4:784\n*S KotlinDebug\n*F\n+ 1 ImageVector.kt\nandroidx/compose/ui/graphics/vector/ImageVectorKt\n*L\n722#1:784,4\n*E\n"})
public final class lj7 {
    @dza
    public static final jj7.a group(@dza jj7.a aVar, @dza String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, @dza List<? extends r2c> list, @dza gm6<? super jj7.a, u1h> gm6Var) {
        aVar.addGroup(str, f, f2, f3, f4, f5, f6, f7, list);
        gm6Var.invoke(aVar);
        aVar.clearGroup();
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ jj7.a group$default(jj7.a aVar, String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, List list, gm6 gm6Var, int i, Object obj) {
        aVar.addGroup((i & 1) != 0 ? "" : str, (i & 2) != 0 ? 0.0f : f, (i & 4) != 0 ? 0.0f : f2, (i & 8) != 0 ? 0.0f : f3, (i & 16) != 0 ? 1.0f : f4, (i & 32) == 0 ? f5 : 1.0f, (i & 64) != 0 ? 0.0f : f6, (i & 128) != 0 ? 0.0f : f7, (i & 256) != 0 ? nbh.getEmptyPath() : list);
        gm6Var.invoke(aVar);
        aVar.clearGroup();
        return aVar;
    }

    @dza
    /* JADX INFO: renamed from: path-R_LF-3I, reason: not valid java name */
    public static final jj7.a m3078pathR_LF3I(@dza jj7.a aVar, @dza String str, @k1b qc1 qc1Var, float f, @k1b qc1 qc1Var2, float f2, float f3, int i, int i2, float f4, int i3, @dza gm6<? super x1c, u1h> gm6Var) {
        x1c x1cVar = new x1c();
        gm6Var.invoke(x1cVar);
        return jj7.a.m2478addPathoIyEayM$default(aVar, x1cVar.getNodes(), i3, str, qc1Var, f, qc1Var2, f2, f3, i, i2, f4, 0.0f, 0.0f, 0.0f, 14336, null);
    }

    /* JADX INFO: renamed from: path-R_LF-3I$default, reason: not valid java name */
    public static /* synthetic */ jj7.a m3079pathR_LF3I$default(jj7.a aVar, String str, qc1 qc1Var, float f, qc1 qc1Var2, float f2, float f3, int i, int i2, float f4, int i3, gm6 gm6Var, int i4, Object obj) {
        String str2 = (i4 & 1) != 0 ? "" : str;
        qc1 qc1Var3 = (i4 & 2) != 0 ? null : qc1Var;
        float f5 = (i4 & 4) != 0 ? 1.0f : f;
        qc1 qc1Var4 = (i4 & 8) != 0 ? null : qc1Var2;
        float f6 = (i4 & 16) != 0 ? 1.0f : f2;
        float f7 = (i4 & 32) != 0 ? 0.0f : f3;
        int defaultStrokeLineCap = (i4 & 64) != 0 ? nbh.getDefaultStrokeLineCap() : i;
        int defaultStrokeLineJoin = (i4 & 128) != 0 ? nbh.getDefaultStrokeLineJoin() : i2;
        float f8 = (i4 & 256) != 0 ? 4.0f : f4;
        int defaultFillType = (i4 & 512) != 0 ? nbh.getDefaultFillType() : i3;
        x1c x1cVar = new x1c();
        gm6Var.invoke(x1cVar);
        return jj7.a.m2478addPathoIyEayM$default(aVar, x1cVar.getNodes(), defaultFillType, str2, qc1Var3, f5, qc1Var4, f6, f7, defaultStrokeLineCap, defaultStrokeLineJoin, f8, 0.0f, 0.0f, 0.0f, 14336, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> T peek(ArrayList<T> arrayList) {
        return arrayList.get(arrayList.size() - 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> T pop(ArrayList<T> arrayList) {
        return arrayList.remove(arrayList.size() - 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> boolean push(ArrayList<T> arrayList, T t) {
        return arrayList.add(t);
    }
}
