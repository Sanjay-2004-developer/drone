package com.mbridge.msdk.foundation.p337db.p338a;

import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.p337db.C7551m;
import com.mbridge.msdk.foundation.same.p339a.C7606b;
import com.mbridge.msdk.foundation.same.p344f.C7630b;
import java.util.Collection;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: ReplaceTempDaoMiddle.java */
/* renamed from: com.mbridge.msdk.foundation.db.a.a */
/* loaded from: classes3.dex */
public final class C7539a {

    /* renamed from: a */
    private C7551m f20240a;

    /* renamed from: b */
    private C7606b f20241b;

    private C7539a() {
        this.f20241b = new C7606b(1000);
        try {
            C7551m m25364a = C7551m.m25364a(C7546h.m25341a(C7535b.m25216d().m25238g()));
            this.f20240a = m25364a;
            m25266a(m25364a.m25365a(), false);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* compiled from: ReplaceTempDaoMiddle.java */
    /* renamed from: com.mbridge.msdk.foundation.db.a.a$a */
    private static class a {

        /* renamed from: a */
        private static C7539a f20245a = new C7539a();
    }

    /* renamed from: a */
    public static C7539a m25262a() {
        return a.f20245a;
    }

    /* renamed from: a */
    public final JSONObject m25265a(String str) {
        C7551m c7551m;
        JSONObject mo24527b = this.f20241b.mo24527b(str);
        if (mo24527b != null || (c7551m = this.f20240a) == null) {
            return mo24527b;
        }
        JSONObject m25366a = c7551m.m25366a(str);
        if (m25366a != null) {
            this.f20241b.mo24526a(str, m25366a);
        }
        return m25366a;
    }

    /* renamed from: a */
    public final void m25266a(JSONObject jSONObject, final boolean z) {
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            final C7606b c7606b = new C7606b(100);
            while (keys.hasNext()) {
                String next = keys.next();
                JSONObject optJSONObject = jSONObject.optJSONObject(next);
                this.f20241b.mo24526a(next, optJSONObject);
                c7606b.mo24526a(next, optJSONObject);
            }
            C7630b.m25751a().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.db.a.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (!z || C7539a.this.f20240a == null) {
                        return;
                    }
                    for (String str : c7606b.mo24524a()) {
                        C7539a.this.f20240a.m25367a(str, C7539a.this.f20241b.mo24527b(str));
                    }
                }
            });
        }
    }

    /* renamed from: b */
    public final JSONArray m25267b() {
        return new JSONArray((Collection) this.f20241b.mo24524a());
    }
}
