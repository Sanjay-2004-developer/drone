package com.mbridge.msdk.video.module;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.mbridge.msdk.video.signal.factory.C8506b;
import com.mbridge.msdk.widget.AbstractViewOnClickListenerC8540a;

/* loaded from: classes4.dex */
public class MBridgeVastEndCardView extends MBridgeBaseView {

    /* renamed from: n */
    private ViewGroup f23783n;

    /* renamed from: o */
    private View f23784o;

    /* renamed from: p */
    private View f23785p;

    public void preLoadData(C8506b c8506b) {
    }

    public MBridgeVastEndCardView(Context context) {
        super(context);
    }

    public MBridgeVastEndCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void init(Context context) {
        int findLayout = findLayout("mbridge_reward_endcard_vast");
        if (findLayout >= 0) {
            this.f23611c.inflate(findLayout, this);
            this.f23783n = (ViewGroup) findViewById(findID("mbridge_rl_content"));
            this.f23784o = findViewById(findID("mbridge_iv_vastclose"));
            View findViewById = findViewById(findID("mbridge_iv_vastok"));
            this.f23785p = findViewById;
            this.f23614f = isNotNULL(this.f23783n, this.f23784o, findViewById);
            mo28316c();
            if (this.f23614f) {
                setMatchParent();
                setBackgroundResource(findColor("mbridge_reward_endcard_vast_bg"));
                setClickable(true);
                ((RelativeLayout.LayoutParams) this.f23783n.getLayoutParams()).addRule(13, -1);
            }
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    /* renamed from: c */
    protected final void mo28316c() {
        super.mo28316c();
        if (this.f23614f) {
            this.f23784o.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeVastEndCardView.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MBridgeVastEndCardView.this.f23613e.mo28042a(104, "");
                }
            });
            this.f23785p.setOnClickListener(new AbstractViewOnClickListenerC8540a() { // from class: com.mbridge.msdk.video.module.MBridgeVastEndCardView.2
                @Override // com.mbridge.msdk.widget.AbstractViewOnClickListenerC8540a
                /* renamed from: a */
                protected final void mo26913a(View view) {
                    MBridgeVastEndCardView.this.f23613e.mo28042a(108, MBridgeVastEndCardView.this.m28317d());
                }
            });
        }
    }

    public void notifyShowListener() {
        this.f23613e.mo28042a(111, "");
    }
}
