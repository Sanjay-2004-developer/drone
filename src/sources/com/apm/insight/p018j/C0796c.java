package com.apm.insight.p018j;

import android.os.Handler;
import android.text.TextUtils;
import com.apm.insight.C0790i;
import com.apm.insight.p020l.C0828q;

/* renamed from: com.apm.insight.j.c */
/* loaded from: classes.dex */
public class C0796c extends AbstractRunnableC0794a {
    C0796c(Handler handler, long j2, long j3) {
        super(handler, j2, j3);
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        if (C0790i.m1479c().m2187b()) {
            return;
        }
        String m2050d = C0790i.m1466a().m2050d();
        if (TextUtils.isEmpty(m2050d) || "0".equals(m2050d)) {
            m1507a(m1509c());
            str = "[DeviceIdTask] did is null, continue check.";
        } else {
            C0790i.m1479c().m2186a(m2050d);
            str = "[DeviceIdTask] did is " + m2050d;
        }
        C0828q.m1772a((Object) str);
    }
}
