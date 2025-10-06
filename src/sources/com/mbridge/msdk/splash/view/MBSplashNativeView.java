package com.mbridge.msdk.splash.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p335c.C7532b;
import com.mbridge.msdk.foundation.same.p341c.C7617b;
import com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7751z;
import com.mbridge.msdk.shake.AbstractC8113b;
import com.mbridge.msdk.shake.C8112a;
import com.mbridge.msdk.shake.MBShakeView;
import com.mbridge.msdk.splash.p387a.p388a.C8116a;
import com.mbridge.msdk.splash.view.nativeview.MBNoRecycledCrashImageView;
import com.mbridge.msdk.splash.view.nativeview.MBSplashClickView;
import com.mbridge.msdk.widget.FeedBackButton;

/* loaded from: classes3.dex */
public class MBSplashNativeView extends RelativeLayout {

    /* renamed from: A */
    private int f22940A;

    /* renamed from: B */
    private int f22941B;

    /* renamed from: C */
    private float f22942C;

    /* renamed from: D */
    private float f22943D;

    /* renamed from: E */
    private boolean f22944E;

    /* renamed from: F */
    private boolean f22945F;

    /* renamed from: G */
    private boolean f22946G;

    /* renamed from: H */
    private boolean f22947H;

    /* renamed from: I */
    private boolean f22948I;

    /* renamed from: J */
    private String f22949J;

    /* renamed from: K */
    private String f22950K;

    /* renamed from: L */
    private MBSplashView f22951L;

    /* renamed from: M */
    private CampaignEx f22952M;

    /* renamed from: N */
    private MBShakeView f22953N;

    /* renamed from: O */
    private String f22954O;

    /* renamed from: P */
    private String f22955P;

    /* renamed from: Q */
    private String f22956Q;

    /* renamed from: R */
    private AbstractC8113b f22957R;

    /* renamed from: a */
    private MBNoRecycledCrashImageView f22958a;

    /* renamed from: b */
    private MBNoRecycledCrashImageView f22959b;

    /* renamed from: c */
    private RelativeLayout f22960c;

    /* renamed from: d */
    private ImageView f22961d;

    /* renamed from: e */
    private FeedBackButton f22962e;

    /* renamed from: f */
    private TextView f22963f;

    /* renamed from: g */
    private RelativeLayout f22964g;

    /* renamed from: h */
    private MBNoRecycledCrashImageView f22965h;

    /* renamed from: i */
    private TextView f22966i;

    /* renamed from: j */
    private MBNoRecycledCrashImageView f22967j;

    /* renamed from: k */
    private TextView f22968k;

    /* renamed from: l */
    private TextView f22969l;

    /* renamed from: m */
    private RelativeLayout f22970m;

    /* renamed from: n */
    private TextView f22971n;

    /* renamed from: o */
    private TextView f22972o;

    /* renamed from: p */
    private TextView f22973p;

    /* renamed from: q */
    private MBSplashClickView f22974q;

    /* renamed from: r */
    private int f22975r;

    /* renamed from: s */
    private int f22976s;

    /* renamed from: t */
    private int f22977t;

    /* renamed from: u */
    private int f22978u;

    /* renamed from: v */
    private int f22979v;

    /* renamed from: w */
    private int f22980w;

    /* renamed from: x */
    private int f22981x;

    /* renamed from: y */
    private int f22982y;

    /* renamed from: z */
    private int f22983z;

    public MBSplashNativeView(Context context) {
        super(context);
        this.f22947H = false;
        this.f22948I = false;
    }

