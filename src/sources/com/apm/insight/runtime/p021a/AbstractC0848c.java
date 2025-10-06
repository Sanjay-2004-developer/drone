package com.apm.insight.runtime.p021a;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import com.apm.insight.AttachUserData;
import com.apm.insight.C0790i;
import com.apm.insight.CrashType;
import com.apm.insight.ICommonParams;
import com.apm.insight.entity.C0772a;
import com.apm.insight.p020l.C0812a;
import com.apm.insight.p020l.C0819h;
import com.apm.insight.p020l.C0833v;
import com.apm.insight.p020l.C0834w;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.apm.insight.runtime.a.c */
/* loaded from: classes.dex */
public abstract class AbstractC0848c {

    /* renamed from: a */
    protected CrashType f1434a;

    /* renamed from: b */
    protected Context f1435b;

    /* renamed from: c */
    protected ICommonParams f1436c = C0790i.m1466a().m2049c();

    /* renamed from: d */
    protected C0847b f1437d;

    /* renamed from: e */
    protected C0849d f1438e;

    /* renamed from: com.apm.insight.runtime.a.c$a */
    public interface a {
        /* renamed from: a */
        C0772a mo1425a(int i2, C0772a c0772a);

        /* renamed from: a */
        C0772a mo1426a(int i2, C0772a c0772a, boolean z);

        /* renamed from: a */
        void mo1427a(Throwable th);
    }

    AbstractC0848c(CrashType crashType, Context context, C0847b c0847b, C0849d c0849d) {
        this.f1434a = crashType;
        this.f1435b = context;
        this.f1437d = c0847b;
        this.f1438e = c0849d;
    }

    /* renamed from: i */
    private void m2010i(C0772a c0772a) {
        List<AttachUserData> m1142a = C0790i.m1476b().m1142a(this.f1434a);
        HashMap hashMap = new HashMap();
        JSONObject optJSONObject = c0772a.m1343h().optJSONObject("custom");
        if (optJSONObject == null) {
            optJSONObject = new JSONObject();
            c0772a.m1329a("custom", optJSONObject);
        }
        if (m1142a != null) {
            for (int i2 = 0; i2 < m1142a.size(); i2++) {
                try {
                    AttachUserData attachUserData = m1142a.get(i2);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    C0772a.m1313a(optJSONObject, attachUserData.getUserData(this.f1434a));
                    hashMap.put("custom_cost_" + attachUserData.getClass().getName() + "_" + hashMap.size(), Long.valueOf(SystemClock.uptimeMillis() - uptimeMillis));
                } catch (Throwable th) {
                    C0772a.m1312a(optJSONObject, th);
                }
            }
        }
        try {
            optJSONObject.put("fd_count", C0819h.m1662a());
        } catch (Throwable unused) {
        }
        List<AttachUserData> m1149b = C0790i.m1476b().m1149b(this.f1434a);
        if (m1149b != null) {
            JSONObject optJSONObject2 = c0772a.m1343h().optJSONObject("custom_long");
            if (optJSONObject2 == null) {
                optJSONObject2 = new JSONObject();
                c0772a.m1329a("custom_long", optJSONObject2);
            }
            for (int i3 = 0; i3 < m1149b.size(); i3++) {
                try {
                    AttachUserData attachUserData2 = m1149b.get(i3);
                    long uptimeMillis2 = SystemClock.uptimeMillis();
                    C0772a.m1313a(optJSONObject2, attachUserData2.getUserData(this.f1434a));
                    hashMap.put("custom_cost_" + attachUserData2.getClass().getName() + "_" + hashMap.size(), Long.valueOf(SystemClock.uptimeMillis() - uptimeMillis2));
                } catch (Throwable th2) {
                    C0772a.m1312a(optJSONObject2, th2);
                }
            }
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            try {
                optJSONObject.put((String) entry.getKey(), entry.getValue());
            } catch (Throwable unused2) {
            }
        }
    }

    /* renamed from: a */
    public C0772a mo2011a(int i2, C0772a c0772a) {
        if (c0772a == null) {
            c0772a = new C0772a();
        }
        if (i2 == 0) {
            m2014b(c0772a);
        } else if (i2 == 1) {
            m2015c(c0772a);
            m2010i(c0772a);
        } else if (i2 == 2) {
            m2019e(c0772a);
        } else if (i2 == 4) {
            m2020f(c0772a);
        } else if (i2 == 5) {
            m2017d(c0772a);
        }
        return c0772a;
    }

    /* renamed from: a */
    public C0772a mo1953a(C0772a c0772a) {
        return c0772a;
    }

