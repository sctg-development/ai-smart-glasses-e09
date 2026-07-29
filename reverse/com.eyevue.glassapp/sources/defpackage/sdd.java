package defpackage;

import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes7.dex */
public class sdd {
    public static final udd a;
    public static final String b = " (Kotlin reflection is not available)";
    public static final wb8[] c;

    static {
        udd uddVar = null;
        try {
            uddVar = (udd) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (uddVar == null) {
            uddVar = new udd();
        }
        a = uddVar;
        c = new wb8[0];
    }

    public static wb8 createKotlinClass(Class cls) {
        return a.createKotlinClass(cls);
    }

    public static bc8 function(do6 do6Var) {
        return a.function(do6Var);
    }

    public static wb8 getOrCreateKotlinClass(Class cls) {
        return a.getOrCreateKotlinClass(cls);
    }

    public static wb8[] getOrCreateKotlinClasses(Class[] clsArr) {
        int length = clsArr.length;
        if (length == 0) {
            return c;
        }
        wb8[] wb8VarArr = new wb8[length];
        for (int i = 0; i < length; i++) {
            wb8VarArr[i] = getOrCreateKotlinClass(clsArr[i]);
        }
        return wb8VarArr;
    }

    @nxe(version = "1.4")
    public static ac8 getOrCreateKotlinPackage(Class cls) {
        return a.getOrCreateKotlinPackage(cls, "");
    }

    @nxe(version = "1.6")
    public static uc8 mutableCollectionType(uc8 uc8Var) {
        return a.mutableCollectionType(uc8Var);
    }

    public static kc8 mutableProperty0(tpa tpaVar) {
        return a.mutableProperty0(tpaVar);
    }

    public static lc8 mutableProperty1(vpa vpaVar) {
        return a.mutableProperty1(vpaVar);
    }

    public static mc8 mutableProperty2(xpa xpaVar) {
        return a.mutableProperty2(xpaVar);
    }

    @nxe(version = "1.6")
    public static uc8 nothingType(uc8 uc8Var) {
        return a.nothingType(uc8Var);
    }

    @nxe(version = "1.4")
    public static uc8 nullableTypeOf(zb8 zb8Var) {
        return a.typeOf(zb8Var, Collections.emptyList(), true);
    }

    @nxe(version = "1.6")
    public static uc8 platformType(uc8 uc8Var, uc8 uc8Var2) {
        return a.platformType(uc8Var, uc8Var2);
    }

    public static qc8 property0(eyc eycVar) {
        return a.property0(eycVar);
    }

    public static rc8 property1(gyc gycVar) {
        return a.property1(gycVar);
    }

    public static sc8 property2(iyc iycVar) {
        return a.property2(iycVar);
    }

    @nxe(version = "1.1")
    public static String renderLambdaToString(ah8 ah8Var) {
        return a.renderLambdaToString(ah8Var);
    }

    @nxe(version = "1.4")
    public static void setUpperBounds(wc8 wc8Var, uc8 uc8Var) {
        a.setUpperBounds(wc8Var, Collections.singletonList(uc8Var));
    }

    @nxe(version = "1.4")
    public static uc8 typeOf(zb8 zb8Var) {
        return a.typeOf(zb8Var, Collections.emptyList(), false);
    }

    @nxe(version = "1.4")
    public static wc8 typeParameter(Object obj, String str, zc8 zc8Var, boolean z) {
        return a.typeParameter(obj, str, zc8Var, z);
    }

    public static wb8 createKotlinClass(Class cls, String str) {
        return a.createKotlinClass(cls, str);
    }

    public static wb8 getOrCreateKotlinClass(Class cls, String str) {
        return a.getOrCreateKotlinClass(cls, str);
    }

    public static ac8 getOrCreateKotlinPackage(Class cls, String str) {
        return a.getOrCreateKotlinPackage(cls, str);
    }

    @nxe(version = "1.4")
    public static uc8 nullableTypeOf(Class cls) {
        return a.typeOf(getOrCreateKotlinClass(cls), Collections.emptyList(), true);
    }

    @nxe(version = "1.3")
    public static String renderLambdaToString(xn6 xn6Var) {
        return a.renderLambdaToString(xn6Var);
    }

    @nxe(version = "1.4")
    public static void setUpperBounds(wc8 wc8Var, uc8... uc8VarArr) {
        a.setUpperBounds(wc8Var, a80.toList(uc8VarArr));
    }

    @nxe(version = "1.4")
    public static uc8 typeOf(Class cls) {
        return a.typeOf(getOrCreateKotlinClass(cls), Collections.emptyList(), false);
    }

    @nxe(version = "1.4")
    public static uc8 nullableTypeOf(Class cls, xc8 xc8Var) {
        return a.typeOf(getOrCreateKotlinClass(cls), Collections.singletonList(xc8Var), true);
    }

    @nxe(version = "1.4")
    public static uc8 typeOf(Class cls, xc8 xc8Var) {
        return a.typeOf(getOrCreateKotlinClass(cls), Collections.singletonList(xc8Var), false);
    }

    @nxe(version = "1.4")
    public static uc8 nullableTypeOf(Class cls, xc8 xc8Var, xc8 xc8Var2) {
        return a.typeOf(getOrCreateKotlinClass(cls), Arrays.asList(xc8Var, xc8Var2), true);
    }

    @nxe(version = "1.4")
    public static uc8 typeOf(Class cls, xc8 xc8Var, xc8 xc8Var2) {
        return a.typeOf(getOrCreateKotlinClass(cls), Arrays.asList(xc8Var, xc8Var2), false);
    }

    @nxe(version = "1.4")
    public static uc8 nullableTypeOf(Class cls, xc8... xc8VarArr) {
        return a.typeOf(getOrCreateKotlinClass(cls), a80.toList(xc8VarArr), true);
    }

    @nxe(version = "1.4")
    public static uc8 typeOf(Class cls, xc8... xc8VarArr) {
        return a.typeOf(getOrCreateKotlinClass(cls), a80.toList(xc8VarArr), false);
    }
}
