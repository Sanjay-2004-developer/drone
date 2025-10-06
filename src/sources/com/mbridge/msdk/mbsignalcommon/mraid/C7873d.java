package com.mbridge.msdk.mbsignalcommon.mraid;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import java.lang.ref.WeakReference;

/* compiled from: MraidVolumeChangeReceiver.java */
/* renamed from: com.mbridge.msdk.mbsignalcommon.mraid.d */
/* loaded from: classes3.dex */
public final class C7873d {

    /* renamed from: a */
    public static double f21888a = -1.0d;

    /* renamed from: b */
    private Context f21889b;

    /* renamed from: c */
    private AudioManager f21890c;

    /* renamed from: d */
    private boolean f21891d = false;

    /* renamed from: e */
    private b f21892e;

    /* renamed from: f */
    private a f21893f;

    /* compiled from: MraidVolumeChangeReceiver.java */
    /* renamed from: com.mbridge.msdk.mbsignalcommon.mraid.d$b */
    public interface b {
        /* renamed from: a */
        void mo26613a(double d2);
    }

    public C7873d(Context context) {
        this.f21889b = context;
        this.f21890c = (AudioManager) context.getApplicationContext().getSystemService("audio");
    }

    /* renamed from: a */
    public final double m27056a() {
        AudioManager audioManager = this.f21890c;
        double streamVolume = ((this.f21890c != null ? r3.getStreamVolume(3) : -1) * 100.0d) / (audioManager != null ? audioManager.getStreamMaxVolume(3) : -1);
        f21888a = streamVolume;
        return streamVolume;
    }

    /* renamed from: b */
    public final b m27058b() {
        return this.f21892e;
    }

    /* renamed from: a */
    public final void m27057a(b bVar) {
        this.f21892e = bVar;
    }

    /* renamed from: c */
    public final void m27059c() {
        if (this.f21889b != null) {
            this.f21893f = new a(this);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
            this.f21889b.registerReceiver(this.f21893f, intentFilter);
            this.f21891d = true;
        }
    }

    /* renamed from: d */
    public final void m27060d() {
        Context context;
        if (!this.f21891d || (context = this.f21889b) == null) {
            return;
        }
        try {
            context.unregisterReceiver(this.f21893f);
            this.f21892e = null;
            this.f21891d = false;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* compiled from: MraidVolumeChangeReceiver.java */
    /* renamed from: com.mbridge.msdk.mbsignalcommon.mraid.d$a */
    private static class a extends BroadcastReceiver {

        /* renamed from: a */
        private WeakReference<C7873d> f21894a;

        public a(C7873d c7873d) {
            this.f21894a = new WeakReference<>(c7873d);
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            C7873d c7873d;
            b m27058b;
            if (!"android.media.VOLUME_CHANGED_ACTION".equals(intent.getAction()) || intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1) != 3 || (c7873d = this.f21894a.get()) == null || (m27058b = c7873d.m27058b()) == null) {
                return;
            }
            double m27056a = c7873d.m27056a();
            if (m27056a >= 0.0d) {
                m27058b.mo26613a(m27056a);
            }
        }
    }
}
