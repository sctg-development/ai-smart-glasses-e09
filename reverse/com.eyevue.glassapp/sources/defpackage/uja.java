package defpackage;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.Property;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class uja {
    public static final String c = "MotionSpec";
    public final rte<String, vja> a = new rte<>();
    public final rte<String, PropertyValuesHolder[]> b = new rte<>();

    private static void addInfoFromAnimator(@kya uja ujaVar, Animator animator) {
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            ujaVar.setPropertyValues(objectAnimator.getPropertyName(), objectAnimator.getValues());
            ujaVar.setTiming(objectAnimator.getPropertyName(), vja.a(objectAnimator));
        } else {
            throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + animator);
        }
    }

    @kya
    private PropertyValuesHolder[] clonePropertyValuesHolder(@kya PropertyValuesHolder[] propertyValuesHolderArr) {
        PropertyValuesHolder[] propertyValuesHolderArr2 = new PropertyValuesHolder[propertyValuesHolderArr.length];
        for (int i = 0; i < propertyValuesHolderArr.length; i++) {
            propertyValuesHolderArr2[i] = propertyValuesHolderArr[i].clone();
        }
        return propertyValuesHolderArr2;
    }

    @l1b
    public static uja createFromAttribute(@kya Context context, @kya TypedArray typedArray, @rnf int i) {
        int resourceId;
        if (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) {
            return null;
        }
        return createFromResource(context, resourceId);
    }

    @l1b
    public static uja createFromResource(@kya Context context, @cz int i) {
        try {
            Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i);
            if (animatorLoadAnimator instanceof AnimatorSet) {
                return createSpecFromAnimators(((AnimatorSet) animatorLoadAnimator).getChildAnimations());
            }
            if (animatorLoadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(animatorLoadAnimator);
            return createSpecFromAnimators(arrayList);
        } catch (Exception e) {
            Log.w(c, "Can't load animation resource ID #0x" + Integer.toHexString(i), e);
            return null;
        }
    }

    @kya
    private static uja createSpecFromAnimators(@kya List<Animator> list) {
        uja ujaVar = new uja();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            addInfoFromAnimator(ujaVar, list.get(i));
        }
        return ujaVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof uja) {
            return this.a.equals(((uja) obj).a);
        }
        return false;
    }

    @kya
    public <T> ObjectAnimator getAnimator(@kya String str, @kya T t, @kya Property<T, ?> property) {
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(t, getPropertyValues(str));
        objectAnimatorOfPropertyValuesHolder.setProperty(property);
        getTiming(str).apply(objectAnimatorOfPropertyValuesHolder);
        return objectAnimatorOfPropertyValuesHolder;
    }

    @kya
    public PropertyValuesHolder[] getPropertyValues(String str) {
        if (hasPropertyValues(str)) {
            return clonePropertyValuesHolder(this.b.get(str));
        }
        throw new IllegalArgumentException();
    }

    public vja getTiming(String str) {
        if (hasTiming(str)) {
            return this.a.get(str);
        }
        throw new IllegalArgumentException();
    }

    public long getTotalDuration() {
        int size = this.a.size();
        long jMax = 0;
        for (int i = 0; i < size; i++) {
            vja vjaVarValueAt = this.a.valueAt(i);
            jMax = Math.max(jMax, vjaVarValueAt.getDelay() + vjaVarValueAt.getDuration());
        }
        return jMax;
    }

    public boolean hasPropertyValues(String str) {
        return this.b.get(str) != null;
    }

    public boolean hasTiming(String str) {
        return this.a.get(str) != null;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public void setPropertyValues(String str, PropertyValuesHolder[] propertyValuesHolderArr) {
        this.b.put(str, propertyValuesHolderArr);
    }

    public void setTiming(String str, @l1b vja vjaVar) {
        this.a.put(str, vjaVar);
    }

    @kya
    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.a + "}\n";
    }
}
