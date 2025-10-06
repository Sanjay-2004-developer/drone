package com.apm.insight.runtime.p021a;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import com.apm.insight.C0790i;
import com.apm.insight.p020l.C0813b;
import com.ironsource.sdk.constants.C7198a;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.apm.insight.runtime.a.b */
/* loaded from: classes.dex */
public class C0847b {

    /* renamed from: a */
    private static boolean f1402a = true;

    /* renamed from: b */
    private static boolean f1403b = false;

    /* renamed from: c */
    private static boolean f1404c = false;

    /* renamed from: d */
    private static int f1405d = 1;

    /* renamed from: e */
    private static boolean f1406e = false;

    /* renamed from: f */
    private static long f1407f = -1;

    /* renamed from: z */
    private static volatile C0847b f1408z;

    /* renamed from: B */
    private int f1410B;

    /* renamed from: g */
    private Application f1411g;

    /* renamed from: h */
    private Context f1412h;

    /* renamed from: n */
    private String f1418n;

    /* renamed from: o */
    private long f1419o;

    /* renamed from: p */
    private String f1420p;

    /* renamed from: q */
    private long f1421q;

    /* renamed from: r */
    private String f1422r;

    /* renamed from: s */
    private long f1423s;

    /* renamed from: t */
    private String f1424t;

    /* renamed from: u */
    private long f1425u;

    /* renamed from: v */
    private String f1426v;

    /* renamed from: w */
    private long f1427w;

    /* renamed from: i */
    private List<String> f1413i = new ArrayList();

    /* renamed from: j */
    private List<Long> f1414j = new ArrayList();

    /* renamed from: k */
    private List<String> f1415k = new ArrayList();

    /* renamed from: l */
    private List<Long> f1416l = new ArrayList();

    /* renamed from: m */
    private LinkedList<a> f1417m = new LinkedList<>();

    /* renamed from: x */
    private boolean f1428x = false;

    /* renamed from: y */
    private long f1429y = -1;

    /* renamed from: A */
    private int f1409A = 50;

    /* renamed from: com.apm.insight.runtime.a.b$a */
    private static class a {

        /* renamed from: a */
        String f1431a;

        /* renamed from: b */
        String f1432b;

        /* renamed from: c */
        long f1433c;

        a(String str, String str2, long j2) {
            this.f1432b = str2;
            this.f1433c = j2;
            this.f1431a = str;
        }

        public String toString() {
            return C0813b.m1637a().format(new Date(this.f1433c)) + " : " + this.f1431a + ' ' + this.f1432b;
        }
    }

