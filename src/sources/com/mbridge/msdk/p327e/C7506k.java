package com.mbridge.msdk.p327e;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.p327e.C7518w;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;

/* compiled from: Global.java */
/* renamed from: com.mbridge.msdk.e.k */
/* loaded from: classes3.dex */
class C7506k {

    /* renamed from: a */
    private static InterfaceC7519x f19991a = null;

    /* renamed from: o */
    private static String f19992o = "";

    /* renamed from: b */
    private final String f19993b;

    /* renamed from: c */
    private final C7508m f19994c;

    /* renamed from: d */
    private Context f19995d;

    /* renamed from: e */
    private C7518w f19996e;

    /* renamed from: f */
    private JSONObject f19997f;

    /* renamed from: g */
    private List<String> f19998g;

    /* renamed from: h */
    private List<String> f19999h;

    /* renamed from: i */
    private volatile C7498c f20000i;

    /* renamed from: j */
    private volatile InterfaceC7507l f20001j;

    /* renamed from: k */
    private volatile InterfaceC7499d f20002k;

    /* renamed from: l */
    private volatile C7505j f20003l;

    /* renamed from: m */
    private volatile C7513r f20004m;

    /* renamed from: n */
    private volatile boolean f20005n = true;

    /* renamed from: p */
    private C7509n f20006p;

    C7506k(String str, C7508m c7508m) {
        this.f19993b = str;
        this.f19994c = c7508m;
    }

    /* renamed from: a */
    final String m24947a() {
        if (!C7520y.m25049a((Object) this.f19995d) && !C7520y.m25049a(this.f19996e)) {
            try {
                m24965o().m25004a();
                this.f20005n = false;
                if (TextUtils.isEmpty(f19992o)) {
                    f19992o = UUID.randomUUID().toString();
                }
                if (!C7520y.m25049a(f19991a)) {
                    try {
                        f19991a.m25045a(m24952b(), this.f19993b, this.f19994c);
                        C7515t.m25014a().m25018b();
                    } catch (Exception e2) {
                        if (C7462a.f19844a) {
                            Log.e("TrackManager", "track manager start exception", e2);
                        }
                    }
                }
                return f19992o;
            } catch (Exception e3) {
                if (C7462a.f19844a) {
                    Log.e("TrackManager", "start error", e3);
                }
                this.f20005n = true;
            }
        }
        return "";
    }

    /* renamed from: b */
    final String m24952b() {
        if (!TextUtils.isEmpty(f19992o)) {
            return f19992o;
        }
        String uuid = UUID.randomUUID().toString();
        f19992o = uuid;
        return uuid;
    }

    /* renamed from: c */
    final String m24953c() {
        return this.f19993b;
    }

    /* renamed from: a */
    final void m24948a(Context context) {
        this.f19995d = context;
    }

    /* renamed from: a */
    final void m24949a(C7518w c7518w) {
        this.f19996e = c7518w;
    }

    /* renamed from: d */
    final C7518w m24954d() {
        C7518w c7518w = this.f19996e;
        if (c7518w != null) {
            return c7518w;
        }
        C7518w m25040a = new C7518w.a().m25040a();
        this.f19996e = m25040a;
        return m25040a;
    }

    /* renamed from: e */
    final Context m24955e() {
        return this.f19995d;
    }

    /* renamed from: a */
    final void m24950a(JSONObject jSONObject) {
        this.f19997f = jSONObject;
    }

    /* renamed from: f */
    final JSONObject m24956f() {
        JSONObject jSONObject = this.f19997f;
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        this.f19997f = jSONObject2;
        return jSONObject2;
    }

    /* renamed from: g */
    final C7498c m24957g() {
        String format;
        if (C7520y.m25049a(this.f20000i)) {
            synchronized (C7506k.class) {
                if (C7520y.m25049a(this.f20000i)) {
                    Context context = this.f19995d;
                    if (TextUtils.isEmpty(this.f19993b)) {
                        format = String.format("track_manager_%s.db", "default");
                    } else {
                        format = String.format("track_manager_%s.db", this.f19993b);
                    }
                    this.f20000i = new C7498c(new C7497b(context, format, "event_table"), "event_table");
                }
            }
        }
        return this.f20000i;
    }