    /* renamed from: a */
    public C0772a m2012a(C0772a c0772a, a aVar, boolean z) {
        if (c0772a == null) {
            c0772a = new C0772a();
        }
        C0772a c0772a2 = c0772a;
        for (int i2 = 0; i2 < mo2013b(); i2++) {
            long uptimeMillis = SystemClock.uptimeMillis();
            if (aVar != null) {
                try {
                    c0772a2 = aVar.mo1425a(i2, c0772a2);
                } catch (Throwable th) {
                    aVar.mo1427a(th);
                }
            }
            try {
                c0772a2 = mo2011a(i2, c0772a2);
            } catch (Throwable th2) {
                if (aVar != null) {
                    aVar.mo1427a(th2);
                }
            }
            if (aVar != null) {
                try {
                    boolean z2 = true;
                    if (i2 != mo2013b() - 1) {
                        z2 = false;
                    }
                    c0772a2 = aVar.mo1426a(i2, c0772a2, z2);
                } catch (Throwable th3) {
                    aVar.mo1427a(th3);
                }
                if (z) {
                    if (i2 != 0) {
                        c0772a.m1337c(c0772a2.m1343h());
                    } else {
                        c0772a = c0772a2;
                    }
                    c0772a2 = new C0772a();
                }
            }
            c0772a.m1331b("step_cost_" + i2, String.valueOf(SystemClock.uptimeMillis() - uptimeMillis));
        }
        return mo1953a(c0772a);
    }

    /* renamed from: a */
    protected boolean mo1954a() {
        return false;
    }

    /* renamed from: b */
    public int mo2013b() {
        return 6;
    }

    /* renamed from: b */
    public C0772a m2014b(C0772a c0772a) {
        c0772a.m1320a(C0790i.m1495p(), C0790i.m1496q());
        if (C0790i.m1492m()) {
            c0772a.m1329a("is_mp", (Object) 1);
        }
        try {
            c0772a.m1327a(this.f1436c.getPluginInfo());
        } catch (Throwable th) {
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("Data fetch failed since source misstake:\n" + C0833v.m1805a(th), 0);
                c0772a.m1327a(hashMap);
            } catch (Throwable unused) {
            }
        }
        c0772a.m1332b(C0790i.m1494o());
        c0772a.m1329a("process_name", C0812a.m1632c(C0790i.m1486g()));
        return c0772a;
    }

    /* renamed from: c */
    public C0772a m2015c(C0772a c0772a) {
        C0847b c0847b;
        if (!C0812a.m1631b(C0790i.m1486g())) {
            c0772a.m1329a("remote_process", (Object) 1);
        }
        c0772a.m1329a("pid", Integer.valueOf(Process.myPid()));
        c0772a.m1321a(C0790i.m1489j());
        if (mo2016c() && (c0847b = this.f1437d) != null) {
            c0772a.m1323a(c0847b);
        }
        try {
            c0772a.m1326a(this.f1436c.getPatchInfo());
        } catch (Throwable th) {
            try {
                c0772a.m1326a(Arrays.asList("Data fetch failed since source misstake:\n" + C0833v.m1805a(th)));
            } catch (Throwable unused) {
            }
        }
        String m1490k = C0790i.m1490k();
        if (m1490k != null) {
            c0772a.m1329a("business", (Object) m1490k);
        }
        c0772a.m1329a("is_background", Boolean.valueOf(!C0812a.m1629a(this.f1435b)));
        return c0772a;
    }

    /* renamed from: c */
    protected boolean mo2016c() {
        return true;
    }

    /* renamed from: d */
    public C0772a m2017d(C0772a c0772a) {
        if (mo2018d()) {
            c0772a.m1333b(C0834w.m1830a(this.f1435b));
        }
        return c0772a;
    }

    /* renamed from: d */
    protected boolean mo2018d() {
        return true;
    }

    /* renamed from: e */
    public C0772a m2019e(C0772a c0772a) {
        C0849d c0849d = this.f1438e;
        c0772a.m1329a("battery", Integer.valueOf(c0849d == null ? 0 : c0849d.m2026a()));
        c0772a.m1335c(C0790i.m1476b().m1143a());
        return c0772a;
    }

    /* renamed from: f */
    public C0772a m2020f(C0772a c0772a) {
        if (mo1954a()) {
            mo2022h(c0772a);
        }
        return c0772a;
    }

    /* renamed from: g */
    void m2021g(C0772a c0772a) {
    }

    /* renamed from: h */
    protected void mo2022h(C0772a c0772a) {
    }
}
