package org.apache.commons.compress.harmony.unpack200.bytecode;

import defpackage.wja;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class CPField extends CPMember {
    public CPField(CPUTF8 cputf8, CPUTF8 cputf9, long j, List<Attribute> list) {
        super(cputf8, cputf9, j, list);
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.CPMember, org.apache.commons.compress.harmony.unpack200.bytecode.ClassFileEntry
    public String toString() {
        return "Field: " + this.name + wja.c + this.descriptor + wja.d;
    }
}
