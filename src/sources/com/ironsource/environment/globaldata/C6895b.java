package com.ironsource.environment.globaldata;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.ironsource.environment.C6889c;
import com.ironsource.environment.C6903l;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.network.C7167b;
import com.ironsource.network.C7168c;
import com.ironsource.services.C7300a;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.environment.globaldata.b */
/* loaded from: classes3.dex */
public class C6895b {

    /* renamed from: a */
    private final ConcurrentHashMap<String, Object> f14707a;

    /* renamed from: b */
    private final AtomicBoolean f14708b;

    /* renamed from: c */
    private final AtomicBoolean f14709c;

    /* renamed from: com.ironsource.environment.globaldata.b$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f14710a;

        a(Context context) {
            this.f14710a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C6895b.this.m20575e(this.f14710a);
            } catch (Exception unused) {
            }
            C6895b.this.f14708b.set(false);
        }
    }

    /* renamed from: com.ironsource.environment.globaldata.b$b */
    private static class b {

        /* renamed from: a */
        static volatile C6895b f14712a = new C6895b(null);

        private b() {
        }
    }

    private C6895b() {
        this.f14708b = new AtomicBoolean(false);
        this.f14709c = new AtomicBoolean(false);
        this.f14707a = new ConcurrentHashMap<>();
    }

    /* synthetic */ C6895b(a aVar) {
        this();
    }

    /* renamed from: a */
    static C6895b m20568a() {
        return b.f14712a;
    }

