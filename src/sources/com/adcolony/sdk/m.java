package com.adcolony.sdk;

/* loaded from: classes.dex */
class m implements j0 {

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f499a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f500b;

        a(m mVar, String str, String str2) {
            this.f499a = str;
            this.f500b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AdColonyCustomMessageListener adColonyCustomMessageListener = com.adcolony.sdk.a.b().m().get(this.f499a);
                if (adColonyCustomMessageListener != null) {
                    adColonyCustomMessageListener.onAdColonyCustomMessage(new AdColonyCustomMessage(this.f499a, this.f500b));
                }
            } catch (RuntimeException unused) {
            }
        }
    }

    m() {
        com.adcolony.sdk.a.a("CustomMessage.controller_send", this);
    }

    @Override // com.adcolony.sdk.j0
    public void a(h0 h0Var) {
        f1 a2 = h0Var.a();
        z0.b(new a(this, c0.h(a2, "type"), c0.h(a2, "message")));
    }
}
