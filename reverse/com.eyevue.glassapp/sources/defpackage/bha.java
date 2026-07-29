package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nModifierLocalModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModifierLocalModifierNode.kt\nandroidx/compose/ui/modifier/ModifierLocalModifierNodeKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,253:1\n1#2:254\n11335#3:255\n11670#3,3:256\n37#4,2:259\n37#4,2:272\n37#4,2:274\n151#5,3:261\n33#5,4:264\n154#5,2:268\n38#5:270\n156#5:271\n*S KotlinDebug\n*F\n+ 1 ModifierLocalModifierNode.kt\nandroidx/compose/ui/modifier/ModifierLocalModifierNodeKt\n*L\n211#1:255\n211#1:256,3\n211#1:259,2\n237#1:272,2\n251#1:274,2\n237#1:261,3\n237#1:264,4\n237#1:268,2\n237#1:270\n237#1:271\n*E\n"})
public final class bha {
    @dza
    public static final zga modifierLocalMapOf() {
        return cs4.b;
    }

    @dza
    public static final <T> zga modifierLocalMapOf(@dza tga<T> tgaVar) {
        return new b1f(tgaVar);
    }

    @dza
    public static final <T> zga modifierLocalMapOf(@dza zvb<? extends tga<T>, ? extends T> zvbVar) {
        b1f b1fVar = new b1f(zvbVar.getFirst());
        b1fVar.mo1089set$ui_release(zvbVar.getFirst(), zvbVar.getSecond());
        return b1fVar;
    }

    @dza
    public static final zga modifierLocalMapOf(@dza tga<?> tgaVar, @dza tga<?> tgaVar2, @dza tga<?>... tgaVarArr) {
        zvb zvbVar = rtg.to(tgaVar, null);
        icf icfVar = new icf(2);
        icfVar.add(rtg.to(tgaVar2, null));
        ArrayList arrayList = new ArrayList(tgaVarArr.length);
        for (tga<?> tgaVar3 : tgaVarArr) {
            arrayList.add(rtg.to(tgaVar3, null));
        }
        icfVar.addSpread(arrayList.toArray(new zvb[0]));
        return new bma(zvbVar, (zvb[]) icfVar.toArray(new zvb[icfVar.size()]));
    }

    @dza
    public static final zga modifierLocalMapOf(@dza zvb<? extends tga<?>, ? extends Object> zvbVar, @dza zvb<? extends tga<?>, ? extends Object> zvbVar2, @dza zvb<? extends tga<?>, ? extends Object>... zvbVarArr) {
        icf icfVar = new icf(2);
        icfVar.add(zvbVar2);
        icfVar.addSpread(zvbVarArr);
        return new bma(zvbVar, (zvb[]) icfVar.toArray(new zvb[icfVar.size()]));
    }

    @qz3(level = uz3.HIDDEN, message = "Use a different overloaded version of this function")
    public static final /* synthetic */ zga modifierLocalMapOf(tga... tgaVarArr) {
        int length = tgaVarArr.length;
        if (length == 0) {
            return cs4.b;
        }
        if (length != 1) {
            zvb zvbVar = rtg.to(a80.first(tgaVarArr), null);
            List listDrop = a80.drop(tgaVarArr, 1);
            ArrayList arrayList = new ArrayList(listDrop.size());
            int size = listDrop.size();
            for (int i = 0; i < size; i++) {
                arrayList.add(rtg.to((tga) listDrop.get(i), null));
            }
            zvb[] zvbVarArr = (zvb[]) arrayList.toArray(new zvb[0]);
            return new bma(zvbVar, (zvb[]) Arrays.copyOf(zvbVarArr, zvbVarArr.length));
        }
        return new b1f((tga) a80.first(tgaVarArr));
    }

    @qz3(level = uz3.HIDDEN, message = "Use a different overloaded version of this function")
    public static final /* synthetic */ zga modifierLocalMapOf(zvb... zvbVarArr) {
        int length = zvbVarArr.length;
        if (length == 0) {
            return cs4.b;
        }
        if (length != 1) {
            zvb zvbVar = (zvb) a80.first(zvbVarArr);
            zvb[] zvbVarArr2 = (zvb[]) a80.drop(zvbVarArr, 1).toArray(new zvb[0]);
            return new bma(zvbVar, (zvb[]) Arrays.copyOf(zvbVarArr2, zvbVarArr2.length));
        }
        return new bma((zvb) a80.first(zvbVarArr), new zvb[0]);
    }
}
