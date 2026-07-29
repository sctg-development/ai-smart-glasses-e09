package defpackage;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes7.dex */
public class rz {
    public static final ConcurrentHashMap<aah, qz> a = new ConcurrentHashMap<>();

    public qz createAnnotationValidator(aah aahVar) {
        ConcurrentHashMap<aah, qz> concurrentHashMap = a;
        qz qzVar = concurrentHashMap.get(aahVar);
        if (qzVar != null) {
            return qzVar;
        }
        Class<? extends qz> clsValue = aahVar.value();
        if (clsValue == null) {
            throw new IllegalArgumentException("Can't create validator, value is null in annotation " + aahVar.getClass().getName());
        }
        try {
            concurrentHashMap.putIfAbsent(aahVar, clsValue.newInstance());
            return concurrentHashMap.get(aahVar);
        } catch (Exception e) {
            throw new RuntimeException("Exception received when creating AnnotationValidator class " + clsValue.getName(), e);
        }
    }
}
