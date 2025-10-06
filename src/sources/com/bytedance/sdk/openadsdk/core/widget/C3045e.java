package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bykv.p106vk.openvk.component.video.api.p123c.C1926b;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.InterfaceC3027a;
import com.bytedance.sdk.openadsdk.layout.TTVideoTrafficTipsLayout;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3174i;

/* compiled from: VideoTrafficTipLayout.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.widget.e */
/* loaded from: classes2.dex */
public class C3045e {

    /* renamed from: a */
    private View f12397a;

    /* renamed from: b */
    private TextView f12398b;

    /* renamed from: c */
    private Context f12399c;

    /* renamed from: d */
    private InterfaceC3027a f12400d;

    /* renamed from: e */
    private b f12401e;

    /* renamed from: f */
    private boolean f12402f = false;

    /* renamed from: g */
    private C1926b f12403g;

    /* renamed from: h */
    private ViewGroup f12404h;

    /* compiled from: VideoTrafficTipLayout.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.widget.e$a */
    public enum a {
        PAUSE_VIDEO,
        RELEASE_VIDEO,
        START_VIDEO
    }

    /* compiled from: VideoTrafficTipLayout.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.widget.e$b */
    public interface b {
        /* renamed from: j */
        boolean mo17377j();

        /* renamed from: k */
        void mo17378k();
    }

    /* renamed from: a */
    public void m17500a(Context context, ViewGroup viewGroup) {
        if (context == null || !(viewGroup instanceof ViewGroup)) {
            return;
        }
        this.f12404h = viewGroup;
        this.f12399c = C2985o.m16723a().getApplicationContext();
    }

    /* renamed from: a */
    private void m17492a(Context context, View view, boolean z) {
        ViewGroup.LayoutParams m17491a;
        if (context == null || view == null || this.f12397a != null || (m17491a = m17491a(this.f12404h)) == null) {
            return;
        }
        TTVideoTrafficTipsLayout tTVideoTrafficTipsLayout = new TTVideoTrafficTipsLayout(context);
        this.f12397a = tTVideoTrafficTipsLayout;
        tTVideoTrafficTipsLayout.setLayoutParams(m17491a);
        this.f12404h.addView(this.f12397a);
        this.f12398b = (TextView) this.f12397a.findViewById(C3174i.f13166bb);
        View findViewById = this.f12397a.findViewById(C3174i.f13167bc);
        if (z) {
            findViewById.setClickable(true);
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.e.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    C3045e.this.m17498c();
                    if (C3045e.this.f12400d != null) {
                        C3045e.this.f12400d.mo17015a(a.START_VIDEO, (String) null);
                    }
                }
            });
        } else {
            findViewById.setOnClickListener(null);
            findViewById.setClickable(false);
        }
    }

    /* renamed from: a */
    private ViewGroup.LayoutParams m17491a(ViewGroup viewGroup) {
        if (viewGroup instanceof RelativeLayout) {
            return new RelativeLayout.LayoutParams(-1, -1);
        }
        if (viewGroup instanceof LinearLayout) {
            return new LinearLayout.LayoutParams(-1, -1);
        }
        if (viewGroup instanceof FrameLayout) {
            return new FrameLayout.LayoutParams(-1, -1);
        }
        return null;
    }

    /* renamed from: a */
    public void m17501a(InterfaceC3027a interfaceC3027a, b bVar) {
        this.f12401e = bVar;
        this.f12400d = interfaceC3027a;
    }

    /* renamed from: b */
    private void m17497b() {
        this.f12403g = null;
    }

    /* renamed from: a */
    public boolean m17504a(int i2, C1926b c1926b, boolean z) {
        Context context = this.f12399c;
        if (context == null || c1926b == null) {
            return true;
        }
        m17492a(context, this.f12404h, z);
        this.f12403g = c1926b;
        if (i2 == 1 || i2 == 2) {
            return m17495a(i2);
        }
        return true;
    }

    /* renamed from: a */
    private boolean m17495a(int i2) {
        b bVar;
        if (m17503a() || this.f12402f) {
            return true;
        }
        if (this.f12400d != null && (bVar = this.f12401e) != null) {
            if (bVar.mo17377j()) {
                this.f12400d.mo10627e(null, null);
            }
            this.f12400d.mo17015a(a.PAUSE_VIDEO, (String) null);
        }
        m17493a(this.f12403g, true);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m17498c() {
        if (this.f12399c == null) {
            return;
        }
        m17499d();
    }

    /* renamed from: a */
    public void m17502a(boolean z) {
        if (z) {
            m17497b();
        }
        m17499d();
    }

    /* renamed from: a */
    public boolean m17503a() {
        View view = this.f12397a;
        return view != null && view.getVisibility() == 0;
    }

    /* renamed from: d */
    private void m17499d() {
        View view = this.f12397a;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* renamed from: a */
    private void m17493a(C1926b c1926b, boolean z) {
        View view;
        String str;
        View view2;
        if (c1926b == null || (view = this.f12397a) == null || this.f12399c == null || view.getVisibility() == 0) {
            return;
        }
        b bVar = this.f12401e;
        if (bVar != null) {
            bVar.mo17378k();
        }
        double ceil = Math.ceil((c1926b.m10551e() * 1.0d) / 1048576.0d);
        if (z) {
            str = String.format(C2535s.m13523a(this.f12399c, "tt_video_without_wifi_tips"), Float.valueOf(Double.valueOf(ceil).floatValue()));
        } else {
            str = C2535s.m13523a(this.f12399c, "tt_video_without_wifi_tips") + C2535s.m13523a(this.f12399c, "tt_video_bytesize");
        }
        C3165ad.m18358a(this.f12397a, 0);
        C3165ad.m18367a(this.f12398b, str);
        Log.i("VideoTrafficTipLayout", "showTrafficTipCover: ");
        if (!C3165ad.m18389d(this.f12397a) || (view2 = this.f12397a) == null) {
            return;
        }
        view2.bringToFront();
        Log.i("VideoTrafficTipLayout", "showTrafficTipCover: bringToFront");
    }
}
