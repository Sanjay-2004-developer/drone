package com.bytedance.sdk.openadsdk.core.theme;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.bytedance.sdk.component.utils.C2528l;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public class ThemeStatusBroadcastReceiver extends BroadcastReceiver {

    /* renamed from: a */
    private WeakReference<InterfaceC3006a> f11964a;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        C2528l.m13477b("ThemeStatusBroadcastReceiver", "====Theme status updated====");
        if (intent == null) {
            return;
        }
        int intExtra = intent.getIntExtra("theme_status_change", 0);
        WeakReference<InterfaceC3006a> weakReference = this.f11964a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f11964a.get().m16982a(intExtra);
    }
}
