package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class x1c {

    @dza
    public final ArrayList<r2c> a = new ArrayList<>(32);

    @dza
    public final x1c arcTo(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
        this.a.add(new r2c.a(f, f2, f3, z, z2, f4, f5));
        return this;
    }

    @dza
    public final x1c arcToRelative(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
        this.a.add(new r2c.j(f, f2, f3, z, z2, f4, f5));
        return this;
    }

    @dza
    public final x1c close() {
        this.a.add(r2c.b.c);
        return this;
    }

    @dza
    public final x1c curveTo(float f, float f2, float f3, float f4, float f5, float f6) {
        this.a.add(new r2c.c(f, f2, f3, f4, f5, f6));
        return this;
    }

    @dza
    public final x1c curveToRelative(float f, float f2, float f3, float f4, float f5, float f6) {
        this.a.add(new r2c.k(f, f2, f3, f4, f5, f6));
        return this;
    }

    @dza
    public final List<r2c> getNodes() {
        return this.a;
    }

    @dza
    public final x1c horizontalLineTo(float f) {
        this.a.add(new r2c.d(f));
        return this;
    }

    @dza
    public final x1c horizontalLineToRelative(float f) {
        this.a.add(new r2c.l(f));
        return this;
    }

    @dza
    public final x1c lineTo(float f, float f2) {
        this.a.add(new r2c.e(f, f2));
        return this;
    }

    @dza
    public final x1c lineToRelative(float f, float f2) {
        this.a.add(new r2c.m(f, f2));
        return this;
    }

    @dza
    public final x1c moveTo(float f, float f2) {
        this.a.add(new r2c.f(f, f2));
        return this;
    }

    @dza
    public final x1c moveToRelative(float f, float f2) {
        this.a.add(new r2c.n(f, f2));
        return this;
    }

    @dza
    public final x1c quadTo(float f, float f2, float f3, float f4) {
        this.a.add(new r2c.g(f, f2, f3, f4));
        return this;
    }

    @dza
    public final x1c quadToRelative(float f, float f2, float f3, float f4) {
        this.a.add(new r2c.o(f, f2, f3, f4));
        return this;
    }

    @dza
    public final x1c reflectiveCurveTo(float f, float f2, float f3, float f4) {
        this.a.add(new r2c.h(f, f2, f3, f4));
        return this;
    }

    @dza
    public final x1c reflectiveCurveToRelative(float f, float f2, float f3, float f4) {
        this.a.add(new r2c.p(f, f2, f3, f4));
        return this;
    }

    @dza
    public final x1c reflectiveQuadTo(float f, float f2) {
        this.a.add(new r2c.i(f, f2));
        return this;
    }

    @dza
    public final x1c reflectiveQuadToRelative(float f, float f2) {
        this.a.add(new r2c.q(f, f2));
        return this;
    }

    @dza
    public final x1c verticalLineTo(float f) {
        this.a.add(new r2c.s(f));
        return this;
    }

    @dza
    public final x1c verticalLineToRelative(float f) {
        this.a.add(new r2c.r(f));
        return this;
    }
}
