package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.permissionx.guolindev.R;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class vo3 extends c7d {
    public w8c a;
    public final List<String> b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;
    public final int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vo3(@dza Context context, @dza List<String> list, @dza String str, @dza String str2, @k1b String str3, int i, int i2) {
        super(context, R.style.PermissionXDefaultDialog);
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(list, "permissions");
        t08.checkNotNullParameter(str, ax4.h);
        t08.checkNotNullParameter(str2, "positiveText");
        this.b = list;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = i;
        this.m = i2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:42:0x0123  */
    private final void buildPermissionsLayout() {
        String str;
        HashSet hashSet = new HashSet();
        int i = Build.VERSION.SDK_INT;
        for (String str2 : this.b) {
            if (i < 29) {
                try {
                    Context context = getContext();
                    t08.checkNotNullExpressionValue(context, "context");
                    str = context.getPackageManager().getPermissionInfo(str2, 0).group;
                } catch (PackageManager.NameNotFoundException e) {
                    e.printStackTrace();
                    str = null;
                }
            } else if (i == 29) {
                str = e8c.getPermissionMapOnQ().get(str2);
            } else {
                str = i == 30 ? e8c.getPermissionMapOnR().get(str2) : e8c.getPermissionMapOnR().get(str2);
            }
            if ((e8c.getAllSpecialPermissions().contains(str2) && !hashSet.contains(str2)) || (str != null && !hashSet.contains(str))) {
                LayoutInflater layoutInflater = getLayoutInflater();
                w8c w8cVar = this.a;
                if (w8cVar == null) {
                    t08.throwUninitializedPropertyAccessException("binding");
                }
                x8c x8cVarInflate = x8c.inflate(layoutInflater, w8cVar.e, false);
                t08.checkNotNullExpressionValue(x8cVarInflate, "PermissionxPermissionIte…permissionsLayout, false)");
                switch (str2) {
                    case "android.permission.WRITE_SETTINGS":
                        TextView textView = x8cVarInflate.c;
                        t08.checkNotNullExpressionValue(textView, "itemBinding.permissionText");
                        textView.setText(getContext().getString(R.string.permissionx_write_settings));
                        x8cVarInflate.b.setImageResource(R.drawable.permissionx_ic_setting);
                        break;
                    case "android.permission.MANAGE_EXTERNAL_STORAGE":
                        TextView textView2 = x8cVarInflate.c;
                        t08.checkNotNullExpressionValue(textView2, "itemBinding.permissionText");
                        textView2.setText(getContext().getString(R.string.permissionx_manage_external_storage));
                        x8cVarInflate.b.setImageResource(R.drawable.permissionx_ic_storage);
                        break;
                    case "android.permission.SYSTEM_ALERT_WINDOW":
                        TextView textView3 = x8cVarInflate.c;
                        t08.checkNotNullExpressionValue(textView3, "itemBinding.permissionText");
                        textView3.setText(getContext().getString(R.string.permissionx_system_alert_window));
                        x8cVarInflate.b.setImageResource(R.drawable.permissionx_ic_alert);
                        break;
                    case "android.permission.ACCESS_BACKGROUND_LOCATION":
                        TextView textView4 = x8cVarInflate.c;
                        t08.checkNotNullExpressionValue(textView4, "itemBinding.permissionText");
                        textView4.setText(getContext().getString(R.string.permissionx_access_background_location));
                        x8cVarInflate.b.setImageResource(R.drawable.permissionx_ic_location);
                        break;
                    default:
                        TextView textView5 = x8cVarInflate.c;
                        t08.checkNotNullExpressionValue(textView5, "itemBinding.permissionText");
                        Context context2 = getContext();
                        Context context3 = getContext();
                        t08.checkNotNullExpressionValue(context3, "context");
                        PackageManager packageManager = context3.getPackageManager();
                        t08.checkNotNull(str);
                        textView5.setText(context2.getString(packageManager.getPermissionGroupInfo(str, 0).labelRes));
                        ImageView imageView = x8cVarInflate.b;
                        Context context4 = getContext();
                        t08.checkNotNullExpressionValue(context4, "context");
                        imageView.setImageResource(context4.getPackageManager().getPermissionGroupInfo(str, 0).icon);
                        break;
                }
                if (isDarkTheme()) {
                    int i2 = this.m;
                    if (i2 != -1) {
                        x8cVarInflate.b.setColorFilter(i2, PorterDuff.Mode.SRC_ATOP);
                    }
                } else {
                    int i3 = this.f;
                    if (i3 != -1) {
                        x8cVarInflate.b.setColorFilter(i3, PorterDuff.Mode.SRC_ATOP);
                    }
                }
                w8c w8cVar2 = this.a;
                if (w8cVar2 == null) {
                    t08.throwUninitializedPropertyAccessException("binding");
                }
                w8cVar2.e.addView(x8cVarInflate.getRoot());
                if (str != null) {
                    str2 = str;
                }
                hashSet.add(str2);
            }
        }
    }

    private final boolean isDarkTheme() {
        Context context = getContext();
        t08.checkNotNullExpressionValue(context, "context");
        Resources resources = context.getResources();
        t08.checkNotNullExpressionValue(resources, "context.resources");
        return (resources.getConfiguration().uiMode & 48) == 32;
    }

    private final void setupText() {
        w8c w8cVar = this.a;
        if (w8cVar == null) {
            t08.throwUninitializedPropertyAccessException("binding");
        }
        TextView textView = w8cVar.b;
        t08.checkNotNullExpressionValue(textView, "binding.messageText");
        textView.setText(this.c);
        w8c w8cVar2 = this.a;
        if (w8cVar2 == null) {
            t08.throwUninitializedPropertyAccessException("binding");
        }
        Button button = w8cVar2.f;
        t08.checkNotNullExpressionValue(button, "binding.positiveBtn");
        button.setText(this.d);
        if (this.e != null) {
            w8c w8cVar3 = this.a;
            if (w8cVar3 == null) {
                t08.throwUninitializedPropertyAccessException("binding");
            }
            LinearLayout linearLayout = w8cVar3.d;
            t08.checkNotNullExpressionValue(linearLayout, "binding.negativeLayout");
            linearLayout.setVisibility(0);
            w8c w8cVar4 = this.a;
            if (w8cVar4 == null) {
                t08.throwUninitializedPropertyAccessException("binding");
            }
            Button button2 = w8cVar4.c;
            t08.checkNotNullExpressionValue(button2, "binding.negativeBtn");
            button2.setText(this.e);
        } else {
            w8c w8cVar5 = this.a;
            if (w8cVar5 == null) {
                t08.throwUninitializedPropertyAccessException("binding");
            }
            LinearLayout linearLayout2 = w8cVar5.d;
            t08.checkNotNullExpressionValue(linearLayout2, "binding.negativeLayout");
            linearLayout2.setVisibility(8);
        }
        if (isDarkTheme()) {
            if (this.m != -1) {
                w8c w8cVar6 = this.a;
                if (w8cVar6 == null) {
                    t08.throwUninitializedPropertyAccessException("binding");
                }
                w8cVar6.f.setTextColor(this.m);
                w8c w8cVar7 = this.a;
                if (w8cVar7 == null) {
                    t08.throwUninitializedPropertyAccessException("binding");
                }
                w8cVar7.c.setTextColor(this.m);
                return;
            }
            return;
        }
        if (this.f != -1) {
            w8c w8cVar8 = this.a;
            if (w8cVar8 == null) {
                t08.throwUninitializedPropertyAccessException("binding");
            }
            w8cVar8.f.setTextColor(this.f);
            w8c w8cVar9 = this.a;
            if (w8cVar9 == null) {
                t08.throwUninitializedPropertyAccessException("binding");
            }
            w8cVar9.c.setTextColor(this.f);
        }
    }

    private final void setupWindow() {
        Context context = getContext();
        t08.checkNotNullExpressionValue(context, "context");
        Resources resources = context.getResources();
        t08.checkNotNullExpressionValue(resources, "context.resources");
        int i = resources.getDisplayMetrics().widthPixels;
        Context context2 = getContext();
        t08.checkNotNullExpressionValue(context2, "context");
        Resources resources2 = context2.getResources();
        t08.checkNotNullExpressionValue(resources2, "context.resources");
        if (i < resources2.getDisplayMetrics().heightPixels) {
            Window window = getWindow();
            if (window != null) {
                t08.checkNotNullExpressionValue(window, "it");
                WindowManager.LayoutParams attributes = window.getAttributes();
                window.setGravity(17);
                attributes.width = (int) (((double) i) * 0.86d);
                window.setAttributes(attributes);
                return;
            }
            return;
        }
        Window window2 = getWindow();
        if (window2 != null) {
            t08.checkNotNullExpressionValue(window2, "it");
            WindowManager.LayoutParams attributes2 = window2.getAttributes();
            window2.setGravity(17);
            attributes2.width = (int) (((double) i) * 0.6d);
            window2.setAttributes(attributes2);
        }
    }

    @Override // defpackage.c7d
    @k1b
    public View getNegativeButton() {
        if (this.e == null) {
            return null;
        }
        w8c w8cVar = this.a;
        if (w8cVar == null) {
            t08.throwUninitializedPropertyAccessException("binding");
        }
        return w8cVar.c;
    }

    @Override // defpackage.c7d
    @dza
    public List<String> getPermissionsToRequest() {
        return this.b;
    }

    @Override // defpackage.c7d
    @dza
    public View getPositiveButton() {
        w8c w8cVar = this.a;
        if (w8cVar == null) {
            t08.throwUninitializedPropertyAccessException("binding");
        }
        Button button = w8cVar.f;
        t08.checkNotNullExpressionValue(button, "binding.positiveBtn");
        return button;
    }

    public final boolean isPermissionLayoutEmpty$permissionx_release() {
        w8c w8cVar = this.a;
        if (w8cVar == null) {
            t08.throwUninitializedPropertyAccessException("binding");
        }
        LinearLayout linearLayout = w8cVar.e;
        t08.checkNotNullExpressionValue(linearLayout, "binding.permissionsLayout");
        return linearLayout.getChildCount() == 0;
    }

    @Override // android.app.Dialog
    public void onCreate(@k1b Bundle bundle) {
        super.onCreate(bundle);
        w8c w8cVarInflate = w8c.inflate(getLayoutInflater());
        t08.checkNotNullExpressionValue(w8cVarInflate, "PermissionxDefaultDialog…g.inflate(layoutInflater)");
        this.a = w8cVarInflate;
        if (w8cVarInflate == null) {
            t08.throwUninitializedPropertyAccessException("binding");
        }
        setContentView(w8cVarInflate.getRoot());
        setupText();
        buildPermissionsLayout();
        setupWindow();
    }
}
