package com.mbridge.msdk.foundation.p335c;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p335c.p336a.C7531a;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.widget.FeedBackButton;
import com.mbridge.msdk.widget.dialog.MBFeedBackDialog;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;

/* compiled from: FeedbackManager.java */
/* renamed from: com.mbridge.msdk.foundation.c.b */
/* loaded from: classes3.dex */
public final class C7532b {

    /* renamed from: a */
    public static int f20156a = -2;

    /* renamed from: b */
    public static int f20157b = -2;

    /* renamed from: c */
    public static volatile boolean f20158c = false;

    /* renamed from: d */
    private final ConcurrentHashMap<String, C7531a> f20159d;

    /* renamed from: e */
    private final RelativeLayout.LayoutParams f20160e;

    /* renamed from: f */
    private C7353e f20161f;

    private C7532b() {
        this.f20159d = new ConcurrentHashMap<>();
        this.f20160e = new RelativeLayout.LayoutParams(f20156a, f20157b);
    }

    /* compiled from: FeedbackManager.java */
    /* renamed from: com.mbridge.msdk.foundation.c.b$a */
    static class a {

        /* renamed from: a */
        private static final C7532b f20162a = new C7532b();
    }

    /* renamed from: a */
    public static C7532b m25161a() {
        return a.f20162a;
    }

    /* renamed from: a */
    public final Activity m25164a(Context context) {
        Activity activity;
        Activity activity2;
        Context m25231c = C7535b.m25216d().m25231c();
        Activity activity3 = null;
        try {
            activity = m25231c instanceof Activity ? (Activity) m25231c : null;
        } catch (Exception e2) {
            e = e2;
        }
        try {
            if ((context instanceof Activity) && !((Activity) context).isDestroyed()) {
                activity = (Activity) context;
            }
            WeakReference<Activity> m25218a = C7535b.m25216d().m25218a();
            if (m25218a != null && (activity2 = m25218a.get()) != null && !activity2.isFinishing() && !activity2.isDestroyed()) {
                activity = activity2;
            }
            if (activity == null || activity.isFinishing()) {
                return null;
            }
            if (activity.isDestroyed()) {
                return null;
            }
            return activity;
        } catch (Exception e3) {
            e = e3;
            activity3 = activity;
            e.printStackTrace();
            return activity3;
        }
    }

