package defpackage;

import java.lang.reflect.Field;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nDebugMetadata.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebugMetadata.kt\nkotlin/coroutines/jvm/internal/DebugMetadataKt\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,134:1\n37#2:135\n36#2,3:136\n*S KotlinDebug\n*F\n+ 1 DebugMetadata.kt\nkotlin/coroutines/jvm/internal/DebugMetadataKt\n*L\n131#1:135\n131#1:136,3\n*E\n"})
public final class ti3 {
    public static final int a = 1;

    private static final void checkDebugMetadataVersion(int i, int i2) {
        if (i2 <= i) {
            return;
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: " + i + ", got " + i2 + ". Please update the Kotlin standard library.").toString());
    }

    private static final si3 getDebugMetadataAnnotation(wo0 wo0Var) {
        return (si3) wo0Var.getClass().getAnnotation(si3.class);
    }

    private static final int getLabel(wo0 wo0Var) {
        try {
            Field declaredField = wo0Var.getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(wo0Var);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            return (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            return -1;
        }
    }

    @fb8(name = "getSpilledVariableFieldMapping")
    @nxe(version = "1.3")
    @k1b
    public static final String[] getSpilledVariableFieldMapping(@dza wo0 wo0Var) {
        t08.checkNotNullParameter(wo0Var, "<this>");
        si3 debugMetadataAnnotation = getDebugMetadataAnnotation(wo0Var);
        if (debugMetadataAnnotation == null) {
            return null;
        }
        checkDebugMetadataVersion(1, debugMetadataAnnotation.v());
        ArrayList arrayList = new ArrayList();
        int label = getLabel(wo0Var);
        int[] iArrI = debugMetadataAnnotation.i();
        int length = iArrI.length;
        for (int i = 0; i < length; i++) {
            if (iArrI[i] == label) {
                arrayList.add(debugMetadataAnnotation.s()[i]);
                arrayList.add(debugMetadataAnnotation.n()[i]);
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    @fb8(name = "getStackTraceElement")
    @nxe(version = "1.3")
    @k1b
    public static final StackTraceElement getStackTraceElement(@dza wo0 wo0Var) {
        String strC;
        t08.checkNotNullParameter(wo0Var, "<this>");
        si3 debugMetadataAnnotation = getDebugMetadataAnnotation(wo0Var);
        if (debugMetadataAnnotation == null) {
            return null;
        }
        checkDebugMetadataVersion(1, debugMetadataAnnotation.v());
        int label = getLabel(wo0Var);
        int i = label < 0 ? -1 : debugMetadataAnnotation.l()[label];
        String moduleName = lha.a.getModuleName(wo0Var);
        if (moduleName == null) {
            strC = debugMetadataAnnotation.c();
        } else {
            strC = moduleName + tqh.j + debugMetadataAnnotation.c();
        }
        return new StackTraceElement(strC, debugMetadataAnnotation.m(), debugMetadataAnnotation.f(), i);
    }
}
