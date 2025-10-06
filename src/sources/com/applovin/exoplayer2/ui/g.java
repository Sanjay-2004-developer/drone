package com.applovin.exoplayer2.ui;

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
import com.applovin.exoplayer2.ab;
import com.applovin.exoplayer2.ac;
import com.applovin.exoplayer2.ak;
import com.applovin.exoplayer2.am;
import com.applovin.exoplayer2.an;
import com.applovin.exoplayer2.ba;
import com.applovin.exoplayer2.common.a.s;
import com.applovin.exoplayer2.h.ad;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.u;
import com.applovin.exoplayer2.m.o;
import com.applovin.exoplayer2.ui.AspectRatioFrameLayout;
import com.applovin.exoplayer2.ui.f;
import com.applovin.sdk.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class g extends FrameLayout {
    private final a XH;
    private final AspectRatioFrameLayout XI;
    private final View XJ;
    private final View XK;
    private final boolean XL;
    private final ImageView XM;
    private final SubtitleView XN;
    private final View XO;
    private final TextView XP;
    private final f XQ;
    private final FrameLayout XR;
    private final FrameLayout XS;
    private boolean XT;
    private f.d XU;
    private boolean XV;
    private Drawable XW;
    private int XX;
    private boolean XY;
    private com.applovin.exoplayer2.l.k<? super ak> XZ;
    private CharSequence Ya;
    private int Yb;
    private boolean Yc;
    private boolean Yd;
    private boolean Ye;
    private int Yf;
    private boolean Yg;
    private an jb;

    private boolean fa(int i2) {
        return i2 == 19 || i2 == 270 || i2 == 22 || i2 == 271 || i2 == 20 || i2 == 269 || i2 == 21 || i2 == 268 || i2 == 23;
    }

    public g(Context context) {
        this(context, null);
    }

    public g(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public g(Context context, AttributeSet attributeSet, int i2) {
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
        this.XH = aVar;
        if (isInEditMode()) {
            this.XI = null;
            this.XJ = null;
            this.XK = null;
            this.XL = false;
            this.XM = null;
            this.XN = null;
            this.XO = null;
            this.XP = null;
            this.XQ = null;
            this.XR = null;
            this.XS = null;
            ImageView imageView = new ImageView(context);
            if (ai.acV >= 23) {
                a(getResources(), imageView);
            } else {
                b(getResources(), imageView);
            }
            addView(imageView);
            return;
        }
        int i9 = R.layout.applovin_exo_player_view;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.AppLovinPlayerView, i2, 0);
            try {
                boolean hasValue = obtainStyledAttributes.hasValue(R.styleable.AppLovinPlayerView_al_shutter_background_color);
                int color = obtainStyledAttributes.getColor(R.styleable.AppLovinPlayerView_al_shutter_background_color, 0);
                int resourceId = obtainStyledAttributes.getResourceId(R.styleable.AppLovinPlayerView_al_player_layout_id, i9);
                boolean z9 = obtainStyledAttributes.getBoolean(R.styleable.AppLovinPlayerView_al_use_artwork, true);
                int resourceId2 = obtainStyledAttributes.getResourceId(R.styleable.AppLovinPlayerView_al_default_artwork, 0);
                boolean z10 = obtainStyledAttributes.getBoolean(R.styleable.AppLovinPlayerView_al_use_controller, true);
                int i10 = obtainStyledAttributes.getInt(R.styleable.AppLovinPlayerView_al_surface_type, 1);
                int i11 = obtainStyledAttributes.getInt(R.styleable.AppLovinPlayerView_al_resize_mode, 0);
                int i12 = obtainStyledAttributes.getInt(R.styleable.AppLovinPlayerView_al_show_timeout, 5000);
                boolean z11 = obtainStyledAttributes.getBoolean(R.styleable.AppLovinPlayerView_al_hide_on_touch, true);
                boolean z12 = obtainStyledAttributes.getBoolean(R.styleable.AppLovinPlayerView_al_auto_show, true);
                i5 = obtainStyledAttributes.getInteger(R.styleable.AppLovinPlayerView_al_show_buffering, 0);
                this.XY = obtainStyledAttributes.getBoolean(R.styleable.AppLovinPlayerView_al_keep_content_on_player_reset, this.XY);
                boolean z13 = obtainStyledAttributes.getBoolean(R.styleable.AppLovinPlayerView_al_hide_during_ads, true);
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
        AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) findViewById(R.id.al_exo_content_frame);
        this.XI = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            a(aspectRatioFrameLayout, i4);
        }
        View findViewById = findViewById(R.id.al_exo_shutter);
        this.XJ = findViewById;
        if (findViewById != null && z4) {
            findViewById.setBackgroundColor(i7);
        }
        if (aspectRatioFrameLayout != null && i6 != 0) {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i6 == 2) {
                this.XK = new TextureView(context);
            } else if (i6 == 3) {
                try {
                    this.XK = (View) Class.forName("com.applovin.exoplayer2.m.a.i").getConstructor(Context.class).newInstance(context);
                    z8 = true;
                    this.XK.setLayoutParams(layoutParams);
                    this.XK.setOnClickListener(aVar);
                    this.XK.setClickable(false);
                    aspectRatioFrameLayout.addView(this.XK, 0);
                    z7 = z8;
                } catch (Exception e2) {
                    throw new IllegalStateException("spherical_gl_surface_view requires an ExoPlayer dependency", e2);
                }
            } else if (i6 == 4) {
                try {
                    this.XK = (View) Class.forName("com.applovin.exoplayer2.m.i").getConstructor(Context.class).newInstance(context);
                } catch (Exception e3) {
                    throw new IllegalStateException("video_decoder_gl_surface_view requires an ExoPlayer dependency", e3);
                }
            } else {
                this.XK = new SurfaceView(context);
            }
            z8 = false;
            this.XK.setLayoutParams(layoutParams);
            this.XK.setOnClickListener(aVar);
            this.XK.setClickable(false);
            aspectRatioFrameLayout.addView(this.XK, 0);
            z7 = z8;
        } else {
            this.XK = null;
            z7 = false;
        }
        this.XL = z7;
        this.XR = (FrameLayout) findViewById(R.id.al_exo_ad_overlay);
        this.XS = (FrameLayout) findViewById(R.id.al_exo_overlay);
        ImageView imageView2 = (ImageView) findViewById(R.id.al_exo_artwork);
        this.XM = imageView2;
        this.XV = z5 && imageView2 != null;
        if (i8 != 0) {
            this.XW = ContextCompat.getDrawable(getContext(), i8);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(R.id.al_exo_subtitles);
        this.XN = subtitleView;
        if (subtitleView != null) {
            subtitleView.nX();
            subtitleView.nW();
        }
        View findViewById2 = findViewById(R.id.al_exo_buffering);
        this.XO = findViewById2;
        if (findViewById2 != null) {
            findViewById2.setVisibility(8);
        }
        this.XX = i5;
        TextView textView = (TextView) findViewById(R.id.al_exo_error_message);
        this.XP = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        f fVar = (f) findViewById(R.id.al_exo_controller);
        View findViewById3 = findViewById(R.id.al_exo_controller_placeholder);
        if (fVar != null) {
            this.XQ = fVar;
        } else if (findViewById3 != null) {
            f fVar2 = new f(context, null, 0, attributeSet);
            this.XQ = fVar2;
            fVar2.setId(R.id.al_exo_controller);
            fVar2.setLayoutParams(findViewById3.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById3.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById3);
            viewGroup.removeView(findViewById3);
            viewGroup.addView(fVar2, indexOfChild);
        } else {
            this.XQ = null;
        }
        f fVar3 = this.XQ;
        this.Yb = fVar3 != null ? i3 : 0;
        this.Ye = z3;
        this.Yc = z;
        this.Yd = z2;
        this.XT = z6 && fVar3 != null;
        nG();
        nQ();
        f fVar4 = this.XQ;
        if (fVar4 != null) {
            fVar4.a(aVar);
        }
    }

    public an getPlayer() {
        return this.jb;
    }

    public void setPlayer(an anVar) {
        com.applovin.exoplayer2.l.a.checkState(Looper.myLooper() == Looper.getMainLooper());
        com.applovin.exoplayer2.l.a.checkArgument(anVar == null || anVar.az() == Looper.getMainLooper());
        an anVar2 = this.jb;
        if (anVar2 == anVar) {
            return;
        }
        if (anVar2 != null) {
            anVar2.b(this.XH);
            if (anVar2.n(26)) {
                View view = this.XK;
                if (view instanceof TextureView) {
                    anVar2.b((TextureView) view);
                } else if (view instanceof SurfaceView) {
                    anVar2.b((SurfaceView) view);
                }
            }
        }
        SubtitleView subtitleView = this.XN;
        if (subtitleView != null) {
            subtitleView.setCues(null);
        }
        this.jb = anVar;
        if (nH()) {
            this.XQ.setPlayer(anVar);
        }
        nO();
        nP();
        aq(true);
        if (anVar != null) {
            if (anVar.n(26)) {
                View view2 = this.XK;
                if (view2 instanceof TextureView) {
                    anVar.a((TextureView) view2);
                } else if (view2 instanceof SurfaceView) {
                    anVar.a((SurfaceView) view2);
                }
                nL();
            }
            if (this.XN != null && anVar.n(27)) {
                this.XN.setCues(anVar.bd());
            }
            anVar.a(this.XH);
            ao(false);
            return;
        }
        nG();
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        View view = this.XK;
        if (view instanceof SurfaceView) {
            view.setVisibility(i2);
        }
    }

    public void setResizeMode(int i2) {
        com.applovin.exoplayer2.l.a.N(this.XI);
        this.XI.setResizeMode(i2);
    }

    public int getResizeMode() {
        com.applovin.exoplayer2.l.a.N(this.XI);
        return this.XI.getResizeMode();
    }

    public boolean getUseArtwork() {
        return this.XV;
    }

    public void setUseArtwork(boolean z) {
        com.applovin.exoplayer2.l.a.checkState((z && this.XM == null) ? false : true);
        if (this.XV != z) {
            this.XV = z;
            aq(false);
        }
    }

    public Drawable getDefaultArtwork() {
        return this.XW;
    }

    public void setDefaultArtwork(Drawable drawable) {
        if (this.XW != drawable) {
            this.XW = drawable;
            aq(false);
        }
    }

    public boolean getUseController() {
        return this.XT;
    }

    public void setUseController(boolean z) {
        com.applovin.exoplayer2.l.a.checkState((z && this.XQ == null) ? false : true);
        if (this.XT == z) {
            return;
        }
        this.XT = z;
        if (nH()) {
            this.XQ.setPlayer(this.jb);
        } else {
            f fVar = this.XQ;
            if (fVar != null) {
                fVar.nt();
                this.XQ.setPlayer(null);
            }
        }
        nQ();
    }

    public void setShutterBackgroundColor(int i2) {
        View view = this.XJ;
        if (view != null) {
            view.setBackgroundColor(i2);
        }
    }

    public void setKeepContentOnPlayerReset(boolean z) {
        if (this.XY != z) {
            this.XY = z;
            aq(false);
        }
    }

    public void setShowBuffering(int i2) {
        if (this.XX != i2) {
            this.XX = i2;
            nO();
        }
    }

    public void setErrorMessageProvider(com.applovin.exoplayer2.l.k<? super ak> kVar) {
        if (this.XZ != kVar) {
            this.XZ = kVar;
            nP();
        }
    }

    public void setCustomErrorMessage(CharSequence charSequence) {
        com.applovin.exoplayer2.l.a.checkState(this.XP != null);
        this.Ya = charSequence;
        nP();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        an anVar = this.jb;
        if (anVar != null && anVar.aP()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        boolean fa = fa(keyEvent.getKeyCode());
        if (fa && nH() && !this.XQ.mx()) {
            ao(true);
            return true;
        }
        if (a(keyEvent) || super.dispatchKeyEvent(keyEvent)) {
            ao(true);
            return true;
        }
        if (fa && nH()) {
            ao(true);
        }
        return false;
    }

    public boolean a(KeyEvent keyEvent) {
        return nH() && this.XQ.a(keyEvent);
    }

    public void nF() {
        ap(nK());
    }

    public void nG() {
        f fVar = this.XQ;
        if (fVar != null) {
            fVar.nt();
        }
    }

    public int getControllerShowTimeoutMs() {
        return this.Yb;
    }

    public void setControllerShowTimeoutMs(int i2) {
        com.applovin.exoplayer2.l.a.N(this.XQ);
        this.Yb = i2;
        if (this.XQ.mx()) {
            nF();
        }
    }

    public boolean getControllerHideOnTouch() {
        return this.Ye;
    }

    public void setControllerHideOnTouch(boolean z) {
        com.applovin.exoplayer2.l.a.N(this.XQ);
        this.Ye = z;
        nQ();
    }

    public boolean getControllerAutoShow() {
        return this.Yc;
    }

    public void setControllerAutoShow(boolean z) {
        this.Yc = z;
    }

    public void setControllerHideDuringAds(boolean z) {
        this.Yd = z;
    }

    public void setControllerVisibilityListener(f.d dVar) {
        com.applovin.exoplayer2.l.a.N(this.XQ);
        f.d dVar2 = this.XU;
        if (dVar2 == dVar) {
            return;
        }
        if (dVar2 != null) {
            this.XQ.b(dVar2);
        }
        this.XU = dVar;
        if (dVar != null) {
            this.XQ.a(dVar);
        }
    }

    @Deprecated
    public void setControlDispatcher(com.applovin.exoplayer2.i iVar) {
        com.applovin.exoplayer2.l.a.N(this.XQ);
        this.XQ.setControlDispatcher(iVar);
    }

    public void setShowRewindButton(boolean z) {
        com.applovin.exoplayer2.l.a.N(this.XQ);
        this.XQ.setShowRewindButton(z);
    }

    public void setShowFastForwardButton(boolean z) {
        com.applovin.exoplayer2.l.a.N(this.XQ);
        this.XQ.setShowFastForwardButton(z);
    }

    public void setShowPreviousButton(boolean z) {
        com.applovin.exoplayer2.l.a.N(this.XQ);
        this.XQ.setShowPreviousButton(z);
    }

    public void setShowNextButton(boolean z) {
        com.applovin.exoplayer2.l.a.N(this.XQ);
        this.XQ.setShowNextButton(z);
    }

    public void setRepeatToggleModes(int i2) {
        com.applovin.exoplayer2.l.a.N(this.XQ);
        this.XQ.setRepeatToggleModes(i2);
    }

    public void setShowShuffleButton(boolean z) {
        com.applovin.exoplayer2.l.a.N(this.XQ);
        this.XQ.setShowShuffleButton(z);
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        com.applovin.exoplayer2.l.a.N(this.XQ);
        this.XQ.setShowMultiWindowTimeBar(z);
    }

    public void setAspectRatioListener(AspectRatioFrameLayout.a aVar) {
        com.applovin.exoplayer2.l.a.N(this.XI);
        this.XI.setAspectRatioListener(aVar);
    }

    public View getVideoSurfaceView() {
        return this.XK;
    }

    public FrameLayout getOverlayFrameLayout() {
        return this.XS;
    }

    public SubtitleView getSubtitleView() {
        return this.XN;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!nH() || this.jb == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.Yg = true;
            return true;
        }
        if (action != 1 || !this.Yg) {
            return false;
        }
        this.Yg = false;
        performClick();
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        super.performClick();
        return nJ();
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!nH() || this.jb == null) {
            return false;
        }
        ao(true);
        return true;
    }

    protected void a(AspectRatioFrameLayout aspectRatioFrameLayout, float f2) {
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setAspectRatio(f2);
        }
    }

    public ViewGroup getAdViewGroup() {
        return (ViewGroup) com.applovin.exoplayer2.l.a.q(this.XR, "exo_ad_overlay must be present for ad playback");
    }

    public List<com.applovin.exoplayer2.ui.a> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.XS;
        if (frameLayout != null) {
            arrayList.add(new com.applovin.exoplayer2.ui.a(frameLayout, 3, "Transparent overlay does not impact viewability"));
        }
        f fVar = this.XQ;
        if (fVar != null) {
            arrayList.add(new com.applovin.exoplayer2.ui.a(fVar, 0));
        }
        return s.d(arrayList);
    }

    private boolean nH() {
        if (!this.XT) {
            return false;
        }
        com.applovin.exoplayer2.l.a.N(this.XQ);
        return true;
    }

    private boolean nI() {
        if (!this.XV) {
            return false;
        }
        com.applovin.exoplayer2.l.a.N(this.XM);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean nJ() {
        if (!nH() || this.jb == null) {
            return false;
        }
        if (!this.XQ.mx()) {
            ao(true);
        } else if (this.Ye) {
            this.XQ.nt();
        }
        return true;
    }

    private void ao(boolean z) {
        if (!(aP() && this.Yd) && nH()) {
            boolean z2 = this.XQ.mx() && this.XQ.getShowTimeoutMs() <= 0;
            boolean nK = nK();
            if (z || z2 || nK) {
                ap(nK);
            }
        }
    }

    private boolean nK() {
        an anVar = this.jb;
        if (anVar == null) {
            return true;
        }
        int aB = anVar.aB();
        return this.Yc && (aB == 1 || aB == 4 || !this.jb.aE());
    }

    private void ap(boolean z) {
        if (nH()) {
            this.XQ.setShowTimeoutMs(z ? 0 : this.Yb);
            this.XQ.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean aP() {
        an anVar = this.jb;
        return anVar != null && anVar.aP() && this.jb.aE();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aq(boolean z) {
        an anVar = this.jb;
        if (anVar == null || anVar.aU().isEmpty()) {
            if (this.XY) {
                return;
            }
            nM();
            nN();
            return;
        }
        if (z && !this.XY) {
            nN();
        }
        com.applovin.exoplayer2.j.h aV = anVar.aV();
        for (int i2 = 0; i2 < aV.fR; i2++) {
            com.applovin.exoplayer2.j.g eU = aV.eU(i2);
            if (eU != null) {
                for (int i3 = 0; i3 < eU.kD(); i3++) {
                    if (u.ba(eU.dZ(i3).dz) == 2) {
                        nM();
                        return;
                    }
                }
            }
        }
        nN();
        if (nI() && (b(anVar.aW()) || b(this.XW))) {
            return;
        }
        nM();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nL() {
        an anVar = this.jb;
        o aY = anVar != null ? anVar.aY() : o.afk;
        int i2 = aY.dE;
        int i3 = aY.height;
        int i4 = aY.afl;
        float f2 = (i3 == 0 || i2 == 0) ? 0.0f : (i2 * aY.dH) / i3;
        View view = this.XK;
        if (view instanceof TextureView) {
            if (f2 > 0.0f && (i4 == 90 || i4 == 270)) {
                f2 = 1.0f / f2;
            }
            if (this.Yf != 0) {
                view.removeOnLayoutChangeListener(this.XH);
            }
            this.Yf = i4;
            if (i4 != 0) {
                this.XK.addOnLayoutChangeListener(this.XH);
            }
            a((TextureView) this.XK, this.Yf);
        }
        a(this.XI, this.XL ? 0.0f : f2);
    }

    private boolean b(ac acVar) {
        if (acVar.eX == null) {
            return false;
        }
        return b(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(acVar.eX, 0, acVar.eX.length)));
    }

    private boolean b(Drawable drawable) {
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                a(this.XI, intrinsicWidth / intrinsicHeight);
                this.XM.setImageDrawable(drawable);
                this.XM.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    private void nM() {
        ImageView imageView = this.XM;
        if (imageView != null) {
            imageView.setImageResource(android.R.color.transparent);
            this.XM.setVisibility(4);
        }
    }

    private void nN() {
        View view = this.XJ;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        if (r4.jb.aE() == false) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void nO() {
        /*
            r4 = this;
            android.view.View r0 = r4.XO
            if (r0 == 0) goto L2b
            com.applovin.exoplayer2.an r0 = r4.jb
            r1 = 0
            if (r0 == 0) goto L20
            int r0 = r0.aB()
            r2 = 2
            if (r0 != r2) goto L20
            int r0 = r4.XX
            r3 = 1
            if (r0 == r2) goto L21
            if (r0 != r3) goto L20
            com.applovin.exoplayer2.an r0 = r4.jb
            boolean r0 = r0.aE()
            if (r0 == 0) goto L20
            goto L21
        L20:
            r3 = 0
        L21:
            android.view.View r0 = r4.XO
            if (r3 == 0) goto L26
            goto L28
        L26:
            r1 = 8
        L28:
            r0.setVisibility(r1)
        L2b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.ui.g.nO():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nP() {
        com.applovin.exoplayer2.l.k<? super ak> kVar;
        TextView textView = this.XP;
        if (textView != null) {
            CharSequence charSequence = this.Ya;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.XP.setVisibility(0);
                return;
            }
            an anVar = this.jb;
            ak ax = anVar != null ? anVar.ax() : null;
            if (ax != null && (kVar = this.XZ) != null) {
                this.XP.setText((CharSequence) kVar.k(ax).second);
                this.XP.setVisibility(0);
            } else {
                this.XP.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nQ() {
        f fVar = this.XQ;
        if (fVar == null || !this.XT) {
            setContentDescription(null);
        } else if (fVar.getVisibility() == 0) {
            setContentDescription(this.Ye ? getResources().getString(R.string.al_exo_controls_hide) : null);
        } else {
            setContentDescription(getResources().getString(R.string.al_exo_controls_show));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nR() {
        if (aP() && this.Yd) {
            nG();
        } else {
            ao(false);
        }
    }

    private static void a(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(R.drawable.applovin_exo_edit_mode_logo, null));
        imageView.setBackgroundColor(resources.getColor(R.color.al_exo_edit_mode_background_color, null));
    }

    private static void b(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(R.drawable.applovin_exo_edit_mode_logo));
        imageView.setBackgroundColor(resources.getColor(R.color.al_exo_edit_mode_background_color));
    }

    private static void a(AspectRatioFrameLayout aspectRatioFrameLayout, int i2) {
        aspectRatioFrameLayout.setResizeMode(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(TextureView textureView, int i2) {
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

    private final class a implements View.OnClickListener, View.OnLayoutChangeListener, an.d, f.d {
        private Object Yh;
        private final ba.a bI = new ba.a();

        @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.b.g
        public /* synthetic */ void A(boolean z) {
            an.d.CC.$default$A(this, z);
        }

        @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
        public /* synthetic */ void a(ab abVar, int i2) {
            an.d.CC.$default$a(this, abVar, i2);
        }

        @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
        public /* synthetic */ void a(ac acVar) {
            an.d.CC.$default$a(this, acVar);
        }

        @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
        public /* synthetic */ void a(ak akVar) {
            an.d.CC.$default$a(this, akVar);
        }

        @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
        public /* synthetic */ void a(an anVar, an.c cVar) {
            an.d.CC.$default$a(this, anVar, cVar);
        }

        @Override // com.applovin.exoplayer2.an.d
        public /* synthetic */ void a(com.applovin.exoplayer2.g.a aVar) {
            an.d.CC.$default$a(this, aVar);
        }

        @Override // com.applovin.exoplayer2.an.d
        public /* synthetic */ void a(com.applovin.exoplayer2.o oVar) {
            an.d.CC.$default$a(this, oVar);
        }

        @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
        public /* synthetic */ void aa(int i2) {
            an.d.CC.$default$aa(this, i2);
        }

        @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
        public /* synthetic */ void ab(int i2) {
            an.d.CC.$default$ab(this, i2);
        }

        @Override // com.applovin.exoplayer2.an.b
        public /* synthetic */ void ac(int i2) {
            an.b.CC.$default$ac(this, i2);
        }

        @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
        public /* synthetic */ void b(ak akVar) {
            an.d.CC.$default$b(this, akVar);
        }

        @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
        public /* synthetic */ void b(am amVar) {
            an.d.CC.$default$b(this, amVar);
        }

        @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
        public /* synthetic */ void b(ba baVar, int i2) {
            an.d.CC.$default$b(this, baVar, i2);
        }

        @Override // com.applovin.exoplayer2.an.b
        public /* synthetic */ void cD() {
            an.b.CC.$default$cD(this);
        }

        @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
        public /* synthetic */ void d(an.a aVar) {
            an.d.CC.$default$d(this, aVar);
        }

        @Override // com.applovin.exoplayer2.an.b
        public /* synthetic */ void d(boolean z, int i2) {
            an.b.CC.$default$d(this, z, i2);
        }

        @Override // com.applovin.exoplayer2.an.d
        public /* synthetic */ void e(int i2, boolean z) {
            an.d.CC.$default$e(this, i2, z);
        }

        @Override // com.applovin.exoplayer2.an.d
        public /* synthetic */ void f(int i2, int i3) {
            an.d.CC.$default$f(this, i2, i3);
        }

        @Override // com.applovin.exoplayer2.an.d
        public /* synthetic */ void g(float f2) {
            an.d.CC.$default$g(this, f2);
        }

        @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
        public /* synthetic */ void w(boolean z) {
            an.d.CC.$default$w(this, z);
        }

        @Override // com.applovin.exoplayer2.an.b
        public /* synthetic */ void x(boolean z) {
            an.b.CC.$default$x(this, z);
        }

        @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
        public /* synthetic */ void y(boolean z) {
            an.d.CC.$default$y(this, z);
        }

        @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
        public /* synthetic */ void z(boolean z) {
            an.d.CC.$default$z(this, z);
        }

        public a() {
        }

        @Override // com.applovin.exoplayer2.an.d
        public void e(List<com.applovin.exoplayer2.i.a> list) {
            if (g.this.XN != null) {
                g.this.XN.setCues(list);
            }
        }

        @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.m.n
        public void a(o oVar) {
            g.this.nL();
        }

        @Override // com.applovin.exoplayer2.an.d
        public void cE() {
            if (g.this.XJ != null) {
                g.this.XJ.setVisibility(4);
            }
        }

        @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
        public void a(ad adVar, com.applovin.exoplayer2.j.h hVar) {
            an anVar = (an) com.applovin.exoplayer2.l.a.checkNotNull(g.this.jb);
            ba aX = anVar.aX();
            if (aX.isEmpty()) {
                this.Yh = null;
            } else if (!anVar.aU().isEmpty()) {
                this.Yh = aX.a(anVar.aK(), this.bI, true).ch;
            } else {
                Object obj = this.Yh;
                if (obj != null) {
                    int c2 = aX.c(obj);
                    if (c2 != -1) {
                        if (anVar.aL() == aX.a(c2, this.bI).cN) {
                            return;
                        }
                    }
                    this.Yh = null;
                }
            }
            g.this.aq(false);
        }

        @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
        public void Z(int i2) {
            g.this.nO();
            g.this.nP();
            g.this.nR();
        }

        @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
        public void e(boolean z, int i2) {
            g.this.nO();
            g.this.nR();
        }

        @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
        public void a(an.e eVar, an.e eVar2, int i2) {
            if (g.this.aP() && g.this.Yd) {
                g.this.nG();
            }
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
            g.a((TextureView) view, g.this.Yf);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            g.this.nJ();
        }

        @Override // com.applovin.exoplayer2.ui.f.d
        public void eZ(int i2) {
            g.this.nQ();
        }
    }
}
