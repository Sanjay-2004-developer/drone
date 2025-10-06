package com.iab.omid.library.vungle.devicevolume;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;

/* loaded from: classes3.dex */
public final class d extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    private final Context f8746a;

    /* renamed from: b, reason: collision with root package name */
    private final AudioManager f8747b;

    /* renamed from: c, reason: collision with root package name */
    private final a f8748c;

    /* renamed from: d, reason: collision with root package name */
    private final c f8749d;

    /* renamed from: e, reason: collision with root package name */
    private float f8750e;

    public d(Handler handler, Context context, a aVar, c cVar) {
        super(handler);
        this.f8746a = context;
        this.f8747b = (AudioManager) context.getSystemService("audio");
        this.f8748c = aVar;
        this.f8749d = cVar;
    }

    private float a() {
        return this.f8748c.a(this.f8747b.getStreamVolume(3), this.f8747b.getStreamMaxVolume(3));
    }

    private boolean a(float f2) {
        return f2 != this.f8750e;
    }

    private void b() {
        this.f8749d.a(this.f8750e);
    }

    public void c() {
        this.f8750e = a();
        b();
        this.f8746a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    public void d() {
        this.f8746a.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        super.onChange(z);
        float a2 = a();
        if (a(a2)) {
            this.f8750e = a2;
            b();
        }
    }
}
