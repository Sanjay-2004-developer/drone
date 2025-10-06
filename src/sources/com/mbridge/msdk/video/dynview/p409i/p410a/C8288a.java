package com.mbridge.msdk.video.dynview.p409i.p410a;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.p344f.C7630b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7737l;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.video.dynview.C8271c;
import com.mbridge.msdk.video.dynview.p407g.C8284a;
import java.util.List;
import java.util.Map;

/* compiled from: ChoiceOneDrawBitBg.java */
/* renamed from: com.mbridge.msdk.video.dynview.i.a.a */
/* loaded from: classes4.dex */
public class C8288a {

    /* renamed from: a */
    private static volatile C8288a f23443a;

    /* renamed from: b */
    private View f23444b;

    /* renamed from: c */
    private Bitmap f23445c;

    /* renamed from: d */
    private Bitmap f23446d;

    private C8288a() {
    }

    /* renamed from: a */
    public static C8288a m28231a() {
        C8288a c8288a;
        if (f23443a == null) {
            synchronized (C8288a.class) {
                if (f23443a == null) {
                    f23443a = new C8288a();
                }
                c8288a = f23443a;
            }
            return c8288a;
        }
        return f23443a;
    }

    /* renamed from: a */
    public final void m28233a(Map<String, Bitmap> map, C8271c c8271c, View view) {
        if (view == null || c8271c == null || map == null || map.size() == 0 || map.size() < 2 || c8271c.m28141g() == null || c8271c.m28141g().size() < 2) {
            return;
        }
        this.f23444b = view;
        int m28139e = c8271c.m28139e();
        float m28138d = c8271c.m28138d();
        float m28137c = c8271c.m28137c();
        try {
            List<CampaignEx> m28141g = c8271c.m28141g();
            String md5 = m28141g.get(0) != null ? SameMD5.getMD5(m28141g.get(0).getImageUrl()) : "";
            String md52 = m28141g.get(1) != null ? SameMD5.getMD5(m28141g.get(1).getImageUrl()) : "";
            Bitmap bitmap = (TextUtils.isEmpty(md5) || !map.containsKey(md5)) ? null : map.get(md5);
            Bitmap bitmap2 = (TextUtils.isEmpty(md52) || !map.containsKey(md52)) ? null : map.get(md52);
            if (bitmap == null || bitmap.isRecycled() || bitmap2 == null || bitmap2.isRecycled()) {
                return;
            }
            m28232a(m28139e, m28138d, m28137c, bitmap, bitmap2);
        } catch (Exception e2) {
            C7712aa.m26198d("ChoiceOneDrawBitBg", e2.getMessage());
        }
    }

    /* renamed from: a */
    private synchronized void m28232a(final int i2, final float f2, final float f3, final Bitmap bitmap, Bitmap bitmap2) {
        try {
            C7630b.m25754d().execute(new Runnable() { // from class: com.mbridge.msdk.video.dynview.i.a.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        Bitmap m26368a = C7737l.m26368a(bitmap, 10);
                        Bitmap m26368a2 = C7737l.m26368a(bitmap, 10);
                        final C8284a.a m28195a = C8284a.m28195a();
                        m28195a.m28208a(i2).mo28209a(m26368a).mo28213b(m26368a2);
                        if (i2 == 2) {
                            float f4 = f2;
                            float f5 = f3;
                            if (f4 > f5) {
                                m28195a.m28207a(f4).mo28212b(f3);
                            } else {
                                m28195a.m28207a(f5).mo28212b(f2);
                            }
                        } else {
                            m28195a.m28207a(f2).mo28212b(f3);
                        }
                        if (C8288a.this.f23444b != null) {
                            C8288a.this.f23444b.post(new Runnable() { // from class: com.mbridge.msdk.video.dynview.i.a.a.1.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    if (C8288a.this.f23444b == null || m28195a.m28211a() == null) {
                                        return;
                                    }
                                    C8288a.this.f23444b.setBackground(m28195a.m28211a());
                                }
                            });
                        }
                    } catch (Exception e2) {
                        C7712aa.m26198d("ChoiceOneDrawBitBg", e2.getMessage());
                    }
                }
            });
        } catch (Exception e2) {
            C7712aa.m26192a("ChoiceOneDrawBitBg", e2.getMessage());
        }
    }

    /* renamed from: b */
    public final void m28234b() {
        if (this.f23444b != null) {
            this.f23444b = null;
        }
        Bitmap bitmap = this.f23445c;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f23445c.recycle();
            this.f23445c = null;
        }
        Bitmap bitmap2 = this.f23446d;
        if (bitmap2 == null || bitmap2.isRecycled()) {
            return;
        }
        this.f23446d.recycle();
        this.f23446d = null;
    }
}