    /* renamed from: a */
    private void m20570a(Context context) {
        if (this.f14708b.get()) {
            return;
        }
        try {
            this.f14708b.set(true);
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new a(context));
        } catch (Exception unused) {
            this.f14708b.set(false);
        }
    }

    /* renamed from: a */
    private void m20572a(String str, Object obj) {
        if (str == null || obj == null) {
            return;
        }
        try {
            if (obj instanceof Boolean) {
                obj = Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
            }
            this.f14707a.put(str, obj);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    private boolean m20573a(String str) {
        if (str == null) {
            return false;
        }
        try {
            return this.f14707a.containsKey(str);
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* renamed from: d */
    private void m20574d(Context context) {
        if (context == null || this.f14709c.getAndSet(true)) {
            return;
        }
        m20572a("auid", C7300a.m23913f(context));
        m20572a("model", C7300a.m23921j());
        m20572a(C6894a.f14681q, C7300a.m23922k());
        m20572a("os", C7300a.m23924l());
        String m23904c = C7300a.m23904c();
        if (m23904c != null) {
            m20572a(C6894a.f14697y, m23904c.replaceAll("[^0-9/.]", ""));
            m20572a(C6894a.f14699z, m23904c);
        }
        m20572a(C6894a.f14649a, String.valueOf(C7300a.m23900b()));
        String m23944x = C7300a.m23944x(context);
        if (!TextUtils.isEmpty(m23944x)) {
            m20572a(C6894a.f14686s0, m23944x);
        }
        String m20538e = C6889c.m20538e(context);
        if (!TextUtils.isEmpty(m20538e)) {
            m20572a(C6894a.f14675n, m20538e);
        }
        String m23929n = C7300a.m23929n(context);
        if (!TextUtils.isEmpty(m23929n)) {
            m20572a("dt", m23929n);
        }
        m20572a("bid", context.getPackageName());
        m20572a(C6894a.f14685s, String.valueOf(C7300a.m23880D(context)));
        m20572a(C6894a.f14629P, "2.0");
        m20572a(C6894a.f14631Q, Long.valueOf(C6889c.m20539f(context)));
        m20572a(C6894a.f14627O, Long.valueOf(C6889c.m20536d(context)));
        m20572a(C6894a.f14655d, C6889c.m20532b(context));
        m20572a(C6894a.f14603C, Integer.valueOf(C7167b.m22845e(context)));
        m20572a(C6894a.f14623M, C7167b.m22846f(context));
        m20572a("stid", C6903l.m20613c(context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m20575e(Context context) {
        if (context == null) {
            return;
        }
        try {
            String m23890N = C7300a.m23890N(context);
            if (!TextUtils.isEmpty(m23890N)) {
                m20572a(C6894a.f14692v0, m23890N);
            }
            String m23891O = C7300a.m23891O(context);
            if (TextUtils.isEmpty(m23891O)) {
                return;
            }
            m20572a(C6894a.f14679p, Boolean.valueOf(Boolean.parseBoolean(m23891O)));
        } catch (Exception unused) {
        }
    }

    /* renamed from: f */
    private void m20576f(Context context) {
        if (context == null) {
            return;
        }
        m20570a(context);
        String m23892P = C7300a.m23892P(context);
        if (!TextUtils.isEmpty(m23892P)) {
            m20572a("asid", m23892P);
        } else if (m20573a("asid")) {
            m20580b("asid");
        }
        String language = context.getResources().getConfiguration().locale.getLanguage();
        if (!TextUtils.isEmpty(language)) {
            m20572a(C6894a.f14677o, language.toUpperCase());
        }
        String m23927m = C7300a.m23927m();
        if (!TextUtils.isEmpty(m23927m)) {
            m20572a("tz", m23927m);
        }
        String m22853b = C7168c.m22853b(context);
        if (!TextUtils.isEmpty(m22853b) && !m22853b.equals("none")) {
            m20572a(C6894a.f14667j, m22853b);
        }
        if (Build.VERSION.SDK_INT >= 23) {
            m20572a("vpn", Boolean.valueOf(C7168c.m22856d(context)));
        }
        String m23945y = C7300a.m23945y(context);
        if (!TextUtils.isEmpty(m23945y)) {
            m20572a("icc", m23945y);
        }
        m20572a(C6894a.f14639U, Float.valueOf(C7300a.m23878B(context)));
        m20572a(C6894a.f14671l, String.valueOf(C7300a.m23910e()));
        m20572a(C6894a.f14609F, Integer.valueOf(C7300a.m23934q()));
        m20572a(C6894a.f14607E, Integer.valueOf(C7300a.m23932p()));
        m20572a(C6894a.f14698y0, String.valueOf(C7300a.m23918i()));
        m20572a(C6894a.f14614H0, String.valueOf(C7300a.m23928n()));
        m20572a("mcc", Integer.valueOf(C7167b.m22842b(context)));
        m20572a("mnc", Integer.valueOf(C7167b.m22843c(context)));
        m20572a(C6894a.f14613H, Boolean.valueOf(C7300a.m23937r()));
        m20572a(C6894a.f14661g, Boolean.valueOf(C7300a.m23883G(context)));
        m20572a(C6894a.f14663h, Integer.valueOf(C7300a.m23893a(context)));
        m20572a(C6894a.f14651b, Boolean.valueOf(C7300a.m23882F(context)));
        m20572a(C6894a.f14599A, Boolean.valueOf(C7300a.m23887K(context)));
        m20572a(C6894a.f14605D, Boolean.valueOf(C7300a.m23939s()));
        m20572a(C6894a.f14625N, String.valueOf(C7300a.m23914g()));
        m20572a("bat", Integer.valueOf(C7300a.m23917h(context)));
        m20572a("lpm", Boolean.valueOf(C7300a.m23885I(context)));
        m20572a(C6894a.f14653c, C7300a.m23905c(context));
        m20572a(C6894a.f14633R, C7300a.m23912f());
        int m23935q = C7300a.m23935q(context);
        if (m23935q >= 0) {
            m20572a(C6894a.f14620K0, Integer.valueOf(m23935q));
        }
        Object m23879C = C7300a.m23879C(context);
        if (m23879C != null) {
            m20572a(C6894a.f14622L0, m23879C);
        }
    }

    /* renamed from: a */
    protected void m20577a(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            Object obj = this.f14707a.get(str);
            if (!(obj instanceof JSONObject)) {
                m20572a(str, (Object) jSONObject);
                return;
            }
            JSONObject jSONObject2 = (JSONObject) obj;
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                jSONObject2.putOpt(next, jSONObject.opt(next));
            }
            m20572a(str, (Object) jSONObject2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    protected void m20578a(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        try {
            for (String str : map.keySet()) {
                if (map.containsKey(str)) {
                    m20572a(str, map.get(str));
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: b */
    protected JSONObject m20579b(Context context) throws JSONException {
        m20576f(context);
        return new JSONObject(C6897d.m20592a(this.f14707a));
    }

    /* renamed from: b */
    protected void m20580b(String str) {
        if (str == null) {
            return;
        }
        try {
            this.f14707a.remove(str);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: b */
    protected void m20581b(String str, Object obj) {
        m20572a(str, obj);
    }

    /* renamed from: c */
    protected void m20582c(Context context) {
        try {
            m20574d(context);
            m20576f(context);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
