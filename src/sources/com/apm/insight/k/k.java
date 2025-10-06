package com.apm.insight.k;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.apm.insight.l.o;
import com.apm.insight.l.q;
import com.apm.insight.runtime.p;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;

/* loaded from: classes.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    private static File f1146a = null;

    /* renamed from: b, reason: collision with root package name */
    private static boolean f1147b = false;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f1148c = false;

    /* renamed from: d, reason: collision with root package name */
    private static String f1149d = "exception_modules";

    /* renamed from: e, reason: collision with root package name */
    private static String f1150e = "npth";

    /* renamed from: f, reason: collision with root package name */
    private static Map<String, String> f1151f;

    public static void a(String str) {
        if (f1151f == null) {
            f1151f = new HashMap();
        }
        f1151f.put(str, String.valueOf(System.currentTimeMillis()));
    }

    public static void a(boolean z, JSONArray jSONArray) {
        try {
            com.apm.insight.l.i.a(new File(o.j(com.apm.insight.i.g()), "apminsight/configCrash/configFile"), jSONArray, false);
        } catch (IOException unused) {
        }
        try {
            com.apm.insight.l.i.a(g(), f1151f);
        } catch (Throwable unused2) {
        }
    }

    static boolean a() {
        return f1147b;
    }

    static boolean a(boolean z) {
        File g2 = g();
        try {
            Map<String, String> map = f1151f;
            if (map == null) {
                map = com.apm.insight.l.i.e(g2);
            }
            f1151f = map;
            if (map == null) {
                f1151f = new HashMap();
                return true;
            }
            if (map.size() < com.apm.insight.entity.b.c()) {
                return true;
            }
            Iterator<String> it = com.apm.insight.entity.b.d().iterator();
            while (it.hasNext()) {
                if (!f1151f.containsKey(it.next())) {
                    return true;
                }
            }
            long currentTimeMillis = System.currentTimeMillis();
            boolean z2 = false;
            for (Map.Entry<String, String> entry : f1151f.entrySet()) {
                try {
                    if (currentTimeMillis - Long.decode(entry.getValue()).longValue() > com.apm.insight.runtime.e.e(entry.getKey())) {
                        z2 = true;
                    }
                } catch (Throwable th) {
                    q.a(th);
                }
            }
            q.a((Object) (z2 ? "config should be updated" : "config should not be updated"));
            return z2;
        } catch (Throwable th2) {
            Log.e("npth", NotificationCompat.CATEGORY_ERROR, th2);
            return true;
        }
    }

    static boolean b() {
        return f1148c;
    }

    static void c() {
        if (f1147b) {
            return;
        }
        f1148c = true;
        File file = new File(o.j(com.apm.insight.i.g()), "apminsight/configCrash/configFile");
        if (file.exists()) {
            try {
                com.apm.insight.runtime.a.a(new JSONArray(com.apm.insight.l.i.c(file)), false);
                f1147b = true;
            } catch (Throwable unused) {
                com.apm.insight.runtime.a.a((JSONArray) null, false);
            }
        }
    }

    public static void d() {
        c();
        if (a(false)) {
            a.a();
        }
    }

    public static void e() {
        p.b().a(new Runnable() { // from class: com.apm.insight.k.k.1
            @Override // java.lang.Runnable
            public void run() {
                if (k.a(false)) {
                    a.a();
                }
            }
        });
    }

    public static void f() {
        Map<String, String> map = f1151f;
        if (map != null) {
            map.clear();
        }
    }

    private static File g() {
        if (f1146a == null) {
            f1146a = new File(o.j(com.apm.insight.i.g()), "apminsight/configCrash/configInvalid");
        }
        return f1146a;
    }
}
