package com.iab.omid.library.adcolony.p287a;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;

/* renamed from: com.iab.omid.library.adcolony.a.d */
/* loaded from: classes3.dex */
public final class C6463d extends ContentObserver {

    /* renamed from: a */
    private final Context f13488a;

    /* renamed from: b */
    private final AudioManager f13489b;

    /* renamed from: c */
    private final C6460a f13490c;

    /* renamed from: d */
    private final InterfaceC6462c f13491d;

    /* renamed from: e */
    private float f13492e;

    public C6463d(Handler handler, Context context, C6460a c6460a, InterfaceC6462c interfaceC6462c) {
        super(handler);
        this.f13488a = context;
        this.f13489b = (AudioManager) context.getSystemService("audio");
        this.f13490c = c6460a;
        this.f13491d = interfaceC6462c;
    }

    /* renamed from: a */
    private boolean m18764a(float f2) {
        return f2 != this.f13492e;
    }

    /* renamed from: c */
    private float m18765c() {
        return this.f13490c.m18761a(this.f13489b.getStreamVolume(3), this.f13489b.getStreamMaxVolume(3));
    }

    /* renamed from: d */
    private void m18766d() {
        this.f13491d.mo18763a(this.f13492e);
    }

    /* renamed from: a */
    public void m18767a() {
        this.f13492e = m18765c();
        m18766d();
        this.f13488a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    /* renamed from: b */
    public void m18768b() {
        this.f13488a.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        super.onChange(z);
        float m18765c = m18765c();
        if (m18764a(m18765c)) {
            this.f13492e = m18765c;
            m18766d();
        }
    }
}
