package com.mbridge.msdk.shake;

import android.content.Context;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.text.TextUtils;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.same.C7604a;
import com.mbridge.msdk.foundation.same.report.C7695k;
import com.mbridge.msdk.foundation.same.report.C7701q;

/* compiled from: NativeShakeManager.java */
/* renamed from: com.mbridge.msdk.shake.a */
/* loaded from: classes3.dex */
public final class C8112a {

    /* renamed from: a */
    private SensorManager f22672a;

    /* compiled from: NativeShakeManager.java */
    /* renamed from: com.mbridge.msdk.shake.a$a */
    private static class a {

        /* renamed from: a */
        static C8112a f22673a = new C8112a();
    }

    private C8112a() {
    }

    /* renamed from: a */
    public static C8112a m27553a() {
        return a.f22673a;
    }

    /* renamed from: b */
    public final void m27555b(SensorEventListener sensorEventListener) {
        SensorManager sensorManager = this.f22672a;
        if (sensorManager != null) {
            try {
                sensorManager.unregisterListener(sensorEventListener);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public final void m27554a(SensorEventListener sensorEventListener) {
        Context m25238g = C7535b.m25216d().m25238g();
        if (m25238g != null) {
            try {
                if (this.f22672a == null) {
                    this.f22672a = (SensorManager) m25238g.getSystemService("sensor");
                }
                this.f22672a.registerListener(sensorEventListener, this.f22672a.getDefaultSensor(1), 2);
            } catch (Exception e2) {
                e2.printStackTrace();
                String message = e2.getMessage();
                if (m25238g != null) {
                    try {
                        if (TextUtils.isEmpty(message)) {
                            return;
                        }
                        StringBuffer stringBuffer = new StringBuffer("key=2000106&");
                        if (!TextUtils.isEmpty(C7604a.f20488l)) {
                            stringBuffer.append("b=" + C7604a.f20488l + C7198a.i.f17665c);
                        }
                        if (!TextUtils.isEmpty(C7604a.f20489m)) {
                            stringBuffer.append("c=" + C7604a.f20489m + C7198a.i.f17665c);
                        }
                        stringBuffer.append("reason=" + message);
                        if (C7695k.m26035a().m26047c()) {
                            C7695k.m26035a().m26045a(stringBuffer.toString());
                        } else {
                            C7701q.m26151b(m25238g, stringBuffer.toString());
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            }
        }
    }
}
