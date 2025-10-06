package com.mbridge.msdk.mbsignalcommon.windvane;

import android.content.Context;
import com.mbridge.msdk.mbsignalcommon.base.C7865e;
import java.util.HashMap;

/* compiled from: WindVaneApiManager.java */
/* renamed from: com.mbridge.msdk.mbsignalcommon.windvane.f */
/* loaded from: classes3.dex */
public final class C7882f {

    /* renamed from: a */
    private static HashMap<String, Class> f21937a = new HashMap<>();

    /* renamed from: b */
    private Context f21938b;

    /* renamed from: c */
    private Object f21939c;

    /* renamed from: d */
    private WindVaneWebView f21940d;

    public C7882f(Context context, WindVaneWebView windVaneWebView) {
        this.f21938b = context;
        this.f21940d = windVaneWebView;
        try {
            m27077a(C7865e.f21861a, Class.forName("com.mbridge.msdk.interstitial.signalcommon.interstitial"));
        } catch (ClassNotFoundException unused) {
        }
        try {
            m27077a(C7865e.f21862b, Class.forName("com.mbridge.msdk.video.signal.communication.RewardSignal"));
        } catch (ClassNotFoundException unused2) {
        }
        try {
            m27077a(C7865e.f21863c, Class.forName("com.mbridge.msdk.video.signal.communication.VideoCommunication"));
        } catch (ClassNotFoundException unused3) {
        }
        try {
            m27077a(C7865e.f21864d, Class.forName("com.mbridge.msdk.interactiveads.signalcommon.Interactive"));
        } catch (ClassNotFoundException unused4) {
        }
        try {
            m27077a(C7865e.f21865e, Class.forName("com.mbridge.msdk.mbsignalcommon.mraid.MraidSignalCommunication"));
        } catch (ClassNotFoundException unused5) {
        }
        try {
            m27077a(C7865e.f21866f, Class.forName("com.mbridge.msdk.mbsignalcommon.communication.BannerSignalPlugin"));
        } catch (ClassNotFoundException unused6) {
        }
        try {
            m27077a(C7865e.f21867g, Class.forName("com.mbridge.msdk.splash.signal.SplashSignal"));
        } catch (ClassNotFoundException unused7) {
        }
        try {
            m27077a(C7865e.f21868h, Class.forName("com.mbridge.msdk.mbsignalcommon.webEnvCheck.WebGLCheckSignal"));
        } catch (ClassNotFoundException unused8) {
        }
    }

    /* renamed from: a */
    public final void m27075a(Context context) {
        this.f21938b = context;
    }

    /* renamed from: a */
    public final void m27076a(Object obj) {
        this.f21939c = obj;
    }

    /* renamed from: a */
    private Object m27073a(String str, WindVaneWebView windVaneWebView, Context context) {
        Class cls = f21937a.get(str);
        if (cls == null) {
            return null;
        }
        try {
            if (!AbstractC7884h.class.isAssignableFrom(cls)) {
                return null;
            }
            AbstractC7884h abstractC7884h = (AbstractC7884h) cls.newInstance();
            abstractC7884h.initialize(context, windVaneWebView);
            abstractC7884h.initialize(this.f21939c, windVaneWebView);
            return abstractC7884h;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public final void m27077a(String str, Class cls) {
        if (f21937a == null) {
            f21937a = new HashMap<>();
        }
        f21937a.put(str, cls);
    }

    /* renamed from: a */
    public final Object m27074a(String str) {
        if (f21937a == null) {
            f21937a = new HashMap<>();
        }
        return m27073a(str, this.f21940d, this.f21938b);
    }
}
