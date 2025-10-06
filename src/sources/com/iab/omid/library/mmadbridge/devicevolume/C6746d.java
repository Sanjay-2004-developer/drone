package com.iab.omid.library.mmadbridge.devicevolume;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;

/* renamed from: com.iab.omid.library.mmadbridge.devicevolume.d */
/* loaded from: classes3.dex */
public final class C6746d extends ContentObserver {

    /* renamed from: a */
    private final Context f14313a;

    /* renamed from: b */
    private final AudioManager f14314b;

    /* renamed from: c */
    private final C6743a f14315c;

    /* renamed from: d */
    private final InterfaceC6745c f14316d;

    /* renamed from: e */
    private float f14317e;

    public C6746d(Handler handler, Context context, C6743a c6743a, InterfaceC6745c interfaceC6745c) {
        super(handler);
        this.f14313a = context;
        this.f14314b = (AudioManager) context.getSystemService("audio");
        this.f14315c = c6743a;
        this.f14316d = interfaceC6745c;
    }

    /* renamed from: a */
    private float m20064a() {
        return this.f14315c.m20061a(this.f14314b.getStreamVolume(3), this.f14314b.getStreamMaxVolume(3));
    }

    /* renamed from: a */
    private boolean m20065a(float f2) {
        return f2 != this.f14317e;
    }

    /* renamed from: b */
    private void m20066b() {
        this.f14316d.mo20063a(this.f14317e);
    }

    /* renamed from: c */
    public void m20067c() {
        this.f14317e = m20064a();
        m20066b();
        this.f14313a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    /* renamed from: d */
    public void m20068d() {
        this.f14313a.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        super.onChange(z);
        float m20064a = m20064a();
        if (m20065a(m20064a)) {
            this.f14317e = m20064a;
            m20066b();
        }
    }
}
