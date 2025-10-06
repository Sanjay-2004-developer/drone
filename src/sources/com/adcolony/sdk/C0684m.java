package com.adcolony.sdk;

/* renamed from: com.adcolony.sdk.m */
/* loaded from: classes.dex */
class C0684m implements InterfaceC0679j0 {

    /* renamed from: com.adcolony.sdk.m$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f642a;

        /* renamed from: b */
        final /* synthetic */ String f643b;

        a(C0684m c0684m, String str, String str2) {
            this.f642a = str;
            this.f643b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AdColonyCustomMessageListener adColonyCustomMessageListener = C0653a.m159b().m662m().get(this.f642a);
                if (adColonyCustomMessageListener != null) {
                    adColonyCustomMessageListener.onAdColonyCustomMessage(new AdColonyCustomMessage(this.f642a, this.f643b));
                }
            } catch (RuntimeException unused) {
            }
        }
    }

    C0684m() {
        C0653a.m158a("CustomMessage.controller_send", this);
    }

    @Override // com.adcolony.sdk.InterfaceC0679j0
    /* renamed from: a */
    public void mo174a(C0675h0 c0675h0) {
        C0670f1 m537a = c0675h0.m537a();
        C0711z0.m1071b(new a(this, C0660c0.m337h(m537a, "type"), C0660c0.m337h(m537a, "message")));
    }
}
