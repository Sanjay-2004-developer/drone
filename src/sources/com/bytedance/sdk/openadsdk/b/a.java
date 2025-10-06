package com.bytedance.sdk.openadsdk.b;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.r;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AdEvent.java */
/* loaded from: classes2.dex */
public class a implements com.bytedance.sdk.component.e.a.d.a.b {

    /* renamed from: j, reason: collision with root package name */
    private static final Set<String> f4580j = new HashSet(Arrays.asList("insight_log"));

    /* renamed from: a, reason: collision with root package name */
    public final String f4581a;

    /* renamed from: b, reason: collision with root package name */
    protected final JSONObject f4582b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f4583c;

    /* renamed from: d, reason: collision with root package name */
    private long f4584d;

    /* renamed from: e, reason: collision with root package name */
    private long f4585e;

    /* renamed from: f, reason: collision with root package name */
    private final String f4586f;

    /* renamed from: g, reason: collision with root package name */
    private int f4587g;

    /* renamed from: h, reason: collision with root package name */
    private int f4588h;

    /* renamed from: i, reason: collision with root package name */
    private int f4589i;

    /* renamed from: k, reason: collision with root package name */
    private final AtomicBoolean f4590k;

    /* renamed from: l, reason: collision with root package name */
    private JSONObject f4591l;

    /* renamed from: m, reason: collision with root package name */
    private String f4592m;

    /* renamed from: n, reason: collision with root package name */
    private String f4593n;

    /* renamed from: o, reason: collision with root package name */
    private String f4594o;

    /* renamed from: p, reason: collision with root package name */
    private String f4595p;

    /* renamed from: q, reason: collision with root package name */
    private String f4596q;

    /* renamed from: r, reason: collision with root package name */
    private String f4597r;

