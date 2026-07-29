package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@bw1
public class p2h extends l2h<n2h, n2h> {
    @Override // defpackage.l2h
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public int h(n2h unknowns) {
        return unknowns.getSerializedSize();
    }

    @Override // defpackage.l2h
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public int i(n2h unknowns) {
        return unknowns.getSerializedSizeAsMessageSet();
    }

    @Override // defpackage.l2h
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public n2h k(n2h target, n2h source) {
        if (n2h.getDefaultInstance().equals(source)) {
            return target;
        }
        return n2h.getDefaultInstance().equals(target) ? n2h.f(target, source) : target.c(source);
    }

    @Override // defpackage.l2h
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public n2h m() {
        return n2h.g();
    }

    @Override // defpackage.l2h
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public void n(Object message, n2h fields) {
        o(message, fields);
    }

    @Override // defpackage.l2h
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void o(Object message, n2h fields) {
        ((mq6) message).unknownFields = fields;
    }

    @Override // defpackage.l2h
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public n2h q(n2h fields) {
        fields.makeImmutable();
        return fields;
    }

    @Override // defpackage.l2h
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public void r(n2h fields, rzh writer) throws IOException {
        fields.j(writer);
    }

    @Override // defpackage.l2h
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public void s(n2h fields, rzh writer) throws IOException {
        fields.writeTo(writer);
    }

    @Override // defpackage.l2h
    public void j(Object message) {
        g(message).makeImmutable();
    }

    @Override // defpackage.l2h
    public boolean p(c9d reader) {
        return false;
    }

    @Override // defpackage.l2h
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void a(n2h fields, int number, int value) {
        fields.i(jwh.a(number, 5), Integer.valueOf(value));
    }

    @Override // defpackage.l2h
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void b(n2h fields, int number, long value) {
        fields.i(jwh.a(number, 1), Long.valueOf(value));
    }

    @Override // defpackage.l2h
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void c(n2h fields, int number, n2h subFieldSet) {
        fields.i(jwh.a(number, 3), subFieldSet);
    }

    @Override // defpackage.l2h
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void d(n2h fields, int number, vi1 value) {
        fields.i(jwh.a(number, 2), value);
    }

    @Override // defpackage.l2h
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void e(n2h fields, int number, long value) {
        fields.i(jwh.a(number, 0), Long.valueOf(value));
    }

    @Override // defpackage.l2h
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public n2h f(Object message) {
        n2h n2hVarG = g(message);
        if (n2hVarG != n2h.getDefaultInstance()) {
            return n2hVarG;
        }
        n2h n2hVarG2 = n2h.g();
        o(message, n2hVarG2);
        return n2hVarG2;
    }

    @Override // defpackage.l2h
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public n2h g(Object message) {
        return ((mq6) message).unknownFields;
    }
}
