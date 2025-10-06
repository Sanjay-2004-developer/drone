package com.bytedance.sdk.openadsdk.p221b;

import android.text.TextUtils;
import com.bytedance.sdk.component.p189e.p190a.p200d.p201a.InterfaceC2461b;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2531o;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2947t;
import com.bytedance.sdk.openadsdk.multipro.C3136b;
import com.bytedance.sdk.openadsdk.p221b.p222a.C2690d;
import com.bytedance.sdk.openadsdk.p221b.p223b.C2702c;
import com.bytedance.sdk.openadsdk.p221b.p223b.InterfaceC2700a;
import com.bytedance.sdk.openadsdk.p221b.p223b.InterfaceC2701b;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import com.bytedance.sdk.openadsdk.utils.C3183r;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AdEvent.java */
/* renamed from: com.bytedance.sdk.openadsdk.b.a */
/* loaded from: classes2.dex */
public class C2686a implements InterfaceC2461b {

    /* renamed from: j */
    private static final Set<String> f9401j = new HashSet(Arrays.asList("insight_log"));

    /* renamed from: a */
    public final String f9402a;

    /* renamed from: b */
    protected final JSONObject f9403b;

    /* renamed from: c */
    private boolean f9404c;

    /* renamed from: d */
    private long f9405d;

    /* renamed from: e */
    private long f9406e;

    /* renamed from: f */
    private final String f9407f;

    /* renamed from: g */
    private int f9408g;

    /* renamed from: h */
    private int f9409h;

    /* renamed from: i */
    private int f9410i;

    /* renamed from: k */
    private final AtomicBoolean f9411k;

    /* renamed from: l */
    private JSONObject f9412l;

    /* renamed from: m */
    private String f9413m;

    /* renamed from: n */
    private String f9414n;

    /* renamed from: o */
    private String f9415o;

    /* renamed from: p */
    private String f9416p;

    /* renamed from: q */
    private String f9417q;

    /* renamed from: r */
    private String f9418r;

    /* renamed from: s */
    private InterfaceC2700a f9419s;

    /* renamed from: t */
    private String f9420t;

    /* renamed from: u */
    private String f9421u;

    /* renamed from: v */
    private int f9422v;

    /* renamed from: w */
    private String f9423w;

    public C2686a(String str, JSONObject jSONObject) {
        this.f9407f = "adiff";
        this.f9411k = new AtomicBoolean(false);
        this.f9412l = new JSONObject();
        this.f9402a = str;
        this.f9403b = jSONObject;
    }

    /* renamed from: f */
    private void m14115f() {
        JSONObject jSONObject = this.f9412l;
        if (jSONObject == null) {
            if (!m14113a(this.f9416p, this.f9415o, this.f9421u)) {
                return;
            }
        } else {
            String optString = jSONObject.optString("value");
            String optString2 = this.f9412l.optString("category");
            String optString3 = this.f9412l.optString("log_extra");
            if (m14113a(this.f9416p, this.f9415o, this.f9421u)) {
                if (!TextUtils.isEmpty(optString) && TextUtils.equals(optString, "0")) {
                    return;
                }
                if (!TextUtils.isEmpty(optString2) && !m14114b(optString2)) {
                    return;
                }
            } else {
                if ((TextUtils.isEmpty(optString) || TextUtils.equals(optString, "0")) && (TextUtils.isEmpty(this.f9416p) || TextUtils.equals(this.f9416p, "0"))) {
                    return;
                }
                if ((TextUtils.isEmpty(this.f9415o) || !m14114b(this.f9415o)) && (TextUtils.isEmpty(optString2) || !m14114b(optString2))) {
                    return;
                }
                if (TextUtils.isEmpty(this.f9421u) && TextUtils.isEmpty(optString3)) {
                    return;
                }
            }
        }
        this.f9405d = C2690d.f9463a.incrementAndGet();
    }

