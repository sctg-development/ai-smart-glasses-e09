package io.noties.markwon.core.spans;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import defpackage.kya;
import defpackage.lu8;
import defpackage.ph9;

/* JADX INFO: loaded from: classes6.dex */
public class LinkSpan extends URLSpan {
    public final ph9 a;
    public final String b;
    public final lu8 c;

    public LinkSpan(@kya ph9 ph9Var, @kya String str, @kya lu8 lu8Var) {
        super(str);
        this.a = ph9Var;
        this.b = str;
        this.c = lu8Var;
    }

    @kya
    public String getLink() {
        return this.b;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        this.c.resolve(view, this.b);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(@kya TextPaint textPaint) {
        this.a.applyLinkStyle(textPaint);
    }
}
