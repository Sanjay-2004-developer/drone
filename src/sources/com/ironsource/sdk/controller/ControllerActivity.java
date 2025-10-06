package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.core.view.InputDeviceCompat;
import com.ironsource.sdk.Events.C7172a;
import com.ironsource.sdk.Events.C7177f;
import com.ironsource.sdk.Events.C7179h;
import com.ironsource.sdk.WPAD.C7189e;
import com.ironsource.sdk.agent.C7193b;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.constants.C7199b;
import com.ironsource.sdk.controller.C7219f0;
import com.ironsource.sdk.data.C7244b;
import com.ironsource.sdk.data.C7246d;
import com.ironsource.sdk.handlers.C7260a;
import com.ironsource.sdk.utils.C7295e;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import com.ironsource.services.C7300a;
import p442q.InterfaceC8911g;

/* loaded from: classes3.dex */
public class ControllerActivity extends Activity implements InterfaceC8911g, InterfaceC7215d0 {

    /* renamed from: m */
    private static final String f17750m = "ControllerActivity";

    /* renamed from: n */
    private static final int f17751n = 1;

    /* renamed from: o */
    private static String f17752o = "removeWebViewContainerView | mContainer is null";

    /* renamed from: p */
    private static String f17753p = "removeWebViewContainerView | view is null";

    /* renamed from: a */
    private String f17754a;

    /* renamed from: b */
    private C7219f0 f17755b;

    /* renamed from: c */
    private RelativeLayout f17756c;

    /* renamed from: d */
    private FrameLayout f17757d;

    /* renamed from: f */
    private String f17759f;

    /* renamed from: j */
    private C7244b f17763j;

    /* renamed from: k */
    private boolean f17764k;

    /* renamed from: l */
    private boolean f17765l;
    public int currentRequestedRotation = -1;

    /* renamed from: e */
    private boolean f17758e = false;

    /* renamed from: g */
    private Handler f17760g = new Handler();

    /* renamed from: h */
    private final Runnable f17761h = new RunnableC7200a();

    /* renamed from: i */
    final RelativeLayout.LayoutParams f17762i = new RelativeLayout.LayoutParams(-1, -1);

