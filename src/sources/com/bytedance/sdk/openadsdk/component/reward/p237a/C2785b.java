package com.bytedance.sdk.openadsdk.component.reward.p237a;

import android.content.Intent;
import android.os.Bundle;
import android.util.SparseArray;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.C2989s;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2928a;
import com.bytedance.sdk.openadsdk.core.model.C2945r;
import com.bytedance.sdk.openadsdk.core.video.p254c.InterfaceC3015b;
import com.bytedance.sdk.openadsdk.multipro.C3136b;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* compiled from: RewardFullDataManager.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.a.b */
/* loaded from: classes2.dex */
public class C2785b {

    /* renamed from: a */
    private static final SparseArray<WeakReference<AbstractC2944q>> f10120a = new SparseArray<>();

    /* renamed from: a */
    public static void m14721a(C2784a c2784a, Intent intent, Bundle bundle) {
        m14719a(intent, c2784a);
        m14720a(bundle, c2784a);
    }

    /* renamed from: a */
    public static AbstractC2944q m14717a(Intent intent, Bundle bundle, InterfaceC3015b interfaceC3015b) {
        AbstractC2944q abstractC2944q;
        if (C3136b.m18071c()) {
            abstractC2944q = null;
            if (intent != null) {
                try {
                    String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_AD_INFO);
                    if (stringExtra != null) {
                        abstractC2944q = new C2945r(C2928a.m15973b(new JSONObject(stringExtra)));
                    }
                } catch (Exception e2) {
                    C2528l.m13483c("TTAD.RFDM", "", e2);
                }
            }
        } else {
            AbstractC2944q m16798b = C2989s.m16792a().m16798b();
            C2928a m16803g = C2989s.m16792a().m16803g();
            if (m16798b == null && m16803g != null) {
                m16798b = new C2945r(m16803g);
            }
            if (interfaceC3015b != null) {
                interfaceC3015b.mo13752a(bundle);
            }
            C2989s.m16792a().m16802f();
            abstractC2944q = m16798b;
        }
        if (bundle != null) {
            try {
                WeakReference<AbstractC2944q> weakReference = f10120a.get(bundle.getInt("meta_tmp"));
                if (weakReference != null) {
                    abstractC2944q = weakReference.get();
                }
            } catch (Throwable th) {
                C2528l.m13483c("TTAD.RFDM", "", th);
            }
        }
        if (abstractC2944q != null) {
            abstractC2944q.mo16256a(abstractC2944q.mo16401p(), 7);
        }
        return abstractC2944q;
    }

    /* renamed from: a */
    private static void m14719a(Intent intent, C2784a c2784a) {
        if (intent == null) {
            return;
        }
        c2784a.f10075G.m14895c(intent.getBooleanExtra("video_is_cached", false));
        c2784a.f10096c = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_META_MD5);
        c2784a.f10107n = intent.getIntExtra("orientation_angle", 0) == 3;
    }

    /* renamed from: a */
    public static void m14720a(Bundle bundle, C2784a c2784a) {
        if (bundle == null) {
            return;
        }
        c2784a.f10096c = bundle.getString(TTAdConstant.MULTI_PROCESS_META_MD5);
        c2784a.f10075G.m14895c(bundle.getBoolean("video_is_cached", false));
        c2784a.f10097d = bundle.getBoolean("is_mute");
        if (bundle.getLong("video_current") > 0) {
            c2784a.f10075G.m14890b(bundle.getLong("video_current", 0L));
        }
        c2784a.m14716a(bundle.getBoolean("has_show_skip_btn"));
    }

    /* renamed from: a */
    public static void m14722a(C2784a c2784a, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            AbstractC2944q abstractC2944q = c2784a.f10094a;
            f10120a.append(abstractC2944q.hashCode(), new WeakReference<>(abstractC2944q));
            bundle.putInt("meta_tmp", abstractC2944q.hashCode());
            bundle.putString(TTAdConstant.MULTI_PROCESS_META_MD5, c2784a.f10096c);
            bundle.putBoolean("video_is_cached", c2784a.f10075G.m14918x());
            bundle.putLong("video_current", c2784a.f10075G.m14901g());
            bundle.putBoolean("is_mute", c2784a.f10097d);
            bundle.putBoolean("has_show_skip_btn", c2784a.f10109p);
        } catch (Throwable th) {
            C2528l.m13483c("TTAD.RFDM", "onSaveInstanceState: ", th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x002e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m14718a(android.content.Intent r2, android.app.Activity r3, boolean r4, com.bytedance.sdk.openadsdk.core.model.C2928a r5, java.lang.String r6) {
        /*
            if (r3 != 0) goto L8
            r3 = 268435456(0x10000000, float:2.5243549E-29)
            r2.addFlags(r3)
            goto L1d
        L8:
            android.view.WindowManager r3 = r3.getWindowManager()     // Catch: java.lang.Exception -> L15
            android.view.Display r3 = r3.getDefaultDisplay()     // Catch: java.lang.Exception -> L15
            int r3 = r3.getRotation()     // Catch: java.lang.Exception -> L15
            goto L1e
        L15:
            r3 = move-exception
            java.lang.String r0 = "TTAD.RFDM"
            java.lang.String r1 = ""
            com.bytedance.sdk.component.utils.C2528l.m13483c(r0, r1, r3)
        L1d:
            r3 = 0
        L1e:
            java.lang.String r0 = "orientation_angle"
            r2.putExtra(r0, r3)
            java.lang.String r3 = "video_is_cached"
            r2.putExtra(r3, r4)
            boolean r3 = com.bytedance.sdk.openadsdk.multipro.C3136b.m18071c()
            if (r3 == 0) goto L49
            org.json.JSONObject r3 = r5.m15995k()
            if (r3 != 0) goto L3a
            java.lang.String r2 = "toJsonObj return null"
            com.bytedance.sdk.component.utils.C2528l.m13485d(r2)
            return
        L3a:
            java.lang.String r4 = "multi_process_ad_info"
            java.lang.String r3 = r3.toString()
            r2.putExtra(r4, r3)
            java.lang.String r3 = "multi_process_meta_md5"
            r2.putExtra(r3, r6)
            goto L57
        L49:
            com.bytedance.sdk.openadsdk.core.s r2 = com.bytedance.sdk.openadsdk.core.C2989s.m16792a()
            r2.m16802f()
            com.bytedance.sdk.openadsdk.core.s r2 = com.bytedance.sdk.openadsdk.core.C2989s.m16792a()
            r2.m16796a(r5)
        L57:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.p237a.C2785b.m14718a(android.content.Intent, android.app.Activity, boolean, com.bytedance.sdk.openadsdk.core.model.a, java.lang.String):void");
    }
}
