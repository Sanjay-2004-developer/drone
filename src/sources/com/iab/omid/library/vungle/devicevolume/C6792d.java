package com.iab.omid.library.vungle.devicevolume;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;

/* renamed from: com.iab.omid.library.vungle.devicevolume.d */
/* loaded from: classes3.dex */
public final class C6792d extends ContentObserver {

    /* renamed from: a */
    private final Context f14438a;

    /* renamed from: b */
    private final AudioManager f14439b;

    /* renamed from: c */
    private final C6789a f14440c;

    /* renamed from: d */
    private final InterfaceC6791c f14441d;

    /* renamed from: e */
    private float f14442e;

    public C6792d(Handler handler, Context context, C6789a c6789a, InterfaceC6791c interfaceC6791c) {
        super(handler);
        this.f14438a = context;
        this.f14439b = (AudioManager) context.getSystemService("audio");
        this.f14440c = c6789a;
        this.f14441d = interfaceC6791c;
    }

    /* renamed from: a */
    private float m20299a() {
        return this.f14440c.m20296a(this.f14439b.getStreamVolume(3), this.f14439b.getStreamMaxVolume(3));
    }

    /* renamed from: a */
    private boolean m20300a(float f2) {
        return f2 != this.f14442e;
    }

    /* renamed from: b */
    private void m20301b() {
        this.f14441d.mo20298a(this.f14442e);
    }

    /* renamed from: c */
    public void m20302c() {
        this.f14442e = m20299a();
        m20301b();
        this.f14438a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    /* renamed from: d */
    public void m20303d() {
        this.f14438a.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        super.onChange(z);
        float m20299a = m20299a();
        if (m20300a(m20299a)) {
            this.f14442e = m20299a;
            m20301b();
        }
    }
}