    /* renamed from: h */
    final InterfaceC7507l m24958h() {
        if (C7520y.m25049a(this.f20001j)) {
            synchronized (C7506k.class) {
                if (C7520y.m25049a(this.f20001j)) {
                    this.f20001j = new C7511p(new C7502g(m24957g(), m24965o(), m24959i()));
                }
            }
        }
        return this.f20001j;
    }

    /* renamed from: i */
    final C7505j m24959i() {
        if (C7520y.m25049a(this.f20003l)) {
            synchronized (C7506k.class) {
                if (C7520y.m25049a(this.f20003l)) {
                    this.f20003l = new C7505j();
                }
            }
        }
        return this.f20003l;
    }

    /* renamed from: j */
    final InterfaceC7499d m24960j() {
        if (C7520y.m25049a(this.f20002k)) {
            this.f20002k = m24954d().f20065h;
        }
        return this.f20002k;
    }

    /* renamed from: k */
    final C7508m m24961k() {
        return this.f19994c;
    }

    /* renamed from: l */
    final int m24962l() {
        if (m24954d().f20058a < 0) {
            return 50;
        }
        return m24954d().f20058a;
    }

    /* renamed from: m */
    final int m24963m() {
        return Math.max(m24954d().f20059b, 0);
    }

    /* renamed from: n */
    final int m24964n() {
        return Math.max(m24954d().f20062e, 0);
    }

    /* renamed from: o */
    final C7513r m24965o() {
        if (C7520y.m25049a(this.f20004m)) {
            synchronized (C7506k.class) {
                if (C7520y.m25049a(this.f20004m)) {
                    this.f20004m = new C7513r(this);
                }
            }
        }
        return this.f20004m;
    }

    /* renamed from: a */
    final boolean m24951a(C7500e c7500e) {
        if (C7520y.m25049a(c7500e)) {
            return false;
        }
        InterfaceC7501f interfaceC7501f = m24954d().f20067j;
        if (C7520y.m25052b(interfaceC7501f)) {
            try {
                return interfaceC7501f.mo24926a(c7500e);
            } catch (Exception e2) {
                if (C7462a.f19844a) {
                    Log.e("TrackManager", "event filter apply exception", e2);
                }
            }
        }
        String m24906a = c7500e.m24906a();
        if (TextUtils.isEmpty(m24906a)) {
            return false;
        }
        if (this.f19999h != null) {
            try {
                return !r0.contains(m24906a);
            } catch (Exception e3) {
                if (C7462a.f19844a) {
                    Log.e("TrackManager", "disallowTrackEventNames contains exception", e3);
                }
            }
        }
        List<String> list = this.f19998g;
        if (list != null) {
            try {
                return list.contains(m24906a);
            } catch (Exception e4) {
                if (C7462a.f19844a) {
                    Log.e("TrackManager", "allowTrackEventNames contains exception", e4);
                }
            }
        }
        return true;
    }

    /* renamed from: p */
    final boolean m24966p() throws IllegalStateException {
        if (C7520y.m25049a(m24954d())) {
            throw new IllegalStateException("config can not be null");
        }
        if (C7520y.m25049a(m24960j())) {
            throw new IllegalStateException("decorate can not be null");
        }
        if (C7520y.m25049a(m24954d().f20066i)) {
            throw new IllegalStateException("responseHandler can not be null");
        }
        if (C7520y.m25049a(m24954d().f20064g) || C7520y.m25049a(m24954d().f20064g.m24987c())) {
            throw new IllegalStateException("networkStackConfig or stack can not be null");
        }
        if (TextUtils.isEmpty(m24954d().f20064g.m24986b())) {
            throw new IllegalStateException("report url is null");
        }
        return true;
    }

    /* renamed from: q */
    final C7509n m24967q() {
        if (C7520y.m25049a(this.f20006p)) {
            synchronized (C7506k.class) {
                if (C7520y.m25049a(this.f20006p)) {
                    this.f20006p = new C7509n(m24954d().f20061d <= 0 ? 2 : m24954d().f20061d, m24954d().f20064g, m24954d().f20066i, m24954d().f20060c);
                }
            }
        }
        return this.f20006p;
    }

    /* renamed from: r */
    final boolean m24968r() {
        return this.f20005n;
    }
}
