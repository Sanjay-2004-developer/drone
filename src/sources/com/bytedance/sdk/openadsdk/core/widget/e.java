package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.layout.TTVideoTrafficTipsLayout;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.i;

/* compiled from: VideoTrafficTipLayout.java */
/* loaded from: classes2.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private View f7142a;

    /* renamed from: b, reason: collision with root package name */
    private TextView f7143b;

    /* renamed from: c, reason: collision with root package name */
    private Context f7144c;

    /* renamed from: d, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.core.video.nativevideo.a f7145d;

    /* renamed from: e, reason: collision with root package name */
    private b f7146e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f7147f = false;

    /* renamed from: g, reason: collision with root package name */
    private com.bykv.vk.openvk.component.video.api.c.b f7148g;

    /* renamed from: h, reason: collision with root package name */
    private ViewGroup f7149h;

    /* compiled from: VideoTrafficTipLayout.java */
    public enum a {
        PAUSE_VIDEO,
        RELEASE_VIDEO,
        START_VIDEO
    }

    /* compiled from: VideoTrafficTipLayout.java */
    public interface b {
        boolean j();

        void k();
    }

    public void a(Context context, ViewGroup viewGroup) {
        if (context == null || !(viewGroup instanceof ViewGroup)) {
            return;
        }
        this.f7149h = viewGroup;
        this.f7144c = o.a().getApplicationContext();
    }

    private void a(Context context, View view, boolean z) {
        ViewGroup.LayoutParams a2;
        if (context == null || view == null || this.f7142a != null || (a2 = a(this.f7149h)) == null) {
            return;
        }
        TTVideoTrafficTipsLayout tTVideoTrafficTipsLayout = new TTVideoTrafficTipsLayout(context);
        this.f7142a = tTVideoTrafficTipsLayout;
        tTVideoTrafficTipsLayout.setLayoutParams(a2);
        this.f7149h.addView(this.f7142a);
        this.f7143b = (TextView) this.f7142a.findViewById(i.bb);
        View findViewById = this.f7142a.findViewById(i.bc);
        if (z) {
            findViewById.setClickable(true);
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.e.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    e.this.c();
                    if (e.this.f7145d != null) {
                        e.this.f7145d.a(a.START_VIDEO, (String) null);
                    }
                }
            });
        } else {
            findViewById.setOnClickListener(null);
            findViewById.setClickable(false);
        }
    }

    private ViewGroup.LayoutParams a(ViewGroup viewGroup) {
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

    public void a(com.bytedance.sdk.openadsdk.core.video.nativevideo.a aVar, b bVar) {
        this.f7146e = bVar;
        this.f7145d = aVar;
    }

    private void b() {
        this.f7148g = null;
    }

    public boolean a(int i2, com.bykv.vk.openvk.component.video.api.c.b bVar, boolean z) {
        Context context = this.f7144c;
        if (context == null || bVar == null) {
            return true;
        }
        a(context, this.f7149h, z);
        this.f7148g = bVar;
        if (i2 == 1 || i2 == 2) {
            return a(i2);
        }
        return true;
    }

    private boolean a(int i2) {
        b bVar;
        if (a() || this.f7147f) {
            return true;
        }
        if (this.f7145d != null && (bVar = this.f7146e) != null) {
            if (bVar.j()) {
                this.f7145d.e(null, null);
            }
            this.f7145d.a(a.PAUSE_VIDEO, (String) null);
        }
        a(this.f7148g, true);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        if (this.f7144c == null) {
            return;
        }
        d();
    }

    public void a(boolean z) {
        if (z) {
            b();
        }
        d();
    }

    public boolean a() {
        View view = this.f7142a;
        return view != null && view.getVisibility() == 0;
    }

    private void d() {
        View view = this.f7142a;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    private void a(com.bykv.vk.openvk.component.video.api.c.b bVar, boolean z) {
        View view;
        String str;
        View view2;
        if (bVar == null || (view = this.f7142a) == null || this.f7144c == null || view.getVisibility() == 0) {
            return;
        }
        b bVar2 = this.f7146e;
        if (bVar2 != null) {
            bVar2.k();
        }
        double ceil = Math.ceil((bVar.e() * 1.0d) / 1048576.0d);
        if (z) {
            str = String.format(s.a(this.f7144c, "tt_video_without_wifi_tips"), Float.valueOf(Double.valueOf(ceil).floatValue()));
        } else {
            str = s.a(this.f7144c, "tt_video_without_wifi_tips") + s.a(this.f7144c, "tt_video_bytesize");
        }
        ad.a(this.f7142a, 0);
        ad.a(this.f7143b, str);
        Log.i("VideoTrafficTipLayout", "showTrafficTipCover: ");
        if (!ad.d(this.f7142a) || (view2 = this.f7142a) == null) {
            return;
        }
        view2.bringToFront();
        Log.i("VideoTrafficTipLayout", "showTrafficTipCover: bringToFront");
    }
}
