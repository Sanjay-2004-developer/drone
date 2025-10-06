package com.iab.omid.library.bigosg.p296c;

import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.iab.omid.library.bigosg.p294b.C6615l;
import com.iab.omid.library.bigosg.p300g.AbstractC6634a;
import java.util.Collections;
import java.util.Iterator;

/* renamed from: com.iab.omid.library.bigosg.c.b */
/* loaded from: classes3.dex */
public final class C6618b {

    /* renamed from: f */
    private static C6618b f13953f = new C6618b();

    /* renamed from: a */
    public Context f13954a;

    /* renamed from: b */
    public BroadcastReceiver f13955b;

    /* renamed from: c */
    public boolean f13956c;

    /* renamed from: d */
    public boolean f13957d;

    /* renamed from: e */
    public a f13958e;

    /* renamed from: com.iab.omid.library.bigosg.c.b$a */
    public interface a {
        /* renamed from: a */
        void mo19491a(boolean z);
    }

    private C6618b() {
    }

    /* renamed from: a */
    public static C6618b m19486a() {
        return f13953f;
    }

    /* renamed from: a */
    static /* synthetic */ void m19487a(C6618b c6618b, boolean z) {
        if (c6618b.f13957d != z) {
            c6618b.f13957d = z;
            if (c6618b.f13956c) {
                c6618b.m19488d();
                a aVar = c6618b.f13958e;
                if (aVar != null) {
                    aVar.mo19491a(c6618b.m19490c());
                }
            }
        }
    }

    /* renamed from: d */
    private void m19488d() {
        boolean z = !this.f13957d;
        Iterator it = Collections.unmodifiableCollection(C6617a.m19483a().f13951a).iterator();
        while (it.hasNext()) {
            AbstractC6634a abstractC6634a = ((C6615l) it.next()).f13935c;
            if (abstractC6634a.f13985a.get() != null) {
                C6621e.m19493a().m19500a(abstractC6634a.m19537c(), "setState", z ? "foregrounded" : "backgrounded");
            }
        }
    }

    /* renamed from: b */
    public final void m19489b() {
        this.f13955b = new BroadcastReceiver() { // from class: com.iab.omid.library.bigosg.c.b.1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                KeyguardManager keyguardManager;
                if (intent == null) {
                    return;
                }
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    C6618b.m19487a(C6618b.this, true);
                    return;
                }
                if ("android.intent.action.USER_PRESENT".equals(intent.getAction())) {
                    C6618b.m19487a(C6618b.this, false);
                } else {
                    if (!"android.intent.action.SCREEN_ON".equals(intent.getAction()) || (keyguardManager = (KeyguardManager) context.getSystemService("keyguard")) == null || keyguardManager.inKeyguardRestrictedInputMode()) {
                        return;
                    }
                    C6618b.m19487a(C6618b.this, false);
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        this.f13954a.registerReceiver(this.f13955b, intentFilter);
        this.f13956c = true;
        m19488d();
    }

    /* renamed from: c */
    public final boolean m19490c() {
        return !this.f13957d;
    }
}
