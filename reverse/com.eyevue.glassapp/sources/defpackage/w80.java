package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class w80 {
    public final List<boc> a;
    public final List<tyb> b;
    public final qzf c;

    private w80(List<boc> list, List<tyb> list2, qzf qzfVar) {
        this.b = list2;
        this.a = list;
        this.c = qzfVar;
    }

    public static w80 allUnassigned(Method method, qzf qzfVar) {
        List<tyb> listSignatures = tyb.signatures(qzfVar.getOnlyConstructor());
        listSignatures.addAll(tyb.signatures(method));
        return new w80(new ArrayList(), listSignatures, qzfVar);
    }

    private uyb buildParameterSupplierFromClass(Class<? extends uyb> cls) throws Exception {
        for (Constructor<?> constructor : cls.getConstructors()) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            if (parameterTypes.length == 1 && parameterTypes[0].equals(qzf.class)) {
                return (uyb) constructor.newInstance(this.c);
            }
        }
        return cls.newInstance();
    }

    private List<boc> generateAssignmentsFromTypeAlone(tyb tybVar) {
        Class<?> type = tybVar.getType();
        if (type.isEnum()) {
            return new cw4(type).getValueSources(tybVar);
        }
        return (type.equals(Boolean.class) || type.equals(Boolean.TYPE)) ? new k91().getValueSources(tybVar) : Collections.emptyList();
    }

    private int getConstructorParameterCount() {
        return tyb.signatures(this.c.getOnlyConstructor()).size();
    }

    private uyb getSupplier(tyb tybVar) throws Exception {
        dzb dzbVar = (dzb) tybVar.findDeepAnnotation(dzb.class);
        return dzbVar != null ? buildParameterSupplierFromClass(dzbVar.value()) : new an(this.c);
    }

    public w80 assignNext(boc bocVar) {
        ArrayList arrayList = new ArrayList(this.a);
        arrayList.add(bocVar);
        List<tyb> list = this.b;
        return new w80(arrayList, list.subList(1, list.size()), this.c);
    }

    public Object[] getActualValues(int i, int i2) throws boc.b {
        Object[] objArr = new Object[i2 - i];
        for (int i3 = i; i3 < i2; i3++) {
            objArr[i3 - i] = this.a.get(i3).getValue();
        }
        return objArr;
    }

    public Object[] getAllArguments() throws boc.b {
        return getActualValues(0, this.a.size());
    }

    public Object[] getArgumentStrings(boolean z) throws boc.b {
        int size = this.a.size();
        Object[] objArr = new Object[size];
        for (int i = 0; i < size; i++) {
            objArr[i] = this.a.get(i).getDescription();
        }
        return objArr;
    }

    public Object[] getConstructorArguments() throws boc.b {
        return getActualValues(0, getConstructorParameterCount());
    }

    public Object[] getMethodArguments() throws boc.b {
        return getActualValues(getConstructorParameterCount(), this.a.size());
    }

    public boolean isComplete() {
        return this.b.size() == 0;
    }

    public tyb nextUnassigned() {
        return this.b.get(0);
    }

    public List<boc> potentialsForNextUnassigned() throws Throwable {
        tyb tybVarNextUnassigned = nextUnassigned();
        List<boc> valueSources = getSupplier(tybVarNextUnassigned).getValueSources(tybVarNextUnassigned);
        return valueSources.size() == 0 ? generateAssignmentsFromTypeAlone(tybVarNextUnassigned) : valueSources;
    }
}
