package com.adcolony.sdk;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;

/* loaded from: classes.dex */
class i extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    private AudioManager f413a;

    /* renamed from: b, reason: collision with root package name */
    private AdColonyInterstitial f414b;

    i(Handler handler, AdColonyInterstitial adColonyInterstitial) {
        super(handler);
        Context a2 = a.a();
        if (a2 != null) {
            this.f413a = (AudioManager) a2.getSystemService("audio");
            this.f414b = adColonyInterstitial;
            a2.getApplicationContext().getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
        }
    }

    void a() {
        Context a2 = a.a();
        if (a2 != null) {
            a2.getApplicationContext().getContentResolver().unregisterContentObserver(this);
        }
        this.f414b = null;
        this.f413a = null;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        return false;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        AdColonyInterstitial adColonyInterstitial;
        if (this.f413a == null || (adColonyInterstitial = this.f414b) == null || adColonyInterstitial.d() == null) {
            return;
        }
        f1 b2 = c0.b();
        c0.a(b2, "audio_percentage", (this.f413a.getStreamVolume(3) / 15.0f) * 100.0f);
        c0.a(b2, "ad_session_id", this.f414b.d().a());
        c0.b(b2, "id", this.f414b.d().c());
        new h0("AdContainer.on_audio_change", this.f414b.d().k(), b2).c();
    }
}
