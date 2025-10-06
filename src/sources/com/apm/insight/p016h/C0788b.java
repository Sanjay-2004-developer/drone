package com.apm.insight.p016h;

import com.apm.insight.C0761c;
import com.apm.insight.C0790i;
import com.apm.insight.p020l.C0820i;
import com.apm.insight.p020l.C0828q;
import com.apm.insight.runtime.C0872p;
import com.apm.insight.runtime.C0874r;
import java.io.File;
import java.util.HashMap;

/* renamed from: com.apm.insight.h.b */
/* loaded from: classes.dex */
public class C0788b {

    /* renamed from: a */
    private static HashMap<String, String> f1189a;

    /* renamed from: a */
    public static String m1454a() {
        return C0790i.m1486g().getFilesDir() + "/apminsight/selflib/";
    }

    /* renamed from: a */
    public static String m1455a(String str) {
        return C0790i.m1486g().getFilesDir() + "/apminsight/selflib/lib" + str + ".so";
    }

    /* renamed from: b */
    public static void m1457b(final String str) {
        C0872p.m2145b().m2196a(new Runnable() { // from class: com.apm.insight.h.b.1

            /* renamed from: a */
            boolean f1190a = false;

            @Override // java.lang.Runnable
            public void run() {
                String str2;
                String str3;
                C0788b.m1461d();
                if (C0788b.m1463f(str)) {
                    return;
                }
                C0874r.m2155a("updateSo", str);
                File file = new File(C0788b.m1455a(str));
                file.getParentFile().mkdirs();
                if (file.exists()) {
                    file.delete();
                }
                C0828q.m1773a("doUnpackLibrary: " + str);
                try {
                    str2 = C0789c.m1464a(C0790i.m1486g(), str, file);
                } catch (Throwable th) {
                    C0874r.m2155a("updateSoError", str);
                    C0761c.m1259a().m1267a("NPTH_CATCH", th);
                    str2 = null;
                }
                if (str2 == null) {
                    C0788b.f1189a.put(file.getName(), "1.3.8.nourl-alpha.18");
                    try {
                        C0820i.m1672a(new File(C0788b.m1462e(str)), "1.3.8.nourl-alpha.18", false);
                    } catch (Throwable unused) {
                    }
                    str3 = "updateSoSuccess";
                } else {
                    if (!this.f1190a) {
                        this.f1190a = true;
                        C0874r.m2155a("updateSoPostRetry", str);
                        C0872p.m2145b().m2197a(this, 3000L);
                        return;
                    }
                    str3 = "updateSoFailed";
                }
                C0874r.m2155a(str3, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static void m1461d() {
        if (f1189a != null) {
            return;
        }
        f1189a = new HashMap<>();
        File file = new File(C0790i.m1486g().getFilesDir(), "/apminsight/selflib/");
        String[] list = file.list();
        if (list == null) {
            return;
        }
        for (String str : list) {
            if (str.endsWith(".ver")) {
                try {
                    f1189a.put(str.substring(0, str.length() - 4), C0820i.m1688c(file.getAbsolutePath() + "/" + str));
                } catch (Throwable th) {
                    C0761c.m1259a().m1267a("NPTH_CATCH", th);
                }
            } else if (!str.endsWith(".so")) {
                C0820i.m1680a(new File(file, str));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static String m1462e(String str) {
        return C0790i.m1486g().getFilesDir() + "/apminsight/selflib/" + str + ".ver";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static boolean m1463f(String str) {
        return "1.3.8.nourl-alpha.18".equals(f1189a.get(str)) && new File(m1455a(str)).exists();
    }
}