    /* renamed from: b */
    private boolean m14114b(String str) {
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

    /* renamed from: a */
    private boolean m14113a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "0") || TextUtils.isEmpty(str3)) {
            return false;
        }
        str2.hashCode();
        switch (str2) {
        }
        return false;
    }

    /* renamed from: c */
    public JSONObject mo14118c() {
        if (this.f9411k.get()) {
            return this.f9403b;
        }
        try {
            m14116g();
            InterfaceC2700a interfaceC2700a = this.f9419s;
            if (interfaceC2700a != null) {
                interfaceC2700a.mo13662a(this.f9403b);
            }
        } catch (Throwable th) {
            C2528l.m13484c("AdEvent", th);
        }
        if (this.f9403b.has("ad_extra_data")) {
            Object opt = this.f9403b.opt("ad_extra_data");
            if (opt != null) {
                try {
                    if (opt instanceof JSONObject) {
                        C2528l.m13490e("AdEvent", "ad_extra_data is JSONObject");
                        if (!((JSONObject) opt).has("adiff")) {
                            ((JSONObject) opt).put("adiff", this.f9402a);
                        }
                        if (this.f9404c) {
                            if (!((JSONObject) opt).has("interaction_method")) {
                                ((JSONObject) opt).put("interaction_method", this.f9408g);
                            }
                            if (!((JSONObject) opt).has("real_interaction_method")) {
                                ((JSONObject) opt).put("real_interaction_method", this.f9409h);
                            }
                            if (!((JSONObject) opt).has("image_mode")) {
                                ((JSONObject) opt).put("image_mode", this.f9410i);
                            }
                        }
                        this.f9403b.put("ad_extra_data", opt.toString());
                    } else if (opt instanceof String) {
                        JSONObject jSONObject = new JSONObject((String) opt);
                        if (!jSONObject.has("adiff")) {
                            jSONObject.put("adiff", this.f9402a);
                        }
                        if (this.f9404c) {
                            if (!jSONObject.has("interaction_method")) {
                                jSONObject.put("interaction_method", this.f9408g);
                            }
                            if (!jSONObject.has("real_interaction_method")) {
                                jSONObject.put("real_interaction_method", this.f9409h);
                            }
                            if (!jSONObject.has("image_mode")) {
                                jSONObject.put("image_mode", this.f9410i);
                            }
                        }
                        this.f9403b.put("ad_extra_data", jSONObject.toString());
                    }
                } catch (JSONException e2) {
                    C2528l.m13487d("AdEvent", "json error", e2.getMessage());
                }
            }
            this.f9411k.set(true);
            return this.f9403b;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("adiff", this.f9402a);
            if (this.f9404c) {
                jSONObject2.put("interaction_method", this.f9408g);
                jSONObject2.put("real_interaction_method", this.f9409h);
                jSONObject2.put("image_mode", this.f9410i);
            }
            this.f9403b.put("ad_extra_data", jSONObject2.toString());
        } catch (JSONException e3) {
            C2528l.m13487d("AdEvent", "json error", e3.getMessage());
        }
        this.f9411k.set(true);
        return this.f9403b;
        C2528l.m13484c("AdEvent", th);
        return this.f9403b;
    }

    /* renamed from: a */
    public JSONObject m14117a(boolean z) {
        JSONObject mo14118c = mo14118c();
        try {
            if (z) {
                JSONObject jSONObject = new JSONObject(mo14118c.toString());
                JSONObject optJSONObject = jSONObject.optJSONObject("params");
                if (optJSONObject != null) {
                    optJSONObject.remove("app_log_url");
                }
                return jSONObject;
            }
            JSONObject jSONObject2 = new JSONObject(mo14118c.toString());
            jSONObject2.remove("app_log_url");
            return jSONObject2;
        } catch (JSONException e2) {
            C2528l.m13490e("AdEvent", e2.getMessage());
            return mo14118c;
        }
    }

    /* renamed from: g */
    private void m14116g() throws JSONException {
        this.f9403b.putOpt("app_log_url", this.f9423w);
        this.f9403b.putOpt("tag", this.f9413m);
        this.f9403b.putOpt("label", this.f9414n);
        this.f9403b.putOpt("category", this.f9415o);
        if (!TextUtils.isEmpty(this.f9416p)) {
            try {
                this.f9403b.putOpt("value", Long.valueOf(Long.parseLong(this.f9416p)));
            } catch (NumberFormatException unused) {
                this.f9403b.putOpt("value", 0L);
            }
        }
        if (!TextUtils.isEmpty(this.f9418r)) {
            try {
                this.f9403b.putOpt("ext_value", Long.valueOf(Long.parseLong(this.f9418r)));
            } catch (Exception unused2) {
            }
        }
        if (!TextUtils.isEmpty(this.f9421u)) {
            this.f9403b.putOpt("log_extra", this.f9421u);
        }
        if (!TextUtils.isEmpty(this.f9420t)) {
            try {
                this.f9403b.putOpt("ua_policy", Integer.valueOf(Integer.parseInt(this.f9420t)));
            } catch (NumberFormatException unused3) {
            }
        }
        m14112a(this.f9403b, this.f9414n);
        try {
            this.f9403b.putOpt("nt", Integer.valueOf(this.f9422v));
        } catch (Exception unused4) {
        }
        Iterator<String> keys = this.f9412l.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            this.f9403b.putOpt(next, this.f9412l.opt(next));
        }
    }

    /* renamed from: d */
    public String m14119d() {
        return this.f9402a;
    }

    C2686a(a aVar) {
        this.f9407f = "adiff";
        this.f9411k = new AtomicBoolean(false);
        this.f9412l = new JSONObject();
        if (TextUtils.isEmpty(aVar.f9431b)) {
            this.f9402a = C3183r.m18451a();
        } else {
            this.f9402a = aVar.f9431b;
        }
        this.f9419s = aVar.f9444o;
        this.f9421u = aVar.f9435f;
        this.f9413m = aVar.f9432c;
        this.f9414n = aVar.f9433d;
        if (TextUtils.isEmpty(aVar.f9434e)) {
            this.f9415o = "app_union";
        } else {
            this.f9415o = aVar.f9434e;
        }
        this.f9420t = aVar.f9440k;
        this.f9416p = aVar.f9437h;
        this.f9418r = aVar.f9438i;
        this.f9417q = aVar.f9436g;
        this.f9422v = aVar.f9441l;
        this.f9423w = aVar.f9442m;
        this.f9412l = aVar.f9439j = aVar.f9439j != null ? aVar.f9439j : new JSONObject();
        JSONObject jSONObject = new JSONObject();
        this.f9403b = jSONObject;
        if (!TextUtils.isEmpty(aVar.f9442m)) {
            try {
                jSONObject.put("app_log_url", aVar.f9442m);
            } catch (JSONException e2) {
                C2528l.m13490e("AdEvent", e2.getMessage());
            }
        }
        this.f9408g = aVar.f9446q;
        this.f9409h = aVar.f9447r;
        this.f9410i = aVar.f9430a;
        this.f9404c = aVar.f9448s;
        this.f9406e = System.currentTimeMillis();
        m14115f();
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p200d.p201a.InterfaceC2461b
    /* renamed from: a */
    public JSONObject mo13095a(String str) {
        return mo14118c();
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p200d.p201a.InterfaceC2461b
    /* renamed from: a */
    public long mo13094a() {
        return this.f9406e;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p200d.p201a.InterfaceC2461b
    /* renamed from: b */
    public long mo13096b() {
        return this.f9405d;
    }

    /* compiled from: AdEvent.java */
    /* renamed from: com.bytedance.sdk.openadsdk.b.a$a */
    public static final class a {

        /* renamed from: a */
        public int f9430a;

        /* renamed from: b */
        private String f9431b;

        /* renamed from: c */
        private String f9432c;

        /* renamed from: d */
        private String f9433d;

        /* renamed from: e */
        private String f9434e;

        /* renamed from: f */
        private String f9435f;

        /* renamed from: g */
        private String f9436g;

        /* renamed from: h */
        private String f9437h;

        /* renamed from: i */
        private String f9438i;

        /* renamed from: j */
        private JSONObject f9439j;

        /* renamed from: k */
        private String f9440k;

        /* renamed from: l */
        private final int f9441l;

        /* renamed from: m */
        private String f9442m;

        /* renamed from: n */
        private InterfaceC2701b f9443n;

        /* renamed from: o */
        private InterfaceC2700a f9444o;

        /* renamed from: p */
        private final long f9445p;

        /* renamed from: q */
        private int f9446q;

        /* renamed from: r */
        private int f9447r;

        /* renamed from: s */
        private boolean f9448s;

        public a(long j2, AbstractC2944q abstractC2944q) {
            this.f9446q = -1;
            this.f9447r = -1;
            this.f9430a = -1;
            if (abstractC2944q != null) {
                this.f9448s = C2947t.m16460b(abstractC2944q);
                this.f9446q = abstractC2944q.mo16401p();
                this.f9447r = abstractC2944q.mo16398o();
                this.f9430a = abstractC2944q.mo16304ad();
            }
            this.f9445p = j2;
            this.f9441l = C2531o.m13509c(C2985o.m16723a());
        }

        /* renamed from: a */
        public a m14143a(String str) {
            this.f9442m = str;
            return this;
        }

        /* renamed from: b */
        public a m14146b(String str) {
            this.f9432c = str;
            return this;
        }

        /* renamed from: c */
        public a m14147c(String str) {
            this.f9433d = str;
            return this;
        }

        /* renamed from: d */
        public a m14148d(String str) {
            this.f9434e = str;
            return this;
        }

        /* renamed from: e */
        public a m14149e(String str) {
            this.f9435f = str;
            return this;
        }

        /* renamed from: f */
        public a m14150f(String str) {
            this.f9437h = str;
            return this;
        }

        /* renamed from: g */
        public a m14151g(String str) {
            this.f9438i = str;
            return this;
        }

        /* renamed from: a */
        public a m14144a(JSONObject jSONObject) {
            if (jSONObject == null) {
                return this;
            }
            this.f9439j = jSONObject;
            return this;
        }

        /* renamed from: h */
        public a m14152h(String str) {
            this.f9436g = str;
            return this;
        }

        /* renamed from: a */
        public void m14145a(InterfaceC2700a interfaceC2700a) {
            this.f9444o = interfaceC2700a;
            final C2686a c2686a = new C2686a(this);
            try {
                InterfaceC2701b interfaceC2701b = this.f9443n;
                if (interfaceC2701b != null) {
                    interfaceC2701b.mo14198a(c2686a.f9403b, this.f9445p);
                } else {
                    new C2702c().mo14198a(c2686a.f9403b, this.f9445p);
                }
            } catch (Throwable th) {
                C2528l.m13484c("AdEvent", th);
            }
            if (C3136b.m18071c()) {
                C3162aa.m18258c(new AbstractRunnableC2513h("dispatchEvent") { // from class: com.bytedance.sdk.openadsdk.b.a.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C2690d.m14169a(c2686a);
                    }
                });
            } else {
                C2690d.m14169a(c2686a);
            }
        }
    }

    /* renamed from: e */
    public boolean m14120e() {
        Set<String> mo16901m;
        if (this.f9403b == null || (mo16901m = C2985o.m16727d().mo16901m()) == null) {
            return false;
        }
        String optString = this.f9403b.optString("label");
        if (TextUtils.isEmpty(optString)) {
            if (TextUtils.isEmpty(this.f9414n)) {
                return false;
            }
            return mo16901m.contains(this.f9414n);
        }
        return mo16901m.contains(optString);
    }

    /* renamed from: a */
    private static void m14112a(JSONObject jSONObject, String str) {
        try {
            Set<String> set = f9401j;
            if (!set.contains(str) && !set.contains(jSONObject.get("label"))) {
                jSONObject.putOpt("is_ad_event", "1");
            }
        } catch (Throwable th) {
            C2528l.m13487d("AdEvent", th);
        }
    }
}
