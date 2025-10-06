package com.mbridge.msdk.foundation.db.a;

import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.db.m;
import com.mbridge.msdk.foundation.same.a.b;
import java.util.Collection;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: ReplaceTempDaoMiddle.java */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private m f13420a;

    /* renamed from: b, reason: collision with root package name */
    private b f13421b;

    private a() {
        this.f13421b = new b(1000);
        try {
            m a2 = m.a(h.a(com.mbridge.msdk.foundation.controller.b.d().g()));
            this.f13420a = a2;
            a(a2.a(), false);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* compiled from: ReplaceTempDaoMiddle.java */
    /* renamed from: com.mbridge.msdk.foundation.db.a.a$a, reason: collision with other inner class name */
    private static class C0262a {

        /* renamed from: a, reason: collision with root package name */
        private static a f13425a = new a();
    }

    public static a a() {
        return C0262a.f13425a;
    }

    public final JSONObject a(String str) {
        m mVar;
        JSONObject b2 = this.f13421b.b(str);
        if (b2 != null || (mVar = this.f13420a) == null) {
            return b2;
        }
        JSONObject a2 = mVar.a(str);
        if (a2 != null) {
            this.f13421b.a(str, a2);
        }
        return a2;
    }

    public final void a(JSONObject jSONObject, final boolean z) {
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            final b bVar = new b(100);
            while (keys.hasNext()) {
                String next = keys.next();
                JSONObject optJSONObject = jSONObject.optJSONObject(next);
                this.f13421b.a(next, optJSONObject);
                bVar.a(next, optJSONObject);
            }
            com.mbridge.msdk.foundation.same.f.b.a().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.db.a.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (!z || a.this.f13420a == null) {
                        return;
                    }
                    for (String str : bVar.a()) {
                        a.this.f13420a.a(str, a.this.f13421b.b(str));
                    }
                }
            });
        }
    }

    public final JSONArray b() {
        return new JSONArray((Collection) this.f13421b.a());
    }
}
