package com.apm.insight.runtime.a;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import com.ironsource.sdk.constants.a;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f1239a = true;

    /* renamed from: b, reason: collision with root package name */
    private static boolean f1240b = false;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f1241c = false;

    /* renamed from: d, reason: collision with root package name */
    private static int f1242d = 1;

    /* renamed from: e, reason: collision with root package name */
    private static boolean f1243e = false;

    /* renamed from: f, reason: collision with root package name */
    private static long f1244f = -1;
    private static volatile b z;
    private int B;

    /* renamed from: g, reason: collision with root package name */
    private Application f1245g;

    /* renamed from: h, reason: collision with root package name */
    private Context f1246h;

    /* renamed from: n, reason: collision with root package name */
    private String f1252n;

    /* renamed from: o, reason: collision with root package name */
    private long f1253o;

    /* renamed from: p, reason: collision with root package name */
    private String f1254p;

    /* renamed from: q, reason: collision with root package name */
    private long f1255q;

    /* renamed from: r, reason: collision with root package name */
    private String f1256r;

    /* renamed from: s, reason: collision with root package name */
    private long f1257s;
    private String t;
    private long u;
    private String v;
    private long w;

    /* renamed from: i, reason: collision with root package name */
    private List<String> f1247i = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    private List<Long> f1248j = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    private List<String> f1249k = new ArrayList();

    /* renamed from: l, reason: collision with root package name */
    private List<Long> f1250l = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    private LinkedList<a> f1251m = new LinkedList<>();
    private boolean x = false;
    private long y = -1;
    private int A = 50;

    private static class a {

        /* renamed from: a, reason: collision with root package name */
        String f1259a;

        /* renamed from: b, reason: collision with root package name */
        String f1260b;

        /* renamed from: c, reason: collision with root package name */
        long f1261c;

        a(String str, String str2, long j2) {
            this.f1260b = str2;
            this.f1261c = j2;
            this.f1259a = str;
        }

        public String toString() {
            return com.apm.insight.l.b.a().format(new Date(this.f1261c)) + " : " + this.f1259a + ' ' + this.f1260b;
        }
    }

    private b(Application application) {
        this.f1246h = application;
        this.f1245g = application;
        try {
            m();
        } catch (Throwable unused) {
        }
    }

    private a a(String str, String str2, long j2) {
        a aVar;
        if (this.f1251m.size() >= this.A) {
            aVar = this.f1251m.poll();
            if (aVar != null) {
                this.f1251m.add(aVar);
            }
        } else {
            aVar = null;
        }
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a(str, str2, j2);
        this.f1251m.add(aVar2);
        return aVar2;
    }

    private JSONObject a(String str, long j2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", str);
            jSONObject.put("time", j2);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public static void a() {
        f1243e = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, long j2, String str2) {
        try {
            a a2 = a(str, str2, j2);
            a2.f1260b = str2;
            a2.f1259a = str;
            a2.f1261c = j2;
        } catch (Throwable unused) {
        }
    }

    public static int b() {
        int i2 = f1242d;
        return i2 == 1 ? f1243e ? 2 : 1 : i2;
    }

    public static long c() {
        return f1244f;
    }

    public static b d() {
        if (z == null) {
            synchronized (b.class) {
                if (z == null) {
                    z = new b(com.apm.insight.i.h());
                }
            }
        }
        return z;
    }

    static /* synthetic */ int g(b bVar) {
        int i2 = bVar.B;
        bVar.B = i2 + 1;
        return i2;
    }

    static /* synthetic */ int l(b bVar) {
        int i2 = bVar.B;
        bVar.B = i2 - 1;
        return i2;
    }

    private void m() {
        if (this.f1245g != null) {
            this.f1245g.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.apm.insight.runtime.a.b.1
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityCreated(Activity activity, Bundle bundle) {
                    b.this.f1252n = activity.getClass().getName();
                    b.this.f1253o = System.currentTimeMillis();
                    boolean unused = b.f1240b = bundle != null;
                    boolean unused2 = b.f1241c = true;
                    b.this.f1247i.add(b.this.f1252n);
                    b.this.f1248j.add(Long.valueOf(b.this.f1253o));
                    b bVar = b.this;
                    bVar.a(bVar.f1252n, b.this.f1253o, "onCreate");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityDestroyed(Activity activity) {
                    String name = activity.getClass().getName();
                    int indexOf = b.this.f1247i.indexOf(name);
                    if (indexOf > -1 && indexOf < b.this.f1247i.size()) {
                        b.this.f1247i.remove(indexOf);
                        b.this.f1248j.remove(indexOf);
                    }
                    b.this.f1249k.add(name);
                    long currentTimeMillis = System.currentTimeMillis();
                    b.this.f1250l.add(Long.valueOf(currentTimeMillis));
                    b.this.a(name, currentTimeMillis, "onDestroy");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityPaused(Activity activity) {
                    b.this.t = activity.getClass().getName();
                    b.this.u = System.currentTimeMillis();
                    b.l(b.this);
                    if (b.this.B != 0) {
                        if (b.this.B < 0) {
                            b.this.B = 0;
                        }
                        b bVar = b.this;
                        bVar.a(bVar.t, b.this.u, a.h.t0);
                    }
                    b.this.x = false;
                    boolean unused = b.f1241c = false;
                    b.this.y = SystemClock.uptimeMillis();
                    b bVar2 = b.this;
                    bVar2.a(bVar2.t, b.this.u, a.h.t0);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityResumed(Activity activity) {
                    b.this.f1256r = activity.getClass().getName();
                    b.this.f1257s = System.currentTimeMillis();
                    b.g(b.this);
                    if (!b.this.x) {
                        if (b.f1239a) {
                            boolean unused = b.f1239a = false;
                            int unused2 = b.f1242d = 1;
                            long unused3 = b.f1244f = b.this.f1257s;
                        }
                        if (!b.this.f1256r.equals(b.this.t)) {
                            return;
                        }
                        if (b.f1241c && !b.f1240b) {
                            int unused4 = b.f1242d = 4;
                            long unused5 = b.f1244f = b.this.f1257s;
                            return;
                        } else if (!b.f1241c) {
                            int unused6 = b.f1242d = 3;
                            long unused7 = b.f1244f = b.this.f1257s;
                            return;
                        }
                    }
                    b.this.x = true;
                    b bVar = b.this;
                    bVar.a(bVar.f1256r, b.this.f1257s, a.h.u0);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStarted(Activity activity) {
                    b.this.f1254p = activity.getClass().getName();
                    b.this.f1255q = System.currentTimeMillis();
                    b bVar = b.this;
                    bVar.a(bVar.f1254p, b.this.f1255q, "onStart");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStopped(Activity activity) {
                    b.this.v = activity.getClass().getName();
                    b.this.w = System.currentTimeMillis();
                    b bVar = b.this;
                    bVar.a(bVar.v, b.this.w, "onStop");
                }
            });
        }
    }

    private JSONArray n() {
        JSONArray jSONArray = new JSONArray();
        List<String> list = this.f1247i;
        if (list != null && !list.isEmpty()) {
            for (int i2 = 0; i2 < this.f1247i.size(); i2++) {
                try {
                    jSONArray.put(a(this.f1247i.get(i2), this.f1248j.get(i2).longValue()));
                } catch (Throwable unused) {
                }
            }
        }
        return jSONArray;
    }

    private JSONArray o() {
        JSONArray jSONArray = new JSONArray();
        List<String> list = this.f1249k;
        if (list != null && !list.isEmpty()) {
            for (int i2 = 0; i2 < this.f1249k.size(); i2++) {
                try {
                    jSONArray.put(a(this.f1249k.get(i2), this.f1250l.get(i2).longValue()));
                } catch (Throwable unused) {
                }
            }
        }
        return jSONArray;
    }

    public long e() {
        return SystemClock.uptimeMillis() - this.y;
    }

    public boolean f() {
        return this.x;
    }

    public JSONObject g() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("last_create_activity", a(this.f1252n, this.f1253o));
            jSONObject.put("last_start_activity", a(this.f1254p, this.f1255q));
            jSONObject.put("last_resume_activity", a(this.f1256r, this.f1257s));
            jSONObject.put("last_pause_activity", a(this.t, this.u));
            jSONObject.put("last_stop_activity", a(this.v, this.w));
            jSONObject.put("alive_activities", n());
            jSONObject.put("finish_activities", o());
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public String h() {
        return String.valueOf(this.f1256r);
    }

    public JSONArray i() {
        JSONArray jSONArray = new JSONArray();
        Iterator it = new ArrayList(this.f1251m).iterator();
        while (it.hasNext()) {
            jSONArray.put(((a) it.next()).toString());
        }
        return jSONArray;
    }
}
