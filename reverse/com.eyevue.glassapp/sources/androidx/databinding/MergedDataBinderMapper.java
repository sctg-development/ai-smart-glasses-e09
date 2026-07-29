package androidx.databinding;

import android.util.Log;
import android.view.View;
import defpackage.fgh;
import defpackage.fpd;
import defpackage.ue3;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
public class MergedDataBinderMapper extends ue3 {
    public static final String d = "MergedDataBinderMapper";
    public Set<Class<? extends ue3>> a = new HashSet();
    public List<ue3> b = new CopyOnWriteArrayList();
    public List<String> c = new CopyOnWriteArrayList();

    private boolean loadFeatures() {
        boolean z = false;
        for (String str : this.c) {
            try {
                Class<?> cls = Class.forName(str);
                if (ue3.class.isAssignableFrom(cls)) {
                    addMapper((ue3) cls.newInstance());
                    this.c.remove(str);
                    z = true;
                }
            } catch (ClassNotFoundException unused) {
            } catch (IllegalAccessException e) {
                Log.e(d, "unable to add feature mapper for " + str, e);
            } catch (InstantiationException e2) {
                Log.e(d, "unable to add feature mapper for " + str, e2);
            }
        }
        return z;
    }

    public void a(String str) {
        this.c.add(str + ".DataBinderMapperImpl");
    }

    public void addMapper(ue3 ue3Var) {
        if (this.a.add((Class<? extends ue3>) ue3Var.getClass())) {
            this.b.add(ue3Var);
            Iterator<ue3> it = ue3Var.collectDependencies().iterator();
            while (it.hasNext()) {
                addMapper(it.next());
            }
        }
    }

    @Override // defpackage.ue3
    public String convertBrIdToString(int i) {
        Iterator<ue3> it = this.b.iterator();
        while (it.hasNext()) {
            String strConvertBrIdToString = it.next().convertBrIdToString(i);
            if (strConvertBrIdToString != null) {
                return strConvertBrIdToString;
            }
        }
        if (loadFeatures()) {
            return convertBrIdToString(i);
        }
        return null;
    }

    @Override // defpackage.ue3
    public fgh getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        Iterator<ue3> it = this.b.iterator();
        while (it.hasNext()) {
            fgh dataBinder = it.next().getDataBinder(dataBindingComponent, view, i);
            if (dataBinder != null) {
                return dataBinder;
            }
        }
        if (loadFeatures()) {
            return getDataBinder(dataBindingComponent, view, i);
        }
        return null;
    }

    @Override // defpackage.ue3
    public int getLayoutId(String str) {
        Iterator<ue3> it = this.b.iterator();
        while (it.hasNext()) {
            int layoutId = it.next().getLayoutId(str);
            if (layoutId != 0) {
                return layoutId;
            }
        }
        if (loadFeatures()) {
            return getLayoutId(str);
        }
        return 0;
    }

    @Override // defpackage.ue3
    public fgh getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        Iterator<ue3> it = this.b.iterator();
        while (it.hasNext()) {
            fgh dataBinder = it.next().getDataBinder(dataBindingComponent, viewArr, i);
            if (dataBinder != null) {
                return dataBinder;
            }
        }
        if (loadFeatures()) {
            return getDataBinder(dataBindingComponent, viewArr, i);
        }
        return null;
    }
}
