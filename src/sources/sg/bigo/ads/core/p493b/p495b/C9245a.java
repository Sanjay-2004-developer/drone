package sg.bigo.ads.core.p493b.p495b;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.common.InterfaceC9053e;
import sg.bigo.ads.common.InterfaceC9057f;
import sg.bigo.ads.common.p456b.C9025a;
import sg.bigo.ads.common.p457c.p459b.C9032a;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.p479q.C9114c;
import sg.bigo.ads.core.p493b.p494a.C9243a;
import sg.bigo.ads.core.p493b.p496c.C9248b;

/* renamed from: sg.bigo.ads.core.b.b.a */
/* loaded from: classes4.dex */
public final class C9245a {

    /* renamed from: a */
    C9248b.b f27279a = null;

    /* renamed from: b */
    public final C9246b f27280b;

    /* renamed from: c */
    final InterfaceC9053e f27281c;

    /* renamed from: d */
    private final C9243a f27282d;

    /* renamed from: e */
    private final InterfaceC9057f f27283e;

    public C9245a(C9243a c9243a, InterfaceC9057f interfaceC9057f, InterfaceC9053e interfaceC9053e) {
        this.f27280b = new C9246b(c9243a);
        this.f27282d = c9243a;
        this.f27283e = interfaceC9057f;
        this.f27281c = interfaceC9053e;
    }

    /* renamed from: a */
    static /* synthetic */ void m31076a(C9245a c9245a) {
        if (c9245a.f27280b.m31085c() >= c9245a.f27282d.f27273a) {
            c9245a.m31078a();
        } else {
            if (c9245a.f27280b.m31086d()) {
                return;
            }
            c9245a.m31080b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m31078a() {
        C9248b.m31096a(this.f27279a);
        this.f27279a = null;
        final List<C9032a> m31084b = this.f27280b.m31084b();
        if (m31084b.isEmpty()) {
            C9080a.m30535b("Callback", "sendGeneralStats but event list is empty!!");
            return;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<C9032a> it = m31084b.iterator();
        while (it.hasNext()) {
            try {
                jSONArray.put(new JSONObject(it.next().f26149c));
            } catch (JSONException unused) {
            }
        }
        HashMap hashMap = new HashMap();
        hashMap.put("events", jSONArray);
        this.f27283e.mo30436a(hashMap, new InterfaceC9057f.a() { // from class: sg.bigo.ads.core.b.b.a.3
            @Override // sg.bigo.ads.common.InterfaceC9057f.a
            /* renamed from: a */
            public final void mo30437a(int i2, int i3, String str) {
                C9248b.m31094a(new Runnable() { // from class: sg.bigo.ads.core.b.b.a.3.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C9245a.this.f27280b.m31082a(m31084b, false);
                        C9245a.this.m31080b();
                    }
                });
            }

            @Override // sg.bigo.ads.common.InterfaceC9057f.a
            /* renamed from: a */
            public final void mo30438a(String str) {
                C9248b.m31094a(new Runnable() { // from class: sg.bigo.ads.core.b.b.a.3.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        C9245a.this.f27280b.m31082a(m31084b, true);
                        C9245a.this.f27280b.m31087e();
                        if (C9245a.this.f27280b.m31086d()) {
                            return;
                        }
                        C9245a.this.m31080b();
                    }
                });
            }
        });
    }

    /* renamed from: a */
    public final void m31079a(final String str, final JSONObject jSONObject) {
        C9248b.m31094a(new Runnable() { // from class: sg.bigo.ads.core.b.b.a.1
            @Override // java.lang.Runnable
            public final void run() {
                C9032a c9032a = new C9032a(str, jSONObject.toString());
                C9245a.this.f27280b.m31083a(c9032a);
                if (TextUtils.isEmpty(C9245a.this.f27281c.mo30393R())) {
                    return;
                }
                if (("impression".equals(str) || "clicked".equals(str)) ? false : true) {
                    C9080a.m30531a(0, 3, "Callback", "SendDefer -> action=" + str + ", eventInfo=" + c9032a.toString());
                    C9245a.m31076a(C9245a.this);
                    return;
                }
                C9080a.m30531a(0, 3, "Callback", "SendImmediately -> action=" + str + ", eventInfo=" + c9032a.toString());
                C9245a.this.m31078a();
            }
        });
    }

    /* renamed from: b */
    final void m31080b() {
        if (this.f27279a != null) {
            return;
        }
        this.f27279a = C9248b.m31095a(new Runnable() { // from class: sg.bigo.ads.core.b.b.a.2
            @Override // java.lang.Runnable
            public final void run() {
                if (C9114c.m30688b(C9025a.f26104a)) {
                    C9245a.this.m31078a();
                } else {
                    C9245a.this.f27279a = null;
                    C9245a.this.m31080b();
                }
            }
        }, this.f27282d.f27274b);
    }
}
