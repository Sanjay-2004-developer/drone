package sg.bigo.ads.ad.splash;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.core.view.InputDeviceCompat;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.SplashAd;
import sg.bigo.ads.api.SplashAdInteractionListener;

/* loaded from: classes4.dex */
public class AdSplashActivity extends Activity {

    /* renamed from: a, reason: collision with root package name */
    private static final Map<Integer, b> f18191a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private b f18192b;

    /* renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f18193c = new AtomicBoolean(false);

    public static void a(Context context, b bVar) {
        Intent intent = new Intent(context, (Class<?>) (bVar.getStyle() == SplashAd.Style.HORIZONTAL ? LandscapeAdSplashActivity.class : AdSplashActivity.class));
        intent.setFlags(268435456);
        int hashCode = bVar.hashCode();
        intent.putExtra("splash_hash", hashCode);
        f18191a.put(Integer.valueOf(hashCode), bVar);
        context.startActivity(intent);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        if (this.f18192b == null || !this.f18193c.compareAndSet(false, true)) {
            return;
        }
        this.f18192b.q();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        Window window = getWindow();
        if (window != null) {
            window.setFlags(1024, 1024);
            if (Build.VERSION.SDK_INT >= 28) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.layoutInDisplayCutoutMode = 1;
                attributes.flags |= 67108864;
                window.setAttributes(attributes);
            }
        }
        Intent intent = getIntent();
        if (intent == null) {
            finish();
            return;
        }
        int intExtra = intent.getIntExtra("splash_hash", -1);
        Map<Integer, b> map = f18191a;
        b bVar = map.get(Integer.valueOf(intExtra));
        if (bVar == null) {
            finish();
            return;
        }
        map.remove(Integer.valueOf(intExtra));
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setBackgroundColor(-1);
        setContentView(frameLayout);
        this.f18192b = bVar;
        bVar.f18207l.f18241c = new SplashAdInteractionListener() { // from class: sg.bigo.ads.ad.splash.AdSplashActivity.1
            @Override // sg.bigo.ads.api.AdInteractionListener
            public final void onAdClicked() {
                sg.bigo.ads.common.k.a.a(0, 3, "AdSplashActivity", com.ironsource.mediationsdk.testSuite.adBridge.b.f10478f);
            }

            @Override // sg.bigo.ads.api.AdInteractionListener
            public final void onAdClosed() {
                sg.bigo.ads.common.k.a.a(0, 3, "AdSplashActivity", com.ironsource.mediationsdk.testSuite.adBridge.b.f10479g);
            }

            @Override // sg.bigo.ads.api.AdInteractionListener
            public final void onAdError(AdError adError) {
                if (adError == null) {
                    return;
                }
                sg.bigo.ads.common.k.a.a(0, 3, "AdSplashActivity", "onAdError: " + adError.getCode() + " " + adError.getMessage());
            }

            @Override // sg.bigo.ads.api.SplashAdInteractionListener
            public final void onAdFinished() {
                sg.bigo.ads.common.k.a.a(0, 3, "AdSplashActivity", "onAdFinished");
            }

            @Override // sg.bigo.ads.api.AdInteractionListener
            public final void onAdImpression() {
                sg.bigo.ads.common.k.a.a(0, 3, "AdSplashActivity", "onAdImpression");
            }

            @Override // sg.bigo.ads.api.AdInteractionListener
            public final void onAdOpened() {
                sg.bigo.ads.common.k.a.a(0, 3, "AdSplashActivity", com.ironsource.mediationsdk.testSuite.adBridge.b.f10475c);
            }

            @Override // sg.bigo.ads.api.SplashAdInteractionListener
            public final void onAdSkipped() {
                sg.bigo.ads.common.k.a.a(0, 3, "AdSplashActivity", "onAdSkipped");
                AdSplashActivity.this.finish();
            }
        };
        bVar.a(frameLayout);
        b bVar2 = this.f18192b;
        if (bVar2 == null || bVar2.f18207l == null) {
            return;
        }
        bVar2.f18207l.onAdOpened();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (this.f18192b != null && this.f18193c.compareAndSet(false, true)) {
            this.f18192b.q();
        }
        b bVar = this.f18192b;
        if (bVar != null) {
            bVar.destroy();
            this.f18192b = null;
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        if (i2 != 4) {
            return super.onKeyDown(i2, keyEvent);
        }
        b bVar = this.f18192b;
        if (bVar == null || !bVar.isSkippable()) {
            return true;
        }
        this.f18192b.a(false);
        return true;
    }

    @Override // android.app.Activity
    protected void onResume() {
        View decorView;
        super.onResume();
        Window window = getWindow();
        if (window == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        decorView.setSystemUiVisibility(InputDeviceCompat.SOURCE_TOUCHSCREEN);
    }
}
