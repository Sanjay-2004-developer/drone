package sg.bigo.ads.core.b.b;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.common.e;
import sg.bigo.ads.common.f;
import sg.bigo.ads.common.q.c;
import sg.bigo.ads.core.b.c.b;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    b.AbstractRunnableC0361b f19415a = null;

    /* renamed from: b, reason: collision with root package name */
    public final b f19416b;

    /* renamed from: c, reason: collision with root package name */
    final e f19417c;

    /* renamed from: d, reason: collision with root package name */
    private final sg.bigo.ads.core.b.a.a f19418d;

    /* renamed from: e, reason: collision with root package name */
    private final f f19419e;

    public a(sg.bigo.ads.core.b.a.a aVar, f fVar, e eVar) {
        this.f19416b = new b(aVar);
        this.f19418d = aVar;
        this.f19419e = fVar;
        this.f19417c = eVar;
    }

    static /* synthetic */ void a(a aVar) {
        if (aVar.f19416b.c() >= aVar.f19418d.f19409a) {
            aVar.a();
        } else {
            if (aVar.f19416b.d()) {
                return;
            }
            aVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a() {
        sg.bigo.ads.core.b.c.b.a(this.f19415a);
        this.f19415a = null;
        final List<sg.bigo.ads.common.c.b.a> b2 = this.f19416b.b();
        if (b2.isEmpty()) {
            sg.bigo.ads.common.k.a.b("Callback", "sendGeneralStats but event list is empty!!");
            return;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<sg.bigo.ads.common.c.b.a> it = b2.iterator();
        while (it.hasNext()) {
            try {
                jSONArray.put(new JSONObject(it.next().f18377c));
            } catch (JSONException unused) {
            }
        }
        HashMap hashMap = new HashMap();
        hashMap.put("events", jSONArray);
        this.f19419e.a(hashMap, new f.a() { // from class: sg.bigo.ads.core.b.b.a.3
            @Override // sg.bigo.ads.common.f.a
            public final void a(int i2, int i3, String str) {
                sg.bigo.ads.core.b.c.b.a(new Runnable() { // from class: sg.bigo.ads.core.b.b.a.3.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.this.f19416b.a(b2, false);
                        a.this.b();
                    }
                });
            }

            @Override // sg.bigo.ads.common.f.a
            public final void a(String str) {
                sg.bigo.ads.core.b.c.b.a(new Runnable() { // from class: sg.bigo.ads.core.b.b.a.3.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.this.f19416b.a(b2, true);
                        a.this.f19416b.e();
                        if (a.this.f19416b.d()) {
                            return;
                        }
                        a.this.b();
                    }
                });
            }
        });
    }

    public final void a(final String str, final JSONObject jSONObject) {
        sg.bigo.ads.core.b.c.b.a(new Runnable() { // from class: sg.bigo.ads.core.b.b.a.1
            @Override // java.lang.Runnable
            public final void run() {
                sg.bigo.ads.common.c.b.a aVar = new sg.bigo.ads.common.c.b.a(str, jSONObject.toString());
                a.this.f19416b.a(aVar);
                if (TextUtils.isEmpty(a.this.f19417c.R())) {
                    return;
                }
                if (("impression".equals(str) || "clicked".equals(str)) ? false : true) {
                    sg.bigo.ads.common.k.a.a(0, 3, "Callback", "SendDefer -> action=" + str + ", eventInfo=" + aVar.toString());
                    a.a(a.this);
                    return;
                }
                sg.bigo.ads.common.k.a.a(0, 3, "Callback", "SendImmediately -> action=" + str + ", eventInfo=" + aVar.toString());
                a.this.a();
            }
        });
    }

    final void b() {
        if (this.f19415a != null) {
            return;
        }
        this.f19415a = sg.bigo.ads.core.b.c.b.a(new Runnable() { // from class: sg.bigo.ads.core.b.b.a.2
            @Override // java.lang.Runnable
            public final void run() {
                if (c.b(sg.bigo.ads.common.b.a.f18332a)) {
                    a.this.a();
                } else {
                    a.this.f19415a = null;
                    a.this.b();
                }
            }
        }, this.f19418d.f19410b);
    }
}
