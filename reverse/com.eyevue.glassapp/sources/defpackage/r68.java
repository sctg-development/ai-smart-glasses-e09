package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import javax.naming.NamingEnumeration;
import javax.naming.NamingException;
import javax.naming.directory.Attribute;
import javax.naming.directory.DirContext;
import javax.naming.directory.InitialDirContext;

/* JADX INFO: loaded from: classes6.dex */
public final class r68 implements ha4.g {

    @i1b
    public static final Throwable a = initJndi();

    @nkh
    public static final class b implements ha4.f {
        public static final Logger b = Logger.getLogger(b.class.getName());
        public static final Pattern c = Pattern.compile("\\s+");
        public static final /* synthetic */ boolean d = false;
        public final c a;

        public b(c cVar) {
            this.a = cVar;
        }

        @nkh
        public static String a(String str) {
            StringBuilder sb = new StringBuilder(str.length());
            int i = 0;
            boolean z = false;
            while (i < str.length()) {
                char cCharAt = str.charAt(i);
                if (z) {
                    if (cCharAt == '\"') {
                        z = false;
                    } else {
                        if (cCharAt == '\\') {
                            i++;
                            cCharAt = str.charAt(i);
                        }
                        sb.append(cCharAt);
                    }
                } else if (cCharAt != ' ') {
                    if (cCharAt == '\"') {
                        z = true;
                    } else {
                        sb.append(cCharAt);
                    }
                }
                i++;
            }
            return sb.toString();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: javax.naming.NamingException */
        @Override // ha4.f
        public List<ha4.h> resolveSrv(String str) throws Exception {
            Logger logger = b;
            Level level = Level.FINER;
            if (logger.isLoggable(level)) {
                logger.log(level, "About to query SRV records for {0}", new Object[]{str});
            }
            List<String> allRecords = this.a.getAllRecords("SRV", "dns:///" + str);
            if (logger.isLoggable(level)) {
                logger.log(level, "Found {0} SRV records", new Object[]{Integer.valueOf(allRecords.size())});
            }
            ArrayList arrayList = new ArrayList(allRecords.size());
            Level level2 = Level.WARNING;
            RuntimeException runtimeException = null;
            for (String str2 : allRecords) {
                try {
                    String[] strArrSplit = c.split(str2, 5);
                    uch.verify(strArrSplit.length == 4, "Bad SRV Record: %s", str2);
                    if (!strArrSplit[3].endsWith(".")) {
                        throw new RuntimeException("Returned SRV host does not end in period: " + strArrSplit[3]);
                    }
                    arrayList.add(new ha4.h(strArrSplit[3], Integer.parseInt(strArrSplit[2])));
                } catch (RuntimeException e) {
                    b.log(level2, "Failed to construct SRV record " + str2, (Throwable) e);
                    if (runtimeException == null) {
                        level2 = Level.FINE;
                        runtimeException = e;
                    }
                }
            }
            if (!arrayList.isEmpty() || runtimeException == null) {
                return Collections.unmodifiableList(arrayList);
            }
            throw runtimeException;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: javax.naming.NamingException */
        @Override // ha4.f
        public List<String> resolveTxt(String str) throws NamingException {
            Logger logger = b;
            Level level = Level.FINER;
            if (logger.isLoggable(level)) {
                logger.log(level, "About to query TXT records for {0}", new Object[]{str});
            }
            List<String> allRecords = this.a.getAllRecords("TXT", "dns:///" + str);
            if (logger.isLoggable(level)) {
                logger.log(level, "Found {0} TXT records", new Object[]{Integer.valueOf(allRecords.size())});
            }
            ArrayList arrayList = new ArrayList(allRecords.size());
            Iterator<String> it = allRecords.iterator();
            while (it.hasNext()) {
                arrayList.add(a(it.next()));
            }
            return Collections.unmodifiableList(arrayList);
        }
    }

    @nkh
    public interface c {
        List<String> getAllRecords(String str, String str2) throws NamingException;
    }

    @i1b
    private static Throwable initJndi() {
        try {
            Class.forName("javax.naming.directory.InitialDirContext");
            Class.forName("com.sun.jndi.dns.DnsContextFactory");
            return null;
        } catch (ClassNotFoundException | Error | RuntimeException e) {
            return e;
        }
    }

    @Override // ha4.g
    @i1b
    public ha4.f newResourceResolver() {
        if (unavailabilityCause() != null) {
            return null;
        }
        return new b(new a());
    }

    @Override // ha4.g
    @i1b
    public Throwable unavailabilityCause() {
        return a;
    }

    @cf7
    @nkh
    @nrf({"all"})
    public static final class a implements c {
        public static final /* synthetic */ boolean a = false;

        private static void checkAvailable() {
            if (r68.a != null) {
                throw new UnsupportedOperationException("JNDI is not currently available", r68.a);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: javax.naming.NamingException */
        private static void closeThenThrow(NamingEnumeration<?> namingEnumeration, NamingException namingException) throws NamingException {
            try {
                namingEnumeration.close();
                throw namingException;
            } catch (NamingException unused) {
                throw namingException;
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: javax.naming.NamingException */
        @Override // r68.c
        public List<String> getAllRecords(String str, String str2) throws NamingException {
            checkAvailable();
            String[] strArr = {str};
            ArrayList arrayList = new ArrayList();
            Hashtable hashtable = new Hashtable();
            hashtable.put("com.sun.jndi.ldap.connect.timeout", "5000");
            hashtable.put("com.sun.jndi.ldap.read.timeout", "5000");
            InitialDirContext initialDirContext = new InitialDirContext(hashtable);
            try {
                NamingEnumeration all = initialDirContext.getAttributes(str2, strArr).getAll();
                while (all.hasMore()) {
                    try {
                        NamingEnumeration all2 = ((Attribute) all.next()).getAll();
                        while (all2.hasMore()) {
                            try {
                                arrayList.add(String.valueOf(all2.next()));
                            } catch (NamingException e) {
                                closeThenThrow((NamingEnumeration<?>) all2, e);
                            }
                        }
                        all2.close();
                    } catch (NamingException e2) {
                        closeThenThrow((NamingEnumeration<?>) all, e2);
                    }
                }
                all.close();
            } catch (NamingException e3) {
                closeThenThrow((DirContext) initialDirContext, e3);
            }
            initialDirContext.close();
            return arrayList;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: javax.naming.NamingException */
        private static void closeThenThrow(DirContext dirContext, NamingException namingException) throws NamingException {
            try {
                dirContext.close();
                throw namingException;
            } catch (NamingException unused) {
                throw namingException;
            }
        }
    }
}
