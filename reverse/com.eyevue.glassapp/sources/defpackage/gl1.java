package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.blankj.utilcode.util.f;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes3.dex */
public class gl1 {
    public static final String g = "cached_content_index.exi";
    public static final int h = 10485760;
    public final HashMap<String, fl1> a;
    public final SparseArray<String> b;
    public final SparseBooleanArray c;
    public final SparseBooleanArray d;
    public c e;

    @l1b
    public c f;

    public static final class a implements c {
        public static final String e = "ExoPlayerCacheIndex";
        public static final int f = 1;
        public static final String g = "id";
        public static final String h = "key";
        public static final String i = "metadata";
        public static final int j = 0;
        public static final int k = 1;
        public static final int l = 2;
        public static final String m = "id = ?";
        public static final String[] n = {"id", "key", "metadata"};
        public static final String o = "(id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)";
        public final jh3 a;
        public final SparseArray<fl1> b = new SparseArray<>();
        public String c;
        public String d;

        public a(jh3 jh3Var) {
            this.a = jh3Var;
        }

        private void addOrUpdateRow(SQLiteDatabase sQLiteDatabase, fl1 fl1Var) throws IOException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            gl1.writeContentMetadata(fl1Var.getMetadata(), new DataOutputStream(byteArrayOutputStream));
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", Integer.valueOf(fl1Var.a));
            contentValues.put("key", fl1Var.b);
            contentValues.put("metadata", byteArray);
            sQLiteDatabase.replaceOrThrow((String) r80.checkNotNull(this.d), null, contentValues);
        }

        public static void delete(jh3 jh3Var, long j2) throws gh3 {
            delete(jh3Var, Long.toHexString(j2));
        }

        private void deleteRow(SQLiteDatabase sQLiteDatabase, int i2) {
            sQLiteDatabase.delete((String) r80.checkNotNull(this.d), "id = ?", new String[]{Integer.toString(i2)});
        }

