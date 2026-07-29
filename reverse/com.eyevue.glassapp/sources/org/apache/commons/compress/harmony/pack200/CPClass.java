package org.apache.commons.compress.harmony.pack200;

/* JADX INFO: loaded from: classes7.dex */
public class CPClass extends CPConstant<CPClass> {
    private final String className;
    private final boolean isInnerClass;
    private final CPUTF8 utf8;

    public CPClass(CPUTF8 cputf8) {
        this.utf8 = cputf8;
        String underlyingString = cputf8.getUnderlyingString();
        this.className = underlyingString;
        for (char c : underlyingString.toCharArray()) {
            if (c <= '-') {
                this.isInnerClass = true;
                return;
            }
        }
        this.isInnerClass = false;
    }

    public int getIndexInCpUtf8() {
        return this.utf8.getIndex();
    }

    public boolean isInnerClass() {
        return this.isInnerClass;
    }

    public String toString() {
        return this.className;
    }

    @Override // java.lang.Comparable
    public int compareTo(CPClass cPClass) {
        return this.className.compareTo(cPClass.className);
    }
}
