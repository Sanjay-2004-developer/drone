package com.apm.insight.p018j;

import android.content.Context;
import android.os.Handler;
import com.apm.insight.p020l.C0812a;
import com.apm.insight.p020l.C0828q;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.apm.insight.j.d */
/* loaded from: classes.dex */
public final class C0797d {

    /* renamed from: a */
    private List<AbstractRunnableC0794a> f1230a = new ArrayList(3);

    private C0797d(Handler handler, Context context) {
        if (C0812a.m1631b(context)) {
            this.f1230a.add(new C0796c(handler, 0L, MBInterstitialActivity.WEB_LOAD_TIME));
        }
    }

    /* renamed from: a */
    public static C0797d m1511a(Handler handler, Context context) {
        return new C0797d(handler, context);
    }

    /* renamed from: a */
    public void m1512a() {
        C0828q.m1772a((Object) ("[ScheduleTaskManager] execute, task size=" + this.f1230a.size()));
        Iterator<AbstractRunnableC0794a> it = this.f1230a.iterator();
        while (it.hasNext()) {
            try {
                it.next().m1506a();
            } catch (Throwable unused) {
            }
        }
    }
}
