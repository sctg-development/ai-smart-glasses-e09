package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class udd {
    public static final String a = "kotlin.jvm.functions.";

    public wb8 createKotlinClass(Class cls) {
        return new wy1(cls);
    }

    public bc8 function(do6 do6Var) {
        return do6Var;
    }

    public wb8 getOrCreateKotlinClass(Class cls) {
        return new wy1(cls);
    }

    public ac8 getOrCreateKotlinPackage(Class cls, String str) {
        return new xtb(cls, str);
    }

    @nxe(version = "1.6")
    public uc8 mutableCollectionType(uc8 uc8Var) {
        avg avgVar = (avg) uc8Var;
        return new avg(uc8Var.getClassifier(), uc8Var.getArguments(), avgVar.getPlatformTypeUpperBound$kotlin_stdlib(), avgVar.getFlags$kotlin_stdlib() | 2);
    }

    public kc8 mutableProperty0(tpa tpaVar) {
        return tpaVar;
    }

    public lc8 mutableProperty1(vpa vpaVar) {
        return vpaVar;
    }

    public mc8 mutableProperty2(xpa xpaVar) {
        return xpaVar;
    }

    @nxe(version = "1.6")
    public uc8 nothingType(uc8 uc8Var) {
        avg avgVar = (avg) uc8Var;
        return new avg(uc8Var.getClassifier(), uc8Var.getArguments(), avgVar.getPlatformTypeUpperBound$kotlin_stdlib(), avgVar.getFlags$kotlin_stdlib() | 4);
    }

    @nxe(version = "1.6")
    public uc8 platformType(uc8 uc8Var, uc8 uc8Var2) {
        return new avg(uc8Var.getClassifier(), uc8Var.getArguments(), uc8Var2, ((avg) uc8Var).getFlags$kotlin_stdlib());
    }

    public qc8 property0(eyc eycVar) {
        return eycVar;
    }

    public rc8 property1(gyc gycVar) {
        return gycVar;
    }

    public sc8 property2(iyc iycVar) {
        return iycVar;
    }

    @nxe(version = "1.1")
    public String renderLambdaToString(ah8 ah8Var) {
        return renderLambdaToString((xn6) ah8Var);
    }

    @nxe(version = "1.4")
    public void setUpperBounds(wc8 wc8Var, List<uc8> list) {
        ((qug) wc8Var).setUpperBounds(list);
    }

    @nxe(version = "1.4")
    public uc8 typeOf(zb8 zb8Var, List<xc8> list, boolean z) {
        return new avg(zb8Var, list, z);
    }

    @nxe(version = "1.4")
    public wc8 typeParameter(Object obj, String str, zc8 zc8Var, boolean z) {
        return new qug(obj, str, zc8Var, z);
    }

    public wb8 createKotlinClass(Class cls, String str) {
        return new wy1(cls);
    }

    public wb8 getOrCreateKotlinClass(Class cls, String str) {
        return new wy1(cls);
    }

    @nxe(version = "1.3")
    public String renderLambdaToString(xn6 xn6Var) {
        String string = xn6Var.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith(a) ? string.substring(21) : string;
    }
}
