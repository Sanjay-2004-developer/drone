package com.mbridge.msdk.foundation.same.f;

import com.mbridge.msdk.foundation.same.net.g.d;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.aa;

/* compiled from: ReportTask.java */
/* loaded from: classes3.dex */
public final class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private String f13762a;

    /* renamed from: b, reason: collision with root package name */
    private String f13763b;

    public a(String str, String str2) {
        this.f13762a = str;
        this.f13763b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            new com.mbridge.msdk.foundation.same.report.d.a(com.mbridge.msdk.foundation.controller.b.d().g()).post(0, d.a().f13865a, q.a(this.f13762a, com.mbridge.msdk.foundation.controller.b.d().g(), this.f13763b), new com.mbridge.msdk.foundation.same.report.d.b() { // from class: com.mbridge.msdk.foundation.same.f.a.1
                @Override // com.mbridge.msdk.foundation.same.report.d.b
                public final void onSuccess(String str) {
                    aa.d("ReportTask", str);
                }

                @Override // com.mbridge.msdk.foundation.same.report.d.b
                public final void onFailed(String str) {
                    aa.d("ReportTask", str);
                }
            });
        } catch (Throwable th) {
            aa.d("ReportTask", th.getMessage());
        }
    }
}
