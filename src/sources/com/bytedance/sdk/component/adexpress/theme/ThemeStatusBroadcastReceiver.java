package com.bytedance.sdk.component.adexpress.theme;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.bytedance.sdk.component.utils.C2528l;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public class ThemeStatusBroadcastReceiver extends BroadcastReceiver {

    /* renamed from: a */
    private WeakReference<InterfaceC2278a> f7639a;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        C2528l.m13477b("ThemeStatusBroadcastReceiver", "====ubject status update====");
        if (intent == null) {
            return;
        }
        int intExtra = intent.getIntExtra("theme_status_change", 0);
        WeakReference<InterfaceC2278a> weakReference = this.f7639a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f7639a.get().mo12086b(intExtra);
    }

    /* renamed from: a */
    public void m12147a(InterfaceC2278a interfaceC2278a) {
        this.f7639a = new WeakReference<>(interfaceC2278a);
    }
}
