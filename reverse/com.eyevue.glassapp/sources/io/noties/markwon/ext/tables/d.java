package io.noties.markwon.ext.tables;

import android.content.Context;
import android.graphics.Paint;
import defpackage.db2;
import defpackage.e64;
import defpackage.kya;
import defpackage.m92;
import defpackage.v1d;

/* JADX INFO: loaded from: classes6.dex */
public class d {
    public static final int g = 75;
    public static final int h = 22;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public static class a {
        public int a;
        public int b;
        public int c = -1;
        public int d;
        public int e;
        public int f;

        @kya
        public d build() {
            return new d(this);
        }

        @kya
        public a tableBorderColor(@m92 int i) {
            this.b = i;
            return this;
        }

        @kya
        public a tableBorderWidth(@v1d int i) {
            this.c = i;
            return this;
        }

        @kya
        public a tableCellPadding(@v1d int i) {
            this.a = i;
            return this;
        }

        @kya
        public a tableEvenRowBackgroundColor(@m92 int i) {
            this.e = i;
            return this;
        }

        @kya
        public a tableHeaderRowBackgroundColor(@m92 int i) {
            this.f = i;
            return this;
        }

        @kya
        public a tableOddRowBackgroundColor(@m92 int i) {
            this.d = i;
            return this;
        }
    }

    public d(@kya a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f;
    }

    @kya
    public static a buildWithDefaults(@kya Context context) {
        e64 e64VarCreate = e64.create(context);
        return emptyBuilder().tableCellPadding(e64VarCreate.toPx(4)).tableBorderWidth(e64VarCreate.toPx(1));
    }

    @kya
    public static d create(@kya Context context) {
        return buildWithDefaults(context).build();
    }

    @kya
    public static a emptyBuilder() {
        return new a();
    }

    public void applyTableBorderStyle(@kya Paint paint) {
        int iApplyAlpha = this.b;
        if (iApplyAlpha == 0) {
            iApplyAlpha = db2.applyAlpha(paint.getColor(), 75);
        }
        paint.setColor(iApplyAlpha);
        paint.setStyle(Paint.Style.FILL);
    }

    public void applyTableEvenRowStyle(@kya Paint paint) {
        paint.setColor(this.e);
        paint.setStyle(Paint.Style.FILL);
    }

    public void applyTableHeaderRowStyle(@kya Paint paint) {
        paint.setColor(this.f);
        paint.setStyle(Paint.Style.FILL);
    }

    public void applyTableOddRowStyle(@kya Paint paint) {
        int iApplyAlpha = this.d;
        if (iApplyAlpha == 0) {
            iApplyAlpha = db2.applyAlpha(paint.getColor(), 22);
        }
        paint.setColor(iApplyAlpha);
        paint.setStyle(Paint.Style.FILL);
    }

    @kya
    public a asBuilder() {
        return new a().tableCellPadding(this.a).tableBorderColor(this.b).tableBorderWidth(this.c).tableOddRowBackgroundColor(this.d).tableEvenRowBackgroundColor(this.e).tableHeaderRowBackgroundColor(this.f);
    }

    public int tableBorderWidth(@kya Paint paint) {
        int i = this.c;
        return i == -1 ? (int) (paint.getStrokeWidth() + 0.5f) : i;
    }

    public int tableCellPadding() {
        return this.a;
    }
}
