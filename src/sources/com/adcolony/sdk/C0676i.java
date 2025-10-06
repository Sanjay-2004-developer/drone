package com.adcolony.sdk;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;

/* renamed from: com.adcolony.sdk.i */
/* loaded from: classes.dex */
class C0676i extends ContentObserver {

    /* renamed from: a */
    private AudioManager f511a;

    /* renamed from: b */
    private AdColonyInterstitial f512b;

    C0676i(Handler handler, AdColonyInterstitial adColonyInterstitial) {
        super(handler);
        Context m152a = C0653a.m152a();
        if (m152a != null) {
            this.f511a = (AudioManager) m152a.getSystemService("audio");
            this.f512b = adColonyInterstitial;
            m152a.getApplicationContext().getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
        }
    }

    /* renamed from: a */
    void m542a() {
        Context m152a = C0653a.m152a();
        if (m152a != null) {
            m152a.getApplicationContext().getContentResolver().unregisterContentObserver(this);
        }
        this.f512b = null;
        this.f511a = null;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        return false;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        AdColonyInterstitial adColonyInterstitial;
        if (this.f511a == null || (adColonyInterstitial = this.f512b) == null || adColonyInterstitial.m121d() == null) {
            return;
        }
        C0670f1 m323b = C0660c0.m323b();
        C0660c0.m317a(m323b, "audio_percentage", (this.f511a.getStreamVolume(3) / 15.0f) * 100.0f);
        C0660c0.m320a(m323b, "ad_session_id", this.f512b.m121d().m272a());
        C0660c0.m327b(m323b, "id", this.f512b.m121d().m281c());
        new C0675h0("AdContainer.on_audio_change", this.f512b.m121d().m300k(), m323b).m541c();
    }
}