    private C0847b(Application application) {
        this.f1412h = application;
        this.f1411g = application;
        try {
            m1997m();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private a m1959a(String str, String str2, long j2) {
        a aVar;
        if (this.f1417m.size() >= this.f1409A) {
            aVar = this.f1417m.poll();
            if (aVar != null) {
                this.f1417m.add(aVar);
            }
        } else {
            aVar = null;
        }
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a(str, str2, j2);
        this.f1417m.add(aVar2);
        return aVar2;
    }

    /* renamed from: a */
    private JSONObject m1962a(String str, long j2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", str);
            jSONObject.put("time", j2);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* renamed from: a */
    public static void m1963a() {
        f1406e = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m1965a(String str, long j2, String str2) {
        try {
            a m1959a = m1959a(str, str2, j2);
            m1959a.f1432b = str2;
            m1959a.f1431a = str;
            m1959a.f1433c = j2;
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public static int m1968b() {
        int i2 = f1405d;
        return i2 == 1 ? f1406e ? 2 : 1 : i2;
    }

    /* renamed from: c */
    public static long m1973c() {
        return f1407f;
    }

    /* renamed from: d */
    public static C0847b m1979d() {
        if (f1408z == null) {
            synchronized (C0847b.class) {
                if (f1408z == null) {
                    f1408z = new C0847b(C0790i.m1487h());
                }
            }
        }
        return f1408z;
    }

    /* renamed from: g */
    static /* synthetic */ int m1987g(C0847b c0847b) {
        int i2 = c0847b.f1410B;
        c0847b.f1410B = i2 + 1;
        return i2;
    }

    /* renamed from: l */
    static /* synthetic */ int m1994l(C0847b c0847b) {
        int i2 = c0847b.f1410B;
        c0847b.f1410B = i2 - 1;
        return i2;
    }

    /* renamed from: m */
    private void m1997m() {
        if (this.f1411g != null) {
            this.f1411g.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.apm.insight.runtime.a.b.1
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityCreated(Activity activity, Bundle bundle) {
                    C0847b.this.f1418n = activity.getClass().getName();
                    C0847b.this.f1419o = System.currentTimeMillis();
                    boolean unused = C0847b.f1403b = bundle != null;
                    boolean unused2 = C0847b.f1404c = true;
                    C0847b.this.f1413i.add(C0847b.this.f1418n);
                    C0847b.this.f1414j.add(Long.valueOf(C0847b.this.f1419o));
                    C0847b c0847b = C0847b.this;
                    c0847b.m1965a(c0847b.f1418n, C0847b.this.f1419o, "onCreate");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityDestroyed(Activity activity) {
                    String name = activity.getClass().getName();
                    int indexOf = C0847b.this.f1413i.indexOf(name);
                    if (indexOf > -1 && indexOf < C0847b.this.f1413i.size()) {
                        C0847b.this.f1413i.remove(indexOf);
                        C0847b.this.f1414j.remove(indexOf);
                    }
                    C0847b.this.f1415k.add(name);
                    long currentTimeMillis = System.currentTimeMillis();
                    C0847b.this.f1416l.add(Long.valueOf(currentTimeMillis));
                    C0847b.this.m1965a(name, currentTimeMillis, "onDestroy");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityPaused(Activity activity) {
                    C0847b.this.f1424t = activity.getClass().getName();
                    C0847b.this.f1425u = System.currentTimeMillis();
                    C0847b.m1994l(C0847b.this);
                    if (C0847b.this.f1410B != 0) {
                        if (C0847b.this.f1410B < 0) {
                            C0847b.this.f1410B = 0;
                        }
                        C0847b c0847b = C0847b.this;
                        c0847b.m1965a(c0847b.f1424t, C0847b.this.f1425u, C7198a.h.f17622t0);
                    }
                    C0847b.this.f1428x = false;
                    boolean unused = C0847b.f1404c = false;
                    C0847b.this.f1429y = SystemClock.uptimeMillis();
                    C0847b c0847b2 = C0847b.this;
                    c0847b2.m1965a(c0847b2.f1424t, C0847b.this.f1425u, C7198a.h.f17622t0);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityResumed(Activity activity) {
                    C0847b.this.f1422r = activity.getClass().getName();
                    C0847b.this.f1423s = System.currentTimeMillis();
                    C0847b.m1987g(C0847b.this);
                    if (!C0847b.this.f1428x) {
                        if (C0847b.f1402a) {
                            boolean unused = C0847b.f1402a = false;
                            int unused2 = C0847b.f1405d = 1;
                            long unused3 = C0847b.f1407f = C0847b.this.f1423s;
                        }
                        if (!C0847b.this.f1422r.equals(C0847b.this.f1424t)) {
                            return;
                        }
                        if (C0847b.f1404c && !C0847b.f1403b) {
                            int unused4 = C0847b.f1405d = 4;
                            long unused5 = C0847b.f1407f = C0847b.this.f1423s;
                            return;
                        } else if (!C0847b.f1404c) {
                            int unused6 = C0847b.f1405d = 3;
                            long unused7 = C0847b.f1407f = C0847b.this.f1423s;
                            return;
                        }
                    }
                    C0847b.this.f1428x = true;
                    C0847b c0847b = C0847b.this;
                    c0847b.m1965a(c0847b.f1422r, C0847b.this.f1423s, C7198a.h.f17624u0);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStarted(Activity activity) {
                    C0847b.this.f1420p = activity.getClass().getName();
                    C0847b.this.f1421q = System.currentTimeMillis();
                    C0847b c0847b = C0847b.this;
                    c0847b.m1965a(c0847b.f1420p, C0847b.this.f1421q, "onStart");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStopped(Activity activity) {
                    C0847b.this.f1426v = activity.getClass().getName();
                    C0847b.this.f1427w = System.currentTimeMillis();
                    C0847b c0847b = C0847b.this;
                    c0847b.m1965a(c0847b.f1426v, C0847b.this.f1427w, "onStop");
                }
            });
        }
    }

    /* renamed from: n */
    private JSONArray m1999n() {
        JSONArray jSONArray = new JSONArray();
        List<String> list = this.f1413i;
        if (list != null && !list.isEmpty()) {
            for (int i2 = 0; i2 < this.f1413i.size(); i2++) {
                try {
                    jSONArray.put(m1962a(this.f1413i.get(i2), this.f1414j.get(i2).longValue()));
                } catch (Throwable unused) {
                }
            }
        }
        return jSONArray;
    }

    /* renamed from: o */
    private JSONArray m2001o() {
        JSONArray jSONArray = new JSONArray();
        List<String> list = this.f1415k;
        if (list != null && !list.isEmpty()) {
            for (int i2 = 0; i2 < this.f1415k.size(); i2++) {
                try {
                    jSONArray.put(m1962a(this.f1415k.get(i2), this.f1416l.get(i2).longValue()));
                } catch (Throwable unused) {
                }
            }
        }
        return jSONArray;
    }

    /* renamed from: e */
    public long m2005e() {
        return SystemClock.uptimeMillis() - this.f1429y;
    }

    /* renamed from: f */
    public boolean m2006f() {
        return this.f1428x;
    }

    /* renamed from: g */
    public JSONObject m2007g() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("last_create_activity", m1962a(this.f1418n, this.f1419o));
            jSONObject.put("last_start_activity", m1962a(this.f1420p, this.f1421q));
            jSONObject.put("last_resume_activity", m1962a(this.f1422r, this.f1423s));
            jSONObject.put("last_pause_activity", m1962a(this.f1424t, this.f1425u));
            jSONObject.put("last_stop_activity", m1962a(this.f1426v, this.f1427w));
            jSONObject.put("alive_activities", m1999n());
            jSONObject.put("finish_activities", m2001o());
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* renamed from: h */
    public String m2008h() {
        return String.valueOf(this.f1422r);
    }

    /* renamed from: i */
    public JSONArray m2009i() {
        JSONArray jSONArray = new JSONArray();
        Iterator it = new ArrayList(this.f1417m).iterator();
        while (it.hasNext()) {
            jSONArray.put(((a) it.next()).toString());
        }
        return jSONArray;
    }
}
