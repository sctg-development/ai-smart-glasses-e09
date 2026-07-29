package defpackage;

import androidx.compose.ui.graphics.c;
import androidx.compose.ui.graphics.f;

/* JADX INFO: loaded from: classes.dex */
public final class ei8 {
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float a = 1.0f;
    public float b = 1.0f;
    public float h = 8.0f;
    public long i = f.b.m627getCenterSzJe1aQ();

    public final void copyFrom(@dza ei8 ei8Var) {
        this.a = ei8Var.a;
        this.b = ei8Var.b;
        this.c = ei8Var.c;
        this.d = ei8Var.d;
        this.e = ei8Var.e;
        this.f = ei8Var.f;
        this.g = ei8Var.g;
        this.h = ei8Var.h;
        this.i = ei8Var.i;
    }

    public final boolean hasSameValuesAs(@dza ei8 ei8Var) {
        return this.a == ei8Var.a && this.b == ei8Var.b && this.c == ei8Var.c && this.d == ei8Var.d && this.e == ei8Var.e && this.f == ei8Var.f && this.g == ei8Var.g && this.h == ei8Var.h && f.m621equalsimpl0(this.i, ei8Var.i);
    }

    public final void copyFrom(@dza c cVar) {
        this.a = cVar.getScaleX();
        this.b = cVar.getScaleY();
        this.c = cVar.getTranslationX();
        this.d = cVar.getTranslationY();
        this.e = cVar.getRotationX();
        this.f = cVar.getRotationY();
        this.g = cVar.getRotationZ();
        this.h = cVar.getCameraDistance();
        this.i = cVar.mo581getTransformOriginSzJe1aQ();
    }
}