    /* renamed from: s, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.b.b.a f4598s;
    private String t;
    private String u;
    private int v;
    private String w;

    public a(String str, JSONObject jSONObject) {
        this.f4586f = "adiff";
        this.f4590k = new AtomicBoolean(false);
        this.f4591l = new JSONObject();
        this.f4581a = str;
        this.f4582b = jSONObject;
    }

    private void f() {
        JSONObject jSONObject = this.f4591l;
        if (jSONObject == null) {
            if (!a(this.f4595p, this.f4594o, this.u)) {
                return;
            }
        } else {
            String optString = jSONObject.optString("value");
            String optString2 = this.f4591l.optString("category");
            String optString3 = this.f4591l.optString("log_extra");
            if (a(this.f4595p, this.f4594o, this.u)) {
                if (!TextUtils.isEmpty(optString) && TextUtils.equals(optString, "0")) {
                    return;
                }
                if (!TextUtils.isEmpty(optString2) && !b(optString2)) {
                    return;
                }
            } else {
                if ((TextUtils.isEmpty(optString) || TextUtils.equals(optString, "0")) && (TextUtils.isEmpty(this.f4595p) || TextUtils.equals(this.f4595p, "0"))) {
                    return;
                }
                if ((TextUtils.isEmpty(this.f4594o) || !b(this.f4594o)) && (TextUtils.isEmpty(optString2) || !b(optString2))) {
                    return;
                }
                if (TextUtils.isEmpty(this.u) && TextUtils.isEmpty(optString3)) {
                    return;
                }
            }
        }
        this.f4584d = com.bytedance.sdk.openadsdk.b.a.d.f4638a.incrementAndGet();
    }

    private boolean b(String str) {
        str.hashCode();
        switch (str) {
            case "umeng":
            case "event_v1":
            case "event_v3":
            case "app_union":
                return true;
            default:
                return false;
        }
    }

    private boolean a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "0") || TextUtils.isEmpty(str3)) {
            return false;
        }
        str2.hashCode();
        switch (str2) {
        }
        return false;
    }

    public JSONObject c() {
        if (this.f4590k.get()) {
            return this.f4582b;
        }
        try {
            g();
            com.bytedance.sdk.openadsdk.b.b.a aVar = this.f4598s;
            if (aVar != null) {
                aVar.a(this.f4582b);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.l.c("AdEvent", th);
        }
        if (this.f4582b.has("ad_extra_data")) {
            Object opt = this.f4582b.opt("ad_extra_data");
            if (opt != null) {
                try {
                    if (opt instanceof JSONObject) {
                        com.bytedance.sdk.component.utils.l.e("AdEvent", "ad_extra_data is JSONObject");
                        if (!((JSONObject) opt).has("adiff")) {
                            ((JSONObject) opt).put("adiff", this.f4581a);
                        }
                        if (this.f4583c) {
                            if (!((JSONObject) opt).has("interaction_method")) {
                                ((JSONObject) opt).put("interaction_method", this.f4587g);
                            }
                            if (!((JSONObject) opt).has("real_interaction_method")) {
                                ((JSONObject) opt).put("real_interaction_method", this.f4588h);
                            }
                            if (!((JSONObject) opt).has("image_mode")) {
                                ((JSONObject) opt).put("image_mode", this.f4589i);
                            }
                        }
                        this.f4582b.put("ad_extra_data", opt.toString());
                    } else if (opt instanceof String) {
                        JSONObject jSONObject = new JSONObject((String) opt);
                        if (!jSONObject.has("adiff")) {
                            jSONObject.put("adiff", this.f4581a);
                        }
                        if (this.f4583c) {
                            if (!jSONObject.has("interaction_method")) {
                                jSONObject.put("interaction_method", this.f4587g);
                            }
                            if (!jSONObject.has("real_interaction_method")) {
                                jSONObject.put("real_interaction_method", this.f4588h);
                            }
                            if (!jSONObject.has("image_mode")) {
                                jSONObject.put("image_mode", this.f4589i);
                            }
                        }
                        this.f4582b.put("ad_extra_data", jSONObject.toString());
                    }
                } catch (JSONException e2) {
                    com.bytedance.sdk.component.utils.l.d("AdEvent", "json error", e2.getMessage());
                }
            }
            this.f4590k.set(true);
            return this.f4582b;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("adiff", this.f4581a);
            if (this.f4583c) {
                jSONObject2.put("interaction_method", this.f4587g);
                jSONObject2.put("real_interaction_method", this.f4588h);
                jSONObject2.put("image_mode", this.f4589i);
            }
            this.f4582b.put("ad_extra_data", jSONObject2.toString());
        } catch (JSONException e3) {
            com.bytedance.sdk.component.utils.l.d("AdEvent", "json error", e3.getMessage());
        }
        this.f4590k.set(true);
        return this.f4582b;
        com.bytedance.sdk.component.utils.l.c("AdEvent", th);
        return this.f4582b;
    }

    public JSONObject a(boolean z) {
        JSONObject c2 = c();
        try {
            if (z) {
                JSONObject jSONObject = new JSONObject(c2.toString());
                JSONObject optJSONObject = jSONObject.optJSONObject("params");
                if (optJSONObject != null) {
                    optJSONObject.remove("app_log_url");
                }
                return jSONObject;
            }
            JSONObject jSONObject2 = new JSONObject(c2.toString());
            jSONObject2.remove("app_log_url");
            return jSONObject2;
        } catch (JSONException e2) {
            com.bytedance.sdk.component.utils.l.e("AdEvent", e2.getMessage());
            return c2;
        }
    }

    private void g() throws JSONException {
        this.f4582b.putOpt("app_log_url", this.w);
        this.f4582b.putOpt("tag", this.f4592m);
        this.f4582b.putOpt("label", this.f4593n);
        this.f4582b.putOpt("category", this.f4594o);
        if (!TextUtils.isEmpty(this.f4595p)) {
            try {
                this.f4582b.putOpt("value", Long.valueOf(Long.parseLong(this.f4595p)));
            } catch (NumberFormatException unused) {
                this.f4582b.putOpt("value", 0L);
            }
        }
        if (!TextUtils.isEmpty(this.f4597r)) {
            try {
                this.f4582b.putOpt("ext_value", Long.valueOf(Long.parseLong(this.f4597r)));
            } catch (Exception unused2) {
            }
        }
        if (!TextUtils.isEmpty(this.u)) {
            this.f4582b.putOpt("log_extra", this.u);
        }
        if (!TextUtils.isEmpty(this.t)) {
            try {
                this.f4582b.putOpt("ua_policy", Integer.valueOf(Integer.parseInt(this.t)));
            } catch (NumberFormatException unused3) {
            }
        }
        a(this.f4582b, this.f4593n);
        try {
            this.f4582b.putOpt("nt", Integer.valueOf(this.v));
        } catch (Exception unused4) {
        }
        Iterator<String> keys = this.f4591l.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            this.f4582b.putOpt(next, this.f4591l.opt(next));
        }
    }

    public String d() {
        return this.f4581a;
    }

    a(C0132a c0132a) {
        this.f4586f = "adiff";
        this.f4590k = new AtomicBoolean(false);
        this.f4591l = new JSONObject();
        if (TextUtils.isEmpty(c0132a.f4606b)) {
            this.f4581a = r.a();
        } else {
            this.f4581a = c0132a.f4606b;
        }
        this.f4598s = c0132a.f4619o;
        this.u = c0132a.f4610f;
        this.f4592m = c0132a.f4607c;
        this.f4593n = c0132a.f4608d;
        if (TextUtils.isEmpty(c0132a.f4609e)) {
            this.f4594o = "app_union";
        } else {
            this.f4594o = c0132a.f4609e;
        }
        this.t = c0132a.f4615k;
        this.f4595p = c0132a.f4612h;
        this.f4597r = c0132a.f4613i;
        this.f4596q = c0132a.f4611g;
        this.v = c0132a.f4616l;
        this.w = c0132a.f4617m;
        this.f4591l = c0132a.f4614j = c0132a.f4614j != null ? c0132a.f4614j : new JSONObject();
        JSONObject jSONObject = new JSONObject();
        this.f4582b = jSONObject;
        if (!TextUtils.isEmpty(c0132a.f4617m)) {
            try {
                jSONObject.put("app_log_url", c0132a.f4617m);
            } catch (JSONException e2) {
                com.bytedance.sdk.component.utils.l.e("AdEvent", e2.getMessage());
            }
        }
        this.f4587g = c0132a.f4621q;
        this.f4588h = c0132a.f4622r;
        this.f4589i = c0132a.f4605a;
        this.f4583c = c0132a.f4623s;
        this.f4585e = System.currentTimeMillis();
        f();
    }

    @Override // com.bytedance.sdk.component.e.a.d.a.b
    public JSONObject a(String str) {
        return c();
    }

    @Override // com.bytedance.sdk.component.e.a.d.a.b
    public long a() {
        return this.f4585e;
    }

    @Override // com.bytedance.sdk.component.e.a.d.a.b
    public long b() {
        return this.f4584d;
    }

    /* compiled from: AdEvent.java */
    /* renamed from: com.bytedance.sdk.openadsdk.b.a$a, reason: collision with other inner class name */
    public static final class C0132a {

