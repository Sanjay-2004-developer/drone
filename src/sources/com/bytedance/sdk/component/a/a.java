package com.bytedance.sdk.component.a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.a.g;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AbstractBridge.java */
/* loaded from: classes2.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    protected Context f2264a;

    /* renamed from: b, reason: collision with root package name */
    protected m f2265b;

    /* renamed from: c, reason: collision with root package name */
    protected h f2266c;

    /* renamed from: e, reason: collision with root package name */
    protected String f2268e;

    /* renamed from: g, reason: collision with root package name */
    g f2270g;

    /* renamed from: d, reason: collision with root package name */
    protected Handler f2267d = new Handler(Looper.getMainLooper());

    /* renamed from: f, reason: collision with root package name */
    protected volatile boolean f2269f = false;

    /* renamed from: h, reason: collision with root package name */
    private final Map<String, g> f2271h = new HashMap();

    protected abstract Context a(j jVar);

    protected abstract String a();

    protected abstract void a(String str);

    protected abstract void b(j jVar);

    protected a() {
    }

    protected void invokeMethod(final String str) {
        if (this.f2269f) {
            return;
        }
        i.a("Received call: " + str);
        this.f2267d.post(new Runnable() { // from class: com.bytedance.sdk.component.a.a.1
            @Override // java.lang.Runnable
            public void run() {
                q qVar;
                if (a.this.f2269f) {
                    return;
                }
                try {
                    qVar = a.this.a(new JSONObject(str));
                } catch (Exception e2) {
                    i.b("Exception thrown while parsing function.", e2);
                    qVar = null;
                }
                if (q.a(qVar)) {
                    i.a("By pass invalid call: " + qVar);
                    if (qVar != null) {
                        a.this.b(y.a(new s(qVar.f2319a, "Failed to parse invocation.")), qVar);
                        return;
                    }
                    return;
                }
                a.this.a(qVar);
            }
        });
    }

    protected void a(String str, q qVar) {
        a(str);
    }

    protected void b() {
        this.f2270g.a();
        Iterator<g> it = this.f2271h.values().iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.f2267d.removeCallbacksAndMessages(null);
        this.f2269f = true;
    }

    protected final void a(q qVar) {
        String a2;
        if (this.f2269f || (a2 = a()) == null) {
            return;
        }
        g b2 = b(qVar.f2325g);
        if (b2 == null) {
            i.b("Received call with unknown namespace, " + qVar);
            m mVar = this.f2265b;
            if (mVar != null) {
                mVar.a(a(), qVar.f2322d, 2);
            }
            b(y.a(new s(-4, "Namespace " + qVar.f2325g + " unknown.")), qVar);
            return;
        }
        f fVar = new f();
        fVar.f2280b = a2;
        fVar.f2279a = this.f2264a;
        fVar.f2281c = b2;
        try {
            g.a a3 = b2.a(qVar, fVar);
            if (a3 == null) {
                i.b("Received call but not registered, " + qVar);
                m mVar2 = this.f2265b;
                if (mVar2 != null) {
                    mVar2.a(a(), qVar.f2322d, 2);
                }
                b(y.a(new s(-2, "Function " + qVar.f2322d + " is not registered.")), qVar);
                return;
            }
            if (a3.f2298a) {
                b(a3.f2299b, qVar);
            }
            m mVar3 = this.f2265b;
            if (mVar3 != null) {
                mVar3.a(a(), qVar.f2322d);
            }
        } catch (Exception e2) {
            i.a("call finished with error, " + qVar, e2);
            b(y.a(e2), qVar);
        }
    }

    final void a(j jVar, v vVar) {
        this.f2264a = a(jVar);
        this.f2266c = jVar.f2305d;
        this.f2265b = jVar.f2310i;
        this.f2270g = new g(jVar, this, vVar);
        this.f2268e = jVar.f2312k;
        b(jVar);
    }

    final void b(String str, q qVar) {
        JSONObject jSONObject;
        if (this.f2269f) {
            return;
        }
        if (TextUtils.isEmpty(qVar.f2324f)) {
            i.a("By passing js callback due to empty callback: " + str);
            return;
        }
        if (!str.startsWith("{") || !str.endsWith("}")) {
            i.a(new IllegalArgumentException("Illegal callback data: " + str));
        }
        i.a("Invoking js callback: " + qVar.f2324f);
        try {
            jSONObject = new JSONObject(str);
        } catch (Exception unused) {
            jSONObject = new JSONObject();
        }
        a(p.a().a("__msg_type", "callback").a("__callback_id", qVar.f2324f).a("__params", jSONObject).b(), qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public q a(JSONObject jSONObject) {
        if (this.f2269f) {
            return null;
        }
        String optString = jSONObject.optString("__callback_id");
        String optString2 = jSONObject.optString("func");
        String a2 = a();
        if (a2 == null) {
            m mVar = this.f2265b;
            if (mVar != null) {
                mVar.a(null, null, 3);
            }
            return null;
        }
        try {
            String string = jSONObject.getString("__msg_type");
            String str = "";
            try {
                Object opt = jSONObject.opt("params");
                if (opt != null) {
                    if (opt instanceof JSONObject) {
                        str = String.valueOf((JSONObject) opt);
                    } else if (opt instanceof String) {
                        str = (String) opt;
                    } else {
                        str = String.valueOf(opt);
                    }
                }
            } catch (Throwable unused) {
                str = jSONObject.optString("params");
            }
            String string2 = jSONObject.getString("JSSDK");
            String optString3 = jSONObject.optString("namespace");
            return q.a().a(string2).b(string).c(optString2).d(str).e(optString).f(optString3).g(jSONObject.optString("__iframe_url")).a();
        } catch (JSONException e2) {
            i.b("Failed to create call.", e2);
            m mVar2 = this.f2265b;
            if (mVar2 != null) {
                mVar2.a(a2, optString2, 1);
            }
            return q.a(optString, -1);
        }
    }

    private g b(String str) {
        if (TextUtils.equals(str, this.f2268e) || TextUtils.isEmpty(str)) {
            return this.f2270g;
        }
        return this.f2271h.get(str);
    }
}
