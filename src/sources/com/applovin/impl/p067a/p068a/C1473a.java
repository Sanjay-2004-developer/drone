package com.applovin.impl.p067a.p068a;

import android.R;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.core.net.MailTo;
import com.applovin.creative.MaxCreativeDebuggerActivity;
import com.applovin.impl.mediation.p077b.AbstractC1561a;
import com.applovin.impl.mediation.p096e.C1637c;
import com.applovin.impl.p067a.p068a.p069a.C1474a;
import com.applovin.impl.p067a.p068a.p070b.p071a.C1477b;
import com.applovin.impl.sdk.C1752f;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p101ad.AbstractC1694e;
import com.applovin.impl.sdk.p101ad.C1692c;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.utils.AbstractC1792a;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.sdk.utils.C1799h;
import com.applovin.impl.sdk.utils.C1802k;
import com.applovin.impl.sdk.utils.C1805n;
import com.applovin.impl.sdk.utils.C1809r;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.C1872R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import org.objectweb.asm.Opcodes;

/* renamed from: com.applovin.impl.a.a.a */
/* loaded from: classes.dex */
public class C1473a implements C1802k.a {
    private static WeakReference<MaxCreativeDebuggerActivity> akk;
    private static final AtomicBoolean akq = new AtomicBoolean();

    /* renamed from: E */
    private final Context f5577E;
    private final C1477b akj;
    private C1802k akm;
    private C1809r akn;
    private int ako;
    private boolean akp;
    private final C1760n sdk;
    private final List<C1474a> akh = new ArrayList(10);
    private final Object aki = new Object();
    private WeakReference<View> akl = new WeakReference<>(null);

    public C1473a(C1760n c1760n) {
        this.sdk = c1760n;
        Context applicationContext = C1760n.getApplicationContext();
        this.f5577E = applicationContext;
        this.akj = new C1477b(applicationContext);
    }

    /* renamed from: tv */
    public void m6737tv() {
        if (isCreativeDebuggerEnabled()) {
            if (this.akm == null) {
                this.akm = new C1802k(this.sdk, this);
            }
            this.akm.m9698Lm();
        }
    }

    /* renamed from: tw */
    public void m6738tw() {
        C1802k c1802k = this.akm;
        if (c1802k != null) {
            c1802k.m9699Ln();
        }
    }

    /* renamed from: V */
    public void m6732V(Object obj) {
        if (isCreativeDebuggerEnabled() && obj != null) {
            if (!C1637c.m8111Z(obj) || m6715W(obj)) {
                if (C1637c.m8114aa(obj) && m6715W(obj)) {
                    return;
                }
                synchronized (this.aki) {
                    this.akh.add(0, new C1474a(obj, System.currentTimeMillis()));
                    if (this.akh.size() > 10) {
                        this.akh.remove(r6.size() - 1);
                    }
                }
            }
        }
    }

    public void showCreativeDebugger() {
        ArrayList arrayList;
        if (!m6730tx() && akq.compareAndSet(false, true)) {
            synchronized (this.aki) {
                arrayList = new ArrayList(this.akh);
            }
            this.akj.initialize(arrayList, this.sdk);
            if (!this.akp) {
                m6731ty();
                this.akp = true;
            }
            Intent intent = new Intent(this.f5577E, (Class<?>) MaxCreativeDebuggerActivity.class);
            intent.setFlags(268435456);
            C1820x.m10019D("AppLovinSdk", "Starting Creative Debugger...");
            this.f5577E.startActivity(intent);
            return;
        }
        C1820x.m10024H("AppLovinSdk", "Creative Debugger is already showing");
    }

    public boolean isCreativeDebuggerEnabled() {
        return ((Boolean) this.sdk.m9165a(C1709b.aMr)).booleanValue() && this.sdk.getSettings().isCreativeDebuggerEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: tx */
    public boolean m6730tx() {
        WeakReference<MaxCreativeDebuggerActivity> weakReference = akk;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    /* renamed from: W */
    private boolean m6715W(Object obj) {
        MaxAdFormat format;
        if (obj instanceof AbstractC1694e) {
            format = ((AbstractC1694e) obj).getAdZone().getFormat();
        } else {
            format = obj instanceof AbstractC1561a ? ((AbstractC1561a) obj).getFormat() : null;
        }
        return format != null && format.isFullscreenAd();
    }

    /* renamed from: ty */
    private void m6731ty() {
        this.sdk.m9104BM().m8420a(new AbstractC1792a() { // from class: com.applovin.impl.a.a.a.1
            @Override // com.applovin.impl.sdk.utils.AbstractC1792a, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
                if (activity instanceof MaxCreativeDebuggerActivity) {
                    C1820x.m10019D("AppLovinSdk", "Started Creative Debugger");
                    if (!C1473a.this.m6730tx() || C1473a.akk.get() != activity) {
                        MaxCreativeDebuggerActivity maxCreativeDebuggerActivity = (MaxCreativeDebuggerActivity) activity;
                        WeakReference unused = C1473a.akk = new WeakReference(maxCreativeDebuggerActivity);
                        maxCreativeDebuggerActivity.m6745a(C1473a.this.akj, C1473a.this.sdk.m9104BM());
                    }
                    C1473a.akq.set(false);
                }
            }

            @Override // com.applovin.impl.sdk.utils.AbstractC1792a, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
                if (activity instanceof MaxCreativeDebuggerActivity) {
                    C1820x.m10019D("AppLovinSdk", "Creative Debugger destroyed");
                    WeakReference unused = C1473a.akk = null;
                }
            }
        });
    }