        /* renamed from: a, reason: collision with root package name */
        public int f4605a;

        /* renamed from: b, reason: collision with root package name */
        private String f4606b;

        /* renamed from: c, reason: collision with root package name */
        private String f4607c;

        /* renamed from: d, reason: collision with root package name */
        private String f4608d;

        /* renamed from: e, reason: collision with root package name */
        private String f4609e;

        /* renamed from: f, reason: collision with root package name */
        private String f4610f;

        /* renamed from: g, reason: collision with root package name */
        private String f4611g;

        /* renamed from: h, reason: collision with root package name */
        private String f4612h;

        /* renamed from: i, reason: collision with root package name */
        private String f4613i;

        /* renamed from: j, reason: collision with root package name */
        private JSONObject f4614j;

        /* renamed from: k, reason: collision with root package name */
        private String f4615k;

        /* renamed from: l, reason: collision with root package name */
        private final int f4616l;

        /* renamed from: m, reason: collision with root package name */
        private String f4617m;

        /* renamed from: n, reason: collision with root package name */
        private com.bytedance.sdk.openadsdk.b.b.b f4618n;

        /* renamed from: o, reason: collision with root package name */
        private com.bytedance.sdk.openadsdk.b.b.a f4619o;

        /* renamed from: p, reason: collision with root package name */
        private final long f4620p;

