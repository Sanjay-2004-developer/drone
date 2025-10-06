package com.apm.insight.p019k;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.apm.insight.C0790i;
import com.apm.insight.entity.C0773b;
import com.apm.insight.p020l.C0820i;
import com.apm.insight.p020l.C0826o;
import com.apm.insight.p020l.C0828q;
import com.apm.insight.runtime.C0845a;
import com.apm.insight.runtime.C0861e;
import com.apm.insight.runtime.C0872p;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;

/* renamed from: com.apm.insight.k.k */
/* loaded from: classes.dex */
public class C0809k {

    /* renamed from: a */
    private static File f1309a = null;

    /* renamed from: b */
    private static boolean f1310b = false;

    /* renamed from: c */
    private static boolean f1311c = false;

    /* renamed from: d */
    private static String f1312d = "exception_modules";

    /* renamed from: e */
    private static String f1313e = "npth";

    /* renamed from: f */
    private static Map<String, String> f1314f;

    /* renamed from: a */
    public static void m1608a(String str) {
        if (f1314f == null) {
            f1314f = new HashMap();
        }
        f1314f.put(str, String.valueOf(System.currentTimeMillis()));
    }

    /* renamed from: a */
    public static void m1609a(boolean z, JSONArray jSONArray) {
        try {
            C0820i.m1674a(new File(C0826o.m1762j(C0790i.m1486g()), "apminsight/configCrash/configFile"), jSONArray, false);
        } catch (IOException unused) {
        }
        try {
            C0820i.m1673a(m1617g(), f1314f);
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: a */
    static boolean m1610a() {
        return f1310b;
    }

    /* renamed from: a */
    static boolean m1611a(boolean z) {
        File m1617g = m1617g();
        try {
            Map<String, String> map = f1314f;
            if (map == null) {
                map = C0820i.m1693e(m1617g);
            }
            f1314f = map;
            if (map == null) {
                f1314f = new HashMap();
                return true;
            }
            if (map.size() < C0773b.m1357c()) {
                return true;
            }
            Iterator<String> it = C0773b.m1358d().iterator();
            while (it.hasNext()) {
                if (!f1314f.containsKey(it.next())) {
                    return true;
                }
            }
            long currentTimeMillis = System.currentTimeMillis();
            boolean z2 = false;
            for (Map.Entry<String, String> entry : f1314f.entrySet()) {
                try {
                    if (currentTimeMillis - Long.decode(entry.getValue()).longValue() > C0861e.m2058e(entry.getKey())) {
                        z2 = true;
                    }
                } catch (Throwable th) {
                    C0828q.m1777a(th);
                }
            }
            C0828q.m1772a((Object) (z2 ? "config should be updated" : "config should not be updated"));
            return z2;
        } catch (Throwable th2) {
            Log.e("npth", NotificationCompat.CATEGORY_ERROR, th2);
            return true;
        }
    }

    /* renamed from: b */
    static boolean m1612b() {
        return f1311c;
    }

    /* renamed from: c */
    static void m1613c() {
        if (f1310b) {
            return;
        }
        f1311c = true;
        File file = new File(C0826o.m1762j(C0790i.m1486g()), "apminsight/configCrash/configFile");
        if (file.exists()) {
            try {
                C0845a.m1938a(new JSONArray(C0820i.m1687c(file)), false);
                f1310b = true;
            } catch (Throwable unused) {
                C0845a.m1938a((JSONArray) null, false);
            }
        }
    }

    /* renamed from: d */
    public static void m1614d() {
        m1613c();
        if (m1611a(false)) {
            C0799a.m1515a();
        }
    }

    /* renamed from: e */
    public static void m1615e() {
        C0872p.m2145b().m2196a(new Runnable() { // from class: com.apm.insight.k.k.1
            @Override // java.lang.Runnable
            public void run() {
                if (C0809k.m1611a(false)) {
                    C0799a.m1515a();
                }
            }
        });
    }

    /* renamed from: f */
    public static void m1616f() {
        Map<String, String> map = f1314f;
        if (map != null) {
            map.clear();
        }
    }

    /* renamed from: g */
    private static File m1617g() {
        if (f1309a == null) {
            f1309a = new File(C0826o.m1762j(C0790i.m1486g()), "apminsight/configCrash/configInvalid");
        }
        return f1309a;
    }
}
