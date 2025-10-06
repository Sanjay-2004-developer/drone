package com.adcolony.sdk;

/* loaded from: classes.dex */
public class AdColonyCustomMessage {

    /* renamed from: a */
    private String f150a;

    /* renamed from: b */
    private String f151b;

    /* renamed from: com.adcolony.sdk.AdColonyCustomMessage$a */
    class RunnableC0645a implements Runnable {
        RunnableC0645a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AdColony.m63b();
            C0670f1 m323b = C0660c0.m323b();
            C0660c0.m320a(m323b, "type", AdColonyCustomMessage.this.f150a);
            C0660c0.m320a(m323b, "message", AdColonyCustomMessage.this.f151b);
            new C0675h0("CustomMessage.native_send", 1, m323b).m541c();
        }
    }

    public AdColonyCustomMessage(String str, String str2) {
        if (C0711z0.m1082e(str) || C0711z0.m1082e(str2)) {
            this.f150a = str;
            this.f151b = str2;
        }
    }

    public String getMessage() {
        return this.f151b;
    }

    public String getType() {
        return this.f150a;
    }

    public void send() {
        AdColony.m60a(new RunnableC0645a());
    }

    public AdColonyCustomMessage set(String str, String str2) {
        this.f150a = str;
        this.f151b = str2;
        return this;
    }
}