    /* renamed from: a */
    private boolean m25162a(Context context, MBFeedBackDialog mBFeedBackDialog) {
        Activity m25164a = m25164a(context);
        if (m25164a == null || mBFeedBackDialog == null || m25164a.isDestroyed()) {
            return false;
        }
        try {
            if (mBFeedBackDialog.isShowing() || m25164a.isFinishing()) {
                return false;
            }
            mBFeedBackDialog.show();
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    public final boolean m25176a(String str, Context context, MBFeedBackDialog mBFeedBackDialog) {
        if (mBFeedBackDialog == null) {
            C7712aa.m26195b("", "mbAlertDialog  is null");
            return false;
        }
        return m25162a(context, mBFeedBackDialog);
    }

    /* renamed from: a */
    public final void m25169a(String str, int i2, ViewGroup viewGroup) {
        C7531a m25165a = m25165a(str);
        if (m25165a.m25151c() != null) {
            m25165a.m25143a(i2);
            if (i2 == 0) {
                m25171a(str, C7535b.m25216d().m25238g(), viewGroup, (ViewGroup.LayoutParams) null, (InterfaceC7530a) null);
            }
        }
    }

    /* renamed from: a */
    public final void m25167a(String str, int i2, int i3, int i4, float f2, float f3, float f4, String str2, String str3, float f5, JSONArray jSONArray) {
        C7531a m25165a = m25165a(str);
        Context m25238g = C7535b.m25216d().m25238g();
        m25165a.m25144a(C7717af.m26267b(m25238g, f2), C7717af.m26267b(m25238g, f3), C7717af.m26267b(m25238g, i2), C7717af.m26267b(m25238g, i3), C7717af.m26267b(m25238g, i4), f4, str2, str3, f5, jSONArray);
    }

    /* renamed from: b */
    public final boolean m25179b() {
        C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
        this.f20161f = m24393b;
        if (m24393b != null) {
            return false;
        }
        this.f20161f = C7354f.m24384a().m24392b();
        return false;
    }

    /* renamed from: a */
    public final void m25172a(String str, InterfaceC7530a interfaceC7530a) {
        C7531a m25165a = m25165a(str);
        if (interfaceC7530a != null) {
            m25165a.m25145a(new C7531a.a(str, interfaceC7530a));
        }
    }

    /* renamed from: a */
    public final void m25171a(String str, Context context, ViewGroup viewGroup, ViewGroup.LayoutParams layoutParams, InterfaceC7530a interfaceC7530a) {
        if (m25179b()) {
            C7531a m25165a = m25165a(str);
            if (interfaceC7530a != null) {
                m25165a.m25145a(new C7531a.a(str, interfaceC7530a));
            }
            FeedBackButton m25151c = m25165a.m25151c();
            if (m25151c != null) {
                if (layoutParams == null) {
                    int m26267b = C7717af.m26267b(C7535b.m25216d().m25238g(), 10.0f);
                    this.f20160e.setMargins(m26267b, m26267b, m26267b, m26267b);
                    layoutParams = this.f20160e;
                }
                ViewGroup viewGroup2 = (ViewGroup) m25151c.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.removeView(m25151c);
                }
                Activity m25164a = m25164a(context);
                if (m25164a != null && viewGroup == null) {
                    viewGroup = (ViewGroup) m25164a.findViewById(R.id.content);
                }
                if (viewGroup != null) {
                    viewGroup.removeView(m25151c);
                    viewGroup.addView(m25151c, layoutParams);
                }
            }
        }
    }

    /* renamed from: a */
    public final void m25170a(String str, int i2, InterfaceC7530a interfaceC7530a) {
        C7531a m25165a = m25165a(str);
        m25165a.m25145a(new C7531a.a(str, interfaceC7530a));
        if (i2 == 1) {
            m25165a.m25149b();
        } else {
            m25165a.m25142a();
        }
    }

    /* renamed from: a */
    public final void m25173a(String str, CampaignEx campaignEx) {
        m25165a(str).m25146a(campaignEx);
    }

    /* renamed from: a */
    public final void m25166a(String str, int i2) {
        m25165a(str).m25150b(i2);
    }

    /* renamed from: b */
    public final void m25178b(String str, int i2) {
        m25165a(str).m25152c(i2);
    }

    /* renamed from: a */
    public final void m25175a(String str, String str2) {
        m25165a(str).m25148a(str2);
    }

    /* renamed from: a */
    public final C7531a m25165a(String str) {
        C7531a c7531a;
        if (TextUtils.isEmpty(str)) {
            str = C7535b.m25216d().m25239h();
        }
        if (!this.f20159d.containsKey(str)) {
            c7531a = new C7531a(str);
            this.f20159d.put(str, c7531a);
        } else {
            c7531a = this.f20159d.get(str);
        }
        if (c7531a != null) {
            return c7531a;
        }
        C7531a c7531a2 = new C7531a(str);
        this.f20159d.put(str, c7531a2);
        return c7531a2;
    }

    /* renamed from: d */
    private C7531a m25163d(String str) {
        if (TextUtils.isEmpty(str)) {
            str = C7535b.m25216d().m25239h();
        }
        if (this.f20159d.containsKey(str)) {
            return this.f20159d.get(str);
        }
        return null;
    }

    /* renamed from: a */
    public final void m25174a(String str, FeedBackButton feedBackButton) {
        m25165a(str).m25147a(feedBackButton);
    }

    /* renamed from: b */
    public final FeedBackButton m25177b(String str) {
        return m25165a(str).m25151c();
    }

    /* renamed from: a */
    public final void m25168a(String str, int i2, int i3, String str2, String str3) {
        C7531a m25163d = m25163d(str + "_1");
        if (m25163d == null) {
            m25163d = m25163d(str + "_2");
            if (m25163d == null) {
                m25163d = m25163d(str + "_3");
                if (m25163d == null) {
                    m25163d = m25163d(str + "_4");
                    if (m25163d == null) {
                        m25163d = m25165a(str);
                    }
                }
            }
            m25163d.m25150b(0);
        }
        if (m25163d != null) {
            CampaignEx m25154e = m25163d.m25154e();
            C7701q.m26145a(m25154e, m25154e != null ? m25154e.getCampaignUnitId() : "", m25163d.m25155f(), m25163d.m25156g(), !TextUtils.isEmpty(str2) ? str2 : "", i2, m25154e != null ? m25154e.getAdType() : 0, i3, str3);
        }
    }

    /* renamed from: c */
    public final void m25180c(String str) {
        try {
            C7531a m25163d = m25163d(str);
            if (m25163d != null) {
                m25163d.m25153d();
            }
            this.f20159d.remove(str);
            f20158c = false;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
