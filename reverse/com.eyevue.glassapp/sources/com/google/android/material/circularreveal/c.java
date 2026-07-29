package com.google.android.material.circularreveal;

import android.animation.TypeEvaluator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.Property;
import defpackage.jq9;
import defpackage.kya;
import defpackage.l1b;
import defpackage.m92;

/* JADX INFO: loaded from: classes4.dex */
public interface c extends com.google.android.material.circularreveal.b.a {

    public static class b implements TypeEvaluator<e> {
        public static final TypeEvaluator<e> b = new b();
        public final e a = new e();

        @Override // android.animation.TypeEvaluator
        @kya
        public e evaluate(float f, @kya e eVar, @kya e eVar2) {
            this.a.set(jq9.lerp(eVar.a, eVar2.a, f), jq9.lerp(eVar.b, eVar2.b, f), jq9.lerp(eVar.c, eVar2.c, f));
            return this.a;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.circularreveal.c$c, reason: collision with other inner class name */
    public static class C0250c extends Property<c, e> {
        public static final Property<c, e> a = new C0250c("circularReveal");

        private C0250c(String str) {
            super(e.class, str);
        }

        @Override // android.util.Property
        @l1b
        public e get(@kya c cVar) {
            return cVar.getRevealInfo();
        }

        @Override // android.util.Property
        public void set(@kya c cVar, @l1b e eVar) {
            cVar.setRevealInfo(eVar);
        }
    }

    public static class d extends Property<c, Integer> {
        public static final Property<c, Integer> a = new d("circularRevealScrimColor");

        private d(String str) {
            super(Integer.class, str);
        }

        @Override // android.util.Property
        @kya
        public Integer get(@kya c cVar) {
            return Integer.valueOf(cVar.getCircularRevealScrimColor());
        }

        @Override // android.util.Property
        public void set(@kya c cVar, @kya Integer num) {
            cVar.setCircularRevealScrimColor(num.intValue());
        }
    }

    public static class e {
        public static final float d = Float.MAX_VALUE;
        public float a;
        public float b;
        public float c;

        public boolean isInvalid() {
            return this.c == Float.MAX_VALUE;
        }

        public void set(float f, float f2, float f3) {
            this.a = f;
            this.b = f2;
            this.c = f3;
        }

        private e() {
        }

        public e(float f, float f2, float f3) {
            this.a = f;
            this.b = f2;
            this.c = f3;
        }

        public void set(@kya e eVar) {
            set(eVar.a, eVar.b, eVar.c);
        }

        public e(@kya e eVar) {
            this(eVar.a, eVar.b, eVar.c);
        }
    }

    void buildCircularRevealCache();

    void destroyCircularRevealCache();

    void draw(Canvas canvas);

    @l1b
    Drawable getCircularRevealOverlayDrawable();

    @m92
    int getCircularRevealScrimColor();

    @l1b
    e getRevealInfo();

    boolean isOpaque();

    void setCircularRevealOverlayDrawable(@l1b Drawable drawable);

    void setCircularRevealScrimColor(@m92 int i);

    void setRevealInfo(@l1b e eVar);
}