        /* renamed from: q, reason: collision with root package name */
        private int f4621q;

        /* renamed from: r, reason: collision with root package name */
        private int f4622r;

        /* renamed from: s, reason: collision with root package name */
        private boolean f4623s;

        public C0132a(long j2, q qVar) {
            this.f4621q = -1;
            this.f4622r = -1;
            this.f4605a = -1;
            if (qVar != null) {
                this.f4623s = t.b(qVar);
                this.f4621q = qVar.p();
                this.f4622r = qVar.o();
                this.f4605a = qVar.ad();
            }
            this.f4620p = j2;
            this.f4616l = com.bytedance.sdk.component.utils.o.c(com.bytedance.sdk.openadsdk.core.o.a());
        }

        public C0132a a(String str) {
            this.f4617m = str;
            return this;
        }

        public C0132a b(String str) {
            this.f4607c = str;
            return this;
        }

        public C0132a c(String str) {
            this.f4608d = str;
            return this;
        }

        public C0132a d(String str) {
            this.f4609e = str;
            return this;
        }

        public C0132a e(String str) {
            this.f4610f = str;
            return this;
        }

        public C0132a f(String str) {
            this.f4612h = str;
            return this;
        }

        public C0132a g(String str) {
            this.f4613i = str;
            return this;
        }

        public C0132a a(JSONObject jSONObject) {
            if (jSONObject == null) {
                return this;
            }
            this.f4614j = jSONObject;
            return this;
        }

        public C0132a h(String str) {
            this.f4611g = str;
            return this;
        }

        public void a(com.bytedance.sdk.openadsdk.b.b.a aVar) {
            this.f4619o = aVar;
            final a aVar2 = new a(this);
            try {
                com.bytedance.sdk.openadsdk.b.b.b bVar = this.f4618n;
                if (bVar != null) {
                    bVar.a(aVar2.f4582b, this.f4620p);
                } else {
                    new com.bytedance.sdk.openadsdk.b.b.c().a(aVar2.f4582b, this.f4620p);
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.l.c("AdEvent", th);
            }
            if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
                aa.c(new com.bytedance.sdk.component.g.h("dispatchEvent") { // from class: com.bytedance.sdk.openadsdk.b.a.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        com.bytedance.sdk.openadsdk.b.a.d.a(aVar2);
                    }
                });
            } else {
                com.bytedance.sdk.openadsdk.b.a.d.a(aVar2);
            }
        }
    }

    public boolean e() {
        Set<String> m2;
        if (this.f4582b == null || (m2 = com.bytedance.sdk.openadsdk.core.o.d().m()) == null) {
            return false;
        }
        String optString = this.f4582b.optString("label");
        if (TextUtils.isEmpty(optString)) {
            if (TextUtils.isEmpty(this.f4593n)) {
                return false;
            }
            return m2.contains(this.f4593n);
        }
        return m2.contains(optString);
    }

    private static void a(JSONObject jSONObject, String str) {
        try {
            Set<String> set = f4580j;
            if (!set.contains(str) && !set.contains(jSONObject.get("label"))) {
                jSONObject.putOpt("is_ad_event", "1");
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.l.d("AdEvent", th);
        }
    }
}
