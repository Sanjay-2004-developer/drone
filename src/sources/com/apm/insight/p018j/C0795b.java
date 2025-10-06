package com.apm.insight.p018j;

import android.content.Context;
import android.os.Handler;
import androidx.work.WorkRequest;
import com.apm.insight.C0790i;
import com.apm.insight.entity.C0773b;
import com.apm.insight.runtime.C0860d;
import com.apm.insight.runtime.C0872p;
import com.apm.insight.runtime.C0875s;
import java.util.Map;

/* renamed from: com.apm.insight.j.b */
/* loaded from: classes.dex */
public class C0795b extends AbstractRunnableC0794a {

    /* renamed from: b */
    private static Runnable f1228b = new Runnable() { // from class: com.apm.insight.j.b.1
        @Override // java.lang.Runnable
        public void run() {
            C0872p.m2145b().m2194a().removeCallbacks(this);
            C0872p.m2145b().m2196a(new C0795b(C0872p.m2145b().m2194a(), 0L, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, C0790i.m1486g()));
        }
    };

    /* renamed from: a */
    private Context f1229a;

    public C0795b(Handler handler, long j2, long j3, Context context) {
        super(handler, j2, j3);
        this.f1229a = context;
    }

    /* renamed from: d */
    public static void m1510d() {
        C0872p.m2145b().m2197a(f1228b, 100L);
    }

    @Override // java.lang.Runnable
    public void run() {
        Map<String, Object> map;
        try {
            map = C0790i.m1466a().m2049c().getCommonParams();
        } catch (Throwable unused) {
            map = null;
        }
        if (map != null) {
            try {
                if (C0860d.m2046a(map)) {
                    m1507a(m1509c());
                }
            } catch (Throwable unused2) {
                return;
            }
        }
        C0875s.m2157a().m2168a(map, C0773b.m1356b());
    }
}
