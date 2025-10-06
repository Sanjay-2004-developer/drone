package com.mbridge.msdk.video.module;

import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.same.C7604a;
import com.mbridge.msdk.foundation.same.p341c.C7617b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.video.module.p415a.p416a.C8385j;
import com.mbridge.msdk.video.signal.factory.C8506b;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MBridgeVideoEndCoverView extends MBridgeBaseView {

    /* renamed from: n */
    private final String f23788n;

    /* renamed from: o */
    private View f23789o;

    /* renamed from: p */
    private ImageView f23790p;

    /* renamed from: q */
    private ImageView f23791q;

    /* renamed from: r */
    private TextView f23792r;

    /* renamed from: s */
    private TextView f23793s;

    /* renamed from: t */
    private TextView f23794t;

    /* renamed from: u */
    private C8506b f23795u;

    public MBridgeVideoEndCoverView(Context context) {
        super(context);
        this.f23788n = "MBridgeVideoEndCoverView";
    }

    public MBridgeVideoEndCoverView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f23788n = "MBridgeVideoEndCoverView";
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void init(Context context) {
        int findLayout = findLayout("mbridge_reward_videoend_cover");
        if (findLayout >= 0) {
            View inflate = this.f23611c.inflate(findLayout, (ViewGroup) null);
            this.f23789o = inflate;
            if (inflate != null) {
                this.f23614f = m28383a(inflate);
                addView(this.f23789o, -1, -1);
                mo28316c();
            }
        }
    }

    public void preLoadData(C8506b c8506b) {
        ImageView imageView;
        this.f23795u = c8506b;
        try {
            if (this.f23610b == null || !this.f23614f || this.f23610b == null) {
                return;
            }
            if (!TextUtils.isEmpty(this.f23610b.getIconUrl()) && (imageView = this.f23790p) != null) {
                C7617b.m25692a(this.f23609a.getApplicationContext()).m25705a(this.f23610b.getIconUrl(), new C8385j(imageView, C7717af.m26267b(C7535b.m25216d().m25238g(), 8.0f)));
            }
            TextView textView = this.f23792r;
            if (textView != null) {
                textView.setText(this.f23610b.getAppName());
            }
            TextView textView2 = this.f23794t;
            if (textView2 != null) {
                textView2.setText(this.f23610b.getAdCall());
            }
            TextView textView3 = this.f23793s;
            if (textView3 != null) {
                textView3.setText(this.f23610b.getAppDesc());
            }
        } catch (Throwable th) {
            C7712aa.m26192a("MBridgeVideoEndCoverView", th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.f23615g = motionEvent.getRawX();
        this.f23616h = motionEvent.getRawY();
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void onSelfConfigurationChanged(Configuration configuration) {
        super.onSelfConfigurationChanged(configuration);
        this.f23612d = configuration.orientation;
        removeView(this.f23789o);
        View view = this.f23789o;
        if (view == null) {
            init(this.f23609a);
            preLoadData(this.f23795u);
            return;
        }
        if (view.getParent() != null) {
            ((ViewGroup) this.f23789o.getParent()).removeView(this.f23789o);
        }
        addView(this.f23789o);
        m28383a(this.f23789o);
        mo28316c();
    }

    /* renamed from: a */
    private boolean m28383a(View view) {
        if (view == null) {
            return true;
        }
        try {
            this.f23790p = (ImageView) view.findViewById(findID("mbridge_vec_iv_icon"));
            this.f23791q = (ImageView) view.findViewById(findID("mbridge_vec_iv_close"));
            this.f23792r = (TextView) view.findViewById(findID("mbridge_vec_tv_title"));
            this.f23793s = (TextView) view.findViewById(findID("mbridge_vec_tv_desc"));
            this.f23794t = (TextView) view.findViewById(findID("mbridge_vec_btn"));
            return true;
        } catch (Throwable th) {
            C7712aa.m26198d("MBridgeVideoEndCoverView", th.getMessage());
            return false;
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    /* renamed from: c */
    protected final void mo28316c() {
        super.mo28316c();
        this.f23791q.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeVideoEndCoverView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MBridgeVideoEndCoverView.this.f23613e.mo28042a(104, "");
            }
        });
        this.f23790p.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeVideoEndCoverView.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MBridgeVideoEndCoverView.this.m28384a();
            }
        });
        this.f23794t.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeVideoEndCoverView.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MBridgeVideoEndCoverView.this.m28384a();
            }
        });
    }

    /* renamed from: a */
    protected final void m28384a() {
        JSONObject jSONObject;
        JSONException e2;
        JSONObject jSONObject2;
        JSONException e3;
        try {
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put(C7604a.f20482f, C7717af.m26244a(C7535b.m25216d().m25238g(), this.f23615g));
                    jSONObject2.put(C7604a.f20483g, C7717af.m26244a(C7535b.m25216d().m25238g(), this.f23616h));
                    jSONObject2.put(C7604a.f20485i, 0);
                    try {
                        this.f23612d = getContext().getResources().getConfiguration().orientation;
                    } catch (Exception e4) {
                        e4.printStackTrace();
                    }
                    jSONObject2.put(C7604a.f20486j, this.f23612d);
                    jSONObject2.put(C7604a.f20487k, C7717af.m26287e(getContext()));
                } catch (JSONException e5) {
                    e3 = e5;
                    C7712aa.m26198d("MBridgeVideoEndCoverView", e3.getMessage());
                    jSONObject = new JSONObject();
                    jSONObject.put(C7604a.f20484h, jSONObject2);
                    this.f23613e.mo28042a(105, jSONObject);
                }
            } catch (JSONException e6) {
                jSONObject2 = jSONObject3;
                e3 = e6;
            }
            jSONObject = new JSONObject();
            try {
                jSONObject.put(C7604a.f20484h, jSONObject2);
            } catch (JSONException e7) {
                e2 = e7;
                e2.printStackTrace();
                this.f23613e.mo28042a(105, jSONObject);
            }
        } catch (JSONException e8) {
            jSONObject = null;
            e2 = e8;
        }
        this.f23613e.mo28042a(105, jSONObject);
    }
}
