package com.mbridge.msdk.video.p396bt.module;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.same.p341c.C7617b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import com.mbridge.msdk.video.module.p415a.p416a.C8380e;
import com.mbridge.msdk.video.module.p415a.p416a.C8385j;
import com.mbridge.msdk.video.p396bt.p397a.C8221c;
import com.mbridge.msdk.video.signal.p419a.C8404j;
import com.mbridge.msdk.videocommon.view.RoundImageView;
import com.mbridge.msdk.videocommon.view.StarLevelView;
import com.mbridge.msdk.widget.AbstractViewOnClickListenerC8540a;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MBridgeBTNativeEC extends BTBaseView {

    /* renamed from: A */
    private TextView f23247A;

    /* renamed from: B */
    private StarLevelView f23248B;

    /* renamed from: C */
    private boolean f23249C;

    /* renamed from: D */
    private boolean f23250D;

    /* renamed from: E */
    private int f23251E;

    /* renamed from: F */
    private Runnable f23252F;

    /* renamed from: G */
    private boolean f23253G;

    /* renamed from: H */
    private View f23254H;

    /* renamed from: I */
    private View f23255I;

    /* renamed from: J */
    private String f23256J;

    /* renamed from: K */
    private C8404j f23257K;

    /* renamed from: L */
    private WebView f23258L;

    /* renamed from: p */
    private ViewGroup f23259p;

    /* renamed from: q */
    private ViewGroup f23260q;

    /* renamed from: r */
    private RelativeLayout f23261r;

    /* renamed from: s */
    private ImageView f23262s;

    /* renamed from: t */
    private RoundImageView f23263t;

    /* renamed from: u */
    private ImageView f23264u;

    /* renamed from: v */
    private ImageView f23265v;

    /* renamed from: w */
    private ImageView f23266w;

    /* renamed from: x */
    private ImageView f23267x;

    /* renamed from: y */
    private TextView f23268y;

    /* renamed from: z */
    private TextView f23269z;

    @Override // com.mbridge.msdk.video.p396bt.module.BTBaseView
    public void onDestory() {
    }

    public MBridgeBTNativeEC(Context context) {
        super(context);
        this.f23249C = false;
        this.f23250D = false;
        this.f23251E = 0;
        this.f23253G = false;
    }

    public MBridgeBTNativeEC(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f23249C = false;
        this.f23250D = false;
        this.f23251E = 0;
        this.f23253G = false;
    }

    @Override // com.mbridge.msdk.video.p396bt.module.BTBaseView
    public void setUnitId(String str) {
        this.f23256J = str;
    }

    public void setJSCommon(C8404j c8404j) {
        this.f23257K = c8404j;
    }

    public void setCreateWebView(WebView webView) {
        this.f23258L = webView;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f23252F == null) {
            this.f23252F = new Runnable() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTNativeEC.1
                @Override // java.lang.Runnable
                public final void run() {
                    MBridgeBTNativeEC.this.f23250D = true;
                    if (MBridgeBTNativeEC.this.f23254H != null) {
                        MBridgeBTNativeEC.this.f23254H.setVisibility(0);
                    }
                }
            };
        }
        Runnable runnable = this.f23252F;
        if (runnable != null) {
            postDelayed(runnable, this.f23251E * 1000);
        }
        if (!this.f23140h && this.f23258L != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("id", this.f23136d);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("unitId", this.f23256J);
                jSONObject.put("data", jSONObject2);
                C7712aa.m26192a(BTBaseView.TAG, "NativeEC Call H5 onCloseBtnClicked " + jSONObject.toString());
            } catch (JSONException e2) {
                C7712aa.m26192a(BTBaseView.TAG, e2.getMessage());
            }
            C7883g.m27078a().m27080a(this.f23258L, "onCloseBtnClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        }
        if (this.f23258L != null) {
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("id", this.f23136d);
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("unitId", this.f23256J);
                jSONObject3.put("data", jSONObject4);
                C7712aa.m26192a(BTBaseView.TAG, "NativeEC Call H5 onEndCardShow " + jSONObject3.toString());
            } catch (JSONException e3) {
                C7712aa.m26192a(BTBaseView.TAG, e3.getMessage());
            }
            C7883g.m27078a().m27080a(this.f23258L, "onNativeECShow", Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f23252F;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    public void preLoadData() {
        Bitmap blurBitmap;
        try {
            if (this.f23134b == null || !this.f23140h) {
                return;
            }
            if (this.f23134b.getCbd() > -2) {
                this.f23251E = this.f23134b.getCbd();
            } else if (this.f23137e != null) {
                this.f23251E = this.f23137e.m28820p();
            }
            C7617b.m25692a(this.f23133a.getApplicationContext()).m25705a(this.f23134b.getImageUrl(), new C8380e(this.f23263t, this.f23134b, this.f23256J));
            C7617b.m25692a(this.f23133a.getApplicationContext()).m25705a(this.f23134b.getIconUrl(), new C8385j(this.f23264u, C7717af.m26267b(C7535b.m25216d().m25238g(), 8.0f)));
            this.f23268y.setText(this.f23134b.getAppName());
            this.f23269z.setText(this.f23134b.getAppDesc());
            this.f23247A.setText(this.f23134b.getNumberRating() + ")");
            this.f23248B.removeAllViews();
            double rating = this.f23134b.getRating();
            if (rating <= 0.0d) {
                rating = 5.0d;
            }
            this.f23248B.initScore(rating);
            try {
                Bitmap m28085a = m28085a(this.f23263t.getDrawable());
                if (m28085a != null && (blurBitmap = blurBitmap(m28085a)) != null) {
                    this.f23262s.setImageBitmap(blurBitmap);
                }
            } catch (Throwable unused) {
                this.f23262s.setVisibility(8);
            }
            if (!TextUtils.isEmpty(this.f23134b.getendcard_url()) && this.f23134b.getendcard_url().contains("alecfc=1")) {
                this.f23249C = true;
            }
            if (!TextUtils.isEmpty(this.f23134b.getendcard_url()) && this.f23134b.getendcard_url().contains("wlgo=1")) {
                this.f23253G = true;
            }
            String language = Locale.getDefault().getLanguage();
            if (!TextUtils.isEmpty(language) && language.equals("zh")) {
                this.f23265v.setImageDrawable(getResources().getDrawable(getResources().getIdentifier("mbridge_reward_flag_cn", "drawable", C7535b.m25216d().m25227b())));
            } else {
                this.f23265v.setImageDrawable(getResources().getDrawable(getResources().getIdentifier("mbridge_reward_flag_en", "drawable", C7535b.m25216d().m25227b())));
            }
            if (!this.f23253G) {
                this.f23265v.setVisibility(4);
                this.f23267x.setVisibility(4);
            }
            C7717af.m26256a(2, this.f23266w, this.f23134b, this.f23133a, true, null);
            if (this.f23250D) {
                return;
            }
            this.f23254H.setVisibility(8);
        } catch (Throwable th) {
            C7712aa.m26192a(BTBaseView.TAG, th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.p396bt.module.BTBaseView
    public void onSelfConfigurationChanged(Configuration configuration) {
        super.onSelfConfigurationChanged(configuration);
        this.f23139g = configuration.orientation;
        if (this.f23139g == 2) {
            removeView(this.f23259p);
            m28087a(this.f23260q);
        } else {
            removeView(this.f23260q);
            m28087a(this.f23259p);
        }
    }

    /* renamed from: a */
    private void m28087a(View view) {
        if (view == null) {
            init(this.f23133a);
            preLoadData();
            return;
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        addView(view);
        m28091b(view);
        mo27981a();
    }

    @Override // com.mbridge.msdk.video.p396bt.module.BTBaseView
    /* renamed from: a */
    protected final void mo27981a() {
        if (this.f23140h) {
            this.f23261r.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTNativeEC.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    if (MBridgeBTNativeEC.this.f23249C) {
                        MBridgeBTNativeEC.m28089a(MBridgeBTNativeEC.this, 1);
                        MBridgeBTNativeEC.m28088a(MBridgeBTNativeEC.this, view.getX(), view.getY());
                    }
                }
            });
            this.f23254H.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTNativeEC.3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    if (MBridgeBTNativeEC.this.f23258L != null) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("id", MBridgeBTNativeEC.this.f23136d);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("unitId", MBridgeBTNativeEC.this.f23256J);
                            jSONObject.put("data", jSONObject2);
                            C7712aa.m26192a(BTBaseView.TAG, "NativeEC Call H5 onCloseBtnClicked " + jSONObject.toString());
                        } catch (JSONException e2) {
                            C7712aa.m26192a(BTBaseView.TAG, e2.getMessage());
                        }
                        C7883g.m27078a().m27080a(MBridgeBTNativeEC.this.f23258L, "onCloseBtnClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    }
                }
            });
            this.f23255I.setOnClickListener(new AbstractViewOnClickListenerC8540a() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTNativeEC.4
                @Override // com.mbridge.msdk.widget.AbstractViewOnClickListenerC8540a
                /* renamed from: a */
                protected final void mo26913a(View view) {
                    MBridgeBTNativeEC.m28089a(MBridgeBTNativeEC.this, 0);
                    MBridgeBTNativeEC.m28088a(MBridgeBTNativeEC.this, view.getX(), view.getY());
                }
            });
            this.f23264u.setOnClickListener(new AbstractViewOnClickListenerC8540a() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTNativeEC.5
                @Override // com.mbridge.msdk.widget.AbstractViewOnClickListenerC8540a
                /* renamed from: a */
                protected final void mo26913a(View view) {
                    MBridgeBTNativeEC.m28089a(MBridgeBTNativeEC.this, 0);
                    MBridgeBTNativeEC.m28088a(MBridgeBTNativeEC.this, view.getX(), view.getY());
                }
            });
            this.f23263t.setOnClickListener(new AbstractViewOnClickListenerC8540a() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTNativeEC.6
                @Override // com.mbridge.msdk.widget.AbstractViewOnClickListenerC8540a
                /* renamed from: a */
                protected final void mo26913a(View view) {
                    MBridgeBTNativeEC.m28089a(MBridgeBTNativeEC.this, 0);
                    MBridgeBTNativeEC.m28088a(MBridgeBTNativeEC.this, view.getX(), view.getY());
                }
            });
        }
    }

    /* renamed from: b */
    private boolean m28091b(View view) {
        try {
            this.f23261r = (RelativeLayout) view.findViewById(findID("mbridge_native_ec_layout"));
            this.f23262s = (ImageView) view.findViewById(findID("mbridge_iv_adbanner_bg"));
            this.f23263t = (RoundImageView) view.findViewById(findID("mbridge_iv_adbanner"));
            this.f23264u = (ImageView) view.findViewById(findID("mbridge_iv_icon"));
            this.f23265v = (ImageView) view.findViewById(findID("mbridge_iv_flag"));
            this.f23266w = (ImageView) view.findViewById(findID("mbridge_iv_link"));
            this.f23268y = (TextView) view.findViewById(findID("mbridge_tv_apptitle"));
            this.f23269z = (TextView) view.findViewById(findID("mbridge_tv_appdesc"));
            this.f23247A = (TextView) view.findViewById(findID("mbridge_tv_number"));
            this.f23248B = (StarLevelView) view.findViewById(findID("mbridge_sv_starlevel"));
            this.f23254H = view.findViewById(findID("mbridge_iv_close"));
            this.f23255I = view.findViewById(findID("mbridge_tv_cta"));
            this.f23267x = (ImageView) view.findViewById(findID("mbridge_iv_logo"));
            return isNotNULL(this.f23262s, this.f23263t, this.f23264u, this.f23268y, this.f23269z, this.f23247A, this.f23248B, this.f23254H, this.f23255I);
        } catch (Throwable th) {
            C7712aa.m26196b(BTBaseView.TAG, th.getMessage(), th);
            return false;
        }
    }

    public Bitmap blurBitmap(Bitmap bitmap) {
        try {
            Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            RenderScript create = RenderScript.create(this.f23133a.getApplicationContext());
            ScriptIntrinsicBlur create2 = ScriptIntrinsicBlur.create(create, Element.U8_4(create));
            Allocation createFromBitmap = Allocation.createFromBitmap(create, bitmap);
            Allocation createFromBitmap2 = Allocation.createFromBitmap(create, createBitmap);
            create2.setRadius(10.0f);
            create2.setInput(createFromBitmap);
            create2.forEach(createFromBitmap2);
            createFromBitmap2.copyTo(createBitmap);
            bitmap.recycle();
            create.destroy();
            return createBitmap;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    private Bitmap m28085a(Drawable drawable) {
        try {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
            drawable.draw(canvas);
            return createBitmap;
        } catch (Throwable th) {
            C7712aa.m26192a(BTBaseView.TAG, th.getMessage());
            return null;
        }
    }

    @Override // com.mbridge.msdk.video.p396bt.module.BTBaseView
    public void init(Context context) {
        boolean m28091b;
        int findLayout = findLayout(isLandscape() ? "mbridge_reward_endcard_native_land" : "mbridge_reward_endcard_native_hor");
        if (findLayout > 0) {
            if (isLandscape()) {
                ViewGroup viewGroup = (ViewGroup) this.f23138f.inflate(findLayout, (ViewGroup) null);
                this.f23260q = viewGroup;
                addView(viewGroup);
                m28091b = m28091b(this.f23260q);
            } else {
                ViewGroup viewGroup2 = (ViewGroup) this.f23138f.inflate(findLayout, (ViewGroup) null);
                this.f23259p = viewGroup2;
                addView(viewGroup2);
                m28091b = m28091b(this.f23259p);
            }
            this.f23140h = m28091b;
            mo27981a();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ void m28089a(com.mbridge.msdk.video.p396bt.module.MBridgeBTNativeEC r2, int r3) {
        /*
            r0 = 0
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L13 org.json.JSONException -> L15
            r1.<init>()     // Catch: java.lang.Throwable -> L13 org.json.JSONException -> L15
            java.lang.String r0 = com.mbridge.msdk.foundation.same.C7604a.f20484h     // Catch: org.json.JSONException -> L10 java.lang.Throwable -> L13
            org.json.JSONObject r3 = r2.m27980a(r3)     // Catch: org.json.JSONException -> L10 java.lang.Throwable -> L13
            r1.put(r0, r3)     // Catch: org.json.JSONException -> L10 java.lang.Throwable -> L13
            goto L1a
        L10:
            r3 = move-exception
            r0 = r1
            goto L16
        L13:
            r2 = move-exception
            goto L2c
        L15:
            r3 = move-exception
        L16:
            r3.printStackTrace()     // Catch: java.lang.Throwable -> L13
            r1 = r0
        L1a:
            com.mbridge.msdk.video.signal.a.j r2 = r2.f23257K     // Catch: java.lang.Throwable -> L13
            if (r2 == 0) goto L35
            if (r1 == 0) goto L25
            java.lang.String r3 = r1.toString()     // Catch: java.lang.Throwable -> L13
            goto L27
        L25:
            java.lang.String r3 = ""
        L27:
            r0 = 1
            r2.click(r0, r3)     // Catch: java.lang.Throwable -> L13
            goto L35
        L2c:
            java.lang.String r3 = "BTBaseView"
            java.lang.String r2 = r2.getMessage()
            com.mbridge.msdk.foundation.tools.C7712aa.m26192a(r3, r2)
        L35:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.p396bt.module.MBridgeBTNativeEC.m28089a(com.mbridge.msdk.video.bt.module.MBridgeBTNativeEC, int):void");
    }

    /* renamed from: a */
    static /* synthetic */ void m28088a(MBridgeBTNativeEC mBridgeBTNativeEC, float f2, float f3) {
        if (mBridgeBTNativeEC.f23258L != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", f23131n);
                jSONObject.put("id", mBridgeBTNativeEC.f23136d);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("x", String.valueOf(f2));
                jSONObject2.put("y", String.valueOf(f3));
                jSONObject.put("data", jSONObject2);
                C7883g.m27078a().m27080a(mBridgeBTNativeEC.f23258L, "onClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            } catch (Exception unused) {
                C8221c.m27912a().m27936a(mBridgeBTNativeEC.f23258L, "onClicked", mBridgeBTNativeEC.f23136d);
            }
        }
    }
}
