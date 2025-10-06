package com.bytedance.sdk.component.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

/* loaded from: classes2.dex */
public class HomeWatcherReceiver extends BroadcastReceiver {

    /* renamed from: a */
    private InterfaceC2516a f8705a;

    /* renamed from: com.bytedance.sdk.component.utils.HomeWatcherReceiver$a */
    public interface InterfaceC2516a {
        /* renamed from: a */
        void mo13420a();

        /* renamed from: b */
        void mo13421b();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        Log.i("HomeReceiver", "onReceive: action: " + action);
        if ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(action)) {
            String stringExtra = intent.getStringExtra("reason");
            Log.i("HomeReceiver", "reason: " + stringExtra);
            if ("homekey".equals(stringExtra)) {
                Log.i("HomeReceiver", "homekey");
                InterfaceC2516a interfaceC2516a = this.f8705a;
                if (interfaceC2516a != null) {
                    interfaceC2516a.mo13420a();
                    return;
                }
                return;
            }
            if ("recentapps".equals(stringExtra)) {
                Log.i("HomeReceiver", "long press home key or activity switch");
                InterfaceC2516a interfaceC2516a2 = this.f8705a;
                if (interfaceC2516a2 != null) {
                    interfaceC2516a2.mo13421b();
                    return;
                }
                return;
            }
            if ("assist".equals(stringExtra)) {
                Log.i("HomeReceiver", "assist");
            }
        }
    }

    /* renamed from: a */
    public void m13419a(InterfaceC2516a interfaceC2516a) {
        this.f8705a = interfaceC2516a;
    }
}
