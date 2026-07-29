package com.google.android.recaptcha;

import com.google.firebase.analytics.FirebaseAnalytics;
import defpackage.cb8;
import defpackage.dza;
import defpackage.k1b;
import defpackage.kya;
import defpackage.lb8;
import defpackage.oo3;
import defpackage.t08;
import defpackage.wja;

/* JADX INFO: loaded from: classes4.dex */
public final class RecaptchaAction {

    @dza
    public static final Companion Companion = new Companion(null);

    @dza
    @cb8
    public static final RecaptchaAction LOGIN = new RecaptchaAction(FirebaseAnalytics.c.m);

    @dza
    @cb8
    public static final RecaptchaAction SIGNUP = new RecaptchaAction("signup");

    @dza
    private final String action;

    public static final class Companion {
        private Companion() {
        }

        @lb8
        @dza
        public final RecaptchaAction custom(@kya String str) {
            return new RecaptchaAction(str, null);
        }

        public /* synthetic */ Companion(@kya oo3 oo3Var) {
            this();
        }
    }

    private RecaptchaAction(String str) {
        this.action = str;
    }

    @kya
    public static /* synthetic */ RecaptchaAction copy$default(@kya RecaptchaAction recaptchaAction, @kya String str, int i, @kya Object obj) {
        if ((i & 1) != 0) {
            str = recaptchaAction.action;
        }
        return recaptchaAction.copy(str);
    }

    @lb8
    @dza
    public static final RecaptchaAction custom(@kya String str) {
        return Companion.custom(str);
    }

    @dza
    public final String component1() {
        return this.action;
    }

    @dza
    public final RecaptchaAction copy(@kya String str) {
        return new RecaptchaAction(str);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RecaptchaAction) && t08.areEqual(this.action, ((RecaptchaAction) obj).action);
    }

    @dza
    public final String getAction() {
        return this.action;
    }

    public int hashCode() {
        return this.action.hashCode();
    }

    @dza
    public String toString() {
        return "RecaptchaAction(action=" + this.action + wja.d;
    }

    public /* synthetic */ RecaptchaAction(@kya String str, @kya oo3 oo3Var) {
        this(str);
    }
}
