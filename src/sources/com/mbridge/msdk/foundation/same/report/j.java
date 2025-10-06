package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.foundation.same.report.b;
import com.mbridge.msdk.foundation.tools.aa;
import org.json.JSONObject;

/* compiled from: EventLibraryReport.java */
/* loaded from: classes3.dex */
public final class j implements o {

    /* renamed from: a, reason: collision with root package name */
    private com.mbridge.msdk.e.m f14048a;

    @Override // com.mbridge.msdk.foundation.same.report.o
    public final void a(Context context, b.InterfaceC0268b interfaceC0268b, b bVar, com.mbridge.msdk.foundation.same.net.h.d dVar) throws Exception {
        com.mbridge.msdk.c.h e2;
        if (this.f14048a == null) {
            this.f14048a = m.a().d();
        }
        if (this.f14048a == null) {
            return;
        }
        if (bVar == null) {
            aa.d("EventLibraryReport", "reportEvent is null, report failed");
            if (interfaceC0268b != null) {
                interfaceC0268b.a(null, 0, "reportEvent is null");
                return;
            }
            return;
        }
        try {
            String p2 = bVar.p();
            com.mbridge.msdk.e.e eVar = new com.mbridge.msdk.e.e(bVar.i());
            JSONObject a2 = a(p2);
            if (a2 == null) {
                a2 = new JSONObject();
            }
            try {
                long[] f2 = this.f14048a.f();
                a2.put("track_time", f2[0]);
                a2.put("track_count", f2[1]);
                a2.put("session_id", this.f14048a.b());
            } catch (Exception unused) {
            }
            String g2 = bVar.g();
            if (!TextUtils.isEmpty(g2) && (e2 = com.mbridge.msdk.c.f.a().e(com.mbridge.msdk.foundation.controller.b.d().h(), g2)) != null && !TextUtils.isEmpty(e2.a())) {
                a2.put("u_stid", e2.a());
            }
            eVar.a(a2);
            eVar.b(0);
            eVar.a(0);
            this.f14048a.a(eVar);
            if (interfaceC0268b != null) {
                interfaceC0268b.a(bVar);
            }
        } catch (Exception e3) {
            aa.d("EventLibraryReport", "report failed, exception: " + e3.getMessage());
            if (interfaceC0268b != null) {
                interfaceC0268b.a(bVar, 0, e3.getMessage());
            }
        }
    }

    private static JSONObject a(String str) {
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(str)) {
            return jSONObject;
        }
        try {
            for (String str2 : str.split(a.i.f11174c)) {
                String[] split = str2.split(a.i.f11173b);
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
