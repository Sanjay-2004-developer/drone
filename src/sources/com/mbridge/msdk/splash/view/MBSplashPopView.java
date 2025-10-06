package com.mbridge.msdk.splash.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.mbridge.msdk.click.C7357a;
import com.mbridge.msdk.click.InterfaceC7370h;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.p341c.C7617b;
import com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7716ae;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7737l;
import com.mbridge.msdk.foundation.tools.C7751z;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.splash.p391d.C8128d;
import com.mbridge.msdk.splash.p392e.C8129a;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public class MBSplashPopView extends RelativeLayout implements InterfaceC7370h {
    public static final int TYPE_POP_DEFAULT = 1;
    public static final int TYPE_POP_LARGE = 4;
    public static final int TYPE_POP_MEDIUM = 3;
    public static final int TYPE_POP_SMALL = 2;

    /* renamed from: c */
    private static final AtomicInteger f22993c = new AtomicInteger(1);

    /* renamed from: a */
    View.OnClickListener f22994a;

    /* renamed from: b */
    View.OnClickListener f22995b;

    /* renamed from: d */
    private String f22996d;

    /* renamed from: e */
    private String f22997e;

    /* renamed from: f */
    private int f22998f;

    /* renamed from: g */
    private CampaignEx f22999g;

    /* renamed from: h */
    private C8128d f23000h;

    /* renamed from: i */
    private ImageView f23001i;

    /* renamed from: j */
    private ImageView f23002j;

    /* renamed from: k */
    private ImageView f23003k;

    /* renamed from: l */
    private ImageView f23004l;

    /* renamed from: m */
    private TextView f23005m;

    /* renamed from: n */
    private TextView f23006n;

    /* renamed from: o */
    private TextView f23007o;

    /* renamed from: p */
    private int f23008p;

    /* renamed from: q */
    private Handler f23009q;

    /* renamed from: r */
    private boolean f23010r;

    /* renamed from: s */
    private C7357a f23011s;

    /* renamed from: t */
    private Runnable f23012t;

    /* renamed from: u */
    private Runnable f23013u;

    /* renamed from: l */
    static /* synthetic */ int m27884l(MBSplashPopView mBSplashPopView) {
        int i2 = mBSplashPopView.f23008p;
        mBSplashPopView.f23008p = i2 - 1;
        return i2;
    }

    @Override // com.mbridge.msdk.out.BaseTrackingListener
    public void onStartRedirection(Campaign campaign, String str) {
        int i2;
        int i3;
        if (this.f22998f == 1) {
            int min = Math.min(getWidth(), getHeight());
            int m26267b = (C7717af.m26267b(getContext(), 60.0f) - Math.min(Math.max(min / 4, 70), min)) / 2;
            i2 = C7717af.m26267b(getContext(), 23.0f) + m26267b;
            i3 = C7717af.m26267b(getContext(), 10.0f) + m26267b;
        } else {
            i2 = 0;
            i3 = 0;
        }
        C7716ae.m26234a(campaign, this, i2, i3);
    }

    @Override // com.mbridge.msdk.out.BaseTrackingListener
    public void onFinishRedirection(Campaign campaign, String str) {
        C7716ae.m26235b(campaign, this);
    }

    @Override // com.mbridge.msdk.out.BaseTrackingListener
    public void onRedirectionFailed(Campaign campaign, String str) {
        C7716ae.m26235b(campaign, this);
    }

    public MBSplashPopView(Context context, C8157a c8157a, C8128d c8128d) {
        super(context);
        this.f22998f = 1;
        this.f23008p = -1;
        this.f23009q = new Handler();
        this.f23010r = false;
        this.f23012t = new Runnable() { // from class: com.mbridge.msdk.splash.view.MBSplashPopView.4
            @Override // java.lang.Runnable
            public final void run() {
                if (MBSplashPopView.this.f23007o != null) {
                    if (MBSplashPopView.this.f23008p == 0) {
                        MBSplashPopView.this.f23008p = -1;
                        MBSplashPopView.this.m27879g();
                        MBSplashPopView.this.f23009q.removeCallbacks(MBSplashPopView.this.f23012t);
                        if (MBSplashPopView.this.f23000h != null) {
                            MBSplashPopView.this.f23000h.m27785a(new MBridgeIds(MBSplashPopView.this.f22996d, MBSplashPopView.this.f22997e), 5);
                            return;
                        }
                        return;
                    }
                    MBSplashPopView.m27884l(MBSplashPopView.this);
                    MBSplashPopView.this.f23007o.setText(String.valueOf(MBSplashPopView.this.f23008p));
                    MBSplashPopView.this.f23009q.postDelayed(MBSplashPopView.this.f23012t, 1000L);
                }
            }
        };
        this.f23013u = new Runnable() { // from class: com.mbridge.msdk.splash.view.MBSplashPopView.5
            @Override // java.lang.Runnable
            public final void run() {
                if (MBSplashPopView.this.f23000h != null) {
                    MBSplashPopView.this.f23000h.m27786a(new MBridgeIds(MBSplashPopView.this.f22996d, MBSplashPopView.this.f22997e), MBSplashPopView.this.getWidth(), MBSplashPopView.this.getHeight(), MBSplashPopView.this.f22998f);
                }
            }
        };
        this.f22994a = new View.OnClickListener() { // from class: com.mbridge.msdk.splash.view.MBSplashPopView.6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (MBSplashPopView.this.f23000h != null) {
                    MBSplashPopView mBSplashPopView = MBSplashPopView.this;
                    MBSplashPopView.m27864a(mBSplashPopView, mBSplashPopView.f22999g);
                }
            }
        };
        this.f22995b = new View.OnClickListener() { // from class: com.mbridge.msdk.splash.view.MBSplashPopView.7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (MBSplashPopView.this.f23008p <= 0 && MBSplashPopView.this.f23000h != null) {
                    MBSplashPopView.this.f23000h.m27785a(new MBridgeIds(MBSplashPopView.this.f22996d, MBSplashPopView.this.f22997e), 4);
                }
            }
        };
        if (c8157a == null) {
            throw new IllegalArgumentException("Parameters is NULL, can't gen view.");
        }
        this.f22997e = c8157a.m27888b();
        this.f22996d = c8157a.m27887a();
        this.f22998f = c8157a.m27889c();
        this.f22999g = c8157a.m27890d();
        this.f23000h = c8128d;
        m27863a();
    }

    public MBSplashPopView(Context context) {
        super(context);
        this.f22998f = 1;
        this.f23008p = -1;
        this.f23009q = new Handler();
        this.f23010r = false;
        this.f23012t = new Runnable() { // from class: com.mbridge.msdk.splash.view.MBSplashPopView.4
            @Override // java.lang.Runnable
            public final void run() {
                if (MBSplashPopView.this.f23007o != null) {
                    if (MBSplashPopView.this.f23008p == 0) {
                        MBSplashPopView.this.f23008p = -1;
                        MBSplashPopView.this.m27879g();
                        MBSplashPopView.this.f23009q.removeCallbacks(MBSplashPopView.this.f23012t);
                        if (MBSplashPopView.this.f23000h != null) {
                            MBSplashPopView.this.f23000h.m27785a(new MBridgeIds(MBSplashPopView.this.f22996d, MBSplashPopView.this.f22997e), 5);
                            return;
                        }
                        return;
                    }
                    MBSplashPopView.m27884l(MBSplashPopView.this);
                    MBSplashPopView.this.f23007o.setText(String.valueOf(MBSplashPopView.this.f23008p));
                    MBSplashPopView.this.f23009q.postDelayed(MBSplashPopView.this.f23012t, 1000L);
                }
            }
        };
        this.f23013u = new Runnable() { // from class: com.mbridge.msdk.splash.view.MBSplashPopView.5
            @Override // java.lang.Runnable
            public final void run() {
                if (MBSplashPopView.this.f23000h != null) {
                    MBSplashPopView.this.f23000h.m27786a(new MBridgeIds(MBSplashPopView.this.f22996d, MBSplashPopView.this.f22997e), MBSplashPopView.this.getWidth(), MBSplashPopView.this.getHeight(), MBSplashPopView.this.f22998f);
                }
            }
        };
        this.f22994a = new View.OnClickListener() { // from class: com.mbridge.msdk.splash.view.MBSplashPopView.6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (MBSplashPopView.this.f23000h != null) {
                    MBSplashPopView mBSplashPopView = MBSplashPopView.this;
                    MBSplashPopView.m27864a(mBSplashPopView, mBSplashPopView.f22999g);
                }
            }
        };
        this.f22995b = new View.OnClickListener() { // from class: com.mbridge.msdk.splash.view.MBSplashPopView.7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (MBSplashPopView.this.f23008p <= 0 && MBSplashPopView.this.f23000h != null) {
                    MBSplashPopView.this.f23000h.m27785a(new MBridgeIds(MBSplashPopView.this.f22996d, MBSplashPopView.this.f22997e), 4);
                }
            }
        };
        this.f22998f = 1;
        C7712aa.m26195b("MBSplashPopView", "Please call setPopViewType() to init.");
    }

    public MBSplashPopView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22998f = 1;
        this.f23008p = -1;
        this.f23009q = new Handler();
        this.f23010r = false;
        this.f23012t = new Runnable() { // from class: com.mbridge.msdk.splash.view.MBSplashPopView.4
            @Override // java.lang.Runnable
            public final void run() {
                if (MBSplashPopView.this.f23007o != null) {
                    if (MBSplashPopView.this.f23008p == 0) {
                        MBSplashPopView.this.f23008p = -1;
                        MBSplashPopView.this.m27879g();
                        MBSplashPopView.this.f23009q.removeCallbacks(MBSplashPopView.this.f23012t);
                        if (MBSplashPopView.this.f23000h != null) {
                            MBSplashPopView.this.f23000h.m27785a(new MBridgeIds(MBSplashPopView.this.f22996d, MBSplashPopView.this.f22997e), 5);
                            return;
                        }
                        return;
                    }
                    MBSplashPopView.m27884l(MBSplashPopView.this);
                    MBSplashPopView.this.f23007o.setText(String.valueOf(MBSplashPopView.this.f23008p));
                    MBSplashPopView.this.f23009q.postDelayed(MBSplashPopView.this.f23012t, 1000L);
                }
            }
        };
        this.f23013u = new Runnable() { // from class: com.mbridge.msdk.splash.view.MBSplashPopView.5
            @Override // java.lang.Runnable
            public final void run() {
                if (MBSplashPopView.this.f23000h != null) {
                    MBSplashPopView.this.f23000h.m27786a(new MBridgeIds(MBSplashPopView.this.f22996d, MBSplashPopView.this.f22997e), MBSplashPopView.this.getWidth(), MBSplashPopView.this.getHeight(), MBSplashPopView.this.f22998f);
                }
            }
        };
        this.f22994a = new View.OnClickListener() { // from class: com.mbridge.msdk.splash.view.MBSplashPopView.6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (MBSplashPopView.this.f23000h != null) {
                    MBSplashPopView mBSplashPopView = MBSplashPopView.this;
                    MBSplashPopView.m27864a(mBSplashPopView, mBSplashPopView.f22999g);
                }
            }
        };
        this.f22995b = new View.OnClickListener() { // from class: com.mbridge.msdk.splash.view.MBSplashPopView.7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (MBSplashPopView.this.f23008p <= 0 && MBSplashPopView.this.f23000h != null) {
                    MBSplashPopView.this.f23000h.m27785a(new MBridgeIds(MBSplashPopView.this.f22996d, MBSplashPopView.this.f22997e), 4);
                }
            }
        };
        this.f22998f = 1;
        C7712aa.m26195b("MBSplashPopView", "Please call setPopViewType() to init.");
    }

    public MBSplashPopView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f22998f = 1;
        this.f23008p = -1;
        this.f23009q = new Handler();
        this.f23010r = false;
        this.f23012t = new Runnable() { // from class: com.mbridge.msdk.splash.view.MBSplashPopView.4
            @Override // java.lang.Runnable
            public final void run() {
                if (MBSplashPopView.this.f23007o != null) {
                    if (MBSplashPopView.this.f23008p == 0) {
                        MBSplashPopView.this.f23008p = -1;
                        MBSplashPopView.this.m27879g();
                        MBSplashPopView.this.f23009q.removeCallbacks(MBSplashPopView.this.f23012t);
                        if (MBSplashPopView.this.f23000h != null) {
                            MBSplashPopView.this.f23000h.m27785a(new MBridgeIds(MBSplashPopView.this.f22996d, MBSplashPopView.this.f22997e), 5);
                            return;
                        }
                        return;
                    }
                    MBSplashPopView.m27884l(MBSplashPopView.this);
                    MBSplashPopView.this.f23007o.setText(String.valueOf(MBSplashPopView.this.f23008p));
                    MBSplashPopView.this.f23009q.postDelayed(MBSplashPopView.this.f23012t, 1000L);
                }
            }
        };
        this.f23013u = new Runnable() { // from class: com.mbridge.msdk.splash.view.MBSplashPopView.5
            @Override // java.lang.Runnable
            public final void run() {
                if (MBSplashPopView.this.f23000h != null) {
                    MBSplashPopView.this.f23000h.m27786a(new MBridgeIds(MBSplashPopView.this.f22996d, MBSplashPopView.this.f22997e), MBSplashPopView.this.getWidth(), MBSplashPopView.this.getHeight(), MBSplashPopView.this.f22998f);
                }
            }
        };
        this.f22994a = new View.OnClickListener() { // from class: com.mbridge.msdk.splash.view.MBSplashPopView.6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (MBSplashPopView.this.f23000h != null) {
                    MBSplashPopView mBSplashPopView = MBSplashPopView.this;
                    MBSplashPopView.m27864a(mBSplashPopView, mBSplashPopView.f22999g);
                }
            }
        };
        this.f22995b = new View.OnClickListener() { // from class: com.mbridge.msdk.splash.view.MBSplashPopView.7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (MBSplashPopView.this.f23008p <= 0 && MBSplashPopView.this.f23000h != null) {
                    MBSplashPopView.this.f23000h.m27785a(new MBridgeIds(MBSplashPopView.this.f22996d, MBSplashPopView.this.f22997e), 4);
                }
            }
        };
        this.f22998f = 1;
        C7712aa.m26195b("MBSplashPopView", "Please call setPopViewType() to init.");
    }

    public MBSplashPopView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.f22998f = 1;
        this.f23008p = -1;
        this.f23009q = new Handler();
        this.f23010r = false;
        this.f23012t = new Runnable() { // from class: com.mbridge.msdk.splash.view.MBSplashPopView.4
            @Override // java.lang.Runnable
            public final void run() {
                if (MBSplashPopView.this.f23007o != null) {
                    if (MBSplashPopView.this.f23008p == 0) {
                        MBSplashPopView.this.f23008p = -1;
                        MBSplashPopView.this.m27879g();
                        MBSplashPopView.this.f23009q.removeCallbacks(MBSplashPopView.this.f23012t);
                        if (MBSplashPopView.this.f23000h != null) {
                            MBSplashPopView.this.f23000h.m27785a(new MBridgeIds(MBSplashPopView.this.f22996d, MBSplashPopView.this.f22997e), 5);
                            return;
                        }
                        return;
                    }
                    MBSplashPopView.m27884l(MBSplashPopView.this);
                    MBSplashPopView.this.f23007o.setText(String.valueOf(MBSplashPopView.this.f23008p));
                    MBSplashPopView.this.f23009q.postDelayed(MBSplashPopView.this.f23012t, 1000L);
                }
            }
        };
        this.f23013u = new Runnable() { // from class: com.mbridge.msdk.splash.view.MBSplashPopView.5
            @Override // java.lang.Runnable
            public final void run() {
                if (MBSplashPopView.this.f23000h != null) {
                    MBSplashPopView.this.f23000h.m27786a(new MBridgeIds(MBSplashPopView.this.f22996d, MBSplashPopView.this.f22997e), MBSplashPopView.this.getWidth(), MBSplashPopView.this.getHeight(), MBSplashPopView.this.f22998f);
                }
            }
        };
        this.f22994a = new View.OnClickListener() { // from class: com.mbridge.msdk.splash.view.MBSplashPopView.6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (MBSplashPopView.this.f23000h != null) {
                    MBSplashPopView mBSplashPopView = MBSplashPopView.this;
                    MBSplashPopView.m27864a(mBSplashPopView, mBSplashPopView.f22999g);
                }
            }
        };
        this.f22995b = new View.OnClickListener() { // from class: com.mbridge.msdk.splash.view.MBSplashPopView.7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (MBSplashPopView.this.f23008p <= 0 && MBSplashPopView.this.f23000h != null) {
                    MBSplashPopView.this.f23000h.m27785a(new MBridgeIds(MBSplashPopView.this.f22996d, MBSplashPopView.this.f22997e), 4);
                }
            }
        };
        this.f22998f = 1;
        C7712aa.m26195b("MBSplashPopView", "Please call setPopViewType() to init.");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f23000h != null) {
            postDelayed(this.f23013u, 500L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        release();
    }

    public void setPopViewType(C8157a c8157a, C8128d c8128d) {
        if (c8157a == null) {
            throw new IllegalArgumentException("Parameters is NULL, can't gen view.");
        }
        this.f22997e = c8157a.m27888b();
        this.f22996d = c8157a.m27887a();
        this.f22998f = c8157a.m27889c();
        this.f22999g = c8157a.m27890d();
        this.f23000h = c8128d;
        m27863a();
    }

    public void startCountDown() {
        this.f23009q.removeCallbacks(this.f23012t);
        CampaignEx campaignEx = this.f22999g;
        if (campaignEx == null || this.f22998f != 1) {
            return;
        }
        int flbSkipTime = campaignEx.getFlbSkipTime();
        if (flbSkipTime > 0) {
            this.f23008p = flbSkipTime;
            TextView textView = this.f23007o;
            if (textView != null) {
                textView.setText(String.valueOf(flbSkipTime));
                this.f23009q.postDelayed(this.f23012t, 1000L);
                return;
            }
            return;
        }
        m27879g();
    }

    public void reStartCountDown() {
        if (this.f23010r) {
            this.f23010r = false;
            int i2 = this.f23008p;
            if (i2 == -1 || i2 == 0) {
                m27879g();
                return;
            }
            TextView textView = this.f23007o;
            if (textView != null) {
                textView.setText(String.valueOf(i2));
                this.f23009q.postDelayed(this.f23012t, 1000L);
            }
        }
    }

    public void pauseCountDown() {
        this.f23010r = true;
        if (this.f23007o != null) {
            this.f23009q.removeCallbacks(this.f23012t);
        }
    }

    public void release() {
        try {
            this.f23009q.removeCallbacks(this.f23013u);
            this.f23009q.removeCallbacks(this.f23012t);
            this.f23012t = null;
            detachAllViewsFromParent();
            this.f22999g = null;
            this.f23000h = null;
        } catch (Exception e2) {
            C7712aa.m26198d("MBSplashPopView", e2.getMessage());
        }
    }

    /* renamed from: a */
    private void m27863a() {
        if (this.f22999g == null) {
            return;
        }
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        int i2 = this.f22998f;
        if (i2 == 1) {
            m27868b();
            return;
        }
        if (i2 == 2) {
            m27871c();
        } else if (i2 == 3) {
            m27873d();
        } else {
            if (i2 != 4) {
                return;
            }
            m27875e();
        }
    }

    /* renamed from: b */
    private void m27868b() {
        ImageView imageView = new ImageView(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C7717af.m26267b(getContext(), 80.0f), C7717af.m26267b(getContext(), 80.0f));
        layoutParams.addRule(9);
        layoutParams.topMargin = C7717af.m26267b(getContext(), 16.0f);
        imageView.setId(generateViewId());
        imageView.setLayoutParams(layoutParams);
        imageView.setBackgroundResource(getResources().getIdentifier("mbridge_splash_popview_default", "drawable", C7535b.m25216d().m25227b()));
        this.f23001i = new ImageView(getContext());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(C7717af.m26267b(getContext(), 60.0f), C7717af.m26267b(getContext(), 60.0f));
        layoutParams2.addRule(6, imageView.getId());
        layoutParams2.topMargin = C7717af.m26267b(getContext(), 7.0f);
        layoutParams2.leftMargin = C7717af.m26267b(getContext(), 10.0f);
        this.f23001i.setId(generateViewId());
        this.f23001i.setLayoutParams(layoutParams2);
        this.f23001i.setScaleType(ImageView.ScaleType.FIT_CENTER);
        CampaignEx campaignEx = this.f22999g;
        if (campaignEx != null && !TextUtils.isEmpty(campaignEx.getIconUrl())) {
            m27866a(this.f22999g.getIconUrl(), true);
        }
        this.f23007o = new TextView(getContext());
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(5, imageView.getId());
        layoutParams3.addRule(8, imageView.getId());
        layoutParams3.leftMargin = C7717af.m26267b(getContext(), 62.0f);
        layoutParams3.bottomMargin = C7717af.m26267b(getContext(), 70.0f);
        this.f23007o.setId(generateViewId());
        this.f23007o.setTextSize(10.0f);
        this.f23007o.setTextColor(-1);
        this.f23007o.setGravity(17);
        this.f23007o.setMinWidth(C7717af.m26267b(getContext(), 16.0f));
        this.f23007o.setMaxHeight(C7717af.m26267b(getContext(), 16.0f));
        this.f23007o.setLayoutParams(layoutParams3);
        this.f23007o.setBackgroundResource(getResources().getIdentifier("mbridge_cm_circle_50black", "drawable", C7535b.m25216d().m25227b()));
        addView(imageView);
        addView(this.f23007o);
        addView(this.f23001i);
        CampaignEx campaignEx2 = this.f22999g;
        if (campaignEx2 != null && campaignEx2.getFlbSkipTime() <= 0) {
            m27879g();
        }
        setOnClickListener(this.f22994a);
        this.f23007o.setOnClickListener(this.f22995b);
    }

    /* renamed from: c */
    private void m27871c() {
        int m26267b = C7717af.m26267b(getContext(), 4.0f);
        this.f23001i = new ImageView(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C7717af.m26267b(getContext(), 28.0f), C7717af.m26267b(getContext(), 28.0f));
        layoutParams.addRule(9);
        this.f23001i.setId(generateViewId());
        this.f23001i.setLayoutParams(layoutParams);
        this.f23001i.setPadding(m26267b, m26267b, m26267b, m26267b);
        this.f23001i.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        m27866a(this.f22999g.getIconUrl(), false);
        TextView textView = new TextView(getContext());
        this.f23005m = textView;
        textView.setId(generateViewId());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(1, this.f23001i.getId());
        layoutParams2.addRule(6, this.f23001i.getId());
        layoutParams2.addRule(8, this.f23001i.getId());
        layoutParams2.leftMargin = C7717af.m26267b(getContext(), 4.0f);
        layoutParams2.rightMargin = C7717af.m26267b(getContext(), 40.0f);
        this.f23005m.setLayoutParams(layoutParams2);
        this.f23005m.setGravity(16);
        this.f23005m.setTextSize(10.0f);
        this.f23005m.setSelected(true);
        this.f23005m.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        this.f23005m.setMarqueeRepeatLimit(-1);
        this.f23005m.setSingleLine(true);
        this.f23005m.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        this.f23005m.setText(this.f22999g.getAppName());
        setBackgroundResource(getResources().getIdentifier("mbridge_shape_corners_bg", "drawable", C7535b.m25216d().m25227b()));
        addView(this.f23001i);
        addView(this.f23005m);
        m27876f();
        setOnClickListener(this.f22994a);
    }

    /* renamed from: d */
    private void m27873d() {
        int m26267b = C7717af.m26267b(getContext(), 4.0f);
        this.f23001i = new ImageView(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C7717af.m26267b(getContext(), 50.0f), C7717af.m26267b(getContext(), 50.0f));
        layoutParams.addRule(9);
        this.f23001i.setId(generateViewId());
        this.f23001i.setLayoutParams(layoutParams);
        this.f23001i.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.f23001i.setPadding(m26267b, m26267b, m26267b, m26267b);
        m27866a(this.f22999g.getIconUrl(), false);
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(1, this.f23001i.getId());
        layoutParams2.addRule(6, this.f23001i.getId());
        layoutParams2.addRule(8, this.f23001i.getId());
        layoutParams2.leftMargin = C7717af.m26267b(getContext(), 8.0f);
        layoutParams2.rightMargin = C7717af.m26267b(getContext(), 8.0f);
        relativeLayout.setLayoutParams(layoutParams2);
        relativeLayout.setGravity(16);
        TextView textView = new TextView(getContext());
        this.f23005m = textView;
        textView.setId(generateViewId());
        this.f23005m.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        this.f23005m.setGravity(16);
        this.f23005m.setTextSize(12.0f);
        this.f23005m.setSelected(true);
        this.f23005m.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        this.f23005m.setMarqueeRepeatLimit(-1);
        this.f23005m.setSingleLine(true);
        this.f23005m.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        this.f23005m.setText(this.f22999g.getAppName());
        TextView textView2 = new TextView(getContext());
        this.f23006n = textView2;
        textView2.setId(generateViewId());
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(5, this.f23005m.getId());
        layoutParams3.addRule(3, this.f23005m.getId());
        layoutParams3.topMargin = C7717af.m26267b(getContext(), 4.0f);
        layoutParams3.rightMargin = C7717af.m26267b(getContext(), 36.0f);
        this.f23006n.setGravity(16);
        this.f23006n.setLayoutParams(layoutParams3);
        this.f23006n.setTextSize(8.0f);
        this.f23006n.setTextColor(-10066330);
        this.f23006n.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        this.f23006n.setMarqueeRepeatLimit(-1);
        this.f23006n.setSelected(true);
        this.f23006n.setSingleLine(true);
        this.f23006n.setText(this.f22999g.getAppDesc());
        relativeLayout.addView(this.f23005m);
        relativeLayout.addView(this.f23006n);
        setBackgroundResource(getResources().getIdentifier("mbridge_shape_corners_bg", "drawable", C7535b.m25216d().m25227b()));
        addView(this.f23001i);
        addView(relativeLayout);
        m27876f();
        setOnClickListener(this.f22994a);
    }

    /* renamed from: e */
    private void m27875e() {
        this.f23003k = new ImageView(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, C7717af.m26267b(getContext(), 131.0f));
        layoutParams.addRule(10);
        layoutParams.addRule(14);
        this.f23003k.setScaleType(ImageView.ScaleType.FIT_XY);
        this.f23003k.setId(generateViewId());
        this.f23003k.setLayoutParams(layoutParams);
        m27865a(this.f22999g.getImageUrl());
        this.f23002j = new ImageView(getContext());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, C7717af.m26267b(getContext(), 131.0f));
        layoutParams2.addRule(10);
        layoutParams2.addRule(14);
        this.f23002j.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.f23002j.setId(generateViewId());
        this.f23002j.setLayoutParams(layoutParams2);
        m27869b(this.f22999g.getImageUrl());
        this.f23001i = new ImageView(getContext());
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(C7717af.m26267b(getContext(), 50.0f), C7717af.m26267b(getContext(), 50.0f));
        layoutParams3.addRule(9);
        layoutParams3.addRule(3, this.f23003k.getId());
        layoutParams3.topMargin = 20;
        this.f23001i.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.f23001i.setId(generateViewId());
        this.f23001i.setLayoutParams(layoutParams3);
        m27866a(this.f22999g.getIconUrl(), false);
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams4.addRule(1, this.f23001i.getId());
        layoutParams4.addRule(6, this.f23001i.getId());
        layoutParams4.addRule(8, this.f23001i.getId());
        layoutParams4.leftMargin = C7717af.m26267b(getContext(), 8.0f);
        layoutParams4.rightMargin = C7717af.m26267b(getContext(), 8.0f);
        relativeLayout.setLayoutParams(layoutParams4);
        relativeLayout.setGravity(16);
        TextView textView = new TextView(getContext());
        this.f23005m = textView;
        textView.setId(generateViewId());
        this.f23005m.setGravity(16);
        this.f23005m.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        this.f23005m.setTextSize(12.0f);
        this.f23005m.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        this.f23005m.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        this.f23005m.setMarqueeRepeatLimit(-1);
        this.f23005m.setSelected(true);
        this.f23005m.setSingleLine(true);
        this.f23005m.setText(this.f22999g.getAppName());
        TextView textView2 = new TextView(getContext());
        this.f23006n = textView2;
        textView2.setId(generateViewId());
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams5.addRule(5, this.f23005m.getId());
        layoutParams5.addRule(3, this.f23005m.getId());
        layoutParams5.topMargin = C7717af.m26267b(getContext(), 4.0f);
        layoutParams5.rightMargin = C7717af.m26267b(getContext(), 36.0f);
        this.f23006n.setGravity(16);
        this.f23006n.setLayoutParams(layoutParams5);
        this.f23006n.setTextSize(8.0f);
        this.f23006n.setTextColor(-10066330);
        this.f23006n.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        this.f23006n.setMarqueeRepeatLimit(-1);
        this.f23006n.setSelected(true);
        this.f23006n.setSingleLine(true);
        this.f23006n.setText(this.f22999g.getAppDesc());
        relativeLayout.addView(this.f23005m);
        relativeLayout.addView(this.f23006n);
        addView(this.f23003k);
        addView(this.f23002j);
        addView(this.f23001i);
        addView(relativeLayout);
        m27876f();
        setOnClickListener(this.f22994a);
    }

    /* renamed from: f */
    private void m27876f() {
        String str;
        int identifier;
        this.f23004l = new ImageView(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C7717af.m26267b(getContext(), 32.0f), C7717af.m26267b(getContext(), 13.0f));
        layoutParams.addRule(11);
        layoutParams.addRule(8, this.f23001i.getId());
        this.f23004l.setLayoutParams(layoutParams);
        try {
            str = getResources().getConfiguration().locale.getLanguage();
        } catch (Throwable th) {
            C7712aa.m26198d("MBSplashPopView", th.getMessage());
            str = "ZH";
        }
        if (str.toUpperCase().equals("CN") || str.toUpperCase().equals("ZH")) {
            identifier = getResources().getIdentifier("mbridge_splash_pop_ad", "drawable", C7535b.m25216d().m25227b());
        } else {
            identifier = getResources().getIdentifier("mbridge_splash_pop_ad_en", "drawable", C7535b.m25216d().m25227b());
        }
        this.f23004l.setBackgroundResource(identifier);
        addView(this.f23004l);
    }

    /* renamed from: a */
    private void m27866a(String str, final boolean z) {
        C7617b.m25692a(C7535b.m25216d().m25238g()).m25705a(str, new InterfaceC7618c() { // from class: com.mbridge.msdk.splash.view.MBSplashPopView.1
            @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
            public final void onSuccessLoad(Bitmap bitmap, String str2) {
                Bitmap m26493a;
                try {
                    if (bitmap.isRecycled()) {
                        return;
                    }
                    if (!z) {
                        m26493a = C7751z.m26493a(bitmap, 1, 16);
                    } else if (bitmap == null || bitmap.isRecycled()) {
                        m26493a = null;
                    } else {
                        int width = bitmap.getWidth();
                        m26493a = Bitmap.createBitmap(width, width, Bitmap.Config.ARGB_4444);
                        Canvas canvas = new Canvas(m26493a);
                        Paint paint = new Paint();
                        paint.setAntiAlias(true);
                        canvas.drawCircle(width / 2, width / 2, width / 2, paint);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                    }
                    ImageView imageView = MBSplashPopView.this.f23001i;
                    if (m26493a != null) {
                        bitmap = m26493a;
                    }
                    imageView.setImageBitmap(bitmap);
                } catch (Throwable th) {
                    C7712aa.m26198d("MBSplashPopView", th.getMessage());
                }
            }

            @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
            public final void onFailedLoad(String str2, String str3) {
                C7712aa.m26198d("MBSplashPopView", str2);
            }
        });
    }

    /* renamed from: a */
    private void m27865a(String str) {
        C7617b.m25692a(C7535b.m25216d().m25238g()).m25705a(str, new InterfaceC7618c() { // from class: com.mbridge.msdk.splash.view.MBSplashPopView.2
            @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
            public final void onSuccessLoad(Bitmap bitmap, String str2) {
                try {
                    if (bitmap.isRecycled()) {
                        return;
                    }
                    MBSplashPopView.this.f23003k.setImageBitmap(C7737l.m26368a(bitmap, 10));
                } catch (Throwable th) {
                    C7712aa.m26198d("MBSplashPopView", th.getMessage());
                }
            }

            @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
            public final void onFailedLoad(String str2, String str3) {
                C7712aa.m26198d("MBSplashPopView", str2);
            }
        });
    }

    /* renamed from: b */
    private void m27869b(String str) {
        C7617b.m25692a(C7535b.m25216d().m25238g()).m25705a(str, new InterfaceC7618c() { // from class: com.mbridge.msdk.splash.view.MBSplashPopView.3
            @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
            public final void onSuccessLoad(Bitmap bitmap, String str2) {
                try {
                    if (bitmap.isRecycled()) {
                        return;
                    }
                    MBSplashPopView.this.f23002j.setImageBitmap(C7751z.m26493a(bitmap, 1, 16));
                } catch (Throwable th) {
                    C7712aa.m26198d("MBSplashPopView", th.getMessage());
                }
            }

            @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
            public final void onFailedLoad(String str2, String str3) {
                C7712aa.m26198d("MBSplashPopView", str2);
            }
        });
    }

    public static int generateViewId() {
        AtomicInteger atomicInteger;
        int i2;
        int i3;
        do {
            atomicInteger = f22993c;
            i2 = atomicInteger.get();
            i3 = i2 + 1;
            if (i3 > 16777215) {
                i3 = 1;
            }
        } while (!atomicInteger.compareAndSet(i2, i3));
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m27879g() {
        TextView textView = this.f23007o;
        if (textView != null) {
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            layoutParams.width = C7717af.m26267b(getContext(), 16.0f);
            layoutParams.height = C7717af.m26267b(getContext(), 16.0f);
            this.f23007o.setLayoutParams(layoutParams);
            this.f23007o.setText("");
            this.f23007o.setSelected(true);
            this.f23007o.setBackgroundResource(getResources().getIdentifier("mbridge_splash_popview_close", "drawable", C7535b.m25216d().m25227b()));
        }
    }

    /* renamed from: com.mbridge.msdk.splash.view.MBSplashPopView$a */
    public static class C8157a {

        /* renamed from: a */
        private String f23022a;

        /* renamed from: b */
        private String f23023b;

        /* renamed from: c */
        private int f23024c;

        /* renamed from: d */
        private CampaignEx f23025d;

        public C8157a(String str, String str2, int i2, CampaignEx campaignEx) {
            this.f23022a = str;
            this.f23023b = str2;
            this.f23024c = i2;
            this.f23025d = campaignEx;
        }

        /* renamed from: a */
        public final String m27887a() {
            return this.f23022a;
        }

        /* renamed from: b */
        public final String m27888b() {
            return this.f23023b;
        }

        /* renamed from: c */
        public final int m27889c() {
            return this.f23024c;
        }

        /* renamed from: d */
        public final CampaignEx m27890d() {
            return this.f23025d;
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m27864a(MBSplashPopView mBSplashPopView, CampaignEx campaignEx) {
        if (mBSplashPopView.f23011s == null) {
            C7357a c7357a = new C7357a(C7535b.m25216d().m25238g(), mBSplashPopView.f22997e);
            mBSplashPopView.f23011s = c7357a;
            c7357a.m24482a(mBSplashPopView);
        }
        campaignEx.setCampaignUnitId(mBSplashPopView.f22997e);
        mBSplashPopView.f23011s.m24483a(campaignEx);
        if (!campaignEx.isReportClick()) {
            campaignEx.setReportClick(true);
            C8129a.m27790a(C7535b.m25216d().m25238g(), campaignEx);
            C8129a.m27799b(campaignEx, mBSplashPopView.f22997e);
        }
        C8128d c8128d = mBSplashPopView.f23000h;
        if (c8128d != null) {
            c8128d.m27789b(new MBridgeIds(mBSplashPopView.f22996d, mBSplashPopView.f22997e));
            mBSplashPopView.f23000h.m27785a(new MBridgeIds(mBSplashPopView.f22996d, mBSplashPopView.f22997e), 6);
        }
    }
}
