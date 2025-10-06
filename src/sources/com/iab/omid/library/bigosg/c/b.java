package com.iab.omid.library.bigosg.c;

import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.iab.omid.library.bigosg.b.l;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: f, reason: collision with root package name */
    private static b f8261f = new b();

    /* renamed from: a, reason: collision with root package name */
    public Context f8262a;

    /* renamed from: b, reason: collision with root package name */
    public BroadcastReceiver f8263b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f8264c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f8265d;

    /* renamed from: e, reason: collision with root package name */
    public a f8266e;

    public interface a {
        void a(boolean z);
    }

    private b() {
    }

    public static b a() {
        return f8261f;
    }

    static /* synthetic */ void a(b bVar, boolean z) {
        if (bVar.f8265d != z) {
            bVar.f8265d = z;
            if (bVar.f8264c) {
                bVar.d();
                a aVar = bVar.f8266e;
                if (aVar != null) {
                    aVar.a(bVar.c());
                }
            }
        }
    }

    private void d() {
        boolean z = !this.f8265d;
        Iterator it = Collections.unmodifiableCollection(com.iab.omid.library.bigosg.c.a.a().f8259a).iterator();
        while (it.hasNext()) {
            com.iab.omid.library.bigosg.g.a aVar = ((l) it.next()).f8243c;
            if (aVar.f8293a.get() != null) {
                e.a().a(aVar.c(), "setState", z ? "foregrounded" : "backgrounded");
            }
        }
    }

    public final void b() {
        this.f8263b = new BroadcastReceiver() { // from class: com.iab.omid.library.bigosg.c.b.1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                KeyguardManager keyguardManager;
                if (intent == null) {
                    return;
                }
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    b.a(b.this, true);
                    return;
                }
                if ("android.intent.action.USER_PRESENT".equals(intent.getAction())) {
                    b.a(b.this, false);
                } else {
                    if (!"android.intent.action.SCREEN_ON".equals(intent.getAction()) || (keyguardManager = (KeyguardManager) context.getSystemService("keyguard")) == null || keyguardManager.inKeyguardRestrictedInputMode()) {
                        return;
                    }
                    b.a(b.this, false);
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        this.f8262a.registerReceiver(this.f8263b, intentFilter);
        this.f8264c = true;
        d();
    }

    public final boolean c() {
        return !this.f8265d;
    }
}
