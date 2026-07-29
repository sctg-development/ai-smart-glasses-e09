package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class kk1 implements ek1 {
    public static final Map<String, kk1> g = new HashMap();
    public final al1 e;
    public final ik1 f;

    private kk1(al1 al1Var, ik1 ik1Var) {
        this.e = al1Var;
        this.f = ik1Var;
    }

    public static kk1 getInstance() {
        return getInstance(al1.getInstance(), ik1.getInstance());
    }

    public void clear() {
        this.e.clear();
        this.f.clear();
    }

    public Bitmap getBitmap(@kya String str) {
        if (str != null) {
            return getBitmap(str, null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public byte[] getBytes(@kya String str) {
        if (str != null) {
            return getBytes(str, null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public int getCacheDiskCount() {
        return this.f.getCacheCount();
    }

    public long getCacheDiskSize() {
        return this.f.getCacheSize();
    }

    public int getCacheMemoryCount() {
        return this.e.getCacheCount();
    }

    public Drawable getDrawable(@kya String str) {
        if (str != null) {
            return getDrawable(str, null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public JSONArray getJSONArray(@kya String str) {
        if (str != null) {
            return getJSONArray(str, null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public JSONObject getJSONObject(@kya String str) {
        if (str != null) {
            return getJSONObject(str, null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public <T> T getParcelable(@kya String str, @kya Parcelable.Creator<T> creator) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        if (creator != null) {
            return (T) getParcelable(str, creator, null);
        }
        throw new NullPointerException("Argument 'creator' of type Parcelable.Creator<T> (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public Object getSerializable(@kya String str) {
        if (str != null) {
            return getSerializable(str, null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public String getString(@kya String str) {
        if (str != null) {
            return getString(str, null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void put(@kya String str, byte[] bArr) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        put(str, bArr, -1);
    }

    public void remove(@kya String str) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        this.e.remove(str);
        this.f.remove(str);
    }

    public static kk1 getInstance(@kya al1 al1Var, @kya ik1 ik1Var) {
        if (al1Var == null) {
            throw new NullPointerException("Argument 'cacheMemoryUtils' of type CacheMemoryUtils (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        if (ik1Var == null) {
            throw new NullPointerException("Argument 'cacheDiskUtils' of type CacheDiskUtils (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        String str = ik1Var.toString() + j43.m + al1Var.toString();
        Map<String, kk1> map = g;
        kk1 kk1Var = map.get(str);
        if (kk1Var == null) {
            synchronized (kk1.class) {
                try {
                    kk1Var = map.get(str);
                    if (kk1Var == null) {
                        kk1Var = new kk1(al1Var, ik1Var);
                        map.put(str, kk1Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return kk1Var;
    }

    public Bitmap getBitmap(@kya String str, Bitmap bitmap) {
        if (str != null) {
            Bitmap bitmap2 = (Bitmap) this.e.get(str);
            if (bitmap2 != null) {
                return bitmap2;
            }
            Bitmap bitmap3 = this.f.getBitmap(str);
            if (bitmap3 == null) {
                return bitmap;
            }
            this.e.put(str, bitmap3);
            return bitmap3;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public byte[] getBytes(@kya String str, byte[] bArr) {
        if (str != null) {
            byte[] bArr2 = (byte[]) this.e.get(str);
            if (bArr2 != null) {
                return bArr2;
            }
            byte[] bytes = this.f.getBytes(str);
            if (bytes == null) {
                return bArr;
            }
            this.e.put(str, bytes);
            return bytes;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public Drawable getDrawable(@kya String str, Drawable drawable) {
        if (str != null) {
            Drawable drawable2 = (Drawable) this.e.get(str);
            if (drawable2 != null) {
                return drawable2;
            }
            Drawable drawable3 = this.f.getDrawable(str);
            if (drawable3 == null) {
                return drawable;
            }
            this.e.put(str, drawable3);
            return drawable3;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public JSONArray getJSONArray(@kya String str, JSONArray jSONArray) {
        if (str != null) {
            JSONArray jSONArray2 = (JSONArray) this.e.get(str);
            if (jSONArray2 != null) {
                return jSONArray2;
            }
            JSONArray jSONArray3 = this.f.getJSONArray(str);
            if (jSONArray3 == null) {
                return jSONArray;
            }
            this.e.put(str, jSONArray3);
            return jSONArray3;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public JSONObject getJSONObject(@kya String str, JSONObject jSONObject) {
        if (str != null) {
            JSONObject jSONObject2 = (JSONObject) this.e.get(str);
            if (jSONObject2 != null) {
                return jSONObject2;
            }
            JSONObject jSONObject3 = this.f.getJSONObject(str);
            if (jSONObject3 == null) {
                return jSONObject;
            }
            this.e.put(str, jSONObject3);
            return jSONObject3;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public Object getSerializable(@kya String str, Object obj) {
        if (str != null) {
            Object obj2 = this.e.get(str);
            if (obj2 != null) {
                return obj2;
            }
            Object serializable = this.f.getSerializable(str);
            if (serializable == null) {
                return obj;
            }
            this.e.put(str, serializable);
            return serializable;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public String getString(@kya String str, String str2) {
        if (str != null) {
            String str3 = (String) this.e.get(str);
            if (str3 != null) {
                return str3;
            }
            String string = this.f.getString(str);
            if (string == null) {
                return str2;
            }
            this.e.put(str, string);
            return string;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void put(@kya String str, byte[] bArr, int i) {
        if (str != null) {
            this.e.put(str, bArr, i);
            this.f.put(str, bArr, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public <T> T getParcelable(@kya String str, @kya Parcelable.Creator<T> creator, T t) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        if (creator != null) {
            T t2 = (T) this.e.get(str);
            if (t2 != null) {
                return t2;
            }
            T t3 = (T) this.f.getParcelable(str, creator);
            if (t3 == null) {
                return t;
            }
            this.e.put(str, t3);
            return t3;
        }
        throw new NullPointerException("Argument 'creator' of type Parcelable.Creator<T> (#1 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void put(@kya String str, String str2) {
        if (str != null) {
            put(str, str2, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void put(@kya String str, String str2, int i) {
        if (str != null) {
            this.e.put(str, str2, i);
            this.f.put(str, str2, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void put(@kya String str, JSONObject jSONObject) {
        if (str != null) {
            put(str, jSONObject, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void put(@kya String str, JSONObject jSONObject, int i) {
        if (str != null) {
            this.e.put(str, jSONObject, i);
            this.f.put(str, jSONObject, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void put(@kya String str, JSONArray jSONArray) {
        if (str != null) {
            put(str, jSONArray, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void put(@kya String str, JSONArray jSONArray, int i) {
        if (str != null) {
            this.e.put(str, jSONArray, i);
            this.f.put(str, jSONArray, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void put(@kya String str, Bitmap bitmap) {
        if (str != null) {
            put(str, bitmap, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void put(@kya String str, Bitmap bitmap, int i) {
        if (str != null) {
            this.e.put(str, bitmap, i);
            this.f.put(str, bitmap, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void put(@kya String str, Drawable drawable) {
        if (str != null) {
            put(str, drawable, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void put(@kya String str, Drawable drawable, int i) {
        if (str != null) {
            this.e.put(str, drawable, i);
            this.f.put(str, drawable, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void put(@kya String str, Parcelable parcelable) {
        if (str != null) {
            put(str, parcelable, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void put(@kya String str, Parcelable parcelable, int i) {
        if (str != null) {
            this.e.put(str, parcelable, i);
            this.f.put(str, parcelable, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void put(@kya String str, Serializable serializable) {
        if (str != null) {
            put(str, serializable, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void put(@kya String str, Serializable serializable, int i) {
        if (str != null) {
            this.e.put(str, serializable, i);
            this.f.put(str, serializable, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }
}
