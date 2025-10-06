package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.same.net.p352h.C7663d;
import com.mbridge.msdk.foundation.same.report.C7679b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.p312c.C7356h;
import com.mbridge.msdk.p327e.C7500e;
import com.mbridge.msdk.p327e.C7508m;
import org.json.JSONObject;

/* compiled from: EventLibraryReport.java */
/* renamed from: com.mbridge.msdk.foundation.same.report.j */
/* loaded from: classes3.dex */
public final class C7694j implements InterfaceC7699o {

    /* renamed from: a */
    private C7508m f20957a;

    @Override // com.mbridge.msdk.foundation.same.report.InterfaceC7699o
    /* renamed from: a */
    public final void mo26023a(Context context, C7679b.b bVar, C7679b c7679b, C7663d c7663d) throws Exception {
        C7356h m24399e;
        if (this.f20957a == null) {
            this.f20957a = C7697m.m26065a().m26100d();
        }
        if (this.f20957a == null) {
            return;
        }
        if (c7679b == null) {
            C7712aa.m26198d("EventLibraryReport", "reportEvent is null, report failed");
            if (bVar != null) {
                bVar.m25982a(null, 0, "reportEvent is null");
                return;
            }
            return;
        }
        try {
            String m25943p = c7679b.m25943p();
            C7500e c7500e = new C7500e(c7679b.m25936i());
            JSONObject m26033a = m26033a(m25943p);
            if (m26033a == null) {
                m26033a = new JSONObject();
            }
            try {
                long[] m24982f = this.f20957a.m24982f();
                m26033a.put("track_time", m24982f[0]);
                m26033a.put("track_count", m24982f[1]);
                m26033a.put("session_id", this.f20957a.m24979b());
            } catch (Exception unused) {
            }
            String m25934g = c7679b.m25934g();
            if (!TextUtils.isEmpty(m25934g) && (m24399e = C7354f.m24384a().m24399e(C7535b.m25216d().m25239h(), m25934g)) != null && !TextUtils.isEmpty(m24399e.m24424a())) {
                m26033a.put("u_stid", m24399e.m24424a());
            }
            c7500e.m24911a(m26033a);
            c7500e.m24914b(0);
            c7500e.m24907a(0);
            this.f20957a.m24976a(c7500e);
            if (bVar != null) {
                bVar.m25981a(c7679b);
            }
        } catch (Exception e2) {
            C7712aa.m26198d("EventLibraryReport", "report failed, exception: " + e2.getMessage());
            if (bVar != null) {
                bVar.m25982a(c7679b, 0, e2.getMessage());
            }
        }
    }

    /* renamed from: a */
    private static JSONObject m26033a(String str) {
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(str)) {
            return jSONObject;
        }
        try {
            for (String str2 : str.split(C7198a.i.f17665c)) {
                String[] split = str2.split(C7198a.i.f17663b);
                if (split.length == 2) {
                    jSONObject.put(split[0], split[1]);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }
}