    public MBSplashNativeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MBSplashNativeView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f22947H = false;
        this.f22948I = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x03a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MBSplashNativeView(android.content.Context r11, com.mbridge.msdk.splash.view.MBSplashView r12, com.mbridge.msdk.splash.p387a.C8118c r13) {
        /*
            Method dump skipped, instructions count: 1105
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.splash.view.MBSplashNativeView.<init>(android.content.Context, com.mbridge.msdk.splash.view.MBSplashView, com.mbridge.msdk.splash.a.c):void");
    }

    public void setIsPause(boolean z) {
        this.f22947H = z;
    }

    public void setNotchPadding(int i2, int i3, int i4, int i5) {
        try {
            RelativeLayout relativeLayout = this.f22960c;
            if (relativeLayout == null) {
                return;
            }
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
            layoutParams.leftMargin = this.f22941B + i2;
            layoutParams.rightMargin = this.f22941B + i3;
            layoutParams.topMargin = this.f22941B + i4;
            layoutParams.bottomMargin = this.f22941B + i5;
        } catch (Throwable th) {
            C7712aa.m26198d("MBSplashNativeView", th.getMessage());
        }
    }

    public void updateCountDown(int i2) {
        String str;
        if (this.f22963f != null) {
            this.f22976s = i2;
            if (this.f22946G) {
                str = this.f22955P + " " + i2 + this.f22954O;
            } else {
                str = i2 + this.f22954O + " " + this.f22956Q;
            }
            this.f22963f.setText(str);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        try {
            if (this.f22980w != 1 || this.f22953N == null || this.f22957R == null) {
                return;
            }
            C8112a.m27553a().m27554a(this.f22957R);
        } catch (Throwable th) {
            C7712aa.m26198d("MBSplashNativeView", th.getMessage());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        release();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.f22942C = motionEvent.getRawX();
        this.f22943D = motionEvent.getRawY();
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void release() {
        try {
            if (this.f22957R != null) {
                C8112a.m27553a().m27555b(this.f22957R);
                this.f22957R = null;
            }
            C7532b.m25161a().m25180c(this.f22949J);
            detachAllViewsFromParent();
        } catch (Exception e2) {
            C7712aa.m26198d("MBSplashNativeView", e2.getMessage());
        }
    }

    /* renamed from: g */
    static /* synthetic */ void m27853g(MBSplashNativeView mBSplashNativeView) {
        if (!TextUtils.isEmpty(mBSplashNativeView.f22952M.getIconUrl())) {
            C7617b.m25692a(C7535b.m25216d().m25238g()).m25705a(mBSplashNativeView.f22952M.getIconUrl(), new InterfaceC7618c() { // from class: com.mbridge.msdk.splash.view.MBSplashNativeView.2
                @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
                public final void onSuccessLoad(Bitmap bitmap, String str) {
                    Bitmap m26493a;
                    if (bitmap != null) {
                        try {
                            if (bitmap.isRecycled()) {
                                return;
                            }
                            try {
                                if (MBSplashNativeView.this.f22965h == null || (m26493a = C7751z.m26493a(bitmap, 1, C7717af.m26267b(C7535b.m25216d().m25238g(), 40.0f))) == null || m26493a.isRecycled()) {
                                    return;
                                }
                                MBSplashNativeView.this.f22965h.setImageBitmap(m26493a);
                            } catch (Throwable th) {
                                C7712aa.m26198d("MBSplashNativeView", th.getMessage());
                                MBSplashNativeView.this.f22965h.setImageBitmap(bitmap);
                            }
                        } catch (Throwable th2) {
                            C7712aa.m26198d("MBSplashNativeView", th2.getMessage());
                        }
                    }
                }

                @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
                public final void onFailedLoad(String str, String str2) {
                    MBSplashNativeView.this.f22965h.setVisibility(4);
                }
            });
        } else {
            mBSplashNativeView.f22965h.setVisibility(4);
        }
    }

    /* renamed from: c */
    static /* synthetic */ void m27849c(MBSplashNativeView mBSplashNativeView, boolean z) {
        if (mBSplashNativeView.f22951L.getSplashSignalCommunicationImpl() == null || mBSplashNativeView.f22951L.getSplashSignalCommunicationImpl().m27816a() == null) {
            return;
        }
        mBSplashNativeView.f22951L.getSplashSignalCommunicationImpl().m27816a().mo27714a(z ? 2 : 1, mBSplashNativeView.f22976s);
    }

    /* renamed from: a */
    static /* synthetic */ void m27844a(MBSplashNativeView mBSplashNativeView, int i2) {
        if (mBSplashNativeView.f22951L.getSplashSignalCommunicationImpl() == null || mBSplashNativeView.f22951L.getSplashSignalCommunicationImpl().m27816a() == null) {
            return;
        }
        try {
            mBSplashNativeView.f22951L.getSplashSignalCommunicationImpl().m27816a().mo27715a(C8116a.m27557a(C8116a.m27558a(i2, mBSplashNativeView.f22942C, mBSplashNativeView.f22943D), mBSplashNativeView.f22952M));
        } catch (Throwable th) {
            C7712aa.m26198d("MBSplashNativeView", th.getMessage());
            mBSplashNativeView.f22951L.getSplashSignalCommunicationImpl().m27816a().mo27715a(mBSplashNativeView.f22952M);
        }
    }
}
