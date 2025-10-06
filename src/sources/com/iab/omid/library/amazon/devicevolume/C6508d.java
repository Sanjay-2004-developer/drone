package com.iab.omid.library.amazon.devicevolume;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;

/* renamed from: com.iab.omid.library.amazon.devicevolume.d */
/* loaded from: classes3.dex */
public final class C6508d extends ContentObserver {

    /* renamed from: a */
    private final Context f13629a;

    /* renamed from: b */
    private final AudioManager f13630b;

    /* renamed from: c */
    private final C6505a f13631c;

    /* renamed from: d */
    private final InterfaceC6507c f13632d;

    /* renamed from: e */
    private float f13633e;

    public C6508d(Handler handler, Context context, C6505a c6505a, InterfaceC6507c interfaceC6507c) {
        super(handler);
        this.f13629a = context;
        this.f13630b = (AudioManager) context.getSystemService("audio");
        this.f13631c = c6505a;
        this.f13632d = interfaceC6507c;
    }

    /* renamed from: a */
    private float m19011a() {
        return this.f13631c.m19008a(this.f13630b.getStreamVolume(3), this.f13630b.getStreamMaxVolume(3));
    }

    /* renamed from: a */
    private boolean m19012a(float f2) {
        return f2 != this.f13633e;
    }

    /* renamed from: b */
    private void m19013b() {
        this.f13632d.mo19010a(this.f13633e);
    }

    /* renamed from: c */
    public void m19014c() {
        this.f13633e = m19011a();
        m19013b();
        this.f13629a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    /* renamed from: d */
    public void m19015d() {
        this.f13629a.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        super.onChange(z);
        float m19011a = m19011a();
        if (m19012a(m19011a)) {
            this.f13633e = m19011a;
            m19013b();
        }
    }
}
