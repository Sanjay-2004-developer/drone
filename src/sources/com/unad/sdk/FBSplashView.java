package com.unad.sdk;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.ActionBar;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdsManager;
import com.unad.sdk.adapter.FBAdRecyclerAdapter;
import com.unad.sdk.dto.AdError;
import com.unad.sdk.util.DividerItemDecoration;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class FBSplashView extends FrameLayout {

    /* renamed from: q */
    private static String f24708q = "";

    /* renamed from: a */
    private ImageView f24709a;

    /* renamed from: b */
    private ImageView f24710b;

    /* renamed from: c */
    private TextView f24711c;

    /* renamed from: d */
    private View f24712d;

    /* renamed from: e */
    private LinearLayout f24713e;

    /* renamed from: f */
    private Integer f24714f;

    /* renamed from: g */
    private String f24715g;

    /* renamed from: h */
    private boolean f24716h;

    /* renamed from: i */
    private ArrayList<NativeAd> f24717i;

    /* renamed from: j */
    private NativeAdsManager f24718j;

    /* renamed from: k */
    private RecyclerView f24719k;

    /* renamed from: l */
    private Activity f24720l;

    /* renamed from: m */
    private OnSplashViewActionListener f24721m;

    /* renamed from: n */
    private Handler f24722n;

    /* renamed from: o */
    private Runnable f24723o;

    /* renamed from: p */
    private GradientDrawable f24724p;

    public interface OnSplashViewActionListener {
        void onAdViewFailed(AdError adError);

        void onAdViewLoaded();

        void onSplashImageClick(String str);

        void onSplashViewDismiss(boolean z);
    }

    /* renamed from: com.unad.sdk.FBSplashView$a */
    class RunnableC8632a implements Runnable {
        RunnableC8632a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (FBSplashView.this.f24714f.intValue() == 0) {
                FBSplashView.this.m29102a(false);
                return;
            }
            FBSplashView fBSplashView = FBSplashView.this;
            Integer valueOf = Integer.valueOf(fBSplashView.f24714f.intValue() - 1);
            fBSplashView.f24714f = valueOf;
            fBSplashView.setDuration(valueOf);
            FBSplashView fBSplashView2 = FBSplashView.this;
            fBSplashView2.f24722n.postDelayed(fBSplashView2.f24723o, 1000L);
        }
    }

    /* renamed from: com.unad.sdk.FBSplashView$b */
    class ViewOnClickListenerC8633b implements View.OnClickListener {
        ViewOnClickListenerC8633b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FBSplashView.this.m29102a(true);
        }
    }

    /* renamed from: com.unad.sdk.FBSplashView$c */
    class C8634c implements NativeAdsManager.Listener {
        C8634c() {
        }

        @Override // com.facebook.ads.NativeAdsManager.Listener
        public void onAdError(com.facebook.ads.AdError adError) {
            OnSplashViewActionListener onSplashViewActionListener = FBSplashView.this.f24721m;
            if (onSplashViewActionListener != null) {
                onSplashViewActionListener.onAdViewFailed(new AdError(adError.getErrorCode() + "", adError.getErrorMessage()));
            }
        }

        @Override // com.facebook.ads.NativeAdsManager.Listener
        public void onAdsLoaded() {
            Activity activity = FBSplashView.this.f24720l;
            if (activity == null || activity.isFinishing()) {
                return;
            }
            NativeAd nextNativeAd = FBSplashView.this.f24718j.nextNativeAd();
            if (!nextNativeAd.isAdInvalidated()) {
                FBSplashView.this.f24717i.add(nextNativeAd);
            }
            NativeAd nextNativeAd2 = FBSplashView.this.f24718j.nextNativeAd();
            if (!nextNativeAd2.isAdInvalidated()) {
                FBSplashView.this.f24717i.add(nextNativeAd2);
            }
            FBSplashView.this.f24719k.setLayoutManager(new LinearLayoutManager(FBSplashView.this.f24720l));
            FBSplashView.this.f24719k.addItemDecoration(new DividerItemDecoration(FBSplashView.this.f24720l, 1));
            FBSplashView fBSplashView = FBSplashView.this;
            FBSplashView.this.f24719k.setAdapter(new FBAdRecyclerAdapter(fBSplashView.f24720l, fBSplashView.f24717i));
            OnSplashViewActionListener onSplashViewActionListener = FBSplashView.this.f24721m;
            if (onSplashViewActionListener != null) {
                onSplashViewActionListener.onAdViewLoaded();
                FBSplashView.this.f24709a.setVisibility(8);
                FBSplashView.this.f24713e.setVisibility(8);
            }
        }
    }

    /* renamed from: com.unad.sdk.FBSplashView$d */
    class ViewOnClickListenerC8635d implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ OnSplashViewActionListener f24728a;

        ViewOnClickListenerC8635d(OnSplashViewActionListener onSplashViewActionListener) {
            this.f24728a = onSplashViewActionListener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f24728a.onSplashImageClick(FBSplashView.this.f24715g);
        }
    }

    /* renamed from: com.unad.sdk.FBSplashView$e */
    class C8636e implements ValueAnimator.AnimatorUpdateListener {
        C8636e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            FBSplashView.this.setAlpha(1.0f - (2.0f * floatValue));
            float f2 = floatValue + 1.0f;
            FBSplashView.this.setScaleX(f2);
            FBSplashView.this.setScaleY(f2);
        }
    }

    /* renamed from: com.unad.sdk.FBSplashView$f */
    class C8637f implements Animator.AnimatorListener {

        /* renamed from: a */
        final /* synthetic */ ViewGroup f24731a;

        C8637f(ViewGroup viewGroup) {
            this.f24731a = viewGroup;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f24731a.removeView(FBSplashView.this);
            FBSplashView.this.m29103b();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f24731a.removeView(FBSplashView.this);
            FBSplashView.this.m29103b();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public FBSplashView(Activity activity) {
        super(activity);
        this.f24714f = 6;
        this.f24715g = null;
        this.f24716h = true;
        this.f24720l = null;
        this.f24721m = null;
        this.f24722n = new Handler();
        this.f24723o = new RunnableC8632a();
        this.f24724p = new GradientDrawable();
        this.f24720l = activity;
        m29104a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m29103b() {
        ActionBar actionBar;
        this.f24720l.getWindow().clearFlags(1024);
        Activity activity = this.f24720l;
        if (activity instanceof AppCompatActivity) {
            androidx.appcompat.app.ActionBar supportActionBar = ((AppCompatActivity) activity).getSupportActionBar();
            if (supportActionBar == null || !this.f24716h) {
                return;
            }
            supportActionBar.show();
            return;
        }
        if ((activity instanceof Activity) && (actionBar = activity.getActionBar()) != null && this.f24716h) {
            actionBar.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDuration(Integer num) {
        this.f24714f = num;
        this.f24711c.setText(String.format("%d s", num));
    }

    private void setImage(Bitmap bitmap) {
        this.f24709a.setImageBitmap(bitmap);
    }

    private void setOnSplashImageClickListener(OnSplashViewActionListener onSplashViewActionListener) {
        if (onSplashViewActionListener == null) {
            return;
        }
        this.f24721m = onSplashViewActionListener;
        this.f24709a.setOnClickListener(new ViewOnClickListenerC8635d(onSplashViewActionListener));
    }

    /* renamed from: a */
    void m29104a() {
        View inflate = ((LayoutInflater) this.f24720l.getSystemService("layout_inflater")).inflate(C8638R.layout.unad_ad_fb_splash_view, (ViewGroup) this, true);
        this.f24712d = inflate;
        this.f24710b = (ImageView) this.f24712d.findViewById(C8638R.id.image_logo);
        this.f24713e = (LinearLayout) this.f24712d.findViewById(C8638R.id.layout_bottom);
        this.f24724p.setShape(1);
        this.f24724p.setColor(Color.parseColor("#66333333"));
        ImageView imageView = (ImageView) this.f24712d.findViewById(C8638R.id.image_bg);
        this.f24709a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        this.f24709a.setBackgroundColor(this.f24720l.getResources().getColor(android.R.color.white));
        this.f24709a.setClickable(true);
        this.f24711c = new TextView(this.f24720l);
        int applyDimension = (int) TypedValue.applyDimension(1, 36.0f, this.f24720l.getResources().getDisplayMetrics());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(applyDimension, applyDimension);
        layoutParams.gravity = 53;
        int applyDimension2 = (int) TypedValue.applyDimension(1, 16.0f, this.f24720l.getResources().getDisplayMetrics());
        layoutParams.setMargins(0, applyDimension2, applyDimension2, 0);
        this.f24711c.setGravity(17);
        this.f24711c.setTextColor(this.f24720l.getResources().getColor(android.R.color.white));
        this.f24711c.setBackgroundDrawable(this.f24724p);
        this.f24711c.setTextSize(1, 10.0f);
        addView(this.f24711c, layoutParams);
        this.f24711c.setOnClickListener(new ViewOnClickListenerC8633b());
        setDuration(this.f24714f);
        this.f24719k = (RecyclerView) this.f24712d.findViewById(C8638R.id.recyclerView);
        this.f24717i = new ArrayList<>();
        NativeAdsManager nativeAdsManager = new NativeAdsManager(this.f24720l, f24708q, 2);
        this.f24718j = nativeAdsManager;
        nativeAdsManager.loadAds();
        this.f24718j.setListener(new C8634c());
        this.f24722n.postDelayed(this.f24723o, 1000L);
    }

    public void setLogoBitmapRes(Integer num) {
        this.f24710b.setImageResource(num.intValue());
    }

    /* renamed from: a */
    protected static void m29101a(Activity activity, Integer num, Integer num2, Integer num3, OnSplashViewActionListener onSplashViewActionListener, String str) {
        f24708q = str;
        ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView().findViewById(android.R.id.content);
        if (viewGroup != null && viewGroup.getChildCount() != 0) {
            FBSplashView fBSplashView = new FBSplashView(activity);
            fBSplashView.setLogoBitmapRes(num3);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            fBSplashView.setOnSplashImageClickListener(onSplashViewActionListener);
            if (num != null) {
                fBSplashView.setDuration(num);
            }
            Bitmap decodeResource = BitmapFactory.decodeResource(activity.getResources(), num2.intValue());
            if (decodeResource != null) {
                fBSplashView.setImage(decodeResource);
            }
            activity.getWindow().setFlags(1024, 1024);
            if (activity instanceof AppCompatActivity) {
                androidx.appcompat.app.ActionBar supportActionBar = ((AppCompatActivity) activity).getSupportActionBar();
                if (supportActionBar != null) {
                    supportActionBar.setShowHideAnimationEnabled(false);
                    fBSplashView.f24716h = supportActionBar.isShowing();
                    supportActionBar.hide();
                }
            } else {
                ActionBar actionBar = activity.getActionBar();
                if (actionBar != null) {
                    fBSplashView.f24716h = actionBar.isShowing();
                    actionBar.hide();
                }
            }
            viewGroup.addView(fBSplashView, layoutParams);
            return;
        }
        throw new IllegalStateException("You should call showSplashView() after setContentView() in Activity instance");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m29102a(boolean z) {
        OnSplashViewActionListener onSplashViewActionListener = this.f24721m;
        if (onSplashViewActionListener != null) {
            onSplashViewActionListener.onSplashViewDismiss(z);
        }
        this.f24722n.removeCallbacks(this.f24723o);
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup != null) {
            ObjectAnimator duration = ObjectAnimator.ofFloat(this, "scale", 0.0f, 0.5f).setDuration(600L);
            duration.start();
            duration.addUpdateListener(new C8636e());
            duration.addListener(new C8637f(viewGroup));
        }
    }
}
