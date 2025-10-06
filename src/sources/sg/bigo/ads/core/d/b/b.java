package sg.bigo.ads.core.d.b;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.common.e;
import sg.bigo.ads.common.f;
import sg.bigo.ads.core.d.a.a;
import sg.bigo.ads.core.d.c.a;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    final sg.bigo.ads.core.d.a.a f19482a;

    /* renamed from: b, reason: collision with root package name */
    a.b f19483b = null;

    /* renamed from: c, reason: collision with root package name */
    public final c f19484c;

    /* renamed from: d, reason: collision with root package name */
    final e f19485d;

    /* renamed from: e, reason: collision with root package name */
    private final f f19486e;

    public b(sg.bigo.ads.core.d.a.a aVar, f fVar, e eVar) {
        this.f19484c = new c(aVar);
        this.f19482a = aVar;
        this.f19486e = fVar;
        this.f19485d = eVar;
    }

    static /* synthetic */ void a(b bVar) {
        if (bVar.f19484c.b() >= bVar.f19482a.f19468a) {
            bVar.a();
        } else {
            bVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a() {
        sg.bigo.ads.core.d.c.a.a(this.f19483b);
        this.f19483b = null;
        final List<sg.bigo.ads.common.c.b.b> a2 = this.f19484c.a();
        if (a2.isEmpty()) {
            sg.bigo.ads.common.k.a.b("Stats", "sendGeneralStats but event list is empty!!");
            return;
        }
        JSONArray jSONArray = new JSONArray();
        try {
            for (sg.bigo.ads.common.c.b.b bVar : a2) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("event_id", bVar.f18383b);
                jSONObject.put("event_info", bVar.f18384c);
                jSONArray.put(jSONObject);
            }
        } catch (JSONException unused) {
        }
        HashMap hashMap = new HashMap();
        hashMap.put("sdk_events", jSONArray);
        this.f19486e.a(hashMap, new f.a() { // from class: sg.bigo.ads.core.d.b.b.3
            @Override // sg.bigo.ads.common.f.a
            public final void a(int i2, int i3, String str) {
                sg.bigo.ads.core.d.c.a.a(new Runnable() { // from class: sg.bigo.ads.core.d.b.b.3.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        b.this.f19484c.a(a2, false);
                        b.this.b();
                    }
                });
            }

            @Override // sg.bigo.ads.common.f.a
            public final void a(String str) {
                sg.bigo.ads.core.d.c.a.a(new Runnable() { // from class: sg.bigo.ads.core.d.b.b.3.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        b.this.f19484c.a(a2, true);
                        b.this.f19484c.d();
                        b.this.b();
                    }
                });
            }
        });
    }

    public final void a(final String str, final Map<String, String> map) {
        sg.bigo.ads.core.d.c.a.a(new Runnable() { // from class: sg.bigo.ads.core.d.b.b.1
            @Override // java.lang.Runnable
            public final void run() {
                a.C0363a c0363a = b.this.f19482a.f19470c.get(str);
                boolean z = c0363a == null ? true : c0363a.f19473c;
                long currentTimeMillis = (b.this.f19482a.f19470c.get(str) == null ? 3600000 : r1.f19474d) + System.currentTimeMillis();
                a aVar = new a(str, map);
                b.this.f19484c.a(new sg.bigo.ads.common.c.b.b(aVar.f19479a, aVar.a(b.this.f19485d).toString(), currentTimeMillis));
                if (z) {
                    sg.bigo.ads.common.k.a.a(0, 3, "Stats", "SendDefer -> eventId=" + str + ", events=" + map);
                    b.a(b.this);
                    return;
                }
                sg.bigo.ads.common.k.a.a(0, 3, "Stats", "SendImmediately -> eventId=" + str + ", events=" + map);
                b.this.a();
            }
        });
    }

    final void b() {
        if (this.f19483b != null) {
            return;
        }
        if (this.f19484c.c()) {
            sg.bigo.ads.common.k.a.a(0, 3, "Stats", "no events waitting for sending");
        } else {
            this.f19483b = sg.bigo.ads.core.d.c.a.a(new Runnable() { // from class: sg.bigo.ads.core.d.b.b.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (sg.bigo.ads.common.q.c.b(sg.bigo.ads.common.b.a.f18332a)) {
                        b.this.a();
                    } else {
                        b.this.f19483b = null;
                        b.this.b();
                    }
                }
            }, this.f19482a.f19469b);
        }
    }
}
