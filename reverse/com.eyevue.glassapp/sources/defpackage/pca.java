package defpackage;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes5.dex */
public final class pca {
    public static final String a = "List";
    public static final String b = "OrBuilderList";
    public static final String c = "Map";
    public static final String d = "Bytes";
    public static final char[] e;

    static {
        char[] cArr = new char[80];
        e = cArr;
        Arrays.fill(cArr, ' ');
    }

    private pca() {
    }

    public static void a(StringBuilder buffer, int indent, String name, Object object) {
        if (object instanceof List) {
            Iterator it = ((List) object).iterator();
            while (it.hasNext()) {
                a(buffer, indent, name, it.next());
            }
            return;
        }
        if (object instanceof Map) {
            Iterator it2 = ((Map) object).entrySet().iterator();
            while (it2.hasNext()) {
                a(buffer, indent, name, (Map.Entry) it2.next());
            }
            return;
        }
        buffer.append('\n');
        indent(indent, buffer);
        buffer.append(pascalCaseToSnakeCase(name));
        if (object instanceof String) {
            buffer.append(": \"");
            buffer.append(y3g.e((String) object));
            buffer.append('\"');
            return;
        }
        if (object instanceof ui1) {
            buffer.append(": \"");
            buffer.append(y3g.a((ui1) object));
            buffer.append('\"');
            return;
        }
        if (object instanceof nq6) {
            buffer.append(" {");
            reflectivePrintWithIndent((nq6) object, buffer, indent + 2);
            buffer.append("\n");
            indent(indent, buffer);
            buffer.append(qqh.e);
            return;
        }
        if (!(object instanceof Map.Entry)) {
            buffer.append(": ");
            buffer.append(object);
            return;
        }
        buffer.append(" {");
        Map.Entry entry = (Map.Entry) object;
        int i = indent + 2;
        a(buffer, i, "key", entry.getKey());
        a(buffer, i, "value", entry.getValue());
        buffer.append("\n");
        indent(indent, buffer);
        buffer.append(qqh.e);
    }

