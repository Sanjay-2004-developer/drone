package com.mbridge.msdk.foundation.c;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.mbridge.msdk.c.e;
import com.mbridge.msdk.c.f;
import com.mbridge.msdk.foundation.c.a.a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.widget.FeedBackButton;
import com.mbridge.msdk.widget.dialog.MBFeedBackDialog;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;

/* compiled from: FeedbackManager.java */
/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static int f13338a = -2;

    /* renamed from: b, reason: collision with root package name */
    public static int f13339b = -2;

    /* renamed from: c, reason: collision with root package name */
    public static volatile boolean f13340c = false;

    /* renamed from: d, reason: collision with root package name */
    private final ConcurrentHashMap<String, com.mbridge.msdk.foundation.c.a.a> f13341d;

    /* renamed from: e, reason: collision with root package name */
    private final RelativeLayout.LayoutParams f13342e;

    /* renamed from: f, reason: collision with root package name */
    private e f13343f;

    private b() {
        this.f13341d = new ConcurrentHashMap<>();
        this.f13342e = new RelativeLayout.LayoutParams(f13338a, f13339b);
    }

    /* compiled from: FeedbackManager.java */
    static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final b f13344a = new b();
    }

    public static b a() {
        return a.f13344a;
    }

    public final Activity a(Context context) {
        Activity activity;
        Activity activity2;
        Context c2 = com.mbridge.msdk.foundation.controller.b.d().c();
        Activity activity3 = null;
        try {
            activity = c2 instanceof Activity ? (Activity) c2 : null;
        } catch (Exception e2) {
            e = e2;
        }
        try {
            if ((context instanceof Activity) && !((Activity) context).isDestroyed()) {
                activity = (Activity) context;
            }
            WeakReference<Activity> a2 = com.mbridge.msdk.foundation.controller.b.d().a();
            if (a2 != null && (activity2 = a2.get()) != null && !activity2.isFinishing() && !activity2.isDestroyed()) {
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

    private boolean a(Context context, MBFeedBackDialog mBFeedBackDialog) {
        Activity a2 = a(context);
        if (a2 == null || mBFeedBackDialog == null || a2.isDestroyed()) {
            return false;
        }
        try {
            if (mBFeedBackDialog.isShowing() || a2.isFinishing()) {
                return false;
            }
            mBFeedBackDialog.show();
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public final boolean a(String str, Context context, MBFeedBackDialog mBFeedBackDialog) {
        if (mBFeedBackDialog == null) {
            aa.b("", "mbAlertDialog  is null");
            return false;
        }
        return a(context, mBFeedBackDialog);
    }

    public final void a(String str, int i2, ViewGroup viewGroup) {
        com.mbridge.msdk.foundation.c.a.a a2 = a(str);
        if (a2.c() != null) {
            a2.a(i2);
            if (i2 == 0) {
                a(str, com.mbridge.msdk.foundation.controller.b.d().g(), viewGroup, (ViewGroup.LayoutParams) null, (com.mbridge.msdk.foundation.c.a) null);
            }
        }
    }

    public final void a(String str, int i2, int i3, int i4, float f2, float f3, float f4, String str2, String str3, float f5, JSONArray jSONArray) {
        com.mbridge.msdk.foundation.c.a.a a2 = a(str);
        Context g2 = com.mbridge.msdk.foundation.controller.b.d().g();
        a2.a(af.b(g2, f2), af.b(g2, f3), af.b(g2, i2), af.b(g2, i3), af.b(g2, i4), f4, str2, str3, f5, jSONArray);
    }

    public final boolean b() {
        e b2 = f.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
        this.f13343f = b2;
        if (b2 != null) {
            return false;
        }
        this.f13343f = f.a().b();
        return false;
    }

    public final void a(String str, com.mbridge.msdk.foundation.c.a aVar) {
        com.mbridge.msdk.foundation.c.a.a a2 = a(str);
        if (aVar != null) {
            a2.a(new a.C0260a(str, aVar));
        }
    }

    public final void a(String str, Context context, ViewGroup viewGroup, ViewGroup.LayoutParams layoutParams, com.mbridge.msdk.foundation.c.a aVar) {
        if (b()) {
            com.mbridge.msdk.foundation.c.a.a a2 = a(str);
            if (aVar != null) {
                a2.a(new a.C0260a(str, aVar));
            }
            FeedBackButton c2 = a2.c();
            if (c2 != null) {
                if (layoutParams == null) {
                    int b2 = af.b(com.mbridge.msdk.foundation.controller.b.d().g(), 10.0f);
                    this.f13342e.setMargins(b2, b2, b2, b2);
                    layoutParams = this.f13342e;
                }
                ViewGroup viewGroup2 = (ViewGroup) c2.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.removeView(c2);
                }
                Activity a3 = a(context);
                if (a3 != null && viewGroup == null) {
                    viewGroup = (ViewGroup) a3.findViewById(R.id.content);
                }
                if (viewGroup != null) {
                    viewGroup.removeView(c2);
                    viewGroup.addView(c2, layoutParams);
                }
            }
        }
    }

    public final void a(String str, int i2, com.mbridge.msdk.foundation.c.a aVar) {
        com.mbridge.msdk.foundation.c.a.a a2 = a(str);
        a2.a(new a.C0260a(str, aVar));
        if (i2 == 1) {
            a2.b();
        } else {
            a2.a();
        }
    }

    public final void a(String str, CampaignEx campaignEx) {
        a(str).a(campaignEx);
    }

    public final void a(String str, int i2) {
        a(str).b(i2);
    }

    public final void b(String str, int i2) {
        a(str).c(i2);
    }

    public final void a(String str, String str2) {
        a(str).a(str2);
    }

    public final com.mbridge.msdk.foundation.c.a.a a(String str) {
        com.mbridge.msdk.foundation.c.a.a aVar;
        if (TextUtils.isEmpty(str)) {
            str = com.mbridge.msdk.foundation.controller.b.d().h();
        }
        if (!this.f13341d.containsKey(str)) {
            aVar = new com.mbridge.msdk.foundation.c.a.a(str);
            this.f13341d.put(str, aVar);
        } else {
            aVar = this.f13341d.get(str);
        }
        if (aVar != null) {
            return aVar;
        }
        com.mbridge.msdk.foundation.c.a.a aVar2 = new com.mbridge.msdk.foundation.c.a.a(str);
        this.f13341d.put(str, aVar2);
        return aVar2;
    }

    private com.mbridge.msdk.foundation.c.a.a d(String str) {
        if (TextUtils.isEmpty(str)) {
            str = com.mbridge.msdk.foundation.controller.b.d().h();
        }
        if (this.f13341d.containsKey(str)) {
            return this.f13341d.get(str);
        }
        return null;
    }

    public final void a(String str, FeedBackButton feedBackButton) {
        a(str).a(feedBackButton);
    }

    public final FeedBackButton b(String str) {
        return a(str).c();
    }

    public final void a(String str, int i2, int i3, String str2, String str3) {
        com.mbridge.msdk.foundation.c.a.a d2 = d(str + "_1");
        if (d2 == null) {
            d2 = d(str + "_2");
            if (d2 == null) {
                d2 = d(str + "_3");
                if (d2 == null) {
                    d2 = d(str + "_4");
                    if (d2 == null) {
                        d2 = a(str);
                    }
                }
            }
            d2.b(0);
        }
        if (d2 != null) {
            CampaignEx e2 = d2.e();
            q.a(e2, e2 != null ? e2.getCampaignUnitId() : "", d2.f(), d2.g(), !TextUtils.isEmpty(str2) ? str2 : "", i2, e2 != null ? e2.getAdType() : 0, i3, str3);
        }
    }

    public final void c(String str) {
        try {
            com.mbridge.msdk.foundation.c.a.a d2 = d(str);
            if (d2 != null) {
                d2.d();
            }
            this.f13341d.remove(str);
            f13340c = false;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
