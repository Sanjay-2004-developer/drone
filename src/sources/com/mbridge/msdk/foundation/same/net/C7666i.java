package com.mbridge.msdk.foundation.same.net;

import android.os.Process;
import com.mbridge.msdk.foundation.same.net.p346b.C7637a;
import com.mbridge.msdk.foundation.same.net.p350f.C7651a;
import com.mbridge.msdk.foundation.same.net.stack.C7673a;
import com.mbridge.msdk.foundation.same.net.stack.InterfaceC7674b;
import com.mbridge.msdk.foundation.same.net.stack.OkHttpStack;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.p330f.C7524b;

/* compiled from: NetworkDispatcher.java */
/* renamed from: com.mbridge.msdk.foundation.same.net.i */
/* loaded from: classes3.dex */
public class C7666i {

    /* renamed from: a */
    private static final String f20801a = "i";

    /* renamed from: b */
    private InterfaceC7674b f20802b;

    /* renamed from: c */
    private InterfaceC7659h f20803c;

    /* renamed from: d */
    private InterfaceC7638c f20804d;

    public C7666i(InterfaceC7638c interfaceC7638c) {
        m25857a();
        this.f20803c = new C7651a(this.f20802b, interfaceC7638c);
        this.f20804d = interfaceC7638c;
    }

    public C7666i(InterfaceC7638c interfaceC7638c, InterfaceC7674b interfaceC7674b) {
        if (interfaceC7674b == null) {
            m25857a();
        } else {
            this.f20802b = interfaceC7674b;
        }
        this.f20803c = new C7651a(this.f20802b, interfaceC7638c);
        this.f20804d = interfaceC7638c;
    }

    /* renamed from: a */
    public final void m25858a(AbstractC7667j abstractC7667j) {
        Process.setThreadPriority(10);
        try {
            this.f20804d.mo25791c(abstractC7667j);
            if (abstractC7667j.m25873d()) {
                abstractC7667j.m25868a("network-discard-cancelled");
                this.f20804d.mo25790b(abstractC7667j);
                this.f20804d.mo25786a(abstractC7667j);
            } else {
                this.f20804d.mo25792d(abstractC7667j);
                this.f20804d.mo25789a((AbstractC7667j<?>) abstractC7667j, abstractC7667j.mo25797a(this.f20803c.mo25810a(abstractC7667j)));
            }
        } catch (C7637a e2) {
            this.f20804d.mo25788a((AbstractC7667j<?>) abstractC7667j, e2);
        } catch (Exception e3) {
            C7712aa.m26198d(f20801a, "Unhandled exception " + e3.getMessage());
            this.f20804d.mo25788a((AbstractC7667j<?>) abstractC7667j, new C7637a(4, null));
        }
    }

    /* renamed from: a */
    private void m25857a() {
        try {
            if (C7524b.m25063b()) {
                this.f20802b = new C7673a();
                return;
            }
        } catch (Throwable th) {
            C7712aa.m26198d(f20801a, th.getMessage());
        }
        this.f20802b = new OkHttpStack();
    }
}