    public static String b(mca messageLite, String commentString) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(commentString);
        reflectivePrintWithIndent(messageLite, sb, 0);
        return sb.toString();
    }

    private static void indent(int indent, StringBuilder buffer) {
        while (indent > 0) {
            char[] cArr = e;
            int length = indent > cArr.length ? cArr.length : indent;
            buffer.append(cArr, 0, length);
            indent -= length;
        }
    }

    private static boolean isDefaultValue(Object o) {
        if (o instanceof Boolean) {
            return !((Boolean) o).booleanValue();
        }
        if (o instanceof Integer) {
            return ((Integer) o).intValue() == 0;
        }
        if (o instanceof Float) {
            return Float.floatToRawIntBits(((Float) o).floatValue()) == 0;
        }
        if (o instanceof Double) {
            return Double.doubleToRawLongBits(((Double) o).doubleValue()) == 0;
        }
        if (o instanceof String) {
            return o.equals("");
        }
        if (o instanceof ui1) {
            return o.equals(ui1.e);
        }
        if (o instanceof mca) {
            return o == ((mca) o).getDefaultInstanceForType();
        }
        return (o instanceof Enum) && ((Enum) o).ordinal() == 0;
    }

    private static String pascalCaseToSnakeCase(String pascalCase) {
        if (pascalCase.isEmpty()) {
            return pascalCase;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(Character.toLowerCase(pascalCase.charAt(0)));
        for (int i = 1; i < pascalCase.length(); i++) {
            char cCharAt = pascalCase.charAt(i);
            if (Character.isUpperCase(cCharAt)) {
                sb.append(j43.m);
            }
            sb.append(Character.toLowerCase(cCharAt));
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0172  */
    /* JADX WARN: Code duplicated, block: B:65:0x018f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0197  */
    /* JADX WARN: Code duplicated, block: B:69:0x019d  */
    /* JADX WARN: Code duplicated, block: B:70:0x019f  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:73:0x01af  */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x0172, please report this as an issue */
    private static void reflectivePrintWithIndent(mca messageLite, StringBuilder buffer, int indent) {
        int i;
        int i2;
        Method method;
        Method method2;
        Object objC;
        boolean zBooleanValue;
        Method method3;
        Method method4;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = messageLite.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i3 = 0;
        while (true) {
            i = 3;
            if (i3 >= length) {
                break;
            }
            Method method5 = declaredMethods[i3];
            if (!Modifier.isStatic(method5.getModifiers()) && method5.getName().length() >= 3) {
                if (method5.getName().startsWith("set")) {
                    hashSet.add(method5.getName());
                } else if (Modifier.isPublic(method5.getModifiers()) && method5.getParameterTypes().length == 0) {
                    if (method5.getName().startsWith("has")) {
                        map.put(method5.getName(), method5);
                    } else if (method5.getName().startsWith("get")) {
                        treeMap.put(method5.getName(), method5);
                    }
                }
            }
            i3++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i);
            if (!strSubstring.endsWith("List") || strSubstring.endsWith("OrBuilderList") || strSubstring.equals("List") || (method4 = (Method) entry.getValue()) == null || !method4.getReturnType().equals(List.class)) {
                if (!strSubstring.endsWith("Map") || strSubstring.equals("Map") || (method3 = (Method) entry.getValue()) == null || !method3.getReturnType().equals(Map.class) || method3.isAnnotationPresent(Deprecated.class) || !Modifier.isPublic(method3.getModifiers())) {
                    i2 = 3;
                    if (hashSet.contains("set" + strSubstring)) {
                        if (strSubstring.endsWith("Bytes")) {
                            if (!treeMap.containsKey("get" + strSubstring.substring(0, strSubstring.length() - 5))) {
                                method = (Method) entry.getValue();
                                method2 = (Method) map.get("has" + strSubstring);
                                if (method != null) {
                                    objC = nq6.C(method, messageLite, new Object[0]);
                                    if (method2 == null) {
                                        zBooleanValue = ((Boolean) nq6.C(method2, messageLite, new Object[0])).booleanValue();
                                    } else if (isDefaultValue(objC)) {
                                        zBooleanValue = false;
                                    } else {
                                        zBooleanValue = true;
                                    }
                                    if (zBooleanValue) {
                                        a(buffer, indent, strSubstring, objC);
                                    }
                                }
                            }
                        } else {
                            method = (Method) entry.getValue();
                            method2 = (Method) map.get("has" + strSubstring);
                            if (method != null) {
                                objC = nq6.C(method, messageLite, new Object[0]);
                                if (method2 == null) {
                                    zBooleanValue = ((Boolean) nq6.C(method2, messageLite, new Object[0])).booleanValue();
                                } else if (isDefaultValue(objC)) {
                                    zBooleanValue = true;
                                } else {
                                    zBooleanValue = false;
                                }
                                if (zBooleanValue) {
                                    a(buffer, indent, strSubstring, objC);
                                }
                            }
                        }
                    }
                } else {
                    i2 = 3;
                    a(buffer, indent, strSubstring.substring(0, strSubstring.length() - 3), nq6.C(method3, messageLite, new Object[0]));
                }
                i = i2;
            } else {
                a(buffer, indent, strSubstring.substring(0, strSubstring.length() - 4), nq6.C(method4, messageLite, new Object[0]));
                i = 3;
            }
        }
        if (messageLite instanceof nq6.e) {
            Iterator<Map.Entry<T, Object>> it = ((nq6.e) messageLite).extensions.iterator();
            while (it.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it.next();
                a(buffer, indent, "[" + ((nq6.g) entry2.getKey()).getNumber() + "]", entry2.getValue());
            }
        }
        m2h m2hVar = ((nq6) messageLite).unknownFields;
        if (m2hVar != null) {
            m2hVar.h(buffer, indent);
        }
    }
}
