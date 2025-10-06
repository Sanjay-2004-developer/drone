package com.mbridge.msdk.foundation.same.p344f;

import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.same.net.p351g.C7658d;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b;
import com.mbridge.msdk.foundation.same.report.p356d.C7687a;
import com.mbridge.msdk.foundation.tools.C7712aa;

/* compiled from: ReportTask.java */
/* renamed from: com.mbridge.msdk.foundation.same.f.a */
/* loaded from: classes3.dex */
public final class RunnableC7629a implements Runnable {

    /* renamed from: a */
    private String f20625a;

    /* renamed from: b */
    private String f20626b;

    public RunnableC7629a(String str, String str2) {
        this.f20625a = str;
        this.f20626b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            new C7687a(C7535b.m25216d().m25238g()).post(0, C7658d.m25828a().f20754a, C7701q.m26126a(this.f20625a, C7535b.m25216d().m25238g(), this.f20626b), new AbstractC7688b() { // from class: com.mbridge.msdk.foundation.same.f.a.1
                @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                public final void onSuccess(String str) {
                    C7712aa.m26198d("ReportTask", str);
                }

                @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                public final void onFailed(String str) {
                    C7712aa.m26198d("ReportTask", str);
                }
            });
        } catch (Throwable th) {
            C7712aa.m26198d("ReportTask", th.getMessage());
        }
    }
}
