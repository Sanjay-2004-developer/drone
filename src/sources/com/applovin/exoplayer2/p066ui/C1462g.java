package com.applovin.exoplayer2.p066ui;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.applovin.exoplayer2.AbstractC0935ba;
import com.applovin.exoplayer2.C0884ab;
import com.applovin.exoplayer2.C0885ac;
import com.applovin.exoplayer2.C0893ak;
import com.applovin.exoplayer2.C0895am;
import com.applovin.exoplayer2.C1445o;
import com.applovin.exoplayer2.InterfaceC0896an;
import com.applovin.exoplayer2.InterfaceC1288i;
import com.applovin.exoplayer2.common.p025a.AbstractC0992s;
import com.applovin.exoplayer2.p040g.C1212a;
import com.applovin.exoplayer2.p048h.C1259ad;
import com.applovin.exoplayer2.p051i.C1289a;
import com.applovin.exoplayer2.p061j.C1349h;
import com.applovin.exoplayer2.p061j.InterfaceC1348g;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1413u;
import com.applovin.exoplayer2.p063l.InterfaceC1403k;
import com.applovin.exoplayer2.p064m.C1443o;
import com.applovin.exoplayer2.p066ui.AspectRatioFrameLayout;
import com.applovin.exoplayer2.p066ui.C1461f;
import com.applovin.sdk.C1872R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.ui.g */
/* loaded from: classes.dex */
public class C1462g extends FrameLayout {

    /* renamed from: XH */
    private final a f5424XH;

    /* renamed from: XI */
    private final AspectRatioFrameLayout f5425XI;

    /* renamed from: XJ */
    private final View f5426XJ;

    /* renamed from: XK */
    private final View f5427XK;

    /* renamed from: XL */
    private final boolean f5428XL;

    /* renamed from: XM */
    private final ImageView f5429XM;

    /* renamed from: XN */
    private final SubtitleView f5430XN;

    /* renamed from: XO */
    private final View f5431XO;

    /* renamed from: XP */
    private final TextView f5432XP;

    /* renamed from: XQ */
    private final C1461f f5433XQ;

    /* renamed from: XR */
    private final FrameLayout f5434XR;

    /* renamed from: XS */
    private final FrameLayout f5435XS;

    /* renamed from: XT */
    private boolean f5436XT;

    /* renamed from: XU */
    private C1461f.d f5437XU;

    /* renamed from: XV */
    private boolean f5438XV;

    /* renamed from: XW */
    private Drawable f5439XW;

    /* renamed from: XX */
    private int f5440XX;

    /* renamed from: XY */
    private boolean f5441XY;

    /* renamed from: XZ */
    private InterfaceC1403k<? super C0893ak> f5442XZ;

    /* renamed from: Ya */
    private CharSequence f5443Ya;

    /* renamed from: Yb */
    private int f5444Yb;

    /* renamed from: Yc */
    private boolean f5445Yc;

    /* renamed from: Yd */
    private boolean f5446Yd;

    /* renamed from: Ye */
    private boolean f5447Ye;

    /* renamed from: Yf */
    private int f5448Yf;

    /* renamed from: Yg */
    private boolean f5449Yg;

    /* renamed from: jb */
    private InterfaceC0896an f5450jb;

    /* renamed from: fa */
    private boolean m6587fa(int i2) {
        return i2 == 19 || i2 == 270 || i2 == 22 || i2 == 271 || i2 == 20 || i2 == 269 || i2 == 21 || i2 == 268 || i2 == 23;
    }

    public C1462g(Context context) {
        this(context, null);
    }