        private static void dropTable(SQLiteDatabase sQLiteDatabase, String str) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
        }

        private Cursor getCursor() {
            return this.a.getReadableDatabase().query((String) r80.checkNotNull(this.d), n, null, null, null, null, null);
        }

        private static String getTableName(String str) {
            return e + str;
        }

        private void initializeTable(SQLiteDatabase sQLiteDatabase) throws gh3 {
            adh.setVersion(sQLiteDatabase, 1, (String) r80.checkNotNull(this.c), 1);
            dropTable(sQLiteDatabase, (String) r80.checkNotNull(this.d));
            sQLiteDatabase.execSQL("CREATE TABLE " + this.d + f.z + o);
        }

        @Override // gl1.c
        public boolean exists() throws gh3 {
            try {
                return adh.getVersion(this.a.getReadableDatabase(), 1, (String) r80.checkNotNull(this.c)) != -1;
            } catch (SQLException e2) {
                throw new gh3(e2);
            }
        }

        @Override // gl1.c
        public void initialize(long j2) {
            String hexString = Long.toHexString(j2);
            this.c = hexString;
            this.d = getTableName(hexString);
        }

        @Override // gl1.c
        public void load(HashMap<String, fl1> map, SparseArray<String> sparseArray) throws IOException {
            r80.checkState(this.b.size() == 0);
            try {
                if (adh.getVersion(this.a.getReadableDatabase(), 1, (String) r80.checkNotNull(this.c)) != 1) {
                    SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
                    writableDatabase.beginTransactionNonExclusive();
                    try {
                        initializeTable(writableDatabase);
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                Cursor cursor = getCursor();
                while (cursor.moveToNext()) {
                    try {
                        fl1 fl1Var = new fl1(cursor.getInt(0), (String) r80.checkNotNull(cursor.getString(1)), gl1.readContentMetadata(new DataInputStream(new ByteArrayInputStream(cursor.getBlob(2)))));
                        map.put(fl1Var.b, fl1Var);
                        sparseArray.put(fl1Var.a, fl1Var.b);
                    } catch (Throwable th2) {
                        if (cursor != null) {
                            try {
                                cursor.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                }
                cursor.close();
            } catch (SQLiteException e2) {
                map.clear();
                sparseArray.clear();
                throw new gh3(e2);
            }
        }

        @Override // gl1.c
        public void onRemove(fl1 fl1Var, boolean z) {
            if (z) {
                this.b.delete(fl1Var.a);
            } else {
                this.b.put(fl1Var.a, null);
            }
        }

        @Override // gl1.c
        public void onUpdate(fl1 fl1Var) {
            this.b.put(fl1Var.a, fl1Var);
        }

        @Override // gl1.c
        public void storeFully(HashMap<String, fl1> map) throws IOException {
            try {
                SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    initializeTable(writableDatabase);
                    Iterator<fl1> it = map.values().iterator();
                    while (it.hasNext()) {
                        addOrUpdateRow(writableDatabase, it.next());
                    }
                    writableDatabase.setTransactionSuccessful();
                    this.b.clear();
                } finally {
                    writableDatabase.endTransaction();
                }
            } catch (SQLException e2) {
                throw new gh3(e2);
            }
        }

        @Override // gl1.c
        public void storeIncremental(HashMap<String, fl1> map) throws IOException {
            if (this.b.size() == 0) {
                return;
            }
            try {
                SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                for (int i2 = 0; i2 < this.b.size(); i2++) {
                    try {
                        fl1 fl1VarValueAt = this.b.valueAt(i2);
                        if (fl1VarValueAt == null) {
                            deleteRow(writableDatabase, this.b.keyAt(i2));
                        } else {
                            addOrUpdateRow(writableDatabase, fl1VarValueAt);
                        }
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                writableDatabase.setTransactionSuccessful();
                this.b.clear();
                writableDatabase.endTransaction();
            } catch (SQLException e2) {
                throw new gh3(e2);
            }
        }

        @Override // gl1.c
        public void delete() throws gh3 {
            delete(this.a, (String) r80.checkNotNull(this.c));
        }

        private static void delete(jh3 jh3Var, String str) throws gh3 {
            try {
                String tableName = getTableName(str);
                SQLiteDatabase writableDatabase = jh3Var.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    adh.removeVersion(writableDatabase, 1, str);
                    dropTable(writableDatabase, tableName);
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            } catch (SQLException e2) {
                throw new gh3(e2);
            }
        }
    }

    public static class b implements c {
        public static final int h = 2;
        public static final int i = 2;
        public static final int j = 1;
        public final boolean a;

        @l1b
        public final Cipher b;

        @l1b
        public final SecretKeySpec c;

        @l1b
        public final SecureRandom d;
        public final db0 e;
        public boolean f;

        @l1b
        public xqd g;

        public b(File file, @l1b byte[] bArr, boolean z) {
            Cipher cipher;
            SecretKeySpec secretKeySpec;
            r80.checkState((bArr == null && z) ? false : true);
            if (bArr != null) {
                r80.checkArgument(bArr.length == 16);
                try {
                    cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
                    secretKeySpec = new SecretKeySpec(bArr, "AES");
                } catch (NoSuchAlgorithmException | NoSuchPaddingException e) {
                    throw new IllegalStateException(e);
                }
            } else {
                r80.checkArgument(!z);
                cipher = null;
                secretKeySpec = null;
            }
            this.a = z;
            this.b = cipher;
            this.c = secretKeySpec;
            this.d = z ? new SecureRandom() : null;
            this.e = new db0(file);
        }

        private int hashCachedContent(fl1 fl1Var, int i2) {
            int i3;
            int iHashCode;
            int iHashCode2 = (fl1Var.a * 31) + fl1Var.b.hashCode();
            if (i2 < 2) {
                long contentLength = lw2.getContentLength(fl1Var.getMetadata());
                i3 = iHashCode2 * 31;
                iHashCode = (int) (contentLength ^ (contentLength >>> 32));
            } else {
                i3 = iHashCode2 * 31;
                iHashCode = fl1Var.getMetadata().hashCode();
            }
            return i3 + iHashCode;
        }

        private fl1 readCachedContent(int i2, DataInputStream dataInputStream) throws IOException {
            po3 contentMetadata;
            int i3 = dataInputStream.readInt();
            String utf = dataInputStream.readUTF();
            if (i2 < 2) {
                long j2 = dataInputStream.readLong();
                mw2 mw2Var = new mw2();
                mw2.setContentLength(mw2Var, j2);
                contentMetadata = po3.f.copyWithMutationsApplied(mw2Var);
            } else {
                contentMetadata = gl1.readContentMetadata(dataInputStream);
            }
            return new fl1(i3, utf, contentMetadata);
        }

        private boolean readFile(HashMap<String, fl1> map, SparseArray<String> sparseArray) throws Throwable {
            if (!this.e.exists()) {
                return true;
            }
            DataInputStream dataInputStream = null;
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(this.e.openRead());
                DataInputStream dataInputStream2 = new DataInputStream(bufferedInputStream);
                try {
                    int i2 = dataInputStream2.readInt();
                    if (i2 >= 0 && i2 <= 2) {
                        if ((dataInputStream2.readInt() & 1) != 0) {
                            if (this.b == null) {
                                x8h.closeQuietly(dataInputStream2);
                                return false;
                            }
                            byte[] bArr = new byte[16];
                            dataInputStream2.readFully(bArr);
                            try {
                                this.b.init(2, (Key) x8h.castNonNull(this.c), new IvParameterSpec(bArr));
                                dataInputStream2 = new DataInputStream(new CipherInputStream(bufferedInputStream, this.b));
                            } catch (InvalidAlgorithmParameterException e) {
                                e = e;
                                throw new IllegalStateException(e);
                            } catch (InvalidKeyException e2) {
                                e = e2;
                                throw new IllegalStateException(e);
                            }
                        } else if (this.a) {
                            this.f = true;
                        }
                        int i3 = dataInputStream2.readInt();
                        int iHashCachedContent = 0;
                        for (int i4 = 0; i4 < i3; i4++) {
                            fl1 cachedContent = readCachedContent(i2, dataInputStream2);
                            map.put(cachedContent.b, cachedContent);
                            sparseArray.put(cachedContent.a, cachedContent.b);
                            iHashCachedContent += hashCachedContent(cachedContent, i2);
                        }
                        int i5 = dataInputStream2.readInt();
                        boolean z = dataInputStream2.read() == -1;
                        if (i5 == iHashCachedContent && z) {
                            x8h.closeQuietly(dataInputStream2);
                            return true;
                        }
                        x8h.closeQuietly(dataInputStream2);
                        return false;
                    }
                    x8h.closeQuietly(dataInputStream2);
                    return false;
                } catch (IOException unused) {
                    dataInputStream = dataInputStream2;
                    if (dataInputStream != null) {
                        x8h.closeQuietly(dataInputStream);
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    dataInputStream = dataInputStream2;
                    if (dataInputStream != null) {
                        x8h.closeQuietly(dataInputStream);
                    }
                    throw th;
                }
            } catch (IOException unused2) {
            } catch (Throwable th2) {
                th = th2;
            }
        }

        private void writeCachedContent(fl1 fl1Var, DataOutputStream dataOutputStream) throws IOException {
            dataOutputStream.writeInt(fl1Var.a);
            dataOutputStream.writeUTF(fl1Var.b);
            gl1.writeContentMetadata(fl1Var.getMetadata(), dataOutputStream);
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
        private void writeFile(HashMap<String, fl1> map) throws Throwable {
            DataOutputStream dataOutputStream = null;
            try {
                OutputStream outputStreamStartWrite = this.e.startWrite();
                xqd xqdVar = this.g;
                if (xqdVar == null) {
                    this.g = new xqd(outputStreamStartWrite);
                } else {
                    xqdVar.reset(outputStreamStartWrite);
                }
                xqd xqdVar2 = this.g;
                DataOutputStream dataOutputStream2 = new DataOutputStream(xqdVar2);
                try {
                    dataOutputStream2.writeInt(2);
                    int iHashCachedContent = 0;
                    dataOutputStream2.writeInt(this.a ? 1 : 0);
                    if (this.a) {
                        byte[] bArr = new byte[16];
                        ((SecureRandom) x8h.castNonNull(this.d)).nextBytes(bArr);
                        dataOutputStream2.write(bArr);
                        try {
                            ((Cipher) x8h.castNonNull(this.b)).init(1, (Key) x8h.castNonNull(this.c), new IvParameterSpec(bArr));
                            dataOutputStream2.flush();
                            dataOutputStream2 = new DataOutputStream(new CipherOutputStream(xqdVar2, this.b));
                        } catch (InvalidAlgorithmParameterException e) {
                            e = e;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e2) {
                            e = e2;
                            throw new IllegalStateException(e);
                        }
                    }
                    dataOutputStream2.writeInt(map.size());
                    for (fl1 fl1Var : map.values()) {
                        writeCachedContent(fl1Var, dataOutputStream2);
                        iHashCachedContent += hashCachedContent(fl1Var, 2);
                    }
                    dataOutputStream2.writeInt(iHashCachedContent);
                    this.e.endWrite(dataOutputStream2);
                    x8h.closeQuietly(null);
                } catch (Throwable th) {
                    th = th;
                    dataOutputStream = dataOutputStream2;
                    x8h.closeQuietly(dataOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        @Override // gl1.c
        public void delete() {
            this.e.delete();
        }

        @Override // gl1.c
        public boolean exists() {
            return this.e.exists();
        }

        @Override // gl1.c
        public void initialize(long j2) {
        }

        @Override // gl1.c
        public void load(HashMap<String, fl1> map, SparseArray<String> sparseArray) {
            r80.checkState(!this.f);
            if (readFile(map, sparseArray)) {
                return;
            }
            map.clear();
            sparseArray.clear();
            this.e.delete();
        }

        @Override // gl1.c
        public void onRemove(fl1 fl1Var, boolean z) {
            this.f = true;
        }

        @Override // gl1.c
        public void onUpdate(fl1 fl1Var) {
            this.f = true;
        }

        @Override // gl1.c
        public void storeFully(HashMap<String, fl1> map) throws Throwable {
            writeFile(map);
            this.f = false;
        }

        @Override // gl1.c
        public void storeIncremental(HashMap<String, fl1> map) throws Throwable {
            if (this.f) {
                storeFully(map);
            }
        }
    }

    public interface c {
        void delete() throws IOException;

        boolean exists() throws IOException;

        void initialize(long j);

        void load(HashMap<String, fl1> map, SparseArray<String> sparseArray) throws IOException;

        void onRemove(fl1 fl1Var, boolean z);

        void onUpdate(fl1 fl1Var);

        void storeFully(HashMap<String, fl1> map) throws IOException;

        void storeIncremental(HashMap<String, fl1> map) throws IOException;
    }

    public gl1(jh3 jh3Var) {
        this(jh3Var, null, null, false, false);
    }

    private fl1 addNew(String str) {
        int iC = c(this.b);
        fl1 fl1Var = new fl1(iC, str);
        this.a.put(str, fl1Var);
        this.b.put(iC, str);
        this.d.put(iC, true);
        this.e.onUpdate(fl1Var);
        return fl1Var;
    }

    @mkh
    public static int c(SparseArray<String> sparseArray) {
        int size = sparseArray.size();
        int i = 0;
        int iKeyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (iKeyAt >= 0) {
            return iKeyAt;
        }
        while (i < size && i == sparseArray.keyAt(i)) {
            i++;
        }
        return i;
    }

    @ayh
    public static void delete(jh3 jh3Var, long j) throws gh3 {
        a.delete(jh3Var, j);
    }

    public static boolean isIndexFile(String str) {
        return str.startsWith(g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static po3 readContentMetadata(DataInputStream dataInputStream) throws IOException {
        int i = dataInputStream.readInt();
        HashMap map = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            String utf = dataInputStream.readUTF();
            int i3 = dataInputStream.readInt();
            if (i3 < 0) {
                throw new IOException("Invalid value size: " + i3);
            }
            int iMin = Math.min(i3, h);
            byte[] bArrCopyOf = x8h.f;
            int i4 = 0;
            while (i4 != i3) {
                int i5 = i4 + iMin;
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i5);
                dataInputStream.readFully(bArrCopyOf, i4, iMin);
                iMin = Math.min(i3 - i5, h);
                i4 = i5;
            }
            map.put(utf, bArrCopyOf);
        }
        return new po3(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void writeContentMetadata(po3 po3Var, DataOutputStream dataOutputStream) throws IOException {
        Set<Map.Entry<String, byte[]>> setEntrySet = po3Var.entrySet();
        dataOutputStream.writeInt(setEntrySet.size());
        for (Map.Entry<String, byte[]> entry : setEntrySet) {
            dataOutputStream.writeUTF(entry.getKey());
            byte[] value = entry.getValue();
            dataOutputStream.writeInt(value.length);
            dataOutputStream.write(value);
        }
    }

    public void applyContentMetadataMutations(String str, mw2 mw2Var) {
        fl1 orAdd = getOrAdd(str);
        if (orAdd.applyMetadataMutations(mw2Var)) {
            this.e.onUpdate(orAdd);
        }
    }

    public int assignIdForKey(String str) {
        return getOrAdd(str).a;
    }

    @l1b
    public fl1 get(String str) {
        return this.a.get(str);
    }

    public Collection<fl1> getAll() {
        return Collections.unmodifiableCollection(this.a.values());
    }

    public lw2 getContentMetadata(String str) {
        fl1 fl1Var = get(str);
        return fl1Var != null ? fl1Var.getMetadata() : po3.f;
    }

    @l1b
    public String getKeyForId(int i) {
        return this.b.get(i);
    }

    public Set<String> getKeys() {
        return this.a.keySet();
    }

    public fl1 getOrAdd(String str) {
        fl1 fl1Var = this.a.get(str);
        return fl1Var == null ? addNew(str) : fl1Var;
    }

    @ayh
    public void initialize(long j) throws IOException {
        c cVar;
        this.e.initialize(j);
        c cVar2 = this.f;
        if (cVar2 != null) {
            cVar2.initialize(j);
        }
        if (this.e.exists() || (cVar = this.f) == null || !cVar.exists()) {
            this.e.load(this.a, this.b);
        } else {
            this.f.load(this.a, this.b);
            this.e.storeFully(this.a);
        }
        c cVar3 = this.f;
        if (cVar3 != null) {
            cVar3.delete();
            this.f = null;
        }
    }

    public void maybeRemove(String str) {
        fl1 fl1Var = this.a.get(str);
        if (fl1Var != null && fl1Var.isEmpty() && fl1Var.isFullyUnlocked()) {
            this.a.remove(str);
            int i = fl1Var.a;
            boolean z = this.d.get(i);
            this.e.onRemove(fl1Var, z);
            if (z) {
                this.b.remove(i);
                this.d.delete(i);
            } else {
                this.b.put(i, null);
                this.c.put(i, true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void removeEmpty() {
        i3h it = ml7.copyOf((Collection) this.a.keySet()).iterator();
        while (it.hasNext()) {
            maybeRemove((String) it.next());
        }
    }

    @ayh
    public void store() throws IOException {
        this.e.storeIncremental(this.a);
        int size = this.c.size();
        for (int i = 0; i < size; i++) {
            this.b.remove(this.c.keyAt(i));
        }
        this.c.clear();
        this.d.clear();
    }

    public gl1(@l1b jh3 jh3Var, @l1b File file, @l1b byte[] bArr, boolean z, boolean z2) {
        r80.checkState((jh3Var == null && file == null) ? false : true);
        this.a = new HashMap<>();
        this.b = new SparseArray<>();
        this.c = new SparseBooleanArray();
        this.d = new SparseBooleanArray();
        a aVar = jh3Var != null ? new a(jh3Var) : null;
        b bVar = file != null ? new b(new File(file, g), bArr, z) : null;
        if (aVar == null || (bVar != null && z2)) {
            this.e = (c) x8h.castNonNull(bVar);
            this.f = aVar;
        } else {
            this.e = aVar;
            this.f = bVar;
        }
    }
}
