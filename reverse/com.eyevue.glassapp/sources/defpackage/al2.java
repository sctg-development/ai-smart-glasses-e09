package defpackage;

import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nComposableMethod.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposableMethod.jvm.kt\nandroidx/compose/runtime/reflect/ComposableMethod\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,222:1\n1549#2:223\n1620#2,3:224\n1804#2,4:227\n*S KotlinDebug\n*F\n+ 1 ComposableMethod.jvm.kt\nandroidx/compose/runtime/reflect/ComposableMethod\n*L\n145#1:223\n145#1:224,3\n146#1:227,4\n*E\n"})
public final class al2 {
    public static final int c = 8;

    @dza
    public final Method a;

    @dza
    public final tk2 b;

    public al2(@dza Method method, @dza tk2 tk2Var) {
        this.a = method;
        this.b = tk2Var;
    }

    @dza
    public final Method asMethod() {
        return this.a;
    }

    public boolean equals(@k1b Object obj) {
        if (obj instanceof al2) {
            return t08.areEqual(this.a, ((al2) obj).a);
        }
        return false;
    }

    public final int getParameterCount() {
        return this.b.getRealParamsCount();
    }

    @dza
    public final Class<?>[] getParameterTypes() {
        return (Class[]) q70.copyOfRange(this.a.getParameterTypes(), 0, this.b.getRealParamsCount());
    }

    @dza
    public final Parameter[] getParameters() {
        return (Parameter[]) q70.copyOfRange(this.a.getParameters(), 0, this.b.getRealParamsCount());
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @k1b
    public final Object invoke(@dza jm2 jm2Var, @k1b Object obj, @dza Object... objArr) {
        Object defaultValue;
        tk2 tk2Var = this.b;
        int iComponent2 = tk2Var.component2();
        int iComponent3 = tk2Var.component3();
        int iComponent4 = tk2Var.component4();
        int length = this.a.getParameterTypes().length;
        int i = iComponent2 + 1;
        int i2 = iComponent3 + i;
        Object[] objArr2 = new Integer[iComponent4];
        int i3 = 0;
        for (int i4 = 0; i4 < iComponent4; i4++) {
            int i5 = i4 * 31;
            lu7 lu7VarUntil = y6d.until(i5, Math.min(i5 + 31, iComponent2));
            ArrayList arrayList = new ArrayList(u82.collectionSizeOrDefault(lu7VarUntil, 10));
            Iterator<Integer> it = lu7VarUntil.iterator();
            while (it.hasNext()) {
                int iNextInt = ((ut7) it).nextInt();
                arrayList.add(Integer.valueOf((iNextInt >= objArr.length || objArr[iNextInt] == null) ? 1 : 0));
            }
            int iIntValue = 0;
            int i6 = 0;
            for (Object obj2 : arrayList) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    t82.throwIndexOverflow();
                }
                iIntValue |= ((Number) obj2).intValue() << i6;
                i6 = i7;
            }
            objArr2[i4] = Integer.valueOf(iIntValue);
        }
        Object[] objArr3 = new Object[length];
        while (i3 < length) {
            if (i3 >= 0 && i3 < iComponent2) {
                defaultValue = (i3 < 0 || i3 > a80.getLastIndex(objArr)) ? bl2.getDefaultValue(this.a.getParameterTypes()[i3]) : objArr[i3];
            } else if (i3 == iComponent2) {
                defaultValue = jm2Var;
            } else if (i3 == i || (iComponent2 + 2 <= i3 && i3 < i2)) {
                defaultValue = 0;
            } else {
                if (i2 > i3 || i3 >= length) {
                    throw new IllegalStateException("Unexpected index");
                }
                defaultValue = objArr2[i3 - i2];
            }
            objArr3[i3] = defaultValue;
            i3++;
        }
        return this.a.invoke(obj, Arrays.copyOf(objArr3, length));
    }
}