    public C1462g(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C1462g(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        int i3;
        boolean z;
        int i4;
        int i5;
        boolean z2;
        boolean z3;
        int i6;
        boolean z4;
        int i7;
        boolean z5;
        int i8;
        boolean z6;
        boolean z7;
        boolean z8;
        a aVar = new a();
        this.f5424XH = aVar;
        if (isInEditMode()) {
            this.f5425XI = null;
            this.f5426XJ = null;
            this.f5427XK = null;
            this.f5428XL = false;
            this.f5429XM = null;
            this.f5430XN = null;
            this.f5431XO = null;
            this.f5432XP = null;
            this.f5433XQ = null;
            this.f5434XR = null;
            this.f5435XS = null;
            ImageView imageView = new ImageView(context);
            if (C1392ai.acV >= 23) {
                m6570a(getResources(), imageView);
            } else {
                m6578b(getResources(), imageView);
            }
            addView(imageView);
            return;
        }
        int i9 = C1872R.layout.applovin_exo_player_view;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C1872R.styleable.AppLovinPlayerView, i2, 0);
            try {
                boolean hasValue = obtainStyledAttributes.hasValue(C1872R.styleable.AppLovinPlayerView_al_shutter_background_color);
                int color = obtainStyledAttributes.getColor(C1872R.styleable.AppLovinPlayerView_al_shutter_background_color, 0);
                int resourceId = obtainStyledAttributes.getResourceId(C1872R.styleable.AppLovinPlayerView_al_player_layout_id, i9);
                boolean z9 = obtainStyledAttributes.getBoolean(C1872R.styleable.AppLovinPlayerView_al_use_artwork, true);
                int resourceId2 = obtainStyledAttributes.getResourceId(C1872R.styleable.AppLovinPlayerView_al_default_artwork, 0);
                boolean z10 = obtainStyledAttributes.getBoolean(C1872R.styleable.AppLovinPlayerView_al_use_controller, true);
                int i10 = obtainStyledAttributes.getInt(C1872R.styleable.AppLovinPlayerView_al_surface_type, 1);
                int i11 = obtainStyledAttributes.getInt(C1872R.styleable.AppLovinPlayerView_al_resize_mode, 0);
                int i12 = obtainStyledAttributes.getInt(C1872R.styleable.AppLovinPlayerView_al_show_timeout, 5000);
                boolean z11 = obtainStyledAttributes.getBoolean(C1872R.styleable.AppLovinPlayerView_al_hide_on_touch, true);
                boolean z12 = obtainStyledAttributes.getBoolean(C1872R.styleable.AppLovinPlayerView_al_auto_show, true);
                i5 = obtainStyledAttributes.getInteger(C1872R.styleable.AppLovinPlayerView_al_show_buffering, 0);
                this.f5441XY = obtainStyledAttributes.getBoolean(C1872R.styleable.AppLovinPlayerView_al_keep_content_on_player_reset, this.f5441XY);
                boolean z13 = obtainStyledAttributes.getBoolean(C1872R.styleable.AppLovinPlayerView_al_hide_during_ads, true);
                obtainStyledAttributes.recycle();
                z3 = z11;
                z = z12;
                i4 = i11;
                z6 = z10;
                i8 = resourceId2;
                z5 = z9;
                i7 = color;
                z4 = hasValue;
                i6 = i10;
                i9 = resourceId;
                i3 = i12;
                z2 = z13;
            } catch (Throwable th) {
                obtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            i3 = 5000;
            z = true;
            i4 = 0;
            i5 = 0;
            z2 = true;
            z3 = true;
            i6 = 1;
            z4 = false;
            i7 = 0;
            z5 = true;
            i8 = 0;
            z6 = true;
        }
        LayoutInflater.from(context).inflate(i9, this);
        setDescendantFocusability(262144);
        AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) findViewById(C1872R.id.al_exo_content_frame);
        this.f5425XI = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            m6572a(aspectRatioFrameLayout, i4);
        }
        View findViewById = findViewById(C1872R.id.al_exo_shutter);
        this.f5426XJ = findViewById;
        if (findViewById != null && z4) {
            findViewById.setBackgroundColor(i7);
        }
        if (aspectRatioFrameLayout != null && i6 != 0) {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i6 == 2) {
                this.f5427XK = new TextureView(context);
            } else if (i6 == 3) {
                try {
                    this.f5427XK = (View) Class.forName("com.applovin.exoplayer2.m.a.i").getConstructor(Context.class).newInstance(context);
                    z8 = true;
                    this.f5427XK.setLayoutParams(layoutParams);
                    this.f5427XK.setOnClickListener(aVar);
                    this.f5427XK.setClickable(false);
                    aspectRatioFrameLayout.addView(this.f5427XK, 0);
                    z7 = z8;
                } catch (Exception e2) {
                    throw new IllegalStateException("spherical_gl_surface_view requires an ExoPlayer dependency", e2);
                }
            } else if (i6 == 4) {
                try {
                    this.f5427XK = (View) Class.forName("com.applovin.exoplayer2.m.i").getConstructor(Context.class).newInstance(context);
                } catch (Exception e3) {
                    throw new IllegalStateException("video_decoder_gl_surface_view requires an ExoPlayer dependency", e3);
                }
            } else {
                this.f5427XK = new SurfaceView(context);
            }
            z8 = false;
            this.f5427XK.setLayoutParams(layoutParams);
            this.f5427XK.setOnClickListener(aVar);
            this.f5427XK.setClickable(false);
            aspectRatioFrameLayout.addView(this.f5427XK, 0);
            z7 = z8;
        } else {
            this.f5427XK = null;
            z7 = false;
        }
        this.f5428XL = z7;
        this.f5434XR = (FrameLayout) findViewById(C1872R.id.al_exo_ad_overlay);
        this.f5435XS = (FrameLayout) findViewById(C1872R.id.al_exo_overlay);
        ImageView imageView2 = (ImageView) findViewById(C1872R.id.al_exo_artwork);
        this.f5429XM = imageView2;
        this.f5438XV = z5 && imageView2 != null;
        if (i8 != 0) {
            this.f5439XW = ContextCompat.getDrawable(getContext(), i8);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(C1872R.id.al_exo_subtitles);
        this.f5430XN = subtitleView;
        if (subtitleView != null) {
            subtitleView.m6486nX();
            subtitleView.m6485nW();
        }
        View findViewById2 = findViewById(C1872R.id.al_exo_buffering);
        this.f5431XO = findViewById2;
        if (findViewById2 != null) {
            findViewById2.setVisibility(8);
        }
        this.f5440XX = i5;
        TextView textView = (TextView) findViewById(C1872R.id.al_exo_error_message);
        this.f5432XP = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        C1461f c1461f = (C1461f) findViewById(C1872R.id.al_exo_controller);
        View findViewById3 = findViewById(C1872R.id.al_exo_controller_placeholder);
        if (c1461f != null) {
            this.f5433XQ = c1461f;
        } else if (findViewById3 != null) {
            C1461f c1461f2 = new C1461f(context, null, 0, attributeSet);
            this.f5433XQ = c1461f2;
            c1461f2.setId(C1872R.id.al_exo_controller);
            c1461f2.setLayoutParams(findViewById3.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById3.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById3);
            viewGroup.removeView(findViewById3);
            viewGroup.addView(c1461f2, indexOfChild);
        } else {
            this.f5433XQ = null;
        }
        C1461f c1461f3 = this.f5433XQ;
        this.f5444Yb = c1461f3 != null ? i3 : 0;
        this.f5447Ye = z3;
        this.f5445Yc = z;
        this.f5446Yd = z2;
        this.f5436XT = z6 && c1461f3 != null;
        m6608nG();
        m6603nQ();
        C1461f c1461f4 = this.f5433XQ;
        if (c1461f4 != null) {
            c1461f4.m6558a(aVar);
        }
    }

    public InterfaceC0896an getPlayer() {
        return this.f5450jb;
    }

    public void setPlayer(InterfaceC0896an interfaceC0896an) {
        C1383a.checkState(Looper.myLooper() == Looper.getMainLooper());
        C1383a.checkArgument(interfaceC0896an == null || interfaceC0896an.mo2705az() == Looper.getMainLooper());
        InterfaceC0896an interfaceC0896an2 = this.f5450jb;
        if (interfaceC0896an2 == interfaceC0896an) {
            return;
        }
        if (interfaceC0896an2 != null) {
            interfaceC0896an2.mo2709b(this.f5424XH);
            if (interfaceC0896an2.mo2713n(26)) {
                View view = this.f5427XK;
                if (view instanceof TextureView) {
                    interfaceC0896an2.mo2708b((TextureView) view);
                } else if (view instanceof SurfaceView) {
                    interfaceC0896an2.mo2707b((SurfaceView) view);
                }
            }
        }
        SubtitleView subtitleView = this.f5430XN;
        if (subtitleView != null) {
            subtitleView.setCues(null);
        }
        this.f5450jb = interfaceC0896an;
        if (m6594nH()) {
            this.f5433XQ.setPlayer(interfaceC0896an);
        }
        m6601nO();
        m6602nP();
        m6577aq(true);
        if (interfaceC0896an != null) {
            if (interfaceC0896an.mo2713n(26)) {
                View view2 = this.f5427XK;
                if (view2 instanceof TextureView) {
                    interfaceC0896an.mo2676a((TextureView) view2);
                } else if (view2 instanceof SurfaceView) {
                    interfaceC0896an.mo2675a((SurfaceView) view2);
                }
                m6598nL();
            }
            if (this.f5430XN != null && interfaceC0896an.mo2713n(27)) {
                this.f5430XN.setCues(interfaceC0896an.mo2710bd());
            }
            interfaceC0896an.mo2677a(this.f5424XH);
            m6575ao(false);
            return;
        }
        m6608nG();
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        View view = this.f5427XK;
        if (view instanceof SurfaceView) {
            view.setVisibility(i2);
        }
    }

    public void setResizeMode(int i2) {
        C1383a.m5792N(this.f5425XI);
        this.f5425XI.setResizeMode(i2);
    }

    public int getResizeMode() {
        C1383a.m5792N(this.f5425XI);
        return this.f5425XI.getResizeMode();
    }

    public boolean getUseArtwork() {
        return this.f5438XV;
    }

    public void setUseArtwork(boolean z) {
        C1383a.checkState((z && this.f5429XM == null) ? false : true);
        if (this.f5438XV != z) {
            this.f5438XV = z;
            m6577aq(false);
        }
    }

    public Drawable getDefaultArtwork() {
        return this.f5439XW;
    }

    public void setDefaultArtwork(Drawable drawable) {
        if (this.f5439XW != drawable) {
            this.f5439XW = drawable;
            m6577aq(false);
        }
    }

    public boolean getUseController() {
        return this.f5436XT;
    }

    public void setUseController(boolean z) {
        C1383a.checkState((z && this.f5433XQ == null) ? false : true);
        if (this.f5436XT == z) {
            return;
        }
        this.f5436XT = z;
        if (m6594nH()) {
            this.f5433XQ.setPlayer(this.f5450jb);
        } else {
            C1461f c1461f = this.f5433XQ;
            if (c1461f != null) {
                c1461f.m6562nt();
                this.f5433XQ.setPlayer(null);
            }
        }
        m6603nQ();
    }

    public void setShutterBackgroundColor(int i2) {
        View view = this.f5426XJ;
        if (view != null) {
            view.setBackgroundColor(i2);
        }
    }

    public void setKeepContentOnPlayerReset(boolean z) {
        if (this.f5441XY != z) {
            this.f5441XY = z;
            m6577aq(false);
        }
    }

    public void setShowBuffering(int i2) {
        if (this.f5440XX != i2) {
            this.f5440XX = i2;
            m6601nO();
        }
    }

    public void setErrorMessageProvider(InterfaceC1403k<? super C0893ak> interfaceC1403k) {
        if (this.f5442XZ != interfaceC1403k) {
            this.f5442XZ = interfaceC1403k;
            m6602nP();
        }
    }

    public void setCustomErrorMessage(CharSequence charSequence) {
        C1383a.checkState(this.f5432XP != null);
        this.f5443Ya = charSequence;
        m6602nP();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        InterfaceC0896an interfaceC0896an = this.f5450jb;
        if (interfaceC0896an != null && interfaceC0896an.mo2693aP()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        boolean m6587fa = m6587fa(keyEvent.getKeyCode());
        if (m6587fa && m6594nH() && !this.f5433XQ.m6561mx()) {
            m6575ao(true);
            return true;
        }
        if (m6606a(keyEvent) || super.dispatchKeyEvent(keyEvent)) {
            m6575ao(true);
            return true;
        }
        if (m6587fa && m6594nH()) {
            m6575ao(true);
        }
        return false;
    }

    /* renamed from: a */
    public boolean m6606a(KeyEvent keyEvent) {
        return m6594nH() && this.f5433XQ.m6559a(keyEvent);
    }

    /* renamed from: nF */
    public void m6607nF() {
        m6576ap(m6597nK());
    }

    /* renamed from: nG */
    public void m6608nG() {
        C1461f c1461f = this.f5433XQ;
        if (c1461f != null) {
            c1461f.m6562nt();
        }
    }

    public int getControllerShowTimeoutMs() {
        return this.f5444Yb;
    }

    public void setControllerShowTimeoutMs(int i2) {
        C1383a.m5792N(this.f5433XQ);
        this.f5444Yb = i2;
        if (this.f5433XQ.m6561mx()) {
            m6607nF();
        }
    }

    public boolean getControllerHideOnTouch() {
        return this.f5447Ye;
    }

    public void setControllerHideOnTouch(boolean z) {
        C1383a.m5792N(this.f5433XQ);
        this.f5447Ye = z;
        m6603nQ();
    }

    public boolean getControllerAutoShow() {
        return this.f5445Yc;
    }

    public void setControllerAutoShow(boolean z) {
        this.f5445Yc = z;
    }

    public void setControllerHideDuringAds(boolean z) {
        this.f5446Yd = z;
    }

    public void setControllerVisibilityListener(C1461f.d dVar) {
        C1383a.m5792N(this.f5433XQ);
        C1461f.d dVar2 = this.f5437XU;
        if (dVar2 == dVar) {
            return;
        }
        if (dVar2 != null) {
            this.f5433XQ.m6560b(dVar2);
        }
        this.f5437XU = dVar;
        if (dVar != null) {
            this.f5433XQ.m6558a(dVar);
        }
    }

    @Deprecated
    public void setControlDispatcher(InterfaceC1288i interfaceC1288i) {
        C1383a.m5792N(this.f5433XQ);
        this.f5433XQ.setControlDispatcher(interfaceC1288i);
    }

    public void setShowRewindButton(boolean z) {
        C1383a.m5792N(this.f5433XQ);
        this.f5433XQ.setShowRewindButton(z);
    }

    public void setShowFastForwardButton(boolean z) {
        C1383a.m5792N(this.f5433XQ);
        this.f5433XQ.setShowFastForwardButton(z);
    }

    public void setShowPreviousButton(boolean z) {
        C1383a.m5792N(this.f5433XQ);
        this.f5433XQ.setShowPreviousButton(z);
    }

    public void setShowNextButton(boolean z) {
        C1383a.m5792N(this.f5433XQ);
        this.f5433XQ.setShowNextButton(z);
    }

    public void setRepeatToggleModes(int i2) {
        C1383a.m5792N(this.f5433XQ);
        this.f5433XQ.setRepeatToggleModes(i2);
    }

    public void setShowShuffleButton(boolean z) {
        C1383a.m5792N(this.f5433XQ);
        this.f5433XQ.setShowShuffleButton(z);
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        C1383a.m5792N(this.f5433XQ);
        this.f5433XQ.setShowMultiWindowTimeBar(z);
    }

    public void setAspectRatioListener(AspectRatioFrameLayout.InterfaceC1453a interfaceC1453a) {
        C1383a.m5792N(this.f5425XI);
        this.f5425XI.setAspectRatioListener(interfaceC1453a);
    }

    public View getVideoSurfaceView() {
        return this.f5427XK;
    }

    public FrameLayout getOverlayFrameLayout() {
        return this.f5435XS;
    }

    public SubtitleView getSubtitleView() {
        return this.f5430XN;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!m6594nH() || this.f5450jb == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f5449Yg = true;
            return true;
        }
        if (action != 1 || !this.f5449Yg) {
            return false;
        }
        this.f5449Yg = false;
        performClick();
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        super.performClick();
        return m6596nJ();
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!m6594nH() || this.f5450jb == null) {
            return false;
        }
        m6575ao(true);
        return true;
    }

    /* renamed from: a */
    protected void m6605a(AspectRatioFrameLayout aspectRatioFrameLayout, float f2) {
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setAspectRatio(f2);
        }
    }

    public ViewGroup getAdViewGroup() {
        return (ViewGroup) C1383a.m5795q(this.f5434XR, "exo_ad_overlay must be present for ad playback");
    }

    public List<C1456a> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.f5435XS;
        if (frameLayout != null) {
            arrayList.add(new C1456a(frameLayout, 3, "Transparent overlay does not impact viewability"));
        }
        C1461f c1461f = this.f5433XQ;
        if (c1461f != null) {
            arrayList.add(new C1456a(c1461f, 0));
        }
        return AbstractC0992s.m3512d(arrayList);
    }

    /* renamed from: nH */
    private boolean m6594nH() {
        if (!this.f5436XT) {
            return false;
        }
        C1383a.m5792N(this.f5433XQ);
        return true;
    }

    /* renamed from: nI */
    private boolean m6595nI() {
        if (!this.f5438XV) {
            return false;
        }
        C1383a.m5792N(this.f5429XM);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: nJ */
    public boolean m6596nJ() {
        if (!m6594nH() || this.f5450jb == null) {
            return false;
        }
        if (!this.f5433XQ.m6561mx()) {
            m6575ao(true);
        } else if (this.f5447Ye) {
            this.f5433XQ.m6562nt();
        }
        return true;
    }

    /* renamed from: ao */
    private void m6575ao(boolean z) {
        if (!(m6574aP() && this.f5446Yd) && m6594nH()) {
            boolean z2 = this.f5433XQ.m6561mx() && this.f5433XQ.getShowTimeoutMs() <= 0;
            boolean m6597nK = m6597nK();
            if (z || z2 || m6597nK) {
                m6576ap(m6597nK);
            }
        }
    }

    /* renamed from: nK */
    private boolean m6597nK() {
        InterfaceC0896an interfaceC0896an = this.f5450jb;
        if (interfaceC0896an == null) {
            return true;
        }
        int mo2679aB = interfaceC0896an.mo2679aB();
        return this.f5445Yc && (mo2679aB == 1 || mo2679aB == 4 || !this.f5450jb.mo2682aE());
    }

    /* renamed from: ap */
    private void m6576ap(boolean z) {
        if (m6594nH()) {
            this.f5433XQ.setShowTimeoutMs(z ? 0 : this.f5444Yb);
            this.f5433XQ.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aP */
    public boolean m6574aP() {
        InterfaceC0896an interfaceC0896an = this.f5450jb;
        return interfaceC0896an != null && interfaceC0896an.mo2693aP() && this.f5450jb.mo2682aE();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aq */
    public void m6577aq(boolean z) {
        InterfaceC0896an interfaceC0896an = this.f5450jb;
        if (interfaceC0896an == null || interfaceC0896an.mo2698aU().isEmpty()) {
            if (this.f5441XY) {
                return;
            }
            m6599nM();
            m6600nN();
            return;
        }
        if (z && !this.f5441XY) {
            m6600nN();
        }
        C1349h mo2699aV = interfaceC0896an.mo2699aV();
        for (int i2 = 0; i2 < mo2699aV.f4875fR; i2++) {
            InterfaceC1348g m5627eU = mo2699aV.m5627eU(i2);
            if (m5627eU != null) {
                for (int i3 = 0; i3 < m5627eU.mo5536kD(); i3++) {
                    if (C1413u.m6017ba(m5627eU.mo5534dZ(i3).f5539dz) == 2) {
                        m6599nM();
                        return;
                    }
                }
            }
        }
        m6600nN();
        if (m6595nI() && (m6582b(interfaceC0896an.mo2700aW()) || m6581b(this.f5439XW))) {
            return;
        }
        m6599nM();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: nL */
    public void m6598nL() {
        InterfaceC0896an interfaceC0896an = this.f5450jb;
        C1443o mo2702aY = interfaceC0896an != null ? interfaceC0896an.mo2702aY() : C1443o.afk;
        int i2 = mo2702aY.f5154dE;
        int i3 = mo2702aY.height;
        int i4 = mo2702aY.afl;
        float f2 = (i3 == 0 || i2 == 0) ? 0.0f : (i2 * mo2702aY.f5155dH) / i3;
        View view = this.f5427XK;
        if (view instanceof TextureView) {
            if (f2 > 0.0f && (i4 == 90 || i4 == 270)) {
                f2 = 1.0f / f2;
            }
            if (this.f5448Yf != 0) {
                view.removeOnLayoutChangeListener(this.f5424XH);
            }
            this.f5448Yf = i4;
            if (i4 != 0) {
                this.f5427XK.addOnLayoutChangeListener(this.f5424XH);
            }
            m6571a((TextureView) this.f5427XK, this.f5448Yf);
        }
        m6605a(this.f5425XI, this.f5428XL ? 0.0f : f2);
    }

    /* renamed from: b */
    private boolean m6582b(C0885ac c0885ac) {
        if (c0885ac.f1661eX == null) {
            return false;
        }
        return m6581b(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(c0885ac.f1661eX, 0, c0885ac.f1661eX.length)));
    }

    /* renamed from: b */
    private boolean m6581b(Drawable drawable) {
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                m6605a(this.f5425XI, intrinsicWidth / intrinsicHeight);
                this.f5429XM.setImageDrawable(drawable);
                this.f5429XM.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    /* renamed from: nM */
    private void m6599nM() {
        ImageView imageView = this.f5429XM;
        if (imageView != null) {
            imageView.setImageResource(R.color.transparent);
            this.f5429XM.setVisibility(4);
        }
    }

    /* renamed from: nN */
    private void m6600nN() {
        View view = this.f5426XJ;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        if (r4.f5450jb.mo2682aE() == false) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0026  */
    /* renamed from: nO */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m6601nO() {
        /*
            r4 = this;
            android.view.View r0 = r4.f5431XO
            if (r0 == 0) goto L2b
            com.applovin.exoplayer2.an r0 = r4.f5450jb
            r1 = 0
            if (r0 == 0) goto L20
            int r0 = r0.mo2679aB()
            r2 = 2
            if (r0 != r2) goto L20
            int r0 = r4.f5440XX
            r3 = 1
            if (r0 == r2) goto L21
            if (r0 != r3) goto L20
            com.applovin.exoplayer2.an r0 = r4.f5450jb
            boolean r0 = r0.mo2682aE()
            if (r0 == 0) goto L20
            goto L21
        L20:
            r3 = 0
        L21:
            android.view.View r0 = r4.f5431XO
            if (r3 == 0) goto L26
            goto L28
        L26:
            r1 = 8
        L28:
            r0.setVisibility(r1)
        L2b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p066ui.C1462g.m6601nO():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: nP */
    public void m6602nP() {
        InterfaceC1403k<? super C0893ak> interfaceC1403k;
        TextView textView = this.f5432XP;
        if (textView != null) {
            CharSequence charSequence = this.f5443Ya;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.f5432XP.setVisibility(0);
                return;
            }
            InterfaceC0896an interfaceC0896an = this.f5450jb;
            C0893ak mo2704ax = interfaceC0896an != null ? interfaceC0896an.mo2704ax() : null;
            if (mo2704ax != null && (interfaceC1403k = this.f5442XZ) != null) {
                this.f5432XP.setText((CharSequence) interfaceC1403k.m5966k(mo2704ax).second);
                this.f5432XP.setVisibility(0);
            } else {
                this.f5432XP.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: nQ */
    public void m6603nQ() {
        C1461f c1461f = this.f5433XQ;
        if (c1461f == null || !this.f5436XT) {
            setContentDescription(null);
        } else if (c1461f.getVisibility() == 0) {
            setContentDescription(this.f5447Ye ? getResources().getString(C1872R.string.al_exo_controls_hide) : null);
        } else {
            setContentDescription(getResources().getString(C1872R.string.al_exo_controls_show));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: nR */
    public void m6604nR() {
        if (m6574aP() && this.f5446Yd) {
            m6608nG();
        } else {
            m6575ao(false);
        }
    }

    /* renamed from: a */
    private static void m6570a(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(C1872R.drawable.applovin_exo_edit_mode_logo, null));
        imageView.setBackgroundColor(resources.getColor(C1872R.color.al_exo_edit_mode_background_color, null));
    }

    /* renamed from: b */
    private static void m6578b(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(C1872R.drawable.applovin_exo_edit_mode_logo));
        imageView.setBackgroundColor(resources.getColor(C1872R.color.al_exo_edit_mode_background_color));
    }

    /* renamed from: a */
    private static void m6572a(AspectRatioFrameLayout aspectRatioFrameLayout, int i2) {
        aspectRatioFrameLayout.setResizeMode(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static void m6571a(TextureView textureView, int i2) {
        Matrix matrix = new Matrix();
        float width = textureView.getWidth();
        float height = textureView.getHeight();
        if (width != 0.0f && height != 0.0f && i2 != 0) {
            float f2 = width / 2.0f;
            float f3 = height / 2.0f;
            matrix.postRotate(i2, f2, f3);
            RectF rectF = new RectF(0.0f, 0.0f, width, height);
            RectF rectF2 = new RectF();
            matrix.mapRect(rectF2, rectF);
            matrix.postScale(width / rectF2.width(), height / rectF2.height(), f2, f3);
        }
        textureView.setTransform(matrix);
    }

    /* renamed from: com.applovin.exoplayer2.ui.g$a */
    private final class a implements View.OnClickListener, View.OnLayoutChangeListener, InterfaceC0896an.d, C1461f.d {

        /* renamed from: Yh */
        private Object f5451Yh;

        /* renamed from: bI */
        private final AbstractC0935ba.a f5453bI = new AbstractC0935ba.a();

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.p023b.InterfaceC0916g
        /* renamed from: A */
        public /* synthetic */ void mo2293A(boolean z) {
            InterfaceC0896an.d.CC.$default$A(this, z);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: a */
        public /* synthetic */ void mo2305a(C0884ab c0884ab, int i2) {
            InterfaceC0896an.d.CC.$default$a(this, c0884ab, i2);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: a */
        public /* synthetic */ void mo2306a(C0885ac c0885ac) {
            InterfaceC0896an.d.CC.$default$a(this, c0885ac);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: a */
        public /* synthetic */ void mo2307a(C0893ak c0893ak) {
            InterfaceC0896an.d.CC.$default$a(this, c0893ak);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: a */
        public /* synthetic */ void mo2310a(InterfaceC0896an interfaceC0896an, InterfaceC0896an.c cVar) {
            InterfaceC0896an.d.CC.$default$a(this, interfaceC0896an, cVar);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d
        /* renamed from: a */
        public /* synthetic */ void mo2312a(C1212a c1212a) {
            InterfaceC0896an.d.CC.$default$a(this, c1212a);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d
        /* renamed from: a */
        public /* synthetic */ void mo2315a(C1445o c1445o) {
            InterfaceC0896an.d.CC.$default$a(this, c1445o);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: aa */
        public /* synthetic */ void mo2321aa(int i2) {
            InterfaceC0896an.d.CC.$default$aa(this, i2);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: ab */
        public /* synthetic */ void mo2322ab(int i2) {
            InterfaceC0896an.d.CC.$default$ab(this, i2);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: ac */
        public /* synthetic */ void mo2323ac(int i2) {
            InterfaceC0896an.b.CC.$default$ac(this, i2);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: b */
        public /* synthetic */ void mo2328b(C0893ak c0893ak) {
            InterfaceC0896an.d.CC.$default$b(this, c0893ak);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: b */
        public /* synthetic */ void mo2329b(C0895am c0895am) {
            InterfaceC0896an.d.CC.$default$b(this, c0895am);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: b */
        public /* synthetic */ void mo2330b(AbstractC0935ba abstractC0935ba, int i2) {
            InterfaceC0896an.d.CC.$default$b(this, abstractC0935ba, i2);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: cD */
        public /* synthetic */ void mo2340cD() {
            InterfaceC0896an.b.CC.$default$cD(this);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: d */
        public /* synthetic */ void mo2343d(InterfaceC0896an.a aVar) {
            InterfaceC0896an.d.CC.$default$d(this, aVar);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: d */
        public /* synthetic */ void mo2345d(boolean z, int i2) {
            InterfaceC0896an.b.CC.$default$d(this, z, i2);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d
        /* renamed from: e */
        public /* synthetic */ void mo2348e(int i2, boolean z) {
            InterfaceC0896an.d.CC.$default$e(this, i2, z);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d
        /* renamed from: f */
        public /* synthetic */ void mo2351f(int i2, int i3) {
            InterfaceC0896an.d.CC.$default$f(this, i2, i3);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d
        /* renamed from: g */
        public /* synthetic */ void mo2352g(float f2) {
            InterfaceC0896an.d.CC.$default$g(this, f2);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: w */
        public /* synthetic */ void mo2356w(boolean z) {
            InterfaceC0896an.d.CC.$default$w(this, z);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: x */
        public /* synthetic */ void mo2357x(boolean z) {
            InterfaceC0896an.b.CC.$default$x(this, z);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: y */
        public /* synthetic */ void mo2359y(boolean z) {
            InterfaceC0896an.d.CC.$default$y(this, z);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: z */
        public /* synthetic */ void mo2361z(boolean z) {
            InterfaceC0896an.d.CC.$default$z(this, z);
        }

        public a() {
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d
        /* renamed from: e */
        public void mo2349e(List<C1289a> list) {
            if (C1462g.this.f5430XN != null) {
                C1462g.this.f5430XN.setCues(list);
            }
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.p064m.InterfaceC1442n
        /* renamed from: a */
        public void mo2314a(C1443o c1443o) {
            C1462g.this.m6598nL();
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d
        /* renamed from: cE */
        public void mo2341cE() {
            if (C1462g.this.f5426XJ != null) {
                C1462g.this.f5426XJ.setVisibility(4);
            }
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: a */
        public void mo2313a(C1259ad c1259ad, C1349h c1349h) {
            InterfaceC0896an interfaceC0896an = (InterfaceC0896an) C1383a.checkNotNull(C1462g.this.f5450jb);
            AbstractC0935ba mo2701aX = interfaceC0896an.mo2701aX();
            if (mo2701aX.isEmpty()) {
                this.f5451Yh = null;
            } else if (!interfaceC0896an.mo2698aU().isEmpty()) {
                this.f5451Yh = mo2701aX.mo2216a(interfaceC0896an.mo2688aK(), this.f5453bI, true).f2226ch;
            } else {
                Object obj = this.f5451Yh;
                if (obj != null) {
                    int mo2222c = mo2701aX.mo2222c(obj);
                    if (mo2222c != -1) {
                        if (interfaceC0896an.mo2689aL() == mo2701aX.m3203a(mo2222c, this.f5453bI).f2225cN) {
                            return;
                        }
                    }
                    this.f5451Yh = null;
                }
            }
            C1462g.this.m6577aq(false);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: Z */
        public void mo2294Z(int i2) {
            C1462g.this.m6601nO();
            C1462g.this.m6602nP();
            C1462g.this.m6604nR();
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: e */
        public void mo2350e(boolean z, int i2) {
            C1462g.this.m6601nO();
            C1462g.this.m6604nR();
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: a */
        public void mo2308a(InterfaceC0896an.e eVar, InterfaceC0896an.e eVar2, int i2) {
            if (C1462g.this.m6574aP() && C1462g.this.f5446Yd) {
                C1462g.this.m6608nG();
            }
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
            C1462g.m6571a((TextureView) view, C1462g.this.f5448Yf);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C1462g.this.m6596nJ();
        }

        @Override // com.applovin.exoplayer2.p066ui.C1461f.d
        /* renamed from: eZ */
        public void mo6568eZ(int i2) {
            C1462g.this.m6603nQ();
        }
    }
}