    @Override // com.applovin.impl.sdk.utils.C1802k.a
    /* renamed from: tz */
    public void mo6739tz() {
        if (this.ako == 0) {
            this.akn = C1809r.m9852b(TimeUnit.SECONDS.toMillis(3L), this.sdk, new Runnable() { // from class: com.applovin.impl.a.a.a$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    C1473a.this.m6727tD();
                }
            });
        }
        int i2 = this.ako;
        if (i2 % 2 == 0) {
            this.ako = i2 + 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: tD */
    public /* synthetic */ void m6727tD() {
        this.ako = 0;
    }

    @Override // com.applovin.impl.sdk.utils.C1802k.a
    /* renamed from: tA */
    public void mo6736tA() {
        int i2 = this.ako;
        if (i2 % 2 == 1) {
            this.ako = i2 + 1;
        }
        if (this.ako / 2 == 2) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.a.a.a$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    C1473a.this.m6725tB();
                }
            });
            this.ako = 0;
            this.akn.m9855tT();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: tB */
    public void m6725tB() {
        if (isCreativeDebuggerEnabled() && this.akl.get() == null && !m6730tx()) {
            Activity m8419Az = this.sdk.m9104BM().m8419Az();
            if (m8419Az == null) {
                this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    this.sdk.m9105BN().m10036i("AppLovinSdk", "Failed to display Creative Debugger button");
                    return;
                }
                return;
            }
            View findViewById = m8419Az.findViewById(R.id.content);
            if (findViewById instanceof FrameLayout) {
                final FrameLayout frameLayout = (FrameLayout) findViewById;
                final View m6717a = m6717a(m8419Az);
                frameLayout.addView(m6717a);
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation.setDuration(150L);
                m6717a.startAnimation(alphaAnimation);
                final ViewTreeObserver viewTreeObserver = findViewById.getViewTreeObserver();
                final ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.applovin.impl.a.a.a$$ExternalSyntheticLambda3
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        C1473a.this.m6718a(m6717a, frameLayout);
                    }
                };
                viewTreeObserver.addOnGlobalLayoutListener(onGlobalLayoutListener);
                AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.a.a.a$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1473a.this.m6719a(frameLayout, m6717a, viewTreeObserver, onGlobalLayoutListener);
                    }
                }, TimeUnit.SECONDS.toMillis(5L));
                this.akl = new WeakReference<>(m6717a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m6718a(View view, FrameLayout frameLayout) {
        if (view.getParent() != null || this.akl.get() == null) {
            return;
        }
        frameLayout.addView(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m6719a(FrameLayout frameLayout, View view, ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        frameLayout.removeView(view);
        this.akl = new WeakReference<>(null);
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private View m6717a(Activity activity) {
        Button button;
        int dpToPx = AppLovinSdkUtils.dpToPx(activity, 40);
        int i2 = dpToPx / 10;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dpToPx, dpToPx, 8388629);
        layoutParams.setMargins(i2, i2, i2, i2);
        try {
            ImageButton imageButton = new ImageButton(activity);
            imageButton.setImageDrawable(activity.getResources().getDrawable(C1872R.drawable.applovin_ic_white_small));
            imageButton.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageButton.setPadding(i2, i2, i2, i2 * 2);
            button = imageButton;
        } catch (Throwable unused) {
            Button button2 = new Button(activity);
            button2.setText("ⓘ");
            button2.setTextColor(-1);
            button2.setAllCaps(false);
            button2.setTextSize(2, 20.0f);
            button2.setPadding(0, 0, 0, 0);
            button = button2;
        }
        button.setLayoutParams(layoutParams);
        button.setBackground(m6726tC());
        button.setOnClickListener(new View.OnClickListener() { // from class: com.applovin.impl.a.a.a$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C1473a.this.m6724n(view);
            }
        });
        if (C1799h.m9651KX()) {
            button.setElevation(AppLovinSdkUtils.dpToPx(activity, 5));
        }
        return button;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public /* synthetic */ void m6724n(View view) {
        showCreativeDebugger();
    }

    /* renamed from: tC */
    private Drawable m6726tC() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.rgb(5, 131, Opcodes.TABLESWITCH));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(1);
        gradientDrawable2.setColor(Color.rgb(2, 98, 127));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawable2);
        stateListDrawable.addState(new int[0], gradientDrawable);
        return stateListDrawable;
    }

    /* renamed from: a */
    public void m6735a(C1474a c1474a, Context context, boolean z) {
        Object m6741tH = c1474a.m6741tH();
        String m6734a = m6734a(c1474a);
        C1805n c1805n = new C1805n();
        if (z) {
            c1805n.m9812dA("Please describe the issue you had with this ad:\n\n\n\n");
        }
        c1805n.m9812dA(m6734a);
        String m6733X = this.sdk.m9152Co().m6733X(m6741tH);
        if (m6733X != null) {
            c1805n.m9813dz("\nBid Response:\n");
            c1805n.m9813dz(m6733X);
        }
        String str = "AppLovin Ad Report";
        Intent createChooser = Intent.createChooser(new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.SUBJECT", m6741tH instanceof AbstractC1694e ? "AppLovin Ad Report" : "MAX Ad Report").putExtra("android.intent.extra.TEXT", c1805n.toString()).setPackage(null), "Share Ad Report");
        if (z) {
            try {
                Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse(MailTo.MAILTO_SCHEME));
                if (!(m6741tH instanceof AbstractC1694e)) {
                    str = "MAX Ad Report";
                }
                context.startActivity(intent.putExtra("android.intent.extra.SUBJECT", str).putExtra("android.intent.extra.TEXT", c1805n.toString()).setPackage("com.google.android.gm"));
                return;
            } catch (ActivityNotFoundException unused) {
                context.startActivity(createChooser);
                return;
            }
        }
        context.startActivity(createChooser);
    }

    /* renamed from: a */
    public String m6734a(C1474a c1474a) {
        String m9440CX;
        Object m6741tH = c1474a.m6741tH();
        C1805n c1805n = new C1805n();
        c1805n.m9812dA("Ad Info:\n");
        if (m6741tH instanceof AbstractC1694e) {
            AbstractC1694e abstractC1694e = (AbstractC1694e) m6741tH;
            c1805n.m9814e("Network", "APPLOVIN").m9815g(abstractC1694e).m9816h(abstractC1694e);
        } else if (m6741tH instanceof AbstractC1561a) {
            c1805n.m9817n((AbstractC1561a) m6741tH);
        }
        c1805n.m9807L(this.sdk);
        c1805n.m9814e("Epoch Timestamp (ms)", Long.valueOf(c1474a.m6742tI()));
        if (this.sdk.m9112BV() != null) {
            m9440CX = this.sdk.m9111BU().m9507Ed();
        } else {
            m9440CX = this.sdk.m9110BS().m9440CX();
        }
        c1805n.m9813dz("\nDebug Info:\n").m9814e("Platform", "fireos".equals(m9440CX) ? "Fire OS" : "Android").m9814e("AppLovin SDK Version", AppLovinSdk.VERSION).m9814e("Plugin Version", this.sdk.m9165a(C1709b.aOD)).m9814e("App Package Name", this.f5577E.getPackageName()).m9814e("Device", String.format("%s %s (%s)", Build.BRAND, Build.MODEL, Build.DEVICE)).m9814e("OS Version", Build.VERSION.RELEASE).m9814e("AppLovin Random Token", this.sdk.m9094BB()).m9814e("Ad Review Version", C1752f.getVersion()).m9809T(m6716Y(m6741tH)).m9814e("User ID", this.sdk.m9128Bz() != null ? this.sdk.m9128Bz() : "None").m9814e("AEI", this.sdk.m9165a(C1709b.aKC)).m9814e("MEI", this.sdk.m9165a(C1709b.aKD));
        return c1805n.toString();
    }

    /* renamed from: X */
    public String m6733X(Object obj) {
        JSONObject m8522FR;
        if (obj instanceof AbstractC1694e) {
            return ((AbstractC1694e) obj).getOriginalFullResponse().toString();
        }
        if (!(obj instanceof AbstractC1561a)) {
            return null;
        }
        String bidResponse = ((AbstractC1561a) obj).getBidResponse();
        return (!C1637c.m8114aa(obj) || (m8522FR = new C1692c(bidResponse, this.sdk).m8522FR()) == null) ? bidResponse : m8522FR.toString();
    }

    /* renamed from: Y */
    private Bundle m6716Y(Object obj) {
        Bundle m8972cu = this.sdk.m9159Cv().m8972cu(AbstractC1812u.m9932ah(obj));
        if (m8972cu == null) {
            return null;
        }
        for (String str : m8972cu.keySet()) {
            Object obj2 = m8972cu.get(str);
            m8972cu.remove(str);
            BundleUtils.put(StringUtils.toHumanReadableString(str), obj2, m8972cu);
        }
        return m8972cu;
    }
}
