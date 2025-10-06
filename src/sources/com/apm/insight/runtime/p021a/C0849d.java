package com.apm.insight.runtime.p021a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.apm.insight.C0761c;
import com.apm.insight.runtime.C0872p;
import com.applovin.sdk.AppLovinEventTypes;

/* renamed from: com.apm.insight.runtime.a.d */
/* loaded from: classes.dex */
class C0849d {

    /* renamed from: a */
    private int f1439a;

    /* renamed from: com.apm.insight.runtime.a.d$a */
    private class a extends BroadcastReceiver {
        private a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                if ("android.intent.action.BATTERY_CHANGED".equals(intent.getAction())) {
                    C0849d.this.f1439a = (int) ((intent.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, 0) * 100.0f) / intent.getIntExtra("scale", 100));
                }
            } catch (Throwable unused) {
            }
        }
    }

    C0849d(final Context context) {
        C0872p.m2145b().m2196a(new Runnable() { // from class: com.apm.insight.runtime.a.d.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C0849d.this.m2024a(context);
                } catch (Throwable th) {
                    C0761c.m1259a().m1267a("NPTH_CATCH", th);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m2024a(Context context) {
        context.registerReceiver(new a(), new IntentFilter("android.intent.action.BATTERY_CHANGED"));
    }

    /* renamed from: a */
    public int m2026a() {
        return this.f1439a;
    }
}
