package defpackage;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes5.dex */
@xv1
public final class hob {
    public final int a;
    public final Field b;
    public final Field c;

    public hob(int id, Field caseField, Field valueField) {
        this.a = id;
        this.b = caseField;
        this.c = valueField;
    }

    public Field getCaseField() {
        return this.b;
    }

    public int getId() {
        return this.a;
    }

    public Field getValueField() {
        return this.c;
    }
}