    /* renamed from: com.ironsource.sdk.controller.ControllerActivity$a */
    class RunnableC7200a implements Runnable {
        RunnableC7200a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ControllerActivity.this.getWindow().getDecorView().setSystemUiVisibility(SDKUtils.getActivityUIFlags(ControllerActivity.this.f17758e));
        }
    }

    /* renamed from: com.ironsource.sdk.controller.ControllerActivity$b */
    class ViewOnSystemUiVisibilityChangeListenerC7201b implements View.OnSystemUiVisibilityChangeListener {
        ViewOnSystemUiVisibilityChangeListenerC7201b() {
        }

        @Override // android.view.View.OnSystemUiVisibilityChangeListener
        public void onSystemUiVisibilityChange(int i2) {
            if ((i2 & InputDeviceCompat.SOURCE_TOUCHSCREEN) == 0) {
                ControllerActivity.this.f17760g.removeCallbacks(ControllerActivity.this.f17761h);
                ControllerActivity.this.f17760g.postDelayed(ControllerActivity.this.f17761h, 500L);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.ControllerActivity$c */
    class RunnableC7202c implements Runnable {
        RunnableC7202c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ControllerActivity.this.getWindow().addFlags(128);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.ControllerActivity$d */
    class RunnableC7203d implements Runnable {
        RunnableC7203d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ControllerActivity.this.getWindow().clearFlags(128);
        }
    }

    /* renamed from: a */
    private View m23069a(ViewGroup viewGroup) {
        return m23079d() ? viewGroup.findViewById(1) : C7189e.m22964a().mo22933a(this.f17754a).getPresentingView();
    }

    /* renamed from: a */
    private FrameLayout m23070a(String str) {
        return !m23076b(str) ? this.f17755b.getLayout() : C7295e.m23868a(getApplicationContext(), C7189e.m22964a().mo22933a(str).getPresentingView());
    }

    /* renamed from: a */
    private void m23071a() {
        runOnUiThread(new RunnableC7203d());
    }

    /* renamed from: a */
    private void m23072a(String str, int i2) {
        int i3;
        if (str != null) {
            if ("landscape".equalsIgnoreCase(str)) {
                m23082g();
                return;
            }
            if ("portrait".equalsIgnoreCase(str)) {
                m23083h();
                return;
            }
            if (C7198a.h.f17559G.equalsIgnoreCase(str)) {
                if (!C7300a.m23884H(this)) {
                    return;
                } else {
                    i3 = 1;
                }
            } else if (getRequestedOrientation() != -1) {
                return;
            } else {
                i3 = 4;
            }
            setRequestedOrientation(i3);
        }
    }

    /* renamed from: b */
    private void m23075b() {
        String str = f17750m;
        Logger.m23808i(str, "clearWebviewController");
        C7219f0 c7219f0 = this.f17755b;
        if (c7219f0 == null) {
            Logger.m23808i(str, "clearWebviewController, null");
            return;
        }
        c7219f0.setState(C7219f0.y.Gone);
        this.f17755b.m23292o();
        this.f17755b.m23293p();
        this.f17755b.m23281e(this.f17759f, "onDestroy");
    }

    /* renamed from: b */
    private boolean m23076b(String str) {
        return (TextUtils.isEmpty(str) || str.equals(Integer.toString(1))) ? false : true;
    }

    /* renamed from: c */
    private void m23078c() {
        Intent intent = getIntent();
        m23072a(intent.getStringExtra(C7198a.h.f17547A), intent.getIntExtra(C7198a.h.f17549B, 0));
    }

    /* renamed from: d */
    private boolean m23079d() {
        return this.f17754a == null;
    }

    /* renamed from: e */
    private void m23080e() {
        runOnUiThread(new RunnableC7202c());
    }

    /* renamed from: f */
    private void m23081f() {
        ViewGroup viewGroup;
        try {
            if (this.f17756c == null) {
                throw new Exception(f17752o);
            }
            ViewGroup viewGroup2 = (ViewGroup) this.f17757d.getParent();
            View m23069a = m23069a(viewGroup2);
            if (m23069a == null) {
                throw new Exception(f17753p);
            }
            if (isFinishing() && (viewGroup = (ViewGroup) m23069a.getParent()) != null) {
                viewGroup.removeView(m23069a);
            }
            viewGroup2.removeView(this.f17757d);
        } catch (Exception e2) {
            C7177f.m22891a(C7179h.f17183s, new C7172a().m22876a(C7199b.f17749z, e2.getMessage()).m22877a());
            Logger.m23808i(f17750m, "removeWebViewContainerView fail " + e2.getMessage());
        }
    }

    /* renamed from: g */
    private void m23082g() {
        String str;
        String str2;
        int m23915g = C7300a.m23915g(this);
        String str3 = f17750m;
        Logger.m23808i(str3, "setInitiateLandscapeOrientation");
        if (m23915g != 0) {
            if (m23915g == 2) {
                str2 = "ROTATION_180";
            } else if (m23915g == 3) {
                str2 = "ROTATION_270 Right Landscape";
            } else {
                if (m23915g != 1) {
                    Logger.m23808i(str3, "No Rotation");
                    return;
                }
                str = "ROTATION_90 Left Landscape";
            }
            Logger.m23808i(str3, str2);
            setRequestedOrientation(8);
            return;
        }
        str = "ROTATION_0";
        Logger.m23808i(str3, str);
        setRequestedOrientation(0);
    }

    /* renamed from: h */
    private void m23083h() {
        String str;
        int m23915g = C7300a.m23915g(this);
        String str2 = f17750m;
        Logger.m23808i(str2, "setInitiatePortraitOrientation");
        if (m23915g == 0) {
            str = "ROTATION_0";
        } else if (m23915g == 2) {
            Logger.m23808i(str2, "ROTATION_180");
            setRequestedOrientation(9);
            return;
        } else if (m23915g == 1) {
            str = "ROTATION_270 Right Landscape";
        } else {
            if (m23915g != 3) {
                Logger.m23808i(str2, "No Rotation");
                return;
            }
            str = "ROTATION_90 Left Landscape";
        }
        Logger.m23808i(str2, str);
        setRequestedOrientation(1);
    }

    @Override // p442q.InterfaceC8911g
    public boolean onBackButtonPressed() {
        onBackPressed();
        return true;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        Logger.m23808i(f17750m, "onBackPressed");
        if (C7260a.m23577a().m23578a(this)) {
            return;
        }
        super.onBackPressed();
    }

    @Override // p442q.InterfaceC8911g
    public void onCloseRequested() {
        finish();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            new C7210b(this).mo23097a();
            new C7208a(this).mo23097a();
            C7219f0 c7219f0 = (C7219f0) C7193b.m22987b((Context) this).mo22999a().m23385i();
            this.f17755b = c7219f0;
            c7219f0.getLayout().setId(1);
            this.f17755b.setOnWebViewControllerChangeListener(this);
            this.f17755b.setVideoEventsListener(this);
            Intent intent = getIntent();
            this.f17759f = intent.getStringExtra(C7198a.h.f17607m);
            this.f17758e = intent.getBooleanExtra(C7198a.h.f17625v, false);
            this.f17754a = intent.getStringExtra("adViewId");
            this.f17764k = false;
            this.f17765l = intent.getBooleanExtra(C7198a.h.f17634z0, false);
            if (this.f17758e) {
                getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new ViewOnSystemUiVisibilityChangeListenerC7201b());
                runOnUiThread(this.f17761h);
            }
            if (!TextUtils.isEmpty(this.f17759f) && C7246d.e.OfferWall.toString().equalsIgnoreCase(this.f17759f)) {
                if (bundle != null) {
                    C7244b c7244b = (C7244b) bundle.getParcelable("state");
                    if (c7244b != null) {
                        this.f17763j = c7244b;
                        this.f17755b.m23245a(c7244b);
                    }
                    finish();
                } else {
                    this.f17763j = this.f17755b.getSavedState();
                }
            }
            RelativeLayout relativeLayout = new RelativeLayout(this);
            this.f17756c = relativeLayout;
            setContentView(relativeLayout, this.f17762i);
            this.f17757d = m23070a(this.f17754a);
            if (this.f17756c.findViewById(1) == null && this.f17757d.getParent() != null) {
                finish();
            }
            m23078c();
            this.f17756c.addView(this.f17757d, this.f17762i);
        } catch (Exception e2) {
            e2.printStackTrace();
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        String str = f17750m;
        Logger.m23808i(str, "onDestroy");
        m23081f();
        if (this.f17764k) {
            return;
        }
        Logger.m23808i(str, "onDestroy | destroyedFromBackground");
        m23075b();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        if (i2 == 4 && this.f17755b.m23287k()) {
            this.f17755b.m23285j();
            return true;
        }
        if (this.f17758e && (i2 == 25 || i2 == 24)) {
            this.f17760g.removeCallbacks(this.f17761h);
            this.f17760g.postDelayed(this.f17761h, 500L);
        }
        return super.onKeyDown(i2, keyEvent);
    }

    @Override // p442q.InterfaceC8911g
    public void onOrientationChanged(String str, int i2) {
        m23072a(str, i2);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        Logger.m23808i(f17750m, "onPause, isFinishing=" + isFinishing());
        C7211b0.m23104a(this);
        C7219f0 c7219f0 = this.f17755b;
        if (c7219f0 != null) {
            c7219f0.mo23237a((Context) this);
            if (!this.f17765l) {
                this.f17755b.m23291n();
            }
            this.f17755b.m23266a(false, C7198a.h.f17583Z);
            this.f17755b.m23281e(this.f17759f, C7198a.h.f17622t0);
        }
        if (isFinishing()) {
            this.f17764k = true;
            m23075b();
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        Logger.m23808i(f17750m, C7198a.h.f17624u0);
        C7219f0 c7219f0 = this.f17755b;
        if (c7219f0 != null) {
            c7219f0.mo23271b(this);
            if (!this.f17765l) {
                this.f17755b.m23294q();
            }
            this.f17755b.m23266a(true, C7198a.h.f17583Z);
            this.f17755b.m23281e(this.f17759f, C7198a.h.f17624u0);
        }
        C7211b0.m23106b(this);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (TextUtils.isEmpty(this.f17759f) || !C7246d.e.OfferWall.toString().equalsIgnoreCase(this.f17759f)) {
            return;
        }
        this.f17763j.m23487c(true);
        bundle.putParcelable("state", this.f17763j);
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        Logger.m23808i(f17750m, "onStart");
        C7219f0 c7219f0 = this.f17755b;
        if (c7219f0 != null) {
            c7219f0.m23281e(this.f17759f, "onStart");
        }
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        Logger.m23808i(f17750m, "onStop");
        C7219f0 c7219f0 = this.f17755b;
        if (c7219f0 != null) {
            c7219f0.m23281e(this.f17759f, "onStop");
        }
    }

    @Override // android.app.Activity
    protected void onUserLeaveHint() {
        super.onUserLeaveHint();
        Logger.m23808i(f17750m, "onUserLeaveHint");
        C7219f0 c7219f0 = this.f17755b;
        if (c7219f0 != null) {
            c7219f0.m23281e(this.f17759f, "onUserLeaveHint");
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7215d0
    public void onVideoEnded() {
        toggleKeepScreen(false);
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7215d0
    public void onVideoPaused() {
        toggleKeepScreen(false);
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7215d0
    public void onVideoResumed() {
        toggleKeepScreen(true);
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7215d0
    public void onVideoStarted() {
        toggleKeepScreen(true);
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7215d0
    public void onVideoStopped() {
        toggleKeepScreen(false);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (this.f17758e && z) {
            runOnUiThread(this.f17761h);
        }
    }

    @Override // android.app.Activity
    public void setRequestedOrientation(int i2) {
        if (this.currentRequestedRotation != i2) {
            Logger.m23808i(f17750m, "Rotation: Req = " + i2 + " Curr = " + this.currentRequestedRotation);
            this.currentRequestedRotation = i2;
            super.setRequestedOrientation(i2);
        }
    }

    public void toggleKeepScreen(boolean z) {
        if (z) {
            m23080e();
        } else {
            m23071a();
        }
    }
}
