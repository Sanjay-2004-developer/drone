package sg.bigo.ads.core.p498d.p500b;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.common.InterfaceC9053e;
import sg.bigo.ads.common.InterfaceC9057f;
import sg.bigo.ads.common.p456b.C9025a;
import sg.bigo.ads.common.p457c.p459b.C9033b;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.p479q.C9114c;
import sg.bigo.ads.core.p498d.p499a.C9253a;
import sg.bigo.ads.core.p498d.p501c.C9259a;

/* renamed from: sg.bigo.ads.core.d.b.b */
/* loaded from: classes4.dex */
public final class C9256b {

    /* renamed from: a */
    final C9253a f27346a;

    /* renamed from: b */
    C9259a.b f27347b = null;

    /* renamed from: c */
    public final C9257c f27348c;

    /* renamed from: d */
    final InterfaceC9053e f27349d;

    /* renamed from: e */
    private final InterfaceC9057f f27350e;

    public C9256b(C9253a c9253a, InterfaceC9057f interfaceC9057f, InterfaceC9053e interfaceC9053e) {
        this.f27348c = new C9257c(c9253a);
        this.f27346a = c9253a;
        this.f27350e = interfaceC9057f;
        this.f27349d = interfaceC9053e;
    }

    /* renamed from: a */
    static /* synthetic */ void m31178a(C9256b c9256b) {
        if (c9256b.f27348c.m31186b() >= c9256b.f27346a.f27332a) {
            c9256b.m31180a();
        } else {
            c9256b.m31182b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m31180a() {
        C9259a.m31197a(this.f27347b);
        this.f27347b = null;
        final List<C9033b> m31183a = this.f27348c.m31183a();
        if (m31183a.isEmpty()) {
            C9080a.m30535b("Stats", "sendGeneralStats but event list is empty!!");
            return;
        }
        JSONArray jSONArray = new JSONArray();
        try {
            for (C9033b c9033b : m31183a) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("event_id", c9033b.f26155b);
                jSONObject.put("event_info", c9033b.f26156c);
                jSONArray.put(jSONObject);
            }
        } catch (JSONException unused) {
        }
        HashMap hashMap = new HashMap();
        hashMap.put("sdk_events", jSONArray);
        this.f27350e.mo30436a(hashMap, new InterfaceC9057f.a() { // from class: sg.bigo.ads.core.d.b.b.3
            @Override // sg.bigo.ads.common.InterfaceC9057f.a
            /* renamed from: a */
            public final void mo30437a(int i2, int i3, String str) {
                C9259a.m31195a(new Runnable() { // from class: sg.bigo.ads.core.d.b.b.3.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C9256b.this.f27348c.m31184a(m31183a, false);
                        C9256b.this.m31182b();
                    }
                });
            }

            @Override // sg.bigo.ads.common.InterfaceC9057f.a
            /* renamed from: a */
            public final void mo30438a(String str) {
                C9259a.m31195a(new Runnable() { // from class: sg.bigo.ads.core.d.b.b.3.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        C9256b.this.f27348c.m31184a(m31183a, true);
                        C9256b.this.f27348c.m31188d();
                        C9256b.this.m31182b();
                    }
                });
            }
        });
    }

    /* renamed from: a */
    public final void m31181a(final String str, final Map<String, String> map) {
        C9259a.m31195a(new Runnable() { // from class: sg.bigo.ads.core.d.b.b.1
            @Override // java.lang.Runnable
            public final void run() {
                C9253a.a aVar = C9256b.this.f27346a.f27334c.get(str);
                boolean z = aVar == null ? true : aVar.f27337c;
                long currentTimeMillis = (C9256b.this.f27346a.f27334c.get(str) == null ? 3600000 : r1.f27338d) + System.currentTimeMillis();
                C9255a c9255a = new C9255a(str, map);
                C9256b.this.f27348c.m31185a(new C9033b(c9255a.f27343a, c9255a.m31177a(C9256b.this.f27349d).toString(), currentTimeMillis));
                if (z) {
                    C9080a.m30531a(0, 3, "Stats", "SendDefer -> eventId=" + str + ", events=" + map);
                    C9256b.m31178a(C9256b.this);
                    return;
                }
                C9080a.m30531a(0, 3, "Stats", "SendImmediately -> eventId=" + str + ", events=" + map);
                C9256b.this.m31180a();
            }
        });
    }

    /* renamed from: b */
    final void m31182b() {
        if (this.f27347b != null) {
            return;
        }
        if (this.f27348c.m31187c()) {
            C9080a.m30531a(0, 3, "Stats", "no events waitting for sending");
        } else {
            this.f27347b = C9259a.m31196a(new Runnable() { // from class: sg.bigo.ads.core.d.b.b.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (C9114c.m30688b(C9025a.f26104a)) {
                        C9256b.this.m31180a();
                    } else {
                        C9256b.this.f27347b = null;
                        C9256b.this.m31182b();
                    }
                }
            }, this.f27346a.f27333b);
        }
    }
}
