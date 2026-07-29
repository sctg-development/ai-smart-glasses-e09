package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
@xv1
public class o2h extends k2h<m2h, m2h> {
    @Override // defpackage.k2h
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public int h(m2h unknowns) {
        return unknowns.getSerializedSize();
    }

    @Override // defpackage.k2h
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public int i(m2h unknowns) {
        return unknowns.getSerializedSizeAsMessageSet();
    }

    @Override // defpackage.k2h
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public m2h k(m2h target, m2h source) {
        if (m2h.getDefaultInstance().equals(source)) {
            return target;
        }
        return m2h.getDefaultInstance().equals(target) ? m2h.f(target, source) : target.c(source);
    }

    @Override // defpackage.k2h
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public m2h m() {
        return m2h.g();
    }

    @Override // defpackage.k2h
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public void n(Object message, m2h fields) {
        o(message, fields);
    }

    @Override // defpackage.k2h
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void o(Object message, m2h fields) {
        ((nq6) message).unknownFields = fields;
    }

    @Override // defpackage.k2h
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public m2h q(m2h fields) {
        fields.makeImmutable();
        return fields;
    }

    @Override // defpackage.k2h
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public void r(m2h fields, szh writer) throws IOException {
        fields.j(writer);
    }

    @Override // defpackage.k2h
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public void s(m2h fields, szh writer) throws IOException {
        fields.writeTo(writer);
    }

    @Override // defpackage.k2h
    public void j(Object message) {
        g(message).makeImmutable();
    }

    @Override // defpackage.k2h
    public boolean p(b9d reader) {
        return false;
    }

    @Override // defpackage.k2h
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void a(m2h fields, int number, int value) {
        fields.i(kwh.a(number, 5), Integer.valueOf(value));
    }

    @Override // defpackage.k2h
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void b(m2h fields, int number, long value) {
        fields.i(kwh.a(number, 1), Long.valueOf(value));
    }

    @Override // defpackage.k2h
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void c(m2h fields, int number, m2h subFieldSet) {
        fields.i(kwh.a(number, 3), subFieldSet);
    }

    @Override // defpackage.k2h
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void d(m2h fields, int number, ui1 value) {
        fields.i(kwh.a(number, 2), value);
    }

    @Override // defpackage.k2h
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void e(m2h fields, int number, long value) {
        fields.i(kwh.a(number, 0), Long.valueOf(value));
    }

    @Override // defpackage.k2h
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public m2h f(Object message) {
        m2h m2hVarG = g(message);
        if (m2hVarG != m2h.getDefaultInstance()) {
            return m2hVarG;
        }
        m2h m2hVarG2 = m2h.g();
        o(message, m2hVarG2);
        return m2hVarG2;
    }

    @Override // defpackage.k2h
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public m2h g(Object message) {
        return ((nq6) message).unknownFields;
    }
}
