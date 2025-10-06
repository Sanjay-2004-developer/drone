package com.bytedance.sdk.component.p159a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.p159a.C2114g;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AbstractBridge.java */
/* renamed from: com.bytedance.sdk.component.a.a */
/* loaded from: classes2.dex */
public abstract class AbstractC2108a {

    /* renamed from: a */
    protected Context f6798a;

    /* renamed from: b */
    protected InterfaceC2120m f6799b;

    /* renamed from: c */
    protected C2115h f6800c;

    /* renamed from: e */
    protected String f6802e;

    /* renamed from: g */
    C2114g f6804g;

    /* renamed from: d */
    protected Handler f6801d = new Handler(Looper.getMainLooper());

    /* renamed from: f */
    protected volatile boolean f6803f = false;

    /* renamed from: h */
    private final Map<String, C2114g> f6805h = new HashMap();

    /* renamed from: a */
    protected abstract Context mo11083a(C2117j c2117j);

    /* renamed from: a */
    protected abstract String mo11084a();

    /* renamed from: a */
    protected abstract void mo11087a(String str);

    /* renamed from: b */
    protected abstract void mo11090b(C2117j c2117j);

    protected AbstractC2108a() {
    }

    protected void invokeMethod(final String str) {
        if (this.f6803f) {
            return;
        }
        C2116i.m11124a("Received call: " + str);
        this.f6801d.post(new Runnable() { // from class: com.bytedance.sdk.component.a.a.1
            @Override // java.lang.Runnable
            public void run() {
                C2124q c2124q;
                if (AbstractC2108a.this.f6803f) {
                    return;
                }
                try {
                    c2124q = AbstractC2108a.this.m11081a(new JSONObject(str));
                } catch (Exception e2) {
                    C2116i.m11128b("Exception thrown while parsing function.", e2);
                    c2124q = null;
                }
                if (C2124q.m11155a(c2124q)) {
                    C2116i.m11124a("By pass invalid call: " + c2124q);
                    if (c2124q != null) {
                        AbstractC2108a.this.m11091b(C2132y.m11200a(new C2126s(c2124q.f6853a, "Failed to parse invocation.")), c2124q);
                        return;
                    }
                    return;
                }
                AbstractC2108a.this.m11086a(c2124q);
            }
        });
    }

    /* renamed from: a */
    protected void mo11088a(String str, C2124q c2124q) {
        mo11087a(str);
    }

    /* renamed from: b */
    protected void mo11089b() {
        this.f6804g.m11116a();
        Iterator<C2114g> it = this.f6805h.values().iterator();
        while (it.hasNext()) {
            it.next().m11116a();
        }
        this.f6801d.removeCallbacksAndMessages(null);
        this.f6803f = true;
    }

    /* renamed from: a */
    protected final void m11086a(C2124q c2124q) {
        String mo11084a;
        if (this.f6803f || (mo11084a = mo11084a()) == null) {
            return;
        }
        C2114g m11082b = m11082b(c2124q.f6859g);
        if (m11082b == null) {
            C2116i.m11127b("Received call with unknown namespace, " + c2124q);
            InterfaceC2120m interfaceC2120m = this.f6799b;
            if (interfaceC2120m != null) {
                interfaceC2120m.m11147a(mo11084a(), c2124q.f6856d, 2);
            }
            m11091b(C2132y.m11200a(new C2126s(-4, "Namespace " + c2124q.f6859g + " unknown.")), c2124q);
            return;
        }
        C2113f c2113f = new C2113f();
        c2113f.f6814b = mo11084a;
        c2113f.f6813a = this.f6798a;
        c2113f.f6815c = m11082b;
        try {
            C2114g.a m11115a = m11082b.m11115a(c2124q, c2113f);
            if (m11115a == null) {
                C2116i.m11127b("Received call but not registered, " + c2124q);
                InterfaceC2120m interfaceC2120m2 = this.f6799b;
                if (interfaceC2120m2 != null) {
                    interfaceC2120m2.m11147a(mo11084a(), c2124q.f6856d, 2);
                }
                m11091b(C2132y.m11200a(new C2126s(-2, "Function " + c2124q.f6856d + " is not registered.")), c2124q);
                return;
            }
            if (m11115a.f6832a) {
                m11091b(m11115a.f6833b, c2124q);
            }
            InterfaceC2120m interfaceC2120m3 = this.f6799b;
            if (interfaceC2120m3 != null) {
                interfaceC2120m3.m11146a(mo11084a(), c2124q.f6856d);
            }
        } catch (Exception e2) {
            C2116i.m11125a("call finished with error, " + c2124q, e2);
            m11091b(C2132y.m11200a(e2), c2124q);
        }
    }

    /* renamed from: a */
    final void m11085a(C2117j c2117j, C2129v c2129v) {
        this.f6798a = mo11083a(c2117j);
        this.f6800c = c2117j.f6839d;
        this.f6799b = c2117j.f6844i;
        this.f6804g = new C2114g(c2117j, this, c2129v);
        this.f6802e = c2117j.f6846k;
        mo11090b(c2117j);
    }

    /* renamed from: b */
    final void m11091b(String str, C2124q c2124q) {
        JSONObject jSONObject;
        if (this.f6803f) {
            return;
        }
        if (TextUtils.isEmpty(c2124q.f6858f)) {
            C2116i.m11124a("By passing js callback due to empty callback: " + str);
            return;
        }
        if (!str.startsWith("{") || !str.endsWith("}")) {
            C2116i.m11123a(new IllegalArgumentException("Illegal callback data: " + str));
        }
        C2116i.m11124a("Invoking js callback: " + c2124q.f6858f);
        try {
            jSONObject = new JSONObject(str);
        } catch (Exception unused) {
            jSONObject = new JSONObject();
        }
        mo11088a(C2123p.m11150a().m11151a("__msg_type", "callback").m11151a("__callback_id", c2124q.f6858f).m11151a("__params", jSONObject).m11152b(), c2124q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public C2124q m11081a(JSONObject jSONObject) {
        if (this.f6803f) {
            return null;
        }
        String optString = jSONObject.optString("__callback_id");
        String optString2 = jSONObject.optString("func");
        String mo11084a = mo11084a();
        if (mo11084a == null) {
            InterfaceC2120m interfaceC2120m = this.f6799b;
            if (interfaceC2120m != null) {
                interfaceC2120m.m11147a(null, null, 3);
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
            return C2124q.m11153a().m11163a(string2).m11165b(string).m11166c(optString2).m11167d(str).m11168e(optString).m11169f(optString3).m11170g(jSONObject.optString("__iframe_url")).m11164a();
        } catch (JSONException e2) {
            C2116i.m11128b("Failed to create call.", e2);
            InterfaceC2120m interfaceC2120m2 = this.f6799b;
            if (interfaceC2120m2 != null) {
                interfaceC2120m2.m11147a(mo11084a, optString2, 1);
            }
            return C2124q.m11154a(optString, -1);
        }
    }

    /* renamed from: b */
    private C2114g m11082b(String str) {
        if (TextUtils.equals(str, this.f6802e) || TextUtils.isEmpty(str)) {
            return this.f6804g;
        }
        return this.f6805h.get(str);
    }
}
