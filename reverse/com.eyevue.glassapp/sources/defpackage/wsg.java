package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class wsg {

    @nrf({"ActionValue"})
    public static final String i = "androidx.browser.trusted.EXTRA_SPLASH_SCREEN_PARAMS";

    @nrf({"ActionValue"})
    public static final String j = "android.support.customtabs.extra.ADDITIONAL_TRUSTED_ORIGINS";
    public static final String k = "androidx.browser.trusted.extra.SHARE_TARGET";
    public static final String l = "androidx.browser.trusted.extra.SHARE_DATA";
    public static final String m = "androidx.browser.trusted.extra.DISPLAY_MODE";
    public static final String n = "androidx.browser.trusted.extra.SCREEN_ORIENTATION";

    @kya
    public final Uri a;

    @l1b
    public List<String> c;

    @l1b
    public Bundle d;

    @l1b
    public iqe e;

    @l1b
    public jqe f;

    @kya
    public final cd3.a b = new cd3.a();

    @kya
    public usg g = new usg.a();
    public int h = 0;

    public wsg(@kya Uri uri) {
        this.a = uri;
    }

    @kya
    public vsg build(@kya fd3 fd3Var) {
        if (fd3Var == null) {
            throw new NullPointerException("CustomTabsSession is required for launching a TWA");
        }
        this.b.setSession(fd3Var);
        Intent intent = this.b.build().a;
        intent.setData(this.a);
        intent.putExtra(zsg.a, true);
        if (this.c != null) {
            intent.putExtra(j, new ArrayList(this.c));
        }
        Bundle bundle = this.d;
        if (bundle != null) {
            intent.putExtra(i, bundle);
        }
        List<Uri> listEmptyList = Collections.emptyList();
        jqe jqeVar = this.f;
        if (jqeVar != null && this.e != null) {
            intent.putExtra(k, jqeVar.toBundle());
            intent.putExtra(l, this.e.toBundle());
            List<Uri> list = this.e.c;
            if (list != null) {
                listEmptyList = list;
            }
        }
        intent.putExtra(m, this.g.toBundle());
        intent.putExtra(n, this.h);
        return new vsg(intent, listEmptyList);
    }

    @kya
    public cd3 buildCustomTabsIntent() {
        return this.b.build();
    }

    @kya
    public usg getDisplayMode() {
        return this.g;
    }

    @kya
    public Uri getUri() {
        return this.a;
    }

    @kya
    public wsg setAdditionalTrustedOrigins(@kya List<String> list) {
        this.c = list;
        return this;
    }

    @kya
    public wsg setColorScheme(int i2) {
        this.b.setColorScheme(i2);
        return this;
    }

    @kya
    public wsg setColorSchemeParams(int i2, @kya zc3 zc3Var) {
        this.b.setColorSchemeParams(i2, zc3Var);
        return this;
    }

    @kya
    public wsg setDefaultColorSchemeParams(@kya zc3 zc3Var) {
        this.b.setDefaultColorSchemeParams(zc3Var);
        return this;
    }

    @kya
    public wsg setDisplayMode(@kya usg usgVar) {
        this.g = usgVar;
        return this;
    }

    @kya
    public wsg setNavigationBarColor(@m92 int i2) {
        this.b.setNavigationBarColor(i2);
        return this;
    }

    @kya
    public wsg setNavigationBarDividerColor(@m92 int i2) {
        this.b.setNavigationBarDividerColor(i2);
        return this;
    }

    @kya
    public wsg setScreenOrientation(int i2) {
        this.h = i2;
        return this;
    }

    @kya
    public wsg setShareParams(@kya jqe jqeVar, @kya iqe iqeVar) {
        this.f = jqeVar;
        this.e = iqeVar;
        return this;
    }

    @kya
    public wsg setSplashScreenParams(@kya Bundle bundle) {
        this.d = bundle;
        return this;
    }

    @kya
    public wsg setToolbarColor(@m92 int i2) {
        this.b.setToolbarColor(i2);
        return this;
    }
}
